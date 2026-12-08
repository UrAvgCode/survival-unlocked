plugins {
    alias(libs.plugins.paperweight.userdev)
    alias(libs.plugins.resource.factory)
    alias(libs.plugins.run.paper)
}

group = "com.uravgcode"
version = "1.7.1"

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}

dependencies {
    paperweight.paperDevBundle(libs.versions.paper.api)
}

paperPluginYaml {
    main = "com.uravgcode.survivalunlocked.SurvivalUnlocked"
    bootstrapper = "com.uravgcode.survivalunlocked.SurvivalUnlockedBootstrap"
    foliaSupported = true
    apiVersion = "26.2"

    name = rootProject.name
    description = "vanilla friendly survival gameplay improvements"
    website = "https://uravgcode.com"
    authors.add("UrAvgCode")
}

runPaper {
    folia.registerTask()
}

val templateProperties = mapOf(
    "name" to rootProject.name,
    "version" to project.version,
)

val generateTemplates = tasks.register<Copy>("generateTemplates") {
    inputs.properties(templateProperties)
    from(layout.projectDirectory.dir("src/main/templates"))
    into(layout.buildDirectory.dir("generated/sources/templates"))
    expand(templateProperties)
}

sourceSets {
    main {
        java.srcDir(generateTemplates)
    }
}

tasks {
    processResources {
        filteringCharset = "UTF-8"
        filesMatching("config.yml") {
            expand(templateProperties)
        }
    }

    runServer {
        minecraftVersion("26.4-rc-2")
        jvmArgs("-Dcom.mojang.eula.agree=true")
    }
}
