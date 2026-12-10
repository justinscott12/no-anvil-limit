package com.noanvillimit.mixin;

import net.minecraft.world.inventory.AnvilMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(AnvilMenu.class)
public class AnvilMenuMixin {

    /**
     * Remove the "Too Expensive!" cap where the server enforces it: createResult
     * clears the output when cost >= 40 (third 40 constant in the method; the first
     * forces price = 40 for stacked inputs, the second clamps rename-only costs to 39).
     *
     * Vanilla also relies on this cap to block enchanting a whole stack at once
     * (it sets price = 40 when the input count is > 1), so the cap stays for stacks.
     * The XP-level check in mayPickup is untouched, so the full cost is still paid.
     */
    @ModifyConstant(method = "createResult", constant = @Constant(intValue = 40, ordinal = 2))
    private int removeTooExpensiveCap(int cap) {
        AnvilMenu menu = (AnvilMenu) (Object) this;
        // The cost is synced to the client as a 16-bit value, so anything above
        // Short.MAX_VALUE would wrap and show a bogus price; keep that as "too expensive".
        return menu.getSlot(0).getItem().getCount() > 1 ? cap : Short.MAX_VALUE;
    }
}
