stonecutter active "26.4-neoforge"

stonecutter parameters {
    val (version, loader) = current.project.split('-', limit = 2)

    properties {
        tags(version, loader)
    }

    constants {
        match(loader, "fabric", "neoforge", "forge")
    }

    replacements {
        string(current.version >= "26.4") {
            replace("import net.minecraft.world.level.block.SoundType;", "import net.minecraft.world.level.block.sounds.BlockSoundSets;")
            replace("SoundType.", "BlockSoundSets.")
        }
    }
}

tasks.register("chiseledBuild") {
    group = "stonecutter"
    description = "Builds and collects JARs for all configured version-loader targets."
    dependsOn(subprojects.map { "${it.path}:buildAndCollect" })
}