stonecutter active "26.3-neoforge"

stonecutter parameters {
    val (version, loader) = current.project.split('-', limit = 2)

    properties {
        tags(version, loader)
    }

    constants {
        match(loader, "fabric", "neoforge", "forge")
    }

    replacements {
        string(current.parsed >= "1.21.11") {
            replace("ResourceLocation", "Identifier")
        }
    }
}

tasks.register("chiseledBuild") {
    group = "stonecutter"
    description = "Builds and collects JARs for all configured version-loader targets."
    dependsOn(subprojects.map { "${it.path}:buildAndCollect" })
}
