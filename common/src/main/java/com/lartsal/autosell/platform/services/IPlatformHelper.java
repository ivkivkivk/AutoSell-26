package com.lartsal.autosell.platform.services;

import com.lartsal.autosell.callbacks.INoArgumentsCallback;
import com.lartsal.autosell.callbacks.IEntityInteractionCallback;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

import java.nio.file.Path;

public interface IPlatformHelper {
    void registerConfigScreen();

    void registerClientStartCallback(INoArgumentsCallback callback);

    void registerKeyBinding(KeyMapping keyMapping);

    /**
     * Creates the key mapping category used by this mod.
     * <p>
     * Fabric registers categories through {@link KeyMapping.Category#register(Identifier)}, while NeoForge
     * deprecated that method and expects categories to be registered via its key mapping event instead.
     */
    KeyMapping.Category createKeyCategory(Identifier id);

    /**
     * Registers a key mapping category with the loader, if the loader requires it.
     */
    void registerKeyCategory(KeyMapping.Category category);

    /**
     * Gets the key code currently bound to a key mapping.
     *
     * @return The bound key code, or a negative value if the key mapping is unbound.
     */
    int getBoundKeyCode(KeyMapping keyMapping);

    void registerEntityInteractionCallback(IEntityInteractionCallback callback);

    void registerClientTickEndCallback(INoArgumentsCallback callback);

    Path getConfigPath(String modId, String fileName);

    /**
     * Gets the name of the current platform
     *
     * @return The name of the current platform.
     */
    String getPlatformName();

    /**
     * Checks if a mod with the given id is loaded.
     *
     * @param modId The mod to check if it is loaded.
     * @return True if the mod is loaded, false otherwise.
     */
    boolean isModLoaded(String modId);

    /**
     * Check if the game is currently in a development environment.
     *
     * @return True if in a development environment, false otherwise.
     */
    boolean isDevelopmentEnvironment();

    /**
     * Gets the name of the environment type as a string.
     *
     * @return The name of the environment type.
     */
    default String getEnvironmentName() {
        return isDevelopmentEnvironment() ? "development" : "production";
    }
}
