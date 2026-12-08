package net.mcjamweasel.moarconcrete.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.mcjamweasel.moarconcrete.ModBlockGroups;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {

    //For each block group in the array:
        for (List<ModBlockGroups.MCBlock> group : ModBlockGroups.mcGroups) {
            //For each Block in the group
            for (ModBlockGroups.MCBlock block : group) {
                //Add pickaxe & stone tool tags
                getOrCreateRawBuilder(BlockTags.MINEABLE_WITH_PICKAXE).addElement(net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(block.customBlock()));
                getOrCreateRawBuilder(BlockTags.NEEDS_STONE_TOOL).addElement(net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(block.customBlock()));
            }
        }


    //Add Wall tags to each Block in the group
        for (ModBlockGroups.MCBlock block : ModBlockGroups.MC_WALL){
            getOrCreateRawBuilder(BlockTags.WALLS).addElement(net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(block.customBlock()));
        }


    //Add Fence tags to each Block in the group
        for (ModBlockGroups.MCBlock block : ModBlockGroups.MC_FENCE){
            getOrCreateRawBuilder(BlockTags.FENCES).addElement(net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(block.customBlock()));
        }


    //Add Gate tags to each Block in the group
        for (ModBlockGroups.MCBlock block : ModBlockGroups.MC_GATE){
            getOrCreateRawBuilder(BlockTags.FENCE_GATES).addElement(net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(block.customBlock()));
        }


    //Add Button tags to each Block in the group
        for (ModBlockGroups.MCBlock block : ModBlockGroups.MC_BUTTON){
            getOrCreateRawBuilder(BlockTags.BUTTONS).addElement(net.minecraft.core.registries.BuiltInRegistries.BLOCK.getKey(block.customBlock()));
        }

    }

}
