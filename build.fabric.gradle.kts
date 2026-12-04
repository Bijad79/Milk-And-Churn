plugins {
    id("dev.kikugie.loom-back-compat")
}

version = "${sc.properties["mod.version"]}+${sc.current.version}"
base.archivesName = "${sc.properties["mod.id"]}-fabric"

val requiredJava: JavaVersion = when {
    sc.current.parsed >= "26.1" -> JavaVersion.VERSION_25
    else -> JavaVersion.VERSION_21
}

fun String.escapeJson(): String = buildString {
    for (ch in this@escapeJson) {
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
    minecraft("com.mojang:minecraft:${sc.current.version}")
    loomx.applyMojangMappings()
    modImplementation("net.fabricmc:fabric-loader:${sc.properties["deps.fabric_loader"]}")
    modImplementation("net.fabricmc.fabric-api:fabric-api:${sc.properties["deps.fabric_api"]}")
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.4")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

loom {
    runConfigs.all {
        preferGradleTask = true
        generateRunConfig = true
        runDirectory = rootProject.file("run/fabric")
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
            exclude("**/platform/neoforge/**", "**/platform/forge/**")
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
        val fabricLoader = sc.properties["deps.fabric_loader"]
        val packFormatField = sc.properties["pack.format_field"]

        val jsonProps = mapOf(
            "mod_id" to modId.escapeJson(),
            "mod_name" to modName.escapeJson(),
            "mod_author" to modAuthor.escapeJson(),
            "mod_version" to modVersion.escapeJson(),
            "mod_group" to modGroup.escapeJson(),
            "minecraft_compat" to mcCompat.escapeJson(),
            "fabric_loader_version" to fabricLoader.escapeJson(),
            "java_version" to requiredJava.majorVersion,
            "pack_format_field" to packFormatField
        )
        val spiProps = mapOf(
            "platform_helper_class" to "$modGroup.platform.fabric.FabricPlatformHelper",
            "registry_helper_class" to "$modGroup.platform.fabric.FabricRegistryHelper"
        )
        jsonProps.forEach { (k, v) -> inputs.property("json_$k", v) }
        spiProps.forEach { (k, v) -> inputs.property("spi_$k", v) }

        filesMatching(listOf("fabric.mod.json", "pack.mcmeta")) {
            filteringCharset = "UTF-8"
            filter { line -> tokenRegex.replace(line) { m -> jsonProps[m.groupValues[1]] ?: m.value } }
        }
        filesMatching("META-INF/services/*") {
            filteringCharset = "UTF-8"
            filter { line -> tokenRegex.replace(line) { m -> spiProps[m.groupValues[1]] ?: m.value } }
        }
        exclude("META-INF/neoforge.mods.toml", "META-INF/mods.toml")
    }

    test {
        useJUnitPlatform()
    }

    register<Copy>("buildAndCollect") {
        group = "build"
        description = "Builds mod jars and copies results to build/libs/{mod version}/"
        inputs.property("version", sc.properties["mod.version"])
        from(loomx.modJar.flatMap { it.archiveFile }, loomx.modSourcesJar.flatMap { it.archiveFile })
        into(rootProject.layout.buildDirectory.file("libs/${sc.properties["mod.version"]}"))
    }
}
