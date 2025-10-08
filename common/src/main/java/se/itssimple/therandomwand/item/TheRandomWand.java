package se.itssimple.therandomwand.item;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import se.itssimple.therandomwand.util.WandInteractionManager;

import java.util.Random;

public class TheRandomWand extends Item {
    private final Random r = new Random();
    public TheRandomWand(Item.Properties properties) {
        super(properties);
    }

    @Override
    public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity miningEntity) {
        return WandInteractionManager.blockBrokenByWand(stack, level, pos, miningEntity);
    }
}
