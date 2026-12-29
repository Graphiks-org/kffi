package org.graphiks.kffi.win32.managed

import org.junit.jupiter.api.Assumptions.assumeTrue
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertTrue

class Win32HidDevicesIntegrationTest {
    @BeforeTest fun nativeGate() {
        assumeTrue(System.getProperty("os.name").startsWith("Windows"))
        assumeTrue(System.getenv("KFFI_WIN32_INTEGRATION") == "1")
    }

    @Test
    fun inventoryReturnsDetachedValuesWithoutRequiringAPhysicalGamepad() {
        val inventory = Win32HidDevices.snapshot()
        assertTrue(inventory.devices.all { it.devicePath.isNotBlank() && it.identity.isNotBlank() })
        assertTrue(inventory.gamepads.all { it.isGamepad })
        assertTrue(inventory.failures.all { it.operation.isNotBlank() })
        println("HID inventory devices=${inventory.devices.size} gamepads=${inventory.gamepads.size} " +
            "failures=${inventory.failures.size} " +
            "operations=${inventory.failures.groupingBy { it.operation }.eachCount()}")
    }
}
