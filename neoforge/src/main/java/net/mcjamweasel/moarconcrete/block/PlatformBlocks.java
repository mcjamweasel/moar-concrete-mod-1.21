package net.mcjamweasel.moarconcrete.block;

import java.util.LinkedHashMap;
import java.util.Map;
import net.mcjamweasel.moarconcrete.MoarConcrete;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.RegisterEvent;

public final class PlatformBlocks {
    private static final Map<String, Block> BLOCKS = new LinkedHashMap<>();

    static Block registerBlock(String name, Block block) {
        Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(MoarConcrete.MOD_ID, name), block);
        if (BLOCKS.put(name, block) != null) throw new IllegalStateException("Duplicate block: " + name);
        return block;
    }

    static void registerModBlocks() {
        MoarConcrete.LOGGER.info("Registered {} Moar Concrete blocks", BLOCKS.size());
    }

    public static void registerItems(RegisterEvent event) {
        if (BLOCKS.isEmpty()) throw new IllegalStateException("Blocks must be registered before items");
        event.register(Registries.ITEM, helper -> BLOCKS.forEach((name, block) -> {
            var id = Identifier.fromNamespaceAndPath(MoarConcrete.MOD_ID, name);
            helper.register(id, new BlockItem(block, new Item.Properties()
                .setId(ResourceKey.create(Registries.ITEM, id)).useBlockDescriptionPrefix()));
        }));
    }
}
