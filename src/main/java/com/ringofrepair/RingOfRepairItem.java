package com.ringofrepair;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class RingOfRepairItem extends Item {
	public RingOfRepairItem(Properties properties) {
		super(properties);
	}

	/**
	 * If the player carries a Ring of Repair anywhere in their inventory,
	 * repair every damaged item they have (hotbar, main inventory, armor, offhand).
	 */
	public static void repairPlayer(ServerPlayer player, int amount) {
		Inventory inventory = player.getInventory();
		int size = inventory.getContainerSize();

		boolean hasRing = false;
		for (int i = 0; i < size; i++) {
			if (inventory.getItem(i).getItem() instanceof RingOfRepairItem) {
				hasRing = true;
				break;
			}
		}
		if (!hasRing) {
			return;
		}

		for (int i = 0; i < size; i++) {
			ItemStack stack = inventory.getItem(i);
			if (!stack.isEmpty() && stack.isDamaged()) {
				stack.setDamageValue(Math.max(0, stack.getDamageValue() - amount));
			}
		}
	}
}
