plugins {
    kotlin("jvm") version "2.4.10"
}

version = "0.1"

val lsssSourceDir = file(
    System.getenv("LSSS_SOURCE_DIR")
        ?: throw GradleException("Environment variable LSSS_SOURCE_DIR is not set - see README.md")
)

val lsssGradlew = lsssSourceDir.resolve(if (File.separator == "/") "gradlew" else "gradlew.bat")

repositories {
    mavenCentral()
    maven {
        url = uri("https://marec.no/maven/")
    }
}

val myLibsConfiguration = configurations.register("myLibsConfiguration")

dependencies {
    compileOnly("no.marec.lsss:marec-lsss-api:1.0.0")
    runtimeOnly(fileTree("$lsssSourceDir/lsss/release/build/exploded/lib/jar"))
    myLibsConfiguration(kotlin("stdlib"))
}

tasks.register<Exec>("prepareLsssSourceDir") {
    group = "lsss-plugin"
    description = "Builds the LSSS distribution in LSSS_SOURCE_DIR - needed before running runLsss"
    workingDir = lsssSourceDir
    commandLine(
        lsssGradlew,
        ":lsss:release:dist",
    )
}

val dist = tasks.register<Sync>("dist") {
    group = "lsss-plugin"
    description = "Assembles the plugin jar and its libraries into the exploded plugin directory"
    into(layout.buildDirectory.dir("exploded"))
    into("lib") {
        from(tasks.jar)
        from(myLibsConfiguration)
    }
}

val distZip = tasks.register<Zip>("distZip") {
    group = "lsss-plugin"
    description = "Builds the plugin distribution zip file, ready to be installed in LSSS"
    into("helloKotlin") {
        from(dist)
    }
}

tasks.assemble {
    dependsOn(distZip)
}

tasks.register<JavaExec>("runLsss") {
    group = "lsss-plugin"
    description = "Runs LSSS from LSSS_SOURCE_DIR with this plugin loaded"
    classpath(sourceSets.main.get().runtimeClasspath)
    mainClass = "no.marec.lsss.api.util.development.DevStartLsssMain"
}
