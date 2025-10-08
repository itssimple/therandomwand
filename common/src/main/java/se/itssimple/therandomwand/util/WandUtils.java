package se.itssimple.therandomwand.util;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class WandUtils {
    private static final Random RANDOM = new Random();
    private static List<Block> blockRegistryList = null;

    public static Block getRandomBlock() {
        // Cache the list so we don't create it every single time
        if (blockRegistryList == null) {
            blockRegistryList = BuiltInRegistries.BLOCK.stream().collect(Collectors.toList());
        }

        if (blockRegistryList.isEmpty()) {
            return Blocks.AIR; // A safe fallback
        }

        // Get a random block from the list
        return blockRegistryList.get(RANDOM.nextInt(blockRegistryList.size()));
    }
}
