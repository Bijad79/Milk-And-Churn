stonecutter active "26.4-neoforge"

stonecutter parameters {
    val (version, loader) = current.project.split('-', limit = 2)

    properties {
        tags(version, loader)
    }

    constants {
        match(loader, "fabric", "neoforge", "forge")
    }
}

tasks.register("chiseledBuild") {
    group = "stonecutter"
    description = "Builds and collects JARs for all configured version-loader targets."
    dependsOn(subprojects.map { "${it.path}:buildAndCollect" })
}