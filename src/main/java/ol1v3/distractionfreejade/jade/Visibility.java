package ol1v3.distractionfreejade.jade;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import ol1v3.distractionfreejade.config.AllConfigs;
import ol1v3.distractionfreejade.config.CClient;

/**
 * Decides whether Jade may show (once per client tick, from Jade's ray trace) and how opaque it is (every frame).
 * Crouching shows it at once. Looking at the same block, at the same position, for "Stare Seconds"
 * shows it too, fading in over "Fade In Millis".
 */
public final class Visibility {
    /** What the ray trace last did with something Jade wanted to show (read by the playtest checks). */
    public enum Decision { NONE, SHOWN, HIDDEN }

    public static volatile Decision lastDecision = Decision.NONE;

    private static BlockPos starePos;
    private static Block stareBlock;
    private static long stareStart;
    /** True while the tooltip shows because of crouching (no fade). */
    private static boolean byCrouch;

    private Visibility() {
    }

    /** From Jade's ray trace: may Jade show what it found? */
    static boolean allow(HitResult hit) {
        long now = System.nanoTime();
        trackStare(hit, now);
        boolean show;
        if (!config().enabled.get()) {
            byCrouch = true; // the mod is off: Jade shows as usual, at full strength
            show = true;
        } else if (isCrouching()) {
            byCrouch = true;
            show = true;
        } else {
            byCrouch = false;
            show = config().showAfterStaring.get() && starePos != null && now - stareStart >= stareNanos();
        }
        lastDecision = show ? Decision.SHOWN : Decision.HIDDEN;
        return show;
    }

    /** Jade found nothing to show: whatever was stared at is gone. */
    static void nothing() {
        starePos = null;
        stareBlock = null;
    }

    private static void trackStare(HitResult hit, long now) {
        if (hit instanceof BlockHitResult blockHit && hit.getType() == HitResult.Type.BLOCK) {
            BlockPos pos = blockHit.getBlockPos();
            Minecraft mc = Minecraft.getInstance();
            Block block = mc.level == null ? null : mc.level.getBlockState(pos).getBlock();
            if (!pos.equals(starePos) || block != stareBlock) {
                starePos = pos.immutable();
                stareBlock = block;
                stareStart = now;
            }
        } else {
            nothing();
        }
    }

    private static CClient config() {
        if (AllConfigs.client() == null) AllConfigs.register();
        return AllConfigs.client();
    }

    private static long stareNanos() {
        return (long) (config().stareSeconds.get() * 1_000_000_000L);
    }

    /** How opaque the tooltip should be now, 0 to 1. */
    public static float alpha() {
        if (byCrouch || starePos == null) return 1f;
        int fade = config().fadeInMillis.get();
        if (fade <= 0) return 1f;
        long shownFor = System.nanoTime() - stareStart - stareNanos();
        return Math.max(0f, Math.min(1f, shownFor / (fade * 1_000_000f)));
    }

    /** Restart the stare timer (playtests). */
    public static void restartStare() {
        stareStart = System.nanoTime();
    }

    /**
     * The sneak input rather than the crouching pose: it follows toggle-sneak, works while flying and swimming, and
     * stays false when a low ceiling forces the pose.
     */
    static boolean isCrouching() {
        LocalPlayer player = Minecraft.getInstance().player;
        return player != null && player.isShiftKeyDown();
    }
}
