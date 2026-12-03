package com.example.pethead;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

/** Ajustes guardados en config/pethead.json. Puedes editarlo a mano. */
public class PetConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("pethead.json");
    private static PetConfig instance;

    public boolean enabled = true;
    public String creature = "FOX";   // FOX, WOLF o CHICKEN
    public float scale = 1.0f;        // 0.5 = mitad de tamaño, 1.5 = más grande
    public float jumpReaction = 1.0f; // 0 = sin reacción al salto

    public static PetConfig get() {
        if (instance == null) load();
        return instance;
    }

    public static void load() {
        try (Reader r = Files.newBufferedReader(FILE)) {
            instance = GSON.fromJson(r, PetConfig.class);
        } catch (Exception e) {
            instance = new PetConfig();
            save();
        }
        if (instance == null) instance = new PetConfig();
    }

    public static void save() {
        try (Writer w = Files.newBufferedWriter(FILE)) {
            GSON.toJson(instance, w);
        } catch (Exception ignored) {
        }
    }

    public PetCreature creature() {
        try {
            return PetCreature.valueOf(creature.toUpperCase());
        } catch (Exception e) {
            return PetCreature.FOX;
        }
    }

    public void cycleCreature() {
        PetCreature[] all = PetCreature.values();
        creature = all[(creature().ordinal() + 1) % all.length].name();
        save();
    }
}
