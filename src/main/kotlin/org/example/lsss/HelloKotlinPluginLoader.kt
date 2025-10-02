package org.example.lsss

import no.marec.lsss.api.ApiVersion
import no.marec.lsss.api.LsssAccess
import no.marec.lsss.api.LsssPlugin
import no.marec.lsss.api.LsssPluginLoader

class HelloKotlinPluginLoader : LsssPluginLoader {
    override fun getCompatibleApiVersion(): ApiVersion = ApiVersion(ApiVersion.CURRENT_MAJOR_VERSION, ApiVersion.CURRENT_MINOR_VERSION)

    override fun getId(): String = "HelloKotlin"

    override fun createPlugin(lsssAccess: LsssAccess): LsssPlugin = HelloKotlinPlugin()
}
