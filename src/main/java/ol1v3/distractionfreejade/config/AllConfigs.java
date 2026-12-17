package ol1v3.distractionfreejade.config;

import ol1v3.distractionfreejade.DistractionFreeJade;
import toni.lib.config.ConfigBase;
import toni.lib.config.ConfigType;

/** config/distraction_free_jade-client.toml, read and written by TxniLib's ConfigBase. */
public final class AllConfigs {
    private static CClient client;

    private AllConfigs() {
    }

    /** The client settings; null until the client entry has run. */
    public static CClient client() {
        return client;
    }

    public static void register() {
        if (client == null) client = ConfigBase.register(DistractionFreeJade.MOD_ID, ConfigType.CLIENT, CClient::new);
    }
}
