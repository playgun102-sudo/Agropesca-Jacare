package br.com.agropescajacare.client.model;

import br.com.agropescajacare.client.state.JacareRenderState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.util.Mth;

/** Modelo simples em cubos: corpo baixo quadrúpede e forma bípede caipira. */
public final class JacareModel extends EntityModel<JacareRenderState> {
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart tail;
    private final ModelPart legFrontLeft;
    private final ModelPart legFrontRight;
    private final ModelPart legBackLeft;
    private final ModelPart legBackRight;
    private final ModelPart torsoUpright;
    private final ModelPart headUpright;
    private final ModelPart legUprightLeft;
    private final ModelPart legUprightRight;
    private final ModelPart armLeft;
    private final ModelPart armRight;
    private final ModelPart hat;
    private final ModelPart banjo;

    public JacareModel(ModelPart root) {
        super(root);
        body = root.getChild("body");
        head = root.getChild("head");
        tail = root.getChild("tail");
        legFrontLeft = root.getChild("leg_front_left");
        legFrontRight = root.getChild("leg_front_right");
        legBackLeft = root.getChild("leg_back_left");
        legBackRight = root.getChild("leg_back_right");
        torsoUpright = root.getChild("upright_torso");
        headUpright = root.getChild("upright_head");
        legUprightLeft = root.getChild("upright_leg_left");
        legUprightRight = root.getChild("upright_leg_right");
        armLeft = root.getChild("arm_left");
        armRight = root.getChild("arm_right");
        hat = root.getChild("hat");
        banjo = root.getChild("banjo");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        CubeDeformation none = CubeDeformation.NONE;

        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-6, -3, -8, 12, 6, 16, none), PartPose.offset(0, 17, 0));
        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 22)
                .addBox(-4, -3, -7, 8, 6, 9, none)
                .texOffs(0, 38).addBox(-3, -1, -12, 6, 3, 5, none), PartPose.offset(0, 15, -8));
        root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(32, 22)
                .addBox(-2, -2, 0, 4, 4, 10, none), PartPose.offset(0, 17, 8));
        root.addOrReplaceChild("leg_front_left", CubeListBuilder.create().texOffs(32, 38)
                .addBox(-1.5F, 0, -1.5F, 3, 5, 3, none), PartPose.offset(4, 18, -5));
        root.addOrReplaceChild("leg_front_right", CubeListBuilder.create().texOffs(32, 38)
                .addBox(-1.5F, 0, -1.5F, 3, 5, 3, none), PartPose.offset(-4, 18, -5));
        root.addOrReplaceChild("leg_back_left", CubeListBuilder.create().texOffs(32, 38)
                .addBox(-1.5F, 0, -1.5F, 3, 5, 3, none), PartPose.offset(4, 18, 5));
        root.addOrReplaceChild("leg_back_right", CubeListBuilder.create().texOffs(32, 38)
                .addBox(-1.5F, 0, -1.5F, 3, 5, 3, none), PartPose.offset(-4, 18, 5));

        root.addOrReplaceChild("upright_torso", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-5, -10, -3, 10, 12, 6, none), PartPose.offset(0, 16, 0));
        root.addOrReplaceChild("upright_head", CubeListBuilder.create().texOffs(0, 22)
                .addBox(-4, -4, -4, 8, 8, 7, none)
                .texOffs(0, 38).addBox(-3, -1, -7, 6, 3, 4, none), PartPose.offset(0, 5, -1));
        root.addOrReplaceChild("upright_leg_left", CubeListBuilder.create().texOffs(32, 38)
                .addBox(-1.5F, 0, -1.5F, 3, 7, 3, none), PartPose.offset(3, 17, 0));
        root.addOrReplaceChild("upright_leg_right", CubeListBuilder.create().texOffs(32, 38)
                .addBox(-1.5F, 0, -1.5F, 3, 7, 3, none), PartPose.offset(-3, 17, 0));
        root.addOrReplaceChild("arm_left", CubeListBuilder.create().texOffs(32, 0)
                .addBox(-1, -1, -1.5F, 3, 9, 3, none), PartPose.offset(6, 8, 0));
        root.addOrReplaceChild("arm_right", CubeListBuilder.create().texOffs(32, 0)
                .addBox(-2, -1, -1.5F, 3, 9, 3, none), PartPose.offset(-6, 8, 0));
        root.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(80, 0)
                .addBox(-5, -2, -4, 10, 2, 8, none)
                .texOffs(80, 20).addBox(-3, -6, -3, 6, 4, 6, none), PartPose.offset(0, 3, 0));
        root.addOrReplaceChild("banjo", CubeListBuilder.create().texOffs(80, 36)
                .addBox(-2, -2, -1, 4, 4, 2, none)
                .texOffs(80, 44).addBox(-1, -8, -0.5F, 2, 7, 1, none), PartPose.offset(3, 14, -3));
        return LayerDefinition.create(mesh, 128, 64);
    }

    @Override
    public void setupAnim(JacareRenderState state) {
        super.setupAnim(state);
        boolean upright = state.agropesca;
        body.visible = !upright;
        head.visible = !upright;
        tail.visible = !upright;
        legFrontLeft.visible = !upright;
        legFrontRight.visible = !upright;
        legBackLeft.visible = !upright;
        legBackRight.visible = !upright;
        torsoUpright.visible = upright;
        headUpright.visible = upright;
        legUprightLeft.visible = upright;
        legUprightRight.visible = upright;
        armLeft.visible = upright;
        armRight.visible = upright;
        hat.visible = upright;
        banjo.visible = upright;

        float walk = state.walkAnimationPos;
        float speed = state.walkAnimationSpeed;
        if (!upright) {
            head.xRot = state.xRot * Mth.DEG_TO_RAD;
            head.yRot = state.yRot * Mth.DEG_TO_RAD;
            legFrontLeft.xRot = Mth.cos(walk * 0.65F) * 1.2F * speed;
            legBackRight.xRot = legFrontLeft.xRot;
            legFrontRight.xRot = Mth.cos(walk * 0.65F + Mth.PI) * 1.2F * speed;
            legBackLeft.xRot = legFrontRight.xRot;
            tail.yRot = Mth.sin(state.ageInTicks * 0.08F) * 0.12F;
        } else {
            headUpright.xRot = state.xRot * Mth.DEG_TO_RAD * 0.45F;
            headUpright.yRot = state.yRot * Mth.DEG_TO_RAD;
            legUprightLeft.xRot = Mth.sin(walk * 0.7F) * 0.55F * speed;
            legUprightRight.xRot = Mth.sin(walk * 0.7F + Mth.PI) * 0.55F * speed;
            // Os dois braços ficam projetados para a frente, na direção do banjo.
            // Pequenas diferenças de movimento simulam a mão que marca o ritmo.
            float strum = Mth.sin(state.ageInTicks * 0.7F);
            armLeft.xRot = -1.05F + Mth.sin(state.ageInTicks * 0.35F) * 0.06F;
            armRight.xRot = -1.18F + strum * 0.16F;
            armLeft.yRot = -0.12F;
            armRight.yRot = 0.18F;
            armLeft.zRot = 0.28F;
            armRight.zRot = -0.28F;
            banjo.xRot = -0.12F + strum * 0.035F;
            banjo.yRot = 0.08F;
            torsoUpright.xRot = 0.08F;
        }
    }
}
