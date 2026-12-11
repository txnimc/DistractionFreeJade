package ol1v3.distractionfreejade.jade;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

/**
 * Jade finds this class by its annotation on Forge and NeoForge, and through the "jade" entrypoint on Fabric.
 * Jade asks every ray trace callback what to show; answering null clears the tooltip and also skips Jade's request
 * for server data, so nothing is shown or fetched until the player crouches.
 */
@WailaPlugin
public final class CrouchOnlyPlugin implements IWailaPlugin {
    /** Late, so the answer is final after other addons' callbacks. */
    private static final int PRIORITY = 10_000;

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.addRayTraceCallback(PRIORITY, (hit, accessor, original) -> {
            if (accessor == null) return null;
            boolean show = isCrouching();
            lastDecision = show ? Decision.SHOWN : Decision.HIDDEN;
            return show ? accessor : null;
        });
    }

    /** What the callback last did with something Jade wanted to show (read by the playtest checks). */
    public enum Decision { NONE, SHOWN, HIDDEN }

    public static volatile Decision lastDecision = Decision.NONE;

    /**
     * The sneak input rather than the crouching pose: it follows toggle-sneak, works while flying and swimming, and
     * stays false when a low ceiling forces the pose.
     */
    static boolean isCrouching() {
        LocalPlayer player = Minecraft.getInstance().player;
        return player != null && player.isShiftKeyDown();
    }
}
