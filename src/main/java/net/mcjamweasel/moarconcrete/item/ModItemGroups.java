package net.mcjamweasel.moarconcrete.item;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.mcjamweasel.moarconcrete.MoarConcrete;
import net.mcjamweasel.moarconcrete.ModBlockGroups;
import net.mcjamweasel.moarconcrete.block.ModBlocks;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import java.util.List;

public class ModItemGroups {

        public static final CreativeModeTab MOAR_CONCRETE_BLOCKS_GROUP = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
                Identifier.fromNamespaceAndPath(MoarConcrete.MOD_ID, "moar_concrete_block"),
                FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.CYAN_CONCRETE_STAIRS))
                    .title(Component.translatable("itemgroup.moarconcrete.blocks_group"))
                        .displayItems((displayContext, entries) -> {
                            for (List<ModBlockGroups.MCBlock> group : ModBlockGroups.mcGroups) {
                                for (ModBlockGroups.MCBlock block : group) {
                                    entries.accept(block.customBlock());
                                }
                            }
                        }
        ).build());


    public static void registerItemGroups(){
        MoarConcrete.LOGGER.info("Registering Item Groups for " + MoarConcrete.MOD_ID);
    }
}
