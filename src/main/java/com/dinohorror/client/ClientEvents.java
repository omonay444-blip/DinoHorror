package com.dinohorror.client;

import com.dinohorror.DinoHorror;
import com.dinohorror.entity.VelociraptorEntity;
import net.minecraft.client.renderer.entity.EntityRenderer;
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
            manager -> new EntityRenderer<VelociraptorEntity>(manager) {
                @Override
                public ResourceLocation getTextureLocation(VelociraptorEntity entity) {
                    return TEXTURE;
                }
            });
    }
}
