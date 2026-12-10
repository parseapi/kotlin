pluginManagement {
    repositories {
        mavenCentral {
            content {
                includeGroup("org.jetbrains.kotlinx.binary-compatibility-validator")
                includeModule("org.jetbrains.kotlinx", "binary-compatibility-validator")
            }
        }
        gradlePluginPortal()
    }
}

rootProject.name = "parseapi"
