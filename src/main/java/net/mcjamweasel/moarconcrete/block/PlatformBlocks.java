package net.mcjamweasel.moarconcrete.block;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTabOutput;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.mcjamweasel.moarconcrete.MoarConcrete;
import net.mcjamweasel.moarconcrete.ModBlockGroups;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import java.util.List;

final class PlatformBlocks {
//Registry methods
    static Block registerBlock(String name, Block block){
        registerBlockItem(name, block);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(MoarConcrete.MOD_ID, name), block);
    }


    private static void registerBlockItem(String name, Block block){
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(MoarConcrete.MOD_ID, name),
                new BlockItem(block, new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MoarConcrete.MOD_ID, name))).useBlockDescriptionPrefix()));
    }


//Add an entry for each block to add the block to the creative menu coloured blocks category.
    private static void addBLockToGroup(FabricCreativeModeTabOutput entries){

        for (List<ModBlockGroups.MCBlock> group : ModBlockGroups.mcGroups) {
            //For each Block in the group
            if (group == ModBlockGroups.MC_BUTTON) {
                continue; // skip this group
            }

            for (ModBlockGroups.MCBlock block : group) {
                entries.accept(block.customBlock());
            }
        }
    }


//Add an entry for each block to add the block to the creative menu redstone blocks category.
    private static void addButtonToGroup(FabricCreativeModeTabOutput entries){

    //Buttons

        for (ModBlockGroups.MCBlock block : ModBlockGroups.MC_BUTTON){
            entries.accept(block.customBlock());
        }
    }


//Registers the blocks to the creative menus.
    public static void registerModBlocks(){
        MoarConcrete.LOGGER.info("Registering ModBlocks for " + MoarConcrete.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COLORED_BLOCKS).register(PlatformBlocks::addBLockToGroup);
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.REDSTONE_BLOCKS).register(PlatformBlocks::addButtonToGroup);
    }
}
