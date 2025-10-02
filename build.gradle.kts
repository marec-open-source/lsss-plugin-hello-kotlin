plugins {
    kotlin("jvm") version "2.2.20"
}

version = "0.1"

val lsssSourceDir = file(System.getenv("LSSS_SOURCE_DIR"))

repositories {
    mavenCentral()
    maven {
        url = uri("https://marec.no/maven/")
    }
}

val myLibsConfiguration by configurations.registering

dependencies {
    compileOnly("no.marec.lsss:marec-lsss-api:1.0.0")
    runtimeOnly(fileTree("$lsssSourceDir/lsss/release/build/exploded/lib/jar"))
    myLibsConfiguration(kotlin("stdlib"))
}

tasks.register<Exec>("prepareLsssSourceDir") {
    group = "lsss-plugin"
    workingDir = lsssSourceDir
    commandLine(
        if (File.separator == "/") "gradlew" else "gradlew.bat",
        ":lsss:release:dist",
    )
}

val dist = tasks.register<Copy>("dist") {
    group = "lsss-plugin"
    dependsOn(tasks.jar)
    into(layout.buildDirectory.dir("exploded"))
    into("lib") {
        from(tasks.jar.get().archiveFile)
        from(myLibsConfiguration)
    }
}

tasks.register<Zip>("distZip") {
    group = "lsss-plugin"
    dependsOn(dist)
    into("helloKotlin") {
        from(dist.get().destinationDir)
    }
}

tasks.register<JavaExec>("runLsss") {
    group = "lsss-plugin"
    classpath(sourceSets.main.get().runtimeClasspath)
    mainClass = "no.marec.lsss.api.util.development.DevStartLsssMain"
}
