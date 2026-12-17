package ol1v3.distractionfreejade.playtest;

import ol1v3.distractionfreejade.config.AllConfigs;
import ol1v3.distractionfreejade.jade.Visibility;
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
            Visibility.Decision.valueOf(arg.trim()), Visibility.lastDecision));
        // java stare <seconds> <fade millis>: set both and restart the stare timer
        ol1v3.comparator.api.Checks.registerWithArgument("stare", arg -> {
            String[] parts = arg.trim().split("\\s+");
            AllConfigs.client().stareSeconds.set(Double.parseDouble(parts[0]));
            AllConfigs.client().fadeInMillis.set(Integer.parseInt(parts[1]));
            Visibility.restartStare();
            return ol1v3.comparator.api.Checks.result(true, "stare " + AllConfigs.client().stareSeconds.get() + " s, fade " + AllConfigs.client().fadeInMillis.get() + " ms");
        });
        // java enabled true|false: the config toggle
        ol1v3.comparator.api.Checks.registerWithArgument("enabled", arg -> {
            AllConfigs.client().enabled.set(Boolean.parseBoolean(arg.trim()));
            return ol1v3.comparator.api.Checks.result(true, "enabled " + AllConfigs.client().enabled.get());
        });
        // java alpha <min> <max>: the tooltip's fade is in that range
        ol1v3.comparator.api.Checks.registerWithArgument("alpha", arg -> {
            String[] parts = arg.trim().split("\\s+");
            float alpha = Visibility.alpha();
            return ol1v3.comparator.api.Checks.result(alpha >= Float.parseFloat(parts[0]) && alpha <= Float.parseFloat(parts[1]),
                "alpha " + alpha);
        });
    }
}
