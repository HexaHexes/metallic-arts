//? if fabric {
/*package org.bitwisemadness.metallicarts.fabric;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;

/^*
 * The fabric entrypoint. Planning phase: this is the loader-presence stub -
 * it logs the init line and wires nothing. The gameplay design lives in
 * {@code docs/}; the fabric branches land with the milestones that need
 * them.
 ^/
public final class MetallicArtsFabric implements ModInitializer {

    private static final Logger LOGGER = LogUtils.getLogger();

    @Override
    public void onInitialize() {
        LOGGER.info("The Metallic Arts (fabric) initialized");
    }
}

*///?}
