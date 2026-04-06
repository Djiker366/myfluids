package com.example.myfluids;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fluids.FluidInteractionRegistry;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.registries.ForgeRegistries;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

@Mod(MyFluidInteractions.MODID)
public class MyFluidInteractions {
    public static final String MODID = "myfluids";
    private static final Logger LOGGER = LogUtils.getLogger();

    public MyFluidInteractions() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        bus.addListener(this::commonSetup);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            LOGGER.info("[MyFluids] Registering custom fluid interactions...");

            FluidType fertilizer = ForgeRegistries.FLUID_TYPES.get().getValue(
                ResourceLocation.fromNamespaceAndPath("sliceanddice", "fertilizer"));
            FluidType lava = ForgeRegistries.FLUID_TYPES.get().getValue(
                ResourceLocation.fromNamespaceAndPath("minecraft", "lava"));

            if (fertilizer == null) {
                LOGGER.warn("[MyFluids] Could not find sliceanddice:fertilizer");
            } else {
                 FluidInteractionRegistry.addInteraction(lava,
                    new FluidInteractionRegistry.InteractionInformation(fertilizer, Blocks.CALCITE.defaultBlockState())
                );
            } 
            FluidInteractionRegistry.addInteraction(lava, new FluidInteractionRegistry.InteractionInformation(
                (level, currentPos, relativePos, currentState) -> level.getBlockState(currentPos.above()).is(Blocks.SOUL_SOIL) && level.getBlockState(relativePos).is(Blocks.BLUE_ICE),
                Blocks.BASALT.defaultBlockState()
             ));

             FluidInteractionRegistry.addInteraction(lava, new FluidInteractionRegistry.InteractionInformation(
                (level, currentPos, relativePos, currentState) -> level.getBlockState(relativePos).is(Blocks.BLUE_ICE),
                Blocks.NETHERRACK.defaultBlockState()
             ));

             
        });
    }
}
