plugins {
    id("java")
    id("net.minecraftforge.gradle") version "[7.0.17,8)"
}

version = "${sc.properties["mod.version"]}+${sc.current.version}"
base.archivesName = "${sc.properties["mod.id"]}-forge"

val requiredJava: JavaVersion = when {
    sc.current.parsed >= "26.1" -> JavaVersion.VERSION_25
    else -> JavaVersion.VERSION_21
}
val isObfuscated = sc.current.parsed < "26.1"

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

minecraft {
    if (isObfuscated) {
        mappings("official", sc.current.version)
    }
    runs {
        configureEach {
            workingDir = rootProject.layout.projectDirectory.dir("run/forge")
            if (sc.current.parsed >= "1.21.6") {
                systemProperty("eventbus.api.strictRuntimeChecks", "true")
            }
        }
        register("client")
        register("server") {
            args("--nogui")
        }
    }
}

repositories {
    minecraft.mavenizer(this)
    maven(fg.forgeMaven)
    maven(fg.minecraftLibsMaven)
    mavenCentral()
}

dependencies {
    // Provision Azul JDK 8 via Foojay so ForgeGradle 7 Mavenizer locates JDK 8 cleanly
    javaToolchains.launcherFor {
        languageVersion = JavaLanguageVersion.of(8)
        vendor = JvmVendorSpec.AZUL
    }.get()
    implementation(minecraft.dependency("net.minecraftforge:forge:${sc.current.version}-${sc.properties["deps.forge"]}"))
    val ebVer = sc.properties.getOrNull("deps.eventbus")
    if (!ebVer.isNullOrBlank()) {
        annotationProcessor("net.minecraftforge:eventbus-validator:$ebVer")
    }
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.4")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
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
            exclude("**/platform/fabric/**", "**/platform/neoforge/**")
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
        val forgeLoaderRange = sc.properties["deps.forge_loader_range"]
        val packFormatField = sc.properties["pack.format_field"]

        val metaProps = mapOf(
            "mod_id" to modId.escapeStr(),
            "mod_name" to modName.escapeStr(),
            "mod_author" to modAuthor.escapeStr(),
            "mod_version" to modVersion.escapeStr(),
            "minecraft_compat" to mcCompat.escapeStr(),
            "forge_loader_range" to forgeLoaderRange.escapeStr(),
            "pack_format_field" to packFormatField
        )
        val spiProps = mapOf(
            "platform_helper_class" to "$modGroup.platform.forge.ForgePlatformHelper",
            "registry_helper_class" to "$modGroup.platform.forge.ForgeRegistryHelper"
        )
        metaProps.forEach { (k, v) -> inputs.property("meta_$k", v) }
        spiProps.forEach { (k, v) -> inputs.property("spi_$k", v) }

        filesMatching(listOf("META-INF/mods.toml", "pack.mcmeta")) {
            filteringCharset = "UTF-8"
            filter { line -> tokenRegex.replace(line) { m -> metaProps[m.groupValues[1]] ?: m.value } }
        }
        filesMatching("META-INF/services/*") {
            filteringCharset = "UTF-8"
            filter { line -> tokenRegex.replace(line) { m -> spiProps[m.groupValues[1]] ?: m.value } }
        }
        exclude("fabric.mod.json", "META-INF/neoforge.mods.toml")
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
