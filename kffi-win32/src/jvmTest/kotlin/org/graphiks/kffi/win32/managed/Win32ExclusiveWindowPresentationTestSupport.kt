package org.graphiks.kffi.win32.managed

import kotlin.test.assertIs

internal const val PRESENTATION_HWND: Long = 42L

internal fun presentationRect(
    x: Int = 0,
    y: Int = 0,
    width: Int = 640,
    height: Int = 480,
): Win32WindowRect = Win32WindowRect(x, y, width, height)

internal fun presentationPlacement(
    normalPosition: Win32WindowRect,
): Win32PlacementValue = Win32PlacementValue(
    flags = 0,
    showCmd = 1,
    minPosition = Win32PointValue(-1, -1),
    maxPosition = Win32PointValue(1, 1),
    normalPosition = normalPosition,
)

internal fun presentationState(
    outer: Win32WindowRect = presentationRect(10, 20, 640, 480),
    style: Int = 0x00CF0000,
    extendedStyle: Int = 0x00000100,
    visible: Boolean = false,
    topmost: Boolean = false,
    clientWidth: Int = 624,
    clientHeight: Int = 441,
    normalPosition: Win32WindowRect = outer,
): Win32WindowPresentationReadback = Win32WindowPresentationReadback(
    properties = Win32WindowSnapshot(
        title = "presentation-test",
        outer = outer,
        clientWidth = clientWidth,
        clientHeight = clientHeight,
        style = style,
        extendedStyle = extendedStyle,
        dpi = 96,
        visible = visible,
        minimized = false,
        maximized = false,
    ),
    placement = presentationPlacement(normalPosition),
    topmost = topmost,
)

internal fun presentationInitial(): Win32WindowPresentationReadback = presentationState()

internal fun presentationTarget(): Win32WindowPresentationTarget = Win32WindowPresentationTarget(
    bounds = presentationRect(0, 0, 1920, 1080),
    style = Int.MIN_VALUE,
    extendedStyle = 0x00000088,
    visible = true,
    topmost = true,
)

internal class FakeWindowPresentationPort(
    initial: Win32WindowPresentationReadback = presentationInitial(),
    override var isSupported: Boolean = true,
) : Win32WindowPresentationNativePort {
    var current: Win32WindowPresentationReadback = initial
    var live: Boolean = true
    var ownerThread: Boolean = true
    var failureOperation: String? = null
    var failure: Throwable = Win32WindowPresentationNativeException(5, "injected")
    var afterStep: ((String) -> Unit)? = null
    var onRead: (() -> Unit)? = null
    val operations = mutableListOf<String>()

    override fun isWindow(hwnd: Long): Boolean = live

    override fun isOwnerThread(hwnd: Long): Boolean {
        before("owner")
        checkLive()
        after("owner")
        return ownerThread
    }

    override fun read(hwnd: Long): Win32WindowPresentationReadback {
        before("read")
        checkLive()
        onRead?.invoke()
        after("read")
        return current
    }

    override fun setStyle(hwnd: Long, style: Int) {
        before("style")
        checkLive()
        current = current.copy(properties = current.properties.copy(style = style))
        after("style")
    }

    override fun setExtendedStyle(hwnd: Long, style: Int) {
        before("extendedStyle")
        checkLive()
        current = current.copy(
            properties = current.properties.copy(extendedStyle = style),
        )
        after("extendedStyle")
    }

    override fun setTopmost(hwnd: Long, topmost: Boolean) {
        before("topmost")
        checkLive()
        current = current.copy(topmost = topmost)
        after("topmost")
    }

    override fun setVisible(hwnd: Long, visible: Boolean) {
        before("visible")
        checkLive()
        current = current.copy(properties = current.properties.copy(visible = visible))
        after("visible")
    }

    override fun setBounds(hwnd: Long, bounds: Win32WindowRect) {
        before("bounds")
        checkLive()
        current = current.copy(
            properties = current.properties.copy(outer = bounds),
            placement = current.placement.copy(normalPosition = bounds),
        )
        after("bounds")
    }

    override fun writePlacement(hwnd: Long, placement: Win32PlacementValue) {
        before("placement")
        checkLive()
        current = current.copy(
            properties = current.properties.copy(outer = placement.normalPosition),
            placement = placement,
        )
        after("placement")
    }

    fun clearOperations() {
        operations.clear()
    }

    private fun checkLive() {
        if (!live) throw Win32WindowPresentationWindowGoneException(PRESENTATION_HWND)
    }

    private fun before(operation: String) {
        operations += operation
        if (failureOperation == operation) throw failure
    }

    private fun after(operation: String) {
        afterStep?.invoke(operation)
    }
}

internal class WindowPresentationHarness(
    val port: FakeWindowPresentationPort = FakeWindowPresentationPort(),
    val broker: Win32WindowPresentationBroker = Win32WindowPresentationBroker(port),
) {
    fun open(): Win32ExclusiveWindowPresentationLease =
        assertIs<Win32WindowPresentationOpenResult.Opened>(
            broker.open(PRESENTATION_HWND, Thread.currentThread()),
        ).lease
}
