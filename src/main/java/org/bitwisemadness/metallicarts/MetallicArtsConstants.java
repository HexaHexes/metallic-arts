package org.bitwisemadness.metallicarts;

/**
 * The shared mod identity. The mod classes are loader-native (the neoforge
 * one is neoforge-gated, the fabric one fabric-gated), so the id they both
 * publish lives here - the one shared source every loader's entrypoint and
 * every loader-neutral test reads.
 */
public final class MetallicArtsConstants {

    public static final String MOD_ID = "metallic_arts";

    private MetallicArtsConstants() {
    }
}
