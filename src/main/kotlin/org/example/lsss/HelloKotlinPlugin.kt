package org.example.lsss

import no.marec.lsss.api.LsssPlugin
import no.marec.lsss.api.modules.ModuleRegistry
import no.marec.lsss.api.modules.ModuleRegistry.RelativePosition

class HelloKotlinPlugin : LsssPlugin {
    override fun addModules(moduleRegistry: ModuleRegistry) {
        moduleRegistry.addViewModule(
            ModuleRegistry.ViewModuleLocation.BOTTOM,
            RelativePosition.Default(),
            "HelloKotlin.ViewExample", "Kotlin view module!",
            "A view module implemented in Kotlin"
        ) { HelloKotlinViewModule() }

        moduleRegistry.addEchogramOverlay(
            RelativePosition.Default(),
            "HelloKotlin.EchogramExample", "Kotlin echogram overlay!",
            "An echogram overlay implemented in Kotlin"
        ) { HelloKotlinEchogramOverlay() }
    }
}
