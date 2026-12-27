package br.com.agropescajacare.registry;

import br.com.agropescajacare.AgropescaJacare;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

/** Sons originais do Agropesca Jacaré. */
public final class ModSounds {
    public static final SoundEvent BANJO_RIFF = register("banjo_riff");

    private static SoundEvent register(String path) {
        Identifier id = Identifier.fromNamespaceAndPath(AgropescaJacare.MOD_ID, path);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    private ModSounds() {}

    public static void initialize() {
        AgropescaJacare.LOGGER.info("Som registrado: banjo_riff.");
    }
}
