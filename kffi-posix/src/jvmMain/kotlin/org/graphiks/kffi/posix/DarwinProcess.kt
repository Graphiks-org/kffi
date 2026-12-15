package org.graphiks.kffi.posix

import java.lang.foreign.FunctionDescriptor
import java.lang.foreign.Linker
import java.lang.foreign.ValueLayout
import java.lang.invoke.MethodHandle

/**
 * Darwin-only process queries.
 *
 * The rest of this module binds Linux libc; the single query here has no Linux
 * equivalent, because only Darwin records which thread the kernel started at
 * `exec`.
 *
 * [isMainThread] answers whether the calling thread is that first thread, the
 * one AppKit calls the main thread. It is the only thread from which
 * `NSApplication` and `NSWindow` may be created: off it, AppKit asserts and the
 * window server rejects the window, so a toolkit wrapper that builds windows
 * elsewhere fails with no error the caller can recover from.
 *
 * The JVM thread named `main` is not that thread. Every launcher starts Java
 * `main` on a thread it creates and leaves the process's first thread parked in
 * the launcher, so `Thread.currentThread().name == "main"` says nothing about
 * the native main thread. Calls from the JVM `main` thread, from a test worker,
 * or from any pool thread report `false`. Hand the AppKit work to the process's
 * first thread instead of assuming the Java one is it.
 */
object DarwinProcess {
    private const val PTHREAD_MAIN_NP: String = "pthread_main_np"

    // Resolved on first use: loading this class on a host without the symbol
    // succeeds, and only a call reports the missing symbol.
    private val mainThreadProbe: MethodHandle by lazy {
        val symbol = PosixSymbols.find(PTHREAD_MAIN_NP) ?: throw IllegalStateException(
            "$PTHREAD_MAIN_NP is a Darwin-only symbol and is unavailable on " +
                "${System.getProperty("os.name")}: DarwinProcess queries require macOS",
        )
        Linker.nativeLinker().downcallHandle(symbol, FunctionDescriptor.of(ValueLayout.JAVA_INT))
    }

    /**
     * Returns true when the calling thread is the process's first thread, the
     * thread Darwin considers `main` and the only one allowed to create an
     * `NSWindow`.
     *
     * Returns false from the JVM thread named `main` and from every thread the
     * JVM creates, because the JVM runs Java `main` on a thread of its own.
     *
     * @throws IllegalStateException when this host has no `pthread_main_np`
     * symbol, which any non-Darwin host lacks.
     */
    fun isMainThread(): Boolean = (mainThreadProbe.invokeWithArguments() as Int) != 0
}
