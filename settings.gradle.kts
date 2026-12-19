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
        // With -PbranchSdkVersion, the Branch SDK may come from mavenLocal (see app/build.gradle.kts).
        if (providers.gradleProperty("branchSdkVersion").isPresent) {
            mavenLocal { content { includeGroup("io.branch.sdk.android") } }
        }
        google()
        mavenCentral()
    }
}

rootProject.name = "BranchLinkSimulator"
include(":app")
 