package br.com.agropescajacare.client;

import br.com.agropescajacare.AgropescaJacare;
import br.com.agropescajacare.client.model.JacareModel;
import br.com.agropescajacare.client.renderer.JacareRenderer;
import br.com.agropescajacare.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.resources.Identifier;

public final class AgropescaJacareClient implements ClientModInitializer {
    public static final ModelLayerLocation JACARE_LAYER = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath(AgropescaJacare.MOD_ID, "jacare"), "main");

    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(JACARE_LAYER, JacareModel::createBodyLayer);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER,
                ModEntities.JACARE, JacareRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER,
                ModEntities.PINGA_PROJECTILE, ThrownItemRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER,
                ModEntities.AGUA_PROJECTILE, ThrownItemRenderer::new);
    }
}
