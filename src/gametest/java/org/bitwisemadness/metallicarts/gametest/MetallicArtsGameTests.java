package org.bitwisemadness.metallicarts.gametest;

import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;
import org.bitwisemadness.metallicarts.MetallicArtsConstants;

/**
 * Smoke test: proves the mod loads and the GameTest harness runs.
 *
 * <p>Replace this with real tests for the mod's behaviour as milestones land.
 * Keep the {@code expectedTests} count in {@code build.neoforge.gradle} in
 * sync with the number of {@code @GameTest} methods here, or the harness
 * fails the run.</p>
 */
@GameTestHolder(MetallicArtsConstants.MOD_ID)
@PrefixGameTestTemplate(false)
public final class MetallicArtsGameTests {

    private MetallicArtsGameTests() {
    }

    /** The mod is loaded and the empty structure template resolves. */
    @GameTest(template = "empty")
    public static void mod_loads(GameTestHelper helper) {
        helper.succeed();
    }
}
