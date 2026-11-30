// settings.gradle.kts â†’ QUÃ‰ MÃ“DULOS forman el proyecto y DE DÃ“NDE se descargan plugins y librerÃ­as
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.10.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "NavegacionLab"
include(":app")