package se.itssimple.therandomwand;

import net.minecraft.world.item.Item;
import se.itssimple.obsidianweave.data.ConfigEntry;
import se.itssimple.obsidianweave.data.ConfigHolder;

import se.itssimple.obsidianweave.platform.IPlatformItemHelper;
import se.itssimple.obsidianweave.services.Services;
import se.itssimple.therandomwand.data.Constants;
import se.itssimple.therandomwand.item.TheRandomWand;
import se.itssimple.therandomwand.util.Reference;

import java.util.function.Supplier;

public class ModCommon {
	public static ConfigHolder CONFIG;
    public static IPlatformItemHelper ITEM_HELPER;
    public static Supplier<Item> THE_RANDOM_WAND;

	public static void init() {
		Constants.LOG.info("Loading {} (ID: {}), version {}", Reference.NAME, Reference.MOD_ID, Reference.VERSION);
		load();
	}

    public static void init_items()
    {
        THE_RANDOM_WAND = ITEM_HELPER.registerItem("therandomwand", () -> new TheRandomWand(
                new Item.Properties()
                        .stacksTo(1)
                        .durability(10)
        ));
    }

	private static void load() {
        Services.ITEMHELPER.initialize(Reference.MOD_ID);
        ITEM_HELPER = Services.ITEMHELPER;

        /*CONFIG = se.itssimple.obsidianweave.ModCommon.registerConfig(Reference.MOD_ID, builder -> {
		});*/
	}
}