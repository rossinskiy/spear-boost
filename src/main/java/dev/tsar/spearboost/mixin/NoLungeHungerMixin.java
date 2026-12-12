package dev.tsar.spearboost.mixin;

import dev.tsar.spearboost.LungeUtil;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.enchantment.EnchantedItemInUse;
import net.minecraft.world.item.enchantment.effects.ApplyExhaustion;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Lunge applies its hunger cost through the data-driven {@code minecraft:apply_exhaustion}
 * effect. Cancel that effect when the enchanted item has Lunge.
 */
@Mixin(ApplyExhaustion.class)
public class NoLungeHungerMixin {
	@Inject(method = "apply", at = @At("HEAD"), cancellable = true)
	private void spearboost$skipLungeHunger(ServerLevel level, int enchantmentLevel, EnchantedItemInUse item,
											Entity entity, Vec3 pos, CallbackInfo ci) {
		if (LungeUtil.hasLunge(item.itemStack())) ci.cancel();
	}
}
