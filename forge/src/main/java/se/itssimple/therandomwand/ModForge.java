package se.itssimple.therandomwand;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import se.itssimple.obsidianweave.forge.platform.ForgeItemHelper;
import se.itssimple.therandomwand.util.Reference;
import net.minecraftforge.fml.common.Mod;

import static se.itssimple.therandomwand.ModCommon.ITEM_HELPER;
import static se.itssimple.therandomwand.ModCommon.THE_RANDOM_WAND;

@Mod(Reference.MOD_ID)
public class ModForge {

	public ModForge() {
		ModCommon.init();

        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(this::buildContents);

        if(ITEM_HELPER instanceof ForgeItemHelper helper)
        {
            helper.register(modEventBus);
        }

        ModCommon.init_items();
	}

    @SubscribeEvent
    public void buildContents(BuildCreativeModeTabContentsEvent event)
    {
        if(event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)
        {
            event.accept(THE_RANDOM_WAND);
        }
    }
}