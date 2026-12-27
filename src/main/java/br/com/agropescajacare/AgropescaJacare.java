package br.com.agropescajacare;

import br.com.agropescajacare.registry.ModEntities;
import br.com.agropescajacare.registry.ModItems;
import br.com.agropescajacare.registry.ModSounds;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AgropescaJacare implements ModInitializer {
    public static final String MOD_ID = "agropesca_jacare";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModEntities.initialize();
        ModItems.initialize();
        ModSounds.initialize();
        LOGGER.info("Agropesca Jacare: registros carregados.");
    }
}
