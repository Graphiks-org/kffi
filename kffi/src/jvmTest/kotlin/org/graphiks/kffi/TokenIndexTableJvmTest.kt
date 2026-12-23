@file:OptIn(CallbackRuntimeApi::class)

package org.graphiks.kffi

import io.kotest.core.spec.style.FreeSpec
import io.kotest.matchers.shouldBe
import java.util.concurrent.CountDownLatch
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit

private const val TABLE_TEST_TIMEOUT_SECONDS = 10L

private fun interface TokenTableJvmCallback : Callback {
    fun invoke()
}

class TokenIndexTableJvmTest : FreeSpec({
    "growth publishing after an insert preserves the inserted entry" {
        val copied = CountDownLatch(1)
        val publish = CountDownLatch(1)
        val table = TokenIndexTable(beforeGrowthPublish = {
            copied.countDown()
            check(publish.await(TABLE_TEST_TIMEOUT_SECONDS, TimeUnit.SECONDS))
        })
        val first = tableEntry(1uL)
        val growing = tableEntry(65uL)
        val executor = Executors.newSingleThreadExecutor()
        try {
            val growth = executor.submit<Boolean> { table.insert(65uL, growing) }
            check(copied.await(TABLE_TEST_TIMEOUT_SECONDS, TimeUnit.SECONDS))

            table.insert(1uL, first) shouldBe true
            publish.countDown()
            growth.get(TABLE_TEST_TIMEOUT_SECONDS, TimeUnit.SECONDS) shouldBe true

            table[1uL] shouldBe first
            table[65uL] shouldBe growing
            table.size shouldBe 2L
        } finally {
            publish.countDown()
            shutdownTableExecutor(executor)
        }
    }

    "growth publishing after a remove does not resurrect the removed entry" {
        val copied = CountDownLatch(1)
        val publish = CountDownLatch(1)
        val table = TokenIndexTable(beforeGrowthPublish = {
            copied.countDown()
            check(publish.await(TABLE_TEST_TIMEOUT_SECONDS, TimeUnit.SECONDS))
        })
        val removed = tableEntry(1uL)
        val growing = tableEntry(65uL)
        table.insert(1uL, removed) shouldBe true
        val executor = Executors.newSingleThreadExecutor()
        try {
            val growth = executor.submit<Boolean> { table.insert(65uL, growing) }
            check(copied.await(TABLE_TEST_TIMEOUT_SECONDS, TimeUnit.SECONDS))

            table.remove(1uL, removed) shouldBe true
            publish.countDown()
            growth.get(TABLE_TEST_TIMEOUT_SECONDS, TimeUnit.SECONDS) shouldBe true

            table[1uL] shouldBe null
            table[65uL] shouldBe growing
            table.size shouldBe 1L
        } finally {
            publish.countDown()
            shutdownTableExecutor(executor)
        }
    }
})

private fun tableEntry(token: ULong): RegistryEntry<TokenTableJvmCallback> =
    RegistryEntry(
        type = CallbackType("token-table-$token", hasRoutingUserdata = true),
        callback = TokenTableJvmCallback {},
        policy = CallbackPolicy.REPEATING,
        onError = CallbackExceptionHandler {},
        token = token,
        initialState = DeliveryState.ACTIVE,
    )

private fun shutdownTableExecutor(executor: ExecutorService) {
    executor.shutdownNow()
    check(executor.awaitTermination(TABLE_TEST_TIMEOUT_SECONDS, TimeUnit.SECONDS))
}
