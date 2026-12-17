package ol1v3.distractionfreejade;

import ol1v3.distractionfreejade.config.AllConfigs;


/** Client-only setup, called by each loader's client entry after {@link DistractionFreeJade#init}. Never runs on a dedicated server. */
public final class DistractionFreeJadeClient {
    private DistractionFreeJadeClient() {
    }

    public static void init() {
        AllConfigs.register();
        DistractionFreeJade.LOG.info("{} client ready", DistractionFreeJade.NAME);
    }
}
