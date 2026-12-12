package io.zoompilot.jetlink.server

import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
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
        // the same as the button in Settings: only with the hotspot on
        HotspotCall.call(this, (application as JetlinkApp).graph)
    }
}
