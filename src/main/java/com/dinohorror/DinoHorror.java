package com.dinohorror;

import com.dinohorror.entity.VelociraptorEntity;
import net.minecraft.entity.EntityClassification;
import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.item.ItemGroup;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(DinoHorror.MODID)
public class DinoHorror {
    public static final String MODID = "dinohorror";
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITIES, MODID);
    public static final RegistryObject<EntityType<VelociraptorEntity>> VELOCIRAPTOR =
        ENTITIES.register("velociraptor", () -> EntityType.Builder.<VelociraptorEntity>create(VelociraptorEntity::new, EntityClassification.MONSTER)
            .size(0.85F, 1.35F).build(new ResourceLocation(MODID, "velociraptor").toString()));

    public DinoHorror() {
        ENTITIES.register(FMLJavaModLoadingContext.get().getModEventBus());
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::setup);
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::attributes);
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void setup(FMLCommonSetupEvent event) { }

    private void attributes(EntityAttributeCreationEvent event) {
        event.put(VELOCIRAPTOR.get(), VelociraptorEntity.createAttributes().create());
    }

    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class Items {
        @SubscribeEvent
        public static void registerItems(RegistryEvent.Register<Item> event) {
            event.getRegistry().register(new SpawnEggItem(VELOCIRAPTOR, 0x536047, 0xB8A77A,
                new Item.Properties().group(ItemGroup.MISC)).setRegistryName(MODID, "velociraptor_spawn_egg"));
        }
    }
}