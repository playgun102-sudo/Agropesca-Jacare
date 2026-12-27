package br.com.agropescajacare.registry;

import br.com.agropescajacare.AgropescaJacare;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import br.com.agropescajacare.item.PingaItem;
import br.com.agropescajacare.item.AguaItem;

/** Itens iniciais do mod. */
public final class ModItems {
    public static final Item PINGA = Registry.register(
            BuiltInRegistries.ITEM,
            Identifier.fromNamespaceAndPath(AgropescaJacare.MOD_ID, "pinga"),
            new PingaItem(new Item.Properties().stacksTo(16))
    );

    public static final Item AGUA = Registry.register(
            BuiltInRegistries.ITEM,
            Identifier.fromNamespaceAndPath(AgropescaJacare.MOD_ID, "agua"),
            new AguaItem(new Item.Properties().stacksTo(16))
    );

    public static final Item JACARE_SPAWN_EGG = Registry.register(
            BuiltInRegistries.ITEM,
            Identifier.fromNamespaceAndPath(AgropescaJacare.MOD_ID, "jacare_spawn_egg"),
            new SpawnEggItem(new Item.Properties().stacksTo(64).spawns(br.com.agropescajacare.registry.ModEntities.JACARE))
    );

    public static final Item BANJO = Registry.register(
            BuiltInRegistries.ITEM,
            Identifier.fromNamespaceAndPath(AgropescaJacare.MOD_ID, "banjo"),
            new Item(new Item.Properties().stacksTo(1))
    );

    private ModItems() {}

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS)
                .register(tab -> tab.accept(JACARE_SPAWN_EGG));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
                .register(tab -> { tab.accept(PINGA); tab.accept(AGUA); });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
                .register(tab -> tab.accept(BANJO));
        AgropescaJacare.LOGGER.info("Itens registrados: Pinga, Água, ovo de Jacaré e Banjo.");
    }
}
