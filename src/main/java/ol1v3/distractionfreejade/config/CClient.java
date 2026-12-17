package ol1v3.distractionfreejade.config;

import toni.lib.config.ConfigBase;

public class CClient extends ConfigBase {

    public final ConfigBool enabled = b(true, "Enabled",
        "Hide Jade until you crouch or look at a block for a while. Off: Jade shows as it normally does.");
    public final ConfigBool showAfterStaring = b(true, "Show After Staring",
        "Also show Jade, without crouching, after looking at the same block for a while.");
    public final ConfigFloat stareSeconds = f(1.5f, 0f, 60f, "Stare Seconds",
        "How long to look at the same block before Jade shows.");
    public final ConfigInt fadeInMillis = i(250, 0, 5000, "Fade In Millis",
        "How long Jade takes to fade in after staring, in milliseconds. 0 shows it at once.");

    @Override
    public String getName() {
        return "client";
    }
}
