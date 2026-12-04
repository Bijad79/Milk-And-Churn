import dev.kikugie.stonecutter.controller.task.StonecutterTaskMutexService

plugins {
    id("net.neoforged.moddev") version "2.0.148"
}

version = "${sc.properties["mod.version"]}+${sc.current.version}"
base.archivesName = "${sc.properties["mod.id"]}-neoforge"

val requiredJava: JavaVersion = when {
    sc.current.parsed >= "26.1" -> JavaVersion.VERSION_25
    else -> JavaVersion.VERSION_21
}

fun String.escapeStr(): String = buildString {
    for (ch in this@escapeStr) {
        when (ch) {
            '\\' -> append("\\\\")
            '"' -> append("\\\"")
            '\n' -> append("\\n")
            '\r' -> append("\\r")
            '\t' -> append("\\t")
            else -> append(ch)
        }
    }
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.4")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

neoForge {
    version = sc.properties["deps.neo_loader"]

    mods {
        register(sc.properties["mod.id"]) {
            sourceSet(sourceSets.main.get())
        }
    }

    runs {
        register("client") {
            gameDirectory = rootProject.file("run/neoforge")
            client()
        }
        register("clientData") {
            gameDirectory = rootProject.file("run/neoforge")
            clientData()
            programArguments.addAll(
                "--mod", sc.properties["mod.id"],
                "--all",
                "--output", rootProject.file("src/generated/resources").absolutePath,
                "--existing", rootProject.file("src/main/resources").absolutePath
            )
        }
        register("server") {
            gameDirectory = rootProject.file("run/neoforge")
            server()
        }
    }
}

java {
    withSourcesJar()
    targetCompatibility = requiredJava
    sourceCompatibility = requiredJava
    toolchain {
        vendor = JvmVendorSpec.ADOPTIUM
        languageVersion = JavaLanguageVersion.of(requiredJava.majorVersion)
    }
}

sourceSets {
    main {
        java {
            exclude("**/platform/fabric/**", "**/platform/forge/**")
        }
        resources {
            srcDir(rootProject.file("src/generated/resources"))
            exclude(".cache/**")
        }
    }
}

tasks {
    processResources {
        val tokenRegex = Regex("\\$\\{([a-zA-Z0-9_]+)\\}")
        val modId = sc.properties["mod.id"]
        val modName = sc.properties["mod.name"]
        val modAuthor = sc.properties["mod.author"]
        val modVersion = sc.properties["mod.version"]
        val modGroup = sc.properties["mod.group"]
        val mcCompat = sc.properties["mod.mc_compat"]
        val neoLoaderRange = sc.properties["deps.neo_loader_range"]
        val packFormatField = sc.properties["pack.format_field"]

        val metaProps = mapOf(
            "mod_id" to modId.escapeStr(),
            "mod_name" to modName.escapeStr(),
            "mod_author" to modAuthor.escapeStr(),
            "mod_version" to modVersion.escapeStr(),
            "minecraft_compat" to mcCompat.escapeStr(),
            "neoforge_loader_range" to neoLoaderRange.escapeStr(),
            "pack_format_field" to packFormatField
        )
        val spiProps = mapOf(
            "platform_helper_class" to "$modGroup.platform.neoforge.NeoForgePlatformHelper",
            "registry_helper_class" to "$modGroup.platform.neoforge.NeoForgeRegistryHelper"
        )
        metaProps.forEach { (k, v) -> inputs.property("meta_$k", v) }
        spiProps.forEach { (k, v) -> inputs.property("spi_$k", v) }

        filesMatching(listOf("META-INF/neoforge.mods.toml", "pack.mcmeta")) {
            filteringCharset = "UTF-8"
            filter { line -> tokenRegex.replace(line) { m -> metaProps[m.groupValues[1]] ?: m.value } }
        }
        filesMatching("META-INF/services/*") {
            filteringCharset = "UTF-8"
            filter { line -> tokenRegex.replace(line) { m -> spiProps[m.groupValues[1]] ?: m.value } }
        }
        exclude("fabric.mod.json", "META-INF/mods.toml")
    }

    named("createMinecraftArtifacts") {
        dependsOn("stonecutterGenerate")
        usesService(StonecutterTaskMutexService.create(gradle, name))
    }

    test {
        useJUnitPlatform()
    }

    register<Copy>("buildAndCollect") {
        group = "build"
        description = "Builds mod jars and copies results to build/libs/{mod version}/"
        inputs.property("version", sc.properties["mod.version"])
        from(jar.flatMap { it.archiveFile }, named<Jar>("sourcesJar").flatMap { it.archiveFile })
        into(rootProject.layout.buildDirectory.file("libs/${sc.properties["mod.version"]}"))
    }
}
