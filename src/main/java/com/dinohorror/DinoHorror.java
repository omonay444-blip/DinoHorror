package com.dinohorror;

import com.dinohorror.entity.VelociraptorEntity;
import net.minecraft.entity.EntityClassification;
import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

@Mod(DinoHorror.MODID)
public class DinoHorror {
    public static final String MODID = "dinohorror";

    public static final DeferredRegister<EntityType<?>> ENTITIES =
        DeferredRegister.create(ForgeRegistries.ENTITIES, MODID);
    public static final RegistryObject<EntityType<VelociraptorEntity>> VELOCIRAPTOR =
        ENTITIES.register("velociraptor", () ->
            EntityType.Builder.<VelociraptorEntity>create(VelociraptorEntity::new, EntityClassification.MONSTER)
                .size(0.85F, 1.35F)
                .build(MODID + ":velociraptor"));

    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final RegistryObject<Item> VELOCIRAPTOR_SPAWN_EGG =
        ITEMS.register("velociraptor_spawn_egg", () ->
            new ForgeSpawnEggItem(() -> VELOCIRAPTOR.get(), 0x536047, 0xB8A77A,
                new Item.Properties().group(ItemGroup.MISC)));

    public DinoHorror() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::setup);
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::attributes);
        ENTITIES.register(FMLJavaModLoadingContext.get().getModEventBus());
        DinoHorrorSounds.SOUNDS.register(FMLJavaModLoadingContext.get().getModEventBus());
        ITEMS.register(FMLJavaModLoadingContext.get().getModEventBus());
    }

    private void setup(FMLCommonSetupEvent event) { }

    private void attributes(EntityAttributeCreationEvent event) {
        event.put(VELOCIRAPTOR.get(), VelociraptorEntity.createAttributes().create());
    }
}
