package ol1v3.distractionfreejade.playtest;

import ol1v3.distractionfreejade.jade.CrouchOnlyPlugin;
import ol1v3.distractionfreejade.platform.Platform;
import ol1v3.comparator.api.CheckSet;

/**
 * This mod's playtest checks, run from a script with `java <name> [argument]` (dev/playtest/README.md). This source
 * set (src/playtest) is only part of dev runs: nothing here is in the release jar. It sees all of the mod's code.
 * Comparator calls {@link #register()} once the test world has loaded.
 */
public final class Checks implements CheckSet {
    @Override
    public void register() {
        // `java mod_loaded` is built into Comparator. Add one check for each feature you want checked in game:
        ol1v3.comparator.api.Checks.register("platform", () -> ol1v3.comparator.api.Checks.result(Platform.get() != null,
            "platform " + (Platform.get() == null ? "missing" : Platform.get().loader())));
        // java jade SHOWN | HIDDEN: what the ray trace callback last did with Jade's target
        ol1v3.comparator.api.Checks.registerWithArgument("jade", arg -> ol1v3.comparator.api.Checks.equal("jade",
            CrouchOnlyPlugin.Decision.valueOf(arg.trim()), CrouchOnlyPlugin.lastDecision));
    }
}
