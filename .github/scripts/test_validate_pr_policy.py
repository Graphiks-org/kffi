from __future__ import annotations

import subprocess
import sys
import tempfile
import unittest
from pathlib import Path

import validate_pr_policy


SCRIPT = Path(__file__).with_name("validate_pr_policy.py")
POLICY = SCRIPT.parents[1] / "contributing-policy.toml"
WORKFLOW = SCRIPT.parents[1] / "workflows" / "pr-policy.yml"

HUMAN = "Alexandre Mommers <alexandre.mommers@gmail.com>"
AGENT = "Codex <codex@users.noreply.github.com>"

PULL_REQUEST_BODY = """## Description

An example change.

## Type of Change

- [x] `feat` New feature

## Checklist

- [x] CHANGELOG.md has been updated
- [ ] Documentation updated if needed

## Screenshots (if applicable)

None.

## Additional Notes

None.
"""


def git(repo: Path, *arguments: str, author: str = HUMAN) -> str:
    name, _, email = author.partition(" <")
    result = subprocess.run(
        [
            "git",
            "-C",
            str(repo),
            "-c",
            f"user.name={name}",
            "-c",
            f"user.email={email.rstrip('>')}",
            "-c",
            "commit.gpgsign=false",
            *arguments,
        ],
        capture_output=True,
        text=True,
        check=True,
    )
    return result.stdout.strip()


def commit(repo: Path, message: str, *, author: str = HUMAN) -> str:
    git(repo, "commit", "--quiet", "--allow-empty", "-m", message, author=author)
    return git(repo, "rev-parse", "HEAD")


class FailureCommentTest(unittest.TestCase):
    def test_failure_comment_is_an_actionable_english_markdown_report(self) -> None:
        formatter = getattr(validate_pr_policy, "format_failure_comment", None)
        self.assertTrue(callable(formatter), "the validator must expose a failure comment formatter")
        if not callable(formatter):
            return

        errors = [
            "The title must follow Conventional Commits format.",
            "The branch must start with `feat/`, `fix/`, or `chore/`.",
        ]
        comment = formatter(errors)

        self.assertTrue(comment.startswith("<!-- pr-policy-failure -->"))
        self.assertIn("## ❌ PR policy check failed", comment)
        self.assertIn("This PR does not yet meet", comment)
        self.assertIn("See `CONTRIBUTING.md`", comment)
        for error in errors:
            self.assertIn(f"- {error}", comment)

    def test_validator_writes_comment_file_when_policy_fails(self) -> None:
        with tempfile.TemporaryDirectory() as directory:
            directory_path = Path(directory)
            body_file = directory_path / "body.md"
            changed_files_file = directory_path / "changed-files.txt"
            comment_file = directory_path / "comment.md"
            body_file.write_text("", encoding="utf-8")
            changed_files_file.write_text("", encoding="utf-8")

            result = subprocess.run(
                [
                    sys.executable,
                    str(SCRIPT),
                    "--policy",
                    str(POLICY),
                    "--title",
                    "invalid title",
                    "--body-file",
                    str(body_file),
                    "--branch",
                    "feature/example",
                    "--changed-files-file",
                    str(changed_files_file),
                    "--base-ancestor",
                    "false",
                    "--comment-file",
                    str(comment_file),
                ],
                capture_output=True,
                text=True,
                check=False,
            )

            self.assertEqual(result.returncode, 1)
            comment = comment_file.read_text(encoding="utf-8")
            self.assertIn("<!-- pr-policy-failure -->", comment)
            self.assertIn("## ❌ PR policy check failed", comment)
            for error in (
                "Title must follow",
                "Branch",
                "PR body",
                "Base commit",
            ):
                self.assertIn(error, comment)


class BlockedIdentityMatcherTest(unittest.TestCase):
    def test_exact_and_wildcard_patterns_match_case_insensitively(self) -> None:
        matcher = getattr(validate_pr_policy, "matches_blocked_identity", None)
        self.assertTrue(callable(matcher), "the validator must expose a blocked identity matcher")
        if not callable(matcher):
            return

        patterns = ["codex@users.noreply.github.com", "*[bot]@users.noreply.github.com"]
        self.assertTrue(matcher("Codex@users.noreply.github.com", patterns))
        self.assertTrue(matcher("copilot-swe-agent[bot]@users.noreply.github.com", patterns))
        self.assertFalse(matcher("alexandre.mommers@gmail.com", patterns))


class CommitIdentityPolicyTest(unittest.TestCase):
    def setUp(self) -> None:
        directory = tempfile.TemporaryDirectory()
        self.addCleanup(directory.cleanup)
        self.root = Path(directory.name)
        self.repo = self.root / "repo"
        self.repo.mkdir()
        git(self.repo, "init", "--quiet", "--initial-branch=master")
        self.base = commit(self.repo, "chore: initial commit")

    def validate(self, head_sha: str) -> tuple[int, str]:
        body_file = self.root / "body.md"
        changed_files_file = self.root / "changed-files.txt"
        comment_file = self.root / "comment.md"
        body_file.write_text(PULL_REQUEST_BODY, encoding="utf-8")
        changed_files_file.write_text("CHANGELOG.md\n", encoding="utf-8")

        result = subprocess.run(
            [
                sys.executable,
                str(SCRIPT),
                "--policy",
                str(POLICY),
                "--title",
                "feat(shared): example change",
                "--body-file",
                str(body_file),
                "--branch",
                "feat/example",
                "--changed-files-file",
                str(changed_files_file),
                "--base-ancestor",
                "true",
                "--base-sha",
                self.base,
                "--head-sha",
                head_sha,
                "--comment-file",
                str(comment_file),
            ],
            capture_output=True,
            text=True,
            check=False,
            cwd=str(self.repo),
        )
        comment = comment_file.read_text(encoding="utf-8") if comment_file.exists() else ""
        return result.returncode, comment

    def test_agent_authored_commit_is_refused(self) -> None:
        head_sha = commit(self.repo, "feat(shared): agent change", author=AGENT)

        status, comment = self.validate(head_sha)

        self.assertEqual(status, 1)
        self.assertIn("authored by an agent identity", comment)
        self.assertIn("codex@users.noreply.github.com", comment)

    def test_agent_co_author_trailer_is_refused(self) -> None:
        head_sha = commit(
            self.repo,
            "feat(shared): change\n\nCo-authored-by: Codex <codex@users.noreply.github.com>\n",
        )

        status, comment = self.validate(head_sha)

        self.assertEqual(status, 1)
        self.assertIn("credit an agent as co-author", comment)
        self.assertIn("codex@users.noreply.github.com", comment)

    def test_human_authored_commit_passes(self) -> None:
        head_sha = commit(self.repo, "feat(shared): human change")

        status, comment = self.validate(head_sha)

        self.assertEqual(status, 0, comment)


class WorkflowSafetyTest(unittest.TestCase):
    def test_commenting_workflow_grants_pull_request_write_permission(self) -> None:
        workflow = WORKFLOW.read_text(encoding="utf-8")

        self.assertIn("pull-requests: write", workflow)

    def test_commenting_workflow_executes_validator_from_trusted_base(self) -> None:
        workflow = WORKFLOW.read_text(encoding="utf-8")

        self.assertIn("pull_request_target:", workflow)
        self.assertIn("types: [opened, synchronize, reopened, edited]", workflow)
        self.assertIn("ref: ${{ github.event.pull_request.base.sha }}", workflow)
        fetch_command = (
            "git fetch --no-tags origin \\\n"
            '            "refs/pull/$PR_NUMBER/head:refs/remotes/origin/pr/$PR_NUMBER/head"'
        )
        self.assertIn(fetch_command, workflow)
        self.assertNotIn("ref: ${{ github.event.pull_request.head.sha }}", workflow)

    def test_commenting_workflow_serializes_and_reports_comment_failures(self) -> None:
        workflow = WORKFLOW.read_text(encoding="utf-8")

        self.assertIn("concurrency:", workflow)
        self.assertIn("group: pr-policy-${{ github.event.pull_request.number }}", workflow)
        self.assertIn("steps.comment.outcome == 'failure'", workflow)

    def test_commenting_workflow_passes_commit_shas_to_the_validator(self) -> None:
        workflow = WORKFLOW.read_text(encoding="utf-8")

        self.assertIn('--base-sha "$PR_BASE_SHA"', workflow)
        self.assertIn('--head-sha "$PR_HEAD_SHA"', workflow)


if __name__ == "__main__":
    unittest.main()
