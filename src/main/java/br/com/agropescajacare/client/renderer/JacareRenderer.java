package br.com.agropescajacare.client.renderer;

import br.com.agropescajacare.AgropescaJacare;
import br.com.agropescajacare.client.AgropescaJacareClient;
import br.com.agropescajacare.client.model.JacareModel;
import br.com.agropescajacare.client.state.JacareRenderState;
import br.com.agropescajacare.entity.JacareEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public final class JacareRenderer extends MobRenderer<JacareEntity, JacareRenderState, JacareModel> {
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
            AgropescaJacare.MOD_ID, "textures/entity/jacare.png");

    public JacareRenderer(EntityRendererProvider.Context context) {
        super(context, new JacareModel(context.bakeLayer(AgropescaJacareClient.JACARE_LAYER)), 0.45F);
    }

    @Override
    public JacareRenderState createRenderState() {
        return new JacareRenderState();
    }

    @Override
    public void extractRenderState(JacareEntity entity, JacareRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.agropesca = entity.isAgropesca();
    }

    @Override
    public Identifier getTextureLocation(JacareRenderState state) {
        return TEXTURE;
    }
}
