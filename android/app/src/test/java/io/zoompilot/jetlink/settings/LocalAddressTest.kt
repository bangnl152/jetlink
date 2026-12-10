package io.zoompilot.jetlink.settings

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LocalAddressTest {
    @Test
    fun hotspotInterfaces() {
        for (name in listOf("ap0", "swlan0", "softap0", "wlan1", "wlan2")) {
            assertEquals(name, LocalAddress.Kind.Hotspot, LocalAddress.kindOf(name, "192.168.43.1"))
        }
    }

    @Test
    fun wlan0IsTheNetworkJoinedUnlessItHoldsAGatewayAddress() {
        assertEquals(LocalAddress.Kind.WiFi, LocalAddress.kindOf("wlan0", "192.168.1.50"))
        assertEquals(LocalAddress.Kind.Hotspot, LocalAddress.kindOf("wlan0", "10.12.34.1"))
    }

    @Test
    fun wiredAndIgnored() {
        assertEquals(LocalAddress.Kind.Ethernet, LocalAddress.kindOf("eth0", "192.168.61.2"))
        for (name in listOf("rmnet_data0", "ccmni0", "lo", "tun0", "p2p0", "dummy0")) {
            assertNull(name, LocalAddress.kindOf(name, "10.0.0.2"))
        }
    }

    @Test
    fun theCommaDialsTheGatewayOnAHotspotAndTheAddressElsewhere() {
        assertEquals(
            "echo -n wlan0 > /data/jetlink_tcp_server",
            LocalAddress(LocalAddress.Kind.Hotspot, "swlan0", "192.168.43.1").commaCommand,
        )
        assertEquals(
            "echo -n 192.168.1.50 > /data/jetlink_tcp_server",
            LocalAddress(LocalAddress.Kind.WiFi, "wlan0", "192.168.1.50").commaCommand,
        )
    }

    @Test
    fun listeningOverWifiOrForTheDeveloper() {
        assertFalse(SettingsValues().listening)
        assertTrue(SettingsValues(overWifi = true).listening)
        assertTrue(SettingsValues(developer = true).listening)
        assertTrue(SettingsValues().compressFrames)
    }
}
