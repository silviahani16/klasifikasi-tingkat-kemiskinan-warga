pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        // Tambahan fallback jika repo utama gagal diakses
        maven { url = uri("https://jitpack.io") }
    }
}

rootProject.name = "silvia"
include(":app")
