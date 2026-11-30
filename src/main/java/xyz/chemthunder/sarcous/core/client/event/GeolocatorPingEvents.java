package xyz.chemthunder.sarcous.core.client.event;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.acoyt.acornlib.impl.client.model.PlaneModel;
import net.acoyt.acornlib.impl.index.client.AcornModelLayerLocations;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.util.ARGB;
import net.minecraft.util.EasingType;
import net.minecraft.util.Mth;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;

import java.util.ArrayList;

/**
 * @author Chemthunder
 */
@Environment(EnvType.CLIENT)
public class GeolocatorPingEvents {
    public static float opacity = 0.0F;
    public static float scale = 0.0F;

    public static void init() {
        ClientTickEvents.START_CLIENT_TICK.register(new Tick());
        WorldRenderEvents.END_MAIN.register(new Render());
    }

    public static void ping() {
        opacity = 1.0F;
        scale = 1.0F;
    }

    public static class Tick implements ClientTickEvents.StartTick {
        public void onStartTick(Minecraft client) {
            scale = Mth.clamp(scale, 0, 1);

            if (opacity > 0.0F) {
                opacity -= 0.025F;
            }

            if (scale > 0F) {
                scale -= 0.025F;
            }
        }
    }

    public static class Render implements WorldRenderEvents.EndMain {
        public void endMain(WorldRenderContext context) {
            Minecraft minecraft = Minecraft.getInstance();

            PoseStack pose = context.matrices();
            SubmitNodeCollector node = context.commandQueue();

            Player player = minecraft.player;
            if (player == null) return;

            if (scale > 0) {
                EntityModelSet modelSet = minecraft.getEntityModels();

                Camera cam = minecraft.gameRenderer.getMainCamera();
                Vec3 cPos = cam.position();

                Level local = minecraft.level;
                if (local == null || !local.isClientSide()) return;

                pose.pushPose();

                for (BlockPos blockPos : local.getAttachedOrElse(SarcousAttachmentTypes.DEPOSITS, new ArrayList<>())) {
                    PlaneModel plane = new PlaneModel(modelSet.bakeLayer(AcornModelLayerLocations.PLANE));

                    Vec3 pointVec = blockPos.getCenter();
                    float pointSize = EasingType.OUT_CUBIC.apply(scale) * 0.5F;

                    pose.pushPose();

                    pose.translate(cPos.vectorTo(pointVec).normalize().scale(2));

                    pose.scale(pointSize, pointSize, pointSize);

                    pose.mulPose(cam.rotation());
                    pose.mulPose(Axis.XP.rotationDegrees(90));

                    pose.pushPose();

                    node.submitModel(
                            plane,
                            Unit.INSTANCE,
                            pose,
                            RenderTypes.entityTranslucent(Sarcous.id("textures/render/ping.png")),
                            LightTexture.FULL_BRIGHT,
                            OverlayTexture.NO_OVERLAY,
                            ARGB.color(opacity, 0xFFffffff),
                            null
                    );

                    pose.popPose();

                    pose.popPose();
                }
                pose.popPose();
            }
        }
    }
}
