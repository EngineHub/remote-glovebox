pluginManagement {
    repositories {
        maven {
            name = "EngineHub"
            url = uri("https://repo.enginehub.org/libs-release/")
            content {
                includeGroupAndSubgroups("org.enginehub")
            }
        }
        maven {
            name = "EngineHubPluginPortalProxy"
            url = uri("https://repo.enginehub.org/internal/plugin-portal-proxy/")
        }
    }
}

plugins {
    id("org.enginehub.crankcase.repo-reconfiguration") version "0.1.3"
}

dependencyResolutionManagement {
    repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS
    repositories {
        mavenCentral()
    }
}

rootProject.name = "remote-glovebox"
