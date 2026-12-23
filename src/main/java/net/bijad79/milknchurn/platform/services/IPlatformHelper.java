package net.bijad79.milknchurn.platform.services;

public interface IPlatformHelper {
    boolean isModLoaded(String modId);

    ModLoader loader();

    String mcVersion();

    boolean isDevelopmentEnvironment();

    default boolean isDebug() {
        return isDevelopmentEnvironment();
    }

    enum ModLoader {
        FABRIC, NEOFORGE, FORGE
    }
}