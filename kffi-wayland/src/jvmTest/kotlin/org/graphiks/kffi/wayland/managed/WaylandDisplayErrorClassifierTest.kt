package org.graphiks.kffi.wayland.managed

import kotlin.test.Test
import kotlin.test.assertEquals

// Linux errno values, as libwayland reports them through wl_display_get_error.
private const val EBADF = 9
private const val EINVAL = 22
private const val EPROTO = 71

/**
 * State table of [classifyError]: the errno libwayland keeps, the protocol
 * code and interface it recorded, and the expected classification. The Docker
 * gate can only reach the non-display row through live proxies; the
 * display-object rows are the compositor's standard answer to a request on a
 * stale or destroyed object, which libwayland-client cannot marshal from a
 * test (it only marshals through proxies it still holds).
 */
class WaylandDisplayErrorClassifierTest {

    @Test
    fun protocolErrorWithCodeZeroOnAnotherObjectIsAProtocolError() {
        // sway 1.9: wl_registry.error.invalid_object for a bind on an unknown name
        assertEquals(
            WaylandDisplayError.Protocol(code = 0, interfaceName = "wl_registry", objectId = 3u, message = null),
            classifyError(localCode = EPROTO, protocolCode = 0, interfaceName = "wl_registry", objectId = 3u),
        )
    }

    @Test
    fun displayObjectInvalidObjectIsAProtocolErrorNotALocalEinval() {
        // wl_display.error(wl_display@1, invalid_object, "invalid object %u"): code 0, errno EINVAL
        assertEquals(
            WaylandDisplayError.Protocol(code = 0, interfaceName = "wl_display", objectId = 1u, message = null),
            classifyError(localCode = EINVAL, protocolCode = 0, interfaceName = "wl_display", objectId = 1u),
        )
    }

    @Test
    fun displayObjectInvalidMethodIsAProtocolErrorNotALocalEinval() {
        assertEquals(
            WaylandDisplayError.Protocol(code = 1, interfaceName = "wl_display", objectId = 1u, message = null),
            classifyError(localCode = EINVAL, protocolCode = 1, interfaceName = "wl_display", objectId = 1u),
        )
    }

    @Test
    fun protocolErrorOnAnObjectTheClientNoLongerKnowsIsAProtocolError() {
        // no known proxy received the error: no interface is recorded, but the errno is EPROTO
        assertEquals(
            WaylandDisplayError.Protocol(code = 0, interfaceName = null, objectId = 0u, message = null),
            classifyError(localCode = EPROTO, protocolCode = 0, interfaceName = null, objectId = 0u),
        )
    }

    @Test
    fun localErrnoWithoutARecordedProtocolErrorIsALocalError() {
        // a closed display socket: EBADF, and nothing was recorded
        assertEquals(
            WaylandDisplayError.Local(code = EBADF),
            classifyError(localCode = EBADF, protocolCode = 0, interfaceName = null, objectId = 0u),
        )
    }

    @Test
    fun nothingRecordedIsNotAnError() {
        // hasError() raised by a primitive that never reached libwayland (an
        // unavailable handle): the errno is 0 and nothing was recorded
        assertEquals(
            null,
            classifyError(localCode = 0, protocolCode = 0, interfaceName = null, objectId = 0u),
        )
    }
}
