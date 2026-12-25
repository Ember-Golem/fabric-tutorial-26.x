package net.ember.tutorialmod.item;

import net.ember.tutorialmod.TutorialMod;
import net.ember.tutorialmod.tags.ModTags;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.EquipmentAsset;

public class ModArmourMaterials {

    public static final ResourceKey<? extends Registry<EquipmentAsset>> REGISTRY_KEY =
            ResourceKey.createRegistryKey(Identifier.withDefaultNamespace("equipment_asset"));
    public static final ResourceKey<EquipmentAsset> AETHERITE_KEY = ResourceKey.create(REGISTRY_KEY,
            Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID,"aetherite"));

    public static final ArmorMaterial AETHERITE_ARMOR_MATERIAL = new ArmorMaterial(
            40, ArmorMaterials.makeDefense(5,7,10,5,20),
            15, SoundEvents.ARMOR_EQUIP_GENERIC,4f,0.2f,
            ModTags.Items.AETHERITE_REPAIR,AETHERITE_KEY);
}
