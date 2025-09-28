package se.itssimple.therandomwand;

import se.itssimple.obsidianweave.data.ConfigEntry;
import se.itssimple.obsidianweave.data.ConfigHolder;

import se.itssimple.therandomwand.data.Constants;
import se.itssimple.therandomwand.util.Reference;

public class ModCommon {
	public static ConfigHolder CONFIG;

	public static void init() {
		Constants.LOG.info("Loading {} (ID: {}), version {}", Reference.NAME, Reference.MOD_ID, Reference.VERSION);
		load();
	}

	private static void load() {
                CONFIG = se.itssimple.obsidianweave.ModCommon.registerConfig(Reference.MOD_ID, builder -> {
		});
	}
}