package com.dinohorror;

import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class DinoHorrorSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
        DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, DinoHorror.MODID);
    public static final RegistryObject<SoundEvent> RAPTOR_GROWL = register("raptor_growl");
    public static final RegistryObject<SoundEvent> RAPTOR_HISS = register("raptor_hiss");
    public static final RegistryObject<SoundEvent> RAPTOR_STEP = register("raptor_step");

    private static RegistryObject<SoundEvent> register(String name) {
        return SOUNDS.register(name, () -> new SoundEvent(new ResourceLocation(DinoHorror.MODID, name)));
    }
}