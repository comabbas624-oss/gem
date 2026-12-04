package com.example.fivegems;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

import java.util.function.Function;

public class ModItems {
    public static final Item RED_GEM = registerGem("red_gem", GemType.RED);
    public static final Item YELLOW_GEM = registerGem("yellow_gem", GemType.YELLOW);
    public static final Item GREEN_GEM = registerGem("green_gem", GemType.GREEN);
    public static final Item BLUE_GEM = registerGem("blue_gem", GemType.BLUE);

    public static final RegistryKey<ItemGroup> GEM_GROUP_KEY = RegistryKey.of(
            RegistryKeys.ITEM_GROUP,
            Identifier.of(FiveGemsMod.MOD_ID, "main")
    );

    public static final ItemGroup GEM_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(RED_GEM))
            .displayName(Text.translatable("itemGroup.fivegems.main"))
            .entries((displayContext, entries) -> {
                entries.add(RED_GEM);
                entries.add(YELLOW_GEM);
                entries.add(GREEN_GEM);
                entries.add(BLUE_GEM);
            })
            .build();

    private static Item registerGem(String name, GemType type) {
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(FiveGemsMod.MOD_ID, name));
        Function<Item.Settings, Item> factory = settings -> new GemItem(settings, type);
        Item.Settings settings = new Item.Settings()
                .registryKey(key)
                .maxCount(1)
                .rarity(Rarity.EPIC);
        Item item = factory.apply(settings);
        return Registry.register(Registries.ITEM, key, item);
    }

    public static void registerItems() {
        Registry.register(Registries.ITEM_GROUP, GEM_GROUP_KEY, GEM_GROUP);
    }
}
