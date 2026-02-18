package com.leiwenxuan.tutorialmod.item;

import com.leiwenxuan.tutorialmod.TutorialMod;
import net.minecraft.block.Blocks;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static final RegistryKey<ItemGroup> TUTORIAL_GROUP = register("tutorial_group");

    private static RegistryKey<ItemGroup> register(String id) {
        return RegistryKey.of(RegistryKeys.ITEM_GROUP, Identifier.of(TutorialMod.MOD_ID, id));
    }

    public static void registerModItemGroups() {
        Registry.register(Registries.ITEM_GROUP, TUTORIAL_GROUP,
                ItemGroup.create(ItemGroup.Row.TOP, 15)
                    .displayName(Text.translatable("itemGroup.tutorialmod.tutorial_group"))
                    .icon(() -> new ItemStack(ModItems.ICE_ETHER))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.ICE_ETHER);
                        entries.add(Blocks.BRICKS);
                        entries.add(Items.DIAMOND);
                    })
                    .build()
        );
    }
}
