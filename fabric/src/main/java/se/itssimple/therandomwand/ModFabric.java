package se.itssimple.therandomwand;

import net.fabricmc.api.ModInitializer;

public class ModFabric implements ModInitializer {

	@Override
	public void onInitialize() {
		ModCommon.init();
	}
}