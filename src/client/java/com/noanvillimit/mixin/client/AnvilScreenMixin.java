package com.noanvillimit.mixin.client;

import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(AnvilScreen.class)
public class AnvilScreenMixin {

    /**
     * Client half of the cap removal: show the real level cost instead of
     * "Too Expensive!", matching AnvilMenuMixin (cap kept for stacked inputs).
     */
    @ModifyConstant(method = "extractLabels", constant = @Constant(intValue = 40))
    private int removeTooExpensiveLabel(int cap) {
        AnvilScreen screen = (AnvilScreen) (Object) this;
        // Same ceiling as AnvilMenuMixin: costs are synced as 16-bit values.
        return screen.getMenu().getSlot(0).getItem().getCount() > 1 ? cap : Short.MAX_VALUE;
    }
}
