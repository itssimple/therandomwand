package se.itssimple.therandomwand.util;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.TntBlock;
import se.itssimple.therandomwand.data.Constants;

import java.util.Random;

public class WandInteractionManager {
    private static final Random random = new Random();

    public static boolean blockBrokenByWand(ItemStack stack, Level level, BlockPos pos, LivingEntity miningEntity) {
        if(level.isClientSide) return true;

        int chance = random.nextInt(0, 99);
        Constants.LOG.info("Chance: {}", chance);

        if(chance < 2) {
            TntBlock.explode(level, pos);
            Constants.LOG.info("Explosion!");
        } else {
            Block newRandomBlock = WandUtils.getRandomBlock();
            level.setBlockAndUpdate(pos, newRandomBlock.defaultBlockState());
            Constants.LOG.info("New block placed: {} at {}", newRandomBlock, pos);
        }

        stack.hurtAndBreak(1, miningEntity, (livingEntity) -> livingEntity.broadcastBreakEvent(EquipmentSlot.MAINHAND));

        return true;
    }
}
