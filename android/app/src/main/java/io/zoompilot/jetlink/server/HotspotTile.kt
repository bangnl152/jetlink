package io.zoompilot.jetlink.server

import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.widget.Toast
import io.zoompilot.jetlink.JetlinkApp

/**
 * A Quick Settings tile for Call Comma to Hotspot, to sit beside the system's
 * Hotspot tile: tap this, then Hotspot, without opening the app.
 */
class HotspotTile : TileService() {
    override fun onStartListening() {
        qsTile?.apply {
            state = Tile.STATE_INACTIVE
            label = "Comma → Hotspot"
            updateTile()
        }
    }

    override fun onClick() {
        val graph = (application as JetlinkApp).graph
        val ssid = graph.settings.values.value.hotspotSsid.trim()
        val networks = HotspotCall.send(graph.scope, graph.settings.phoneId, ssid)
        val message = if (networks == 0) {
            "Not on a Wi-Fi network: the comma will find the hotspot on its own (slower)"
        } else {
            "Comma asked to join ${ssid.ifEmpty { "the hotspot" }}. Turn the hotspot on now."
        }
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
        WifiOffPrompt.start(this, graph.scope)
    }
}
