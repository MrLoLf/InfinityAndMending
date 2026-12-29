package mrlolf.infinityandmending.mixins;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.core.Holder;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Enchantment.class)
public class InfinityAndMendingMixin {
    @ModifyReturnValue(method = "areCompatible", at = @At("RETURN"))
    private static boolean modifyAreCompatibleReturnValue(boolean original, Holder<Enchantment> first, Holder<Enchantment> second) {
        if (first.is(Enchantments.INFINITY) && second.is(Enchantments.MENDING) ||
                first.is(Enchantments.MENDING) && second.is(Enchantments.INFINITY)) {
            return true;
        }
        return original;
    }
}
