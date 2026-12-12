package com.ringofrepair;

import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(RingOfRepairMod.MODID)
public class RingOfRepairMod {
	public static final String MODID = "ringofrepair";

	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

	public static final DeferredItem<RingOfRepairItem> RING_OF_REPAIR = ITEMS.registerItem(
		"ring_of_repair",
		RingOfRepairItem::new,
		new Item.Properties()
			.stacksTo(1)
			.rarity(Rarity.RARE)
			.component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)
	);

	public RingOfRepairMod(IEventBus modEventBus, ModContainer modContainer) {
		ITEMS.register(modEventBus);
		modEventBus.addListener(RingOfRepairMod::addCreative);
		NeoForge.EVENT_BUS.addListener(RingOfRepairMod::onPlayerTick);
		modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
	}

	private static void addCreative(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			event.accept(RING_OF_REPAIR);
		}
	}

	private static void onPlayerTick(PlayerTickEvent.Post event) {
		if (event.getEntity() instanceof ServerPlayer player
			&& !player.isSpectator()
			&& player.tickCount % Config.REPAIR_INTERVAL_TICKS.get() == 0) {
			RingOfRepairItem.repairPlayer(player, Config.REPAIR_AMOUNT.get());
		}
	}
}
