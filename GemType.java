package com.example.fivegems;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;

public enum GemType {
    RED(StatusEffects.REGENERATION, 1, 0xFF3B3B, Formatting.RED),
    YELLOW(StatusEffects.STRENGTH, 1, 0xFFD93B, Formatting.YELLOW),
    GREEN(StatusEffects.SATURATION, 1, 0x3BFF6F, Formatting.GREEN),
    BLUE(null, 0, 0xFFFFFF, Formatting.WHITE);

    private final RegistryEntry<StatusEffect> effect;
    private final int amplifier;
    private final int rgbColor;
    private final Formatting nameFormatting;

    GemType(RegistryEntry<StatusEffect> effect, int amplifier, int rgbColor, Formatting nameFormatting) {
        this.effect = effect;
        this.amplifier = amplifier;
        this.rgbColor = rgbColor;
        this.nameFormatting = nameFormatting;
    }

    public void applyHeldEffect(LivingEntity entity) {
        if (this.effect == null) {
            return;
        }
        entity.addStatusEffect(new StatusEffectInstance(
                this.effect,
                40,
                this.amplifier,
                true,
                false,
                true
        ));
    }

    public int getRgbColor() {
        return rgbColor;
    }

    public Formatting getNameFormatting() {
        return nameFormatting;
    }

    public TextColor getTextColor() {
        return TextColor.fromRgb(rgbColor);
    }

    public static GemType fromStack(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return null;
        }
        if (stack.isOf(ModItems.RED_GEM)) return RED;
        if (stack.isOf(ModItems.YELLOW_GEM)) return YELLOW;
        if (stack.isOf(ModItems.GREEN_GEM)) return GREEN;
        if (stack.isOf(ModItems.BLUE_GEM)) return BLUE;
        return null;
    }

    public static GemType getActiveGem(LivingEntity entity) {
        if (entity == null) {
            return null;
        }
        GemType mainHand = fromStack(entity.getMainHandStack());
        if (mainHand != null) {
            return mainHand;
        }
        return fromStack(entity.getOffHandStack());
    }
}
