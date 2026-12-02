package com.example.scorchingstar;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.sounds.SoundSource;

@Mod.EventBusSubscriber(modid = ScorchingStarMod.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class StarClientSounds {
    private static final DeferredRegister<SoundEvent> SOUNDS =
        DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, ScorchingStarMod.MODID);
    public static final RegistryObject<SoundEvent> ACTIVATION =
        SOUNDS.register("scorching_star_loop", () ->
            SoundEvent.createVariableRangeEvent(new ResourceLocation(ScorchingStarMod.MODID, "scorching_star_loop")));

    private static int ticksLeft = 0;
    private static int soundCooldown = 0;
    private static boolean wasLow = false;

    public static void register() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        SOUNDS.register(bus);
    }

    @SubscribeEvent
    public static void clientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) {
            ticksLeft = 0;
            wasLow = false;
            return;
        }

        boolean hasCharm = mc.player.getInventory().items.stream()
            .anyMatch(stack -> stack.is(ScorchingStarMod.SCORCHING_STAR.get()));
        boolean lowHealth = mc.player.getHealth() > 0 &&
            mc.player.getHealth() <= mc.player.getMaxHealth() * 0.15f;
        boolean trigger = hasCharm && lowHealth && !wasLow;

        if (trigger) {
            ticksLeft = 200; // 10 seconds
            soundCooldown = 0;
        }
        wasLow = lowHealth;

        if (ticksLeft > 0) {
            ticksLeft--;
            if (soundCooldown <= 0) {
                mc.getSoundManager().play(new net.minecraft.client.resources.sounds.SimpleSoundInstance(
                    ACTIVATION.get(), SoundSource.PLAYERS, 0.72f, 1.0f,
                    net.minecraft.util.RandomSource.create(), mc.player.blockPosition()));
                soundCooldown = 34;
            } else {
                soundCooldown--;
            }
        }
    }
}
