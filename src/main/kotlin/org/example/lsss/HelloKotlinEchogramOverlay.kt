package org.example.lsss

import no.marec.lsss.api.modules.EchogramOverlay
import no.marec.lsss.api.modules.LsssOverlayDisplayData
import no.marec.lsss.api.util.LsssUtils
import java.awt.Graphics2D

class HelloKotlinEchogramOverlay : EchogramOverlay {
    override fun computeDisplayData(): LsssOverlayDisplayData {
        return MyDisplayData()
    }

    private class MyDisplayData : LsssOverlayDisplayData {
        override fun drawText(g: Graphics2D) {
            LsssUtils.drawText(g, "Echogram overlay implemented in Kotlin!", 20, 50)
        }
    }
}
