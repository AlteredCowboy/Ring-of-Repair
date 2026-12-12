package com.ringofrepair;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
	private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

	public static final ModConfigSpec.IntValue REPAIR_INTERVAL_TICKS = BUILDER
		.comment("How often (in ticks) the ring repairs your items. 20 ticks = 1 second.")
		.defineInRange("repairIntervalTicks", 10, 1, 1200);

	public static final ModConfigSpec.IntValue REPAIR_AMOUNT = BUILDER
		.comment("Durability points restored to EACH damaged item every interval.")
		.defineInRange("repairAmount", 1, 1, 1000);

	static final ModConfigSpec SPEC = BUILDER.build();
}
