package net.bijad79.milknchurn.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.block.WoodenMilkMixerBlock;
import net.bijad79.milknchurn.block.WoodenMilkMixerBlockEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.SpriteMapper;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

public class WoodenMilkMixerRenderer implements BlockEntityRenderer<WoodenMilkMixerBlockEntity, WoodenMilkMixerRenderer.State> {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(Constants.id("wooden_milk_mixer"), "main");

    private static final RenderType WOOD_RENDER_TYPE =
            RenderTypes.entityCutout(Identifier.withDefaultNamespace("textures/block/spruce_planks.png"));
    private static final RenderType LIQUID_RENDER_TYPE = RenderTypes.entityTranslucent(Identifier.withDefaultNamespace("textures/atlas/blocks.png"));
    private static final SpriteId WATER_STILL_SPRITE =
            new SpriteMapper(Identifier.withDefaultNamespace("textures/atlas/blocks.png"), "block").defaultNamespaceApply("water_still");

    private static final float LIQUID_MIN_XZ = 3.0f / 16.0f;
    private static final float LIQUID_MAX_XZ = 13.0f / 16.0f;

    private final ModelPart paddle;
    private final ModelPart crank;
    private final TextureAtlasSprite waterSprite;

    public static class State extends BlockEntityRenderState {
        public Direction facing = Direction.NORTH;
        public float crankAngle;
        public float liquidFill;
        public int liquidColor = WoodenMilkMixerBlockEntity.BASE_MILK_COLOR;
    }

    public WoodenMilkMixerRenderer(BlockEntityRendererProvider.Context context) {
        ModelPart root = context.bakeLayer(LAYER_LOCATION);
        this.paddle = root.getChild("paddle");
        this.crank = root.getChild("side_crank");
        this.waterSprite = context.sprites().get(WATER_STILL_SPRITE);
    }

    @Override
    public State createRenderState() {
        return new State();
    }

    @Override
    public void extractRenderState(WoodenMilkMixerBlockEntity entity, State state, float partialTick, Vec3 camera, ModelFeatureRenderer.CrumblingOverlay crumbling) {
        BlockEntityRenderer.super.extractRenderState(entity, state, partialTick, camera, crumbling);
        state.facing = entity.getBlockState().getValue(WoodenMilkMixerBlock.FACING);
        state.crankAngle = entity.getInterpolatedAngle(partialTick);
        state.liquidFill = entity.getFillProgress();
        state.liquidColor = entity.getLiquidColor();
    }

    @Override
    public void submit(State state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState cameraState) {
        poseStack.pushPose();
        poseStack.translate(0.5, 0.0, 0.5);
        poseStack.rotate(Axis.YP.rotationDegrees(180.0f - state.facing.toYRot()));
        poseStack.translate(-0.5, 0.0, -0.5);

        submitRotatedPart(poseStack, collector, this.paddle,
                8.0f, 8.0f, 8.0f,
                Axis.YP, state.crankAngle, state.lightCoords);
        submitRotatedPart(poseStack, collector, this.crank,
                15.0f, 6.0f, 8.0f,
                Axis.XP, state.crankAngle, state.lightCoords);

        if (state.liquidFill > 0.0f) {
            submitLiquid(state, poseStack, collector);
        }

        poseStack.popPose();
    }

    private static void submitRotatedPart(PoseStack poseStack, SubmitNodeCollector collector, ModelPart part,
                                          float pivotX, float pivotY, float pivotZ, Axis axis, float angle, int lightCoords) {
        poseStack.pushPose();
        poseStack.translate(pivotX / 16.0f, pivotY / 16.0f, pivotZ / 16.0f);
        poseStack.rotate(axis.rotationDegrees(angle));
        collector.submitModelPart(part, poseStack, WOOD_RENDER_TYPE, lightCoords, OverlayTexture.NO_OVERLAY, null);
        poseStack.popPose();
    }

    private void submitLiquid(State state, PoseStack poseStack, SubmitNodeCollector collector) {
        float y = Mth.lerp(state.liquidFill, 2.5f / 16.0f, 7.9f / 16.0f);
        float u0 = this.waterSprite.getU0();
        float u1 = this.waterSprite.getU1();
        float v0 = this.waterSprite.getV0();
        float v1 = this.waterSprite.getV1();
        int color = state.liquidColor;
        int light = state.lightCoords;

        collector.submitCustomGeometry(poseStack, LIQUID_RENDER_TYPE, (pose, consumer) -> {
            putLiquidVertex(consumer, pose, LIQUID_MIN_XZ, y, LIQUID_MIN_XZ, color, u0, v0, light);
            putLiquidVertex(consumer, pose, LIQUID_MIN_XZ, y, LIQUID_MAX_XZ, color, u0, v1, light);
            putLiquidVertex(consumer, pose, LIQUID_MAX_XZ, y, LIQUID_MAX_XZ, color, u1, v1, light);
            putLiquidVertex(consumer, pose, LIQUID_MAX_XZ, y, LIQUID_MIN_XZ, color, u1, v0, light);
        });
    }

    private static void putLiquidVertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z, int argb, float u, float v, int light) {
        consumer.addVertex(pose, x, y, z)
                .setColor(argb)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(light)
                .setNormal(pose, 0.0f, 1.0f, 0.0f);
    }

    public static LayerDefinition createLayerDefinition() {
        MeshDefinition meshDefinition = new MeshDefinition();
        PartDefinition partDefinition = meshDefinition.getRoot();

        partDefinition.addOrReplaceChild("paddle",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-0.5f, -5.0f, -0.5f, 1.0f, 9.0f, 1.0f)
                        .texOffs(0, 0).addBox(-4.0f, -4.0f, -0.5f, 8.0f, 1.0f, 1.0f)
                        .texOffs(0, 0).addBox(-0.5f, -4.0f, -4.0f, 1.0f, 1.0f, 8.0f),
                PartPose.ZERO
        );

        partDefinition.addOrReplaceChild("side_crank",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-1.0f, -1.0f, -1.0f, 1.0f, 2.0f, 2.0f)
                        .texOffs(0, 0).addBox(-0.5f, -1.0f, -0.5f, 1.0f, 5.0f, 1.0f)
                        .texOffs(0, 0).addBox(0.5f, 3.0f, -0.5f, 1.5f, 1.5f, 1.0f),
                PartPose.ZERO
        );

        return LayerDefinition.create(meshDefinition, 16, 16);
    }
}
