package dev.tsar.spearboost.mixin;

import dev.tsar.spearboost.LungeUtil;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.effects.ChangeItemDamage;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Lunge applies its 1 durability cost through the data-driven {@code minecraft:change_item_damage}
 * effect. Cancel that effect when the enchanted item has Lunge.
 */
@Mixin(ChangeItemDamage.class)
public class NoLungeDurabilityMixin {
	@Inject(method = "apply", at = @At("HEAD"), cancellable = true)
	private void spearboost$skipLungeDurability(ServerLevel level, int enchantmentLevel, EnchantedItemInUse item,
												Entity entity, Vec3 pos, CallbackInfo ci) {
		if (LungeUtil.hasLunge(item.itemStack())) ci.cancel();
	}
}
