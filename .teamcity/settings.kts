import jetbrains.buildServer.configs.kotlin.*
import jetbrains.buildServer.configs.kotlin.buildSteps.maven
import jetbrains.buildServer.configs.kotlin.triggers.vcs
import jetbrains.buildServer.configs.kotlin.vcs.GitVcsRoot

version = "2026.3"

project {
    vcsRoot(GitHub)
    buildType(Build)
}

object Build : BuildType({
    name = "Build and test"
    artifactRules = "target/*.jar"

    vcs {
        root(GitHub)
    }

    steps {
        maven {
            name = "Test non-master branches"
            goals = "clean test"
            runnerArgs = "-Dmaven.test.failure.ignore=false"
            userSettingsSelection = "nexus-settings"
            conditions {
                doesNotEqual("teamcity.build.branch", "master")
            }
        }
        maven {
            name = "Deploy master to Nexus"
            goals = "clean deploy"
            runnerArgs = "-Dmaven.test.failure.ignore=false"
            userSettingsSelection = "nexus-settings"
            conditions {
                equals("teamcity.build.branch", "master")
            }
        }
    }

    triggers {
        vcs {
            enableQueueOptimization = false
        }
    }
})

object GitHub : GitVcsRoot({
    name = "example-teamcity GitHub"
    url = "https://github.com/nikitarostorguev8837-alt/example-teamcity.git"
    branch = "refs/heads/master"
    branchSpec = "+:refs/heads/*"
    authMethod = password {
        userName = "nikitarostorguev8837-alt"
        password = "credentialsJSON:a7383ac6-9b40-4ab0-9cd9-e8bf832fe9d8"
    }
})
