package ol1v3.distractionfreejade;


/** Client-only setup, called by each loader's client entry after {@link DistractionFreeJade#init}. Never runs on a dedicated server. */
public final class DistractionFreeJadeClient {
    private DistractionFreeJadeClient() {
    }

    public static void init() {
        DfjConfig.load();
        DistractionFreeJade.LOG.info("{} client ready", DistractionFreeJade.NAME);
    }
}
