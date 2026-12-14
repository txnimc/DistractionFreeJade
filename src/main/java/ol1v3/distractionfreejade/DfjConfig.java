package ol1v3.distractionfreejade;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import ol1v3.distractionfreejade.platform.Platform;

/** The settings, in config/distraction_free_jade.json. */
public final class DfjConfig {
    public static final String FILE_NAME = "distraction_free_jade.json";

    /** Show Jade after looking at the same block for {@link #stareSeconds}, without crouching. */
    public static volatile boolean showAfterStaring = true;
    /** How long to look at one block before Jade shows. */
    public static volatile double stareSeconds = 1.5;
    /** How long Jade takes to fade in after staring. 0 shows it at once. */
    public static volatile int fadeInMillis = 250;

    private DfjConfig() {
    }

    private static Path file() {
        return Platform.get().configDir().resolve(FILE_NAME);
    }

    public static void load() {
        Path file = file();
        if (!Files.exists(file)) {
            save();
            return;
        }
        try {
            JsonObject json = JsonParser.parseString(Files.readString(file, StandardCharsets.UTF_8)).getAsJsonObject();
            if (json.has("showAfterStaring")) showAfterStaring = json.get("showAfterStaring").getAsBoolean();
            if (json.has("stareSeconds")) stareSeconds = Math.max(0, json.get("stareSeconds").getAsDouble());
            if (json.has("fadeInMillis")) fadeInMillis = Math.max(0, json.get("fadeInMillis").getAsInt());
        } catch (IOException | RuntimeException e) {
            DistractionFreeJade.LOG.warn("Could not read config/{}, using the defaults", FILE_NAME, e);
        }
        save(); // writes settings added in newer versions
    }

    public static void save() {
        JsonObject json = new JsonObject();
        json.addProperty("_showAfterStaring", "Also show Jade, without crouching, after looking at the same block for a while");
        json.addProperty("showAfterStaring", showAfterStaring);
        json.addProperty("_stareSeconds", "How long to look at the same block before Jade shows");
        json.addProperty("stareSeconds", stareSeconds);
        json.addProperty("_fadeInMillis", "How long Jade takes to fade in after staring (0: at once)");
        json.addProperty("fadeInMillis", fadeInMillis);
        try {
            Files.createDirectories(file().getParent());
            Files.writeString(file(), new GsonBuilder().setPrettyPrinting().create().toJson(json) + "\n", StandardCharsets.UTF_8);
        } catch (IOException e) {
            DistractionFreeJade.LOG.warn("Could not write config/{}", FILE_NAME, e);
        }
    }
}
