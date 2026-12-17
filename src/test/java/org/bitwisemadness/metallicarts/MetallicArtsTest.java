package org.bitwisemadness.metallicarts;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Placeholder JUnit suite. The CI {@code junit} check asserts a non-zero test
 * count so it cannot pass vacuously, so every repo derived from this template
 * keeps at least this file (and adds real unit tests as logic grows).
 */
class MetallicArtsTest {

    @Test
    void modIdIsALowercasePathSegment() {
        // Pins the constants holder, not the mod class: the mod classes are
        // loader-native, this suite runs on every node, and the holder is the
        // shared id source both publish. A compile-time constant - no runtime.
        assertTrue(MetallicArtsConstants.MOD_ID.matches("[a-z][a-z0-9_]{2,63}"),
                "mod id must be a lowercase resource location path segment");
    }
}
