package ol1v3.distractionfreejade.jade;

//? if <26.1 {
/*import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
*///?}
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

/**
 * Jade finds this class by its annotation on Forge and NeoForge, and through the "jade" entrypoint on Fabric.
 * The ray trace callback answers null (nothing to show) unless {@link Visibility} allows it, which also skips Jade's
 * request for server data. The render callbacks fade the tooltip in.
 */
@WailaPlugin
public final class DfjJadePlugin implements IWailaPlugin {
    /** Late, so our answer is final after other addons' callbacks. */
    private static final int PRIORITY = 10_000;

    //? if <26.1 {
    /*private static boolean faded;
    *///?}

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.addRayTraceCallback(PRIORITY, (hit, accessor, original) -> {
            if (accessor == null) {
                Visibility.nothing();
                return null;
            }
            return Visibility.allow(hit) ? accessor : null;
        });

        //? if >=26.1 {
        // Jade 26 recomputes the tooltip's alpha every frame before these callbacks and uses it for every part.
        registration.addBeforeRenderCallback(PRIORITY, (root, animation, graphics, accessor) -> {
            animation.alpha *= Visibility.alpha();
            return false;
        });
        //?} else if >=1.21 {
        /*// Jade 15 draws the tooltip without an alpha of its own: fade what it draws with the shader colour.
        registration.addBeforeRenderCallback(PRIORITY, (root, rect, graphics, accessor) -> {
            beginFade(graphics);
            return false;
        });
        registration.addAfterRenderCallback(PRIORITY, (root, rect, graphics, accessor) -> endFade(graphics));
        *///?} else {
        /*// Jade 11's own alpha reaches the box, not the text: fade what it draws with the shader colour.
        registration.addBeforeRenderCallback(PRIORITY, (tooltip, rect, graphics, accessor, colors) -> {
            beginFade(graphics);
            return false;
        });
        registration.addAfterRenderCallback(PRIORITY, (tooltip, rect, graphics, accessor) -> endFade(graphics));
        *///?}
    }

    //? if <26.1 {
    /*private static void beginFade(GuiGraphics graphics) {
        float alpha = Visibility.alpha();
        if (alpha >= 1f) return;
        graphics.flush(); // what the HUD drew before Jade keeps its colour
        RenderSystem.setShaderColor(1f, 1f, 1f, alpha);
        faded = true;
    }

    private static void endFade(GuiGraphics graphics) {
        if (!faded) return;
        graphics.flush(); // Jade's batched text is drawn now, still faded
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
        faded = false;
    }
    *///?}
}
