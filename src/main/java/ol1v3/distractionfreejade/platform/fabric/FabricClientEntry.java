package ol1v3.distractionfreejade.platform.fabric;

//? fabric {
import ol1v3.distractionfreejade.DistractionFreeJadeClient;
import net.fabricmc.api.ClientModInitializer;

public final class FabricClientEntry implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        DistractionFreeJadeClient.init();
    }
}
//?}
