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
        // -PbranchSdkRepo=<path> takes the Branch SDK only from that local Maven repository, such as the one
        // an SDK checkout publishes to for its L1 wire tests (see app/build.gradle.kts).
        providers.gradleProperty("branchSdkRepo").orNull?.let { repo ->
            exclusiveContent {
                forRepository { maven { url = uri(repo) } }
                filter { includeGroup("io.branch.sdk.android") }
            }
        }
        google()
        mavenCentral()
    }
}

rootProject.name = "BranchLinkSimulator"
include(":app")
 