package net.ember.tutorialmod.registries;

import net.ember.tutorialmod.item.ModItems;
import net.fabricmc.fabric.api.registry.FuelValueEvents;

public class ModFuels {
    public static void registerFuels() {
        FuelValueEvents.BUILD.register((builder, context) -> {
            builder.add(ModItems.AETHERITE_SPORES,1200);
            builder.add(ModItems.RESONANCE_SHARD,800);
            builder.add(ModItems.VIBRANIUM_INGOT,2000);
            builder.add(ModItems.INFUSED_AETHERITE_CORE,10000);

        });

    }
}
