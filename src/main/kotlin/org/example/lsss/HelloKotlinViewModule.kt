package org.example.lsss

import no.marec.lsss.api.modules.ViewModule
import no.marec.lsss.api.util.GuiHolder
import javax.swing.JComponent
import javax.swing.JLabel

class HelloKotlinViewModule : ViewModule {
    private val guiHolder = GuiHolder { MyGui() }

    override fun getGuiHolder(): GuiHolder<out ViewModule.Gui> = guiHolder

    private class MyGui : ViewModule.Gui {
        private val label = JLabel("View module implemented in Kotlin!")

        override fun getComponent(): JComponent = label
    }
}
