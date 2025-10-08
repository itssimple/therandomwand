package se.itssimple.therandomwand;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.world.item.CreativeModeTabs;

import static se.itssimple.therandomwand.ModCommon.THE_RANDOM_WAND;

public class ModFabric implements ModInitializer {

	@Override
	public void onInitialize() {
		ModCommon.init();
        ModCommon.init_items();

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(content ->
        {
            content.accept(THE_RANDOM_WAND.get());
        });
	}
}