package dev.tsar.spearboost;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;

/**
 * Detects the vanilla {@code minecraft:lunge} enchantment. Lunge only exists on spears,
 * so checking for the enchantment is enough, no spear item ids are hard-coded.
 */
public final class LungeUtil {
	private LungeUtil() { }

	public static boolean hasLunge(ItemStack stack) {
		if (stack == null || stack.isEmpty()) return false;
		return stack.getEnchantments().keySet().stream().anyMatch(h -> h.is(Enchantments.LUNGE));
	}
}
