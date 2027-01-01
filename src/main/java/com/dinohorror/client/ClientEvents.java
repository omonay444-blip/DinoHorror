package com.dinohorror.client;

import com.dinohorror.DinoHorror;
import com.dinohorror.client.model.VelociraptorModel;
import com.dinohorror.entity.VelociraptorEntity;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = DinoHorror.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {
    private static final ResourceLocation TEXTURE = new ResourceLocation(DinoHorror.MODID, "textures/entity/velociraptor.png");

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        RenderingRegistry.registerEntityRenderingHandler(DinoHorror.VELOCIRAPTOR.get(),
            manager -> new RaptorRenderer(manager));
    }

    private static class RaptorRenderer extends MobRenderer<VelociraptorEntity, VelociraptorModel> {
        RaptorRenderer(EntityRendererManager manager) {
            super(manager, new VelociraptorModel(), 0.55F);
        }

        @Override
        public ResourceLocation getEntityTexture(VelociraptorEntity entity) {
            return TEXTURE;
        }
    }
}