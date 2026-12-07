package net.mcjamweasel.moarconcrete;

import net.mcjamweasel.moarconcrete.block.ModBlocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import java.util.ArrayList;
import java.util.List;

public class ModBlockGroups {

    //Creates a data structure to map Moar Concrete blocks to their vanilla parent.
    public record MCBlock(Block customBlock, Block vanillaSource) {}


    //For each block type, create a List containing each Block
    public static final List<MCBlock> MC_STAIRS = List.of(
            new MCBlock(ModBlocks.WHITE_CONCRETE_STAIRS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "white_concrete"))),
            new MCBlock(ModBlocks.LIGHT_GRAY_CONCRETE_STAIRS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "light_gray_concrete"))),
            new MCBlock(ModBlocks.GRAY_CONCRETE_STAIRS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "gray_concrete"))),
            new MCBlock(ModBlocks.BLACK_CONCRETE_STAIRS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "black_concrete"))),
            new MCBlock(ModBlocks.BROWN_CONCRETE_STAIRS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "brown_concrete"))),
            new MCBlock(ModBlocks.RED_CONCRETE_STAIRS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "red_concrete"))),
            new MCBlock(ModBlocks.ORANGE_CONCRETE_STAIRS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "orange_concrete"))),
            new MCBlock(ModBlocks.YELLOW_CONCRETE_STAIRS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "yellow_concrete"))),
            new MCBlock(ModBlocks.LIME_CONCRETE_STAIRS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "lime_concrete"))),
            new MCBlock(ModBlocks.GREEN_CONCRETE_STAIRS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "green_concrete"))),
            new MCBlock(ModBlocks.CYAN_CONCRETE_STAIRS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "cyan_concrete"))),
            new MCBlock(ModBlocks.LIGHT_BLUE_CONCRETE_STAIRS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "light_blue_concrete"))),
            new MCBlock(ModBlocks.BLUE_CONCRETE_STAIRS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "blue_concrete"))),
            new MCBlock(ModBlocks.PURPLE_CONCRETE_STAIRS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "purple_concrete"))),
            new MCBlock(ModBlocks.MAGENTA_CONCRETE_STAIRS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "magenta_concrete"))),
            new MCBlock(ModBlocks.PINK_CONCRETE_STAIRS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "pink_concrete")))
    );

    public static final List<MCBlock> MC_WALL = List.of(
            new MCBlock(ModBlocks.WHITE_CONCRETE_WALL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "white_concrete"))),
            new MCBlock(ModBlocks.LIGHT_GRAY_CONCRETE_WALL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "light_gray_concrete"))),
            new MCBlock(ModBlocks.GRAY_CONCRETE_WALL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "gray_concrete"))),
            new MCBlock(ModBlocks.BLACK_CONCRETE_WALL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "black_concrete"))),
            new MCBlock(ModBlocks.BROWN_CONCRETE_WALL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "brown_concrete"))),
            new MCBlock(ModBlocks.RED_CONCRETE_WALL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "red_concrete"))),
            new MCBlock(ModBlocks.ORANGE_CONCRETE_WALL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "orange_concrete"))),
            new MCBlock(ModBlocks.YELLOW_CONCRETE_WALL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "yellow_concrete"))),
            new MCBlock(ModBlocks.LIME_CONCRETE_WALL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "lime_concrete"))),
            new MCBlock(ModBlocks.GREEN_CONCRETE_WALL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "green_concrete"))),
            new MCBlock(ModBlocks.CYAN_CONCRETE_WALL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "cyan_concrete"))),
            new MCBlock(ModBlocks.LIGHT_BLUE_CONCRETE_WALL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "light_blue_concrete"))),
            new MCBlock(ModBlocks.BLUE_CONCRETE_WALL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "blue_concrete"))),
            new MCBlock(ModBlocks.PURPLE_CONCRETE_WALL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "purple_concrete"))),
            new MCBlock(ModBlocks.MAGENTA_CONCRETE_WALL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "magenta_concrete"))),
            new MCBlock(ModBlocks.PINK_CONCRETE_WALL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "pink_concrete")))
    );

    public static final List<MCBlock> MC_SLAB = List.of(
            new MCBlock(ModBlocks.WHITE_CONCRETE_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "white_concrete"))),
            new MCBlock(ModBlocks.LIGHT_GRAY_CONCRETE_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "light_gray_concrete"))),
            new MCBlock(ModBlocks.GRAY_CONCRETE_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "gray_concrete"))),
            new MCBlock(ModBlocks.BLACK_CONCRETE_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "black_concrete"))),
            new MCBlock(ModBlocks.BROWN_CONCRETE_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "brown_concrete"))),
            new MCBlock(ModBlocks.RED_CONCRETE_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "red_concrete"))),
            new MCBlock(ModBlocks.ORANGE_CONCRETE_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "orange_concrete"))),
            new MCBlock(ModBlocks.YELLOW_CONCRETE_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "yellow_concrete"))),
            new MCBlock(ModBlocks.LIME_CONCRETE_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "lime_concrete"))),
            new MCBlock(ModBlocks.GREEN_CONCRETE_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "green_concrete"))),
            new MCBlock(ModBlocks.CYAN_CONCRETE_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "cyan_concrete"))),
            new MCBlock(ModBlocks.LIGHT_BLUE_CONCRETE_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "light_blue_concrete"))),
            new MCBlock(ModBlocks.BLUE_CONCRETE_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "blue_concrete"))),
            new MCBlock(ModBlocks.PURPLE_CONCRETE_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "purple_concrete"))),
            new MCBlock(ModBlocks.MAGENTA_CONCRETE_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "magenta_concrete"))),
            new MCBlock(ModBlocks.PINK_CONCRETE_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "pink_concrete")))
    );

    public static final List<MCBlock> MC_FENCE = List.of(
            new MCBlock(ModBlocks.WHITE_CONCRETE_FENCE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "white_concrete"))),
            new MCBlock(ModBlocks.LIGHT_GRAY_CONCRETE_FENCE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "light_gray_concrete"))),
            new MCBlock(ModBlocks.GRAY_CONCRETE_FENCE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "gray_concrete"))),
            new MCBlock(ModBlocks.BLACK_CONCRETE_FENCE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "black_concrete"))),
            new MCBlock(ModBlocks.BROWN_CONCRETE_FENCE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "brown_concrete"))),
            new MCBlock(ModBlocks.RED_CONCRETE_FENCE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "red_concrete"))),
            new MCBlock(ModBlocks.ORANGE_CONCRETE_FENCE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "orange_concrete"))),
            new MCBlock(ModBlocks.YELLOW_CONCRETE_FENCE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "yellow_concrete"))),
            new MCBlock(ModBlocks.LIME_CONCRETE_FENCE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "lime_concrete"))),
            new MCBlock(ModBlocks.GREEN_CONCRETE_FENCE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "green_concrete"))),
            new MCBlock(ModBlocks.CYAN_CONCRETE_FENCE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "cyan_concrete"))),
            new MCBlock(ModBlocks.LIGHT_BLUE_CONCRETE_FENCE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "light_blue_concrete"))),
            new MCBlock(ModBlocks.BLUE_CONCRETE_FENCE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "blue_concrete"))),
            new MCBlock(ModBlocks.PURPLE_CONCRETE_FENCE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "purple_concrete"))),
            new MCBlock(ModBlocks.MAGENTA_CONCRETE_FENCE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "magenta_concrete"))),
            new MCBlock(ModBlocks.PINK_CONCRETE_FENCE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "pink_concrete")))
    );

    public static final List<MCBlock> MC_GATE = List.of(
            new MCBlock(ModBlocks.WHITE_CONCRETE_GATE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "white_concrete"))),
            new MCBlock(ModBlocks.LIGHT_GRAY_CONCRETE_GATE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "light_gray_concrete"))),
            new MCBlock(ModBlocks.GRAY_CONCRETE_GATE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "gray_concrete"))),
            new MCBlock(ModBlocks.BLACK_CONCRETE_GATE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "black_concrete"))),
            new MCBlock(ModBlocks.BROWN_CONCRETE_GATE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "brown_concrete"))),
            new MCBlock(ModBlocks.RED_CONCRETE_GATE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "red_concrete"))),
            new MCBlock(ModBlocks.ORANGE_CONCRETE_GATE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "orange_concrete"))),
            new MCBlock(ModBlocks.YELLOW_CONCRETE_GATE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "yellow_concrete"))),
            new MCBlock(ModBlocks.LIME_CONCRETE_GATE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "lime_concrete"))),
            new MCBlock(ModBlocks.GREEN_CONCRETE_GATE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "green_concrete"))),
            new MCBlock(ModBlocks.CYAN_CONCRETE_GATE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "cyan_concrete"))),
            new MCBlock(ModBlocks.LIGHT_BLUE_CONCRETE_GATE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "light_blue_concrete"))),
            new MCBlock(ModBlocks.BLUE_CONCRETE_GATE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "blue_concrete"))),
            new MCBlock(ModBlocks.PURPLE_CONCRETE_GATE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "purple_concrete"))),
            new MCBlock(ModBlocks.MAGENTA_CONCRETE_GATE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "magenta_concrete"))),
            new MCBlock(ModBlocks.PINK_CONCRETE_GATE, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "pink_concrete")))
    );

    public static final List<MCBlock> MC_BUTTON = List.of(
            new MCBlock(ModBlocks.WHITE_CONCRETE_BUTTON, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "white_concrete"))),
            new MCBlock(ModBlocks.LIGHT_GRAY_CONCRETE_BUTTON, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "light_gray_concrete"))),
            new MCBlock(ModBlocks.GRAY_CONCRETE_BUTTON, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "gray_concrete"))),
            new MCBlock(ModBlocks.BLACK_CONCRETE_BUTTON, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "black_concrete"))),
            new MCBlock(ModBlocks.BROWN_CONCRETE_BUTTON, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "brown_concrete"))),
            new MCBlock(ModBlocks.RED_CONCRETE_BUTTON, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "red_concrete"))),
            new MCBlock(ModBlocks.ORANGE_CONCRETE_BUTTON, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "orange_concrete"))),
            new MCBlock(ModBlocks.YELLOW_CONCRETE_BUTTON, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "yellow_concrete"))),
            new MCBlock(ModBlocks.LIME_CONCRETE_BUTTON, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "lime_concrete"))),
            new MCBlock(ModBlocks.GREEN_CONCRETE_BUTTON, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "green_concrete"))),
            new MCBlock(ModBlocks.CYAN_CONCRETE_BUTTON, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "cyan_concrete"))),
            new MCBlock(ModBlocks.LIGHT_BLUE_CONCRETE_BUTTON, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "light_blue_concrete"))),
            new MCBlock(ModBlocks.BLUE_CONCRETE_BUTTON, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "blue_concrete"))),
            new MCBlock(ModBlocks.PURPLE_CONCRETE_BUTTON, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "purple_concrete"))),
            new MCBlock(ModBlocks.MAGENTA_CONCRETE_BUTTON, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "magenta_concrete"))),
            new MCBlock(ModBlocks.PINK_CONCRETE_BUTTON, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "pink_concrete")))
    );

    public static final List<MCBlock> MC_PANEL = List.of(
            new MCBlock(ModBlocks.WHITE_CONCRETE_PANEL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "white_concrete"))),
            new MCBlock(ModBlocks.LIGHT_GRAY_CONCRETE_PANEL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "light_gray_concrete"))),
            new MCBlock(ModBlocks.GRAY_CONCRETE_PANEL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "gray_concrete"))),
            new MCBlock(ModBlocks.BLACK_CONCRETE_PANEL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "black_concrete"))),
            new MCBlock(ModBlocks.BROWN_CONCRETE_PANEL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "brown_concrete"))),
            new MCBlock(ModBlocks.RED_CONCRETE_PANEL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "red_concrete"))),
            new MCBlock(ModBlocks.ORANGE_CONCRETE_PANEL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "orange_concrete"))),
            new MCBlock(ModBlocks.YELLOW_CONCRETE_PANEL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "yellow_concrete"))),
            new MCBlock(ModBlocks.LIME_CONCRETE_PANEL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "lime_concrete"))),
            new MCBlock(ModBlocks.GREEN_CONCRETE_PANEL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "green_concrete"))),
            new MCBlock(ModBlocks.CYAN_CONCRETE_PANEL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "cyan_concrete"))),
            new MCBlock(ModBlocks.LIGHT_BLUE_CONCRETE_PANEL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "light_blue_concrete"))),
            new MCBlock(ModBlocks.BLUE_CONCRETE_PANEL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "blue_concrete"))),
            new MCBlock(ModBlocks.PURPLE_CONCRETE_PANEL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "purple_concrete"))),
            new MCBlock(ModBlocks.MAGENTA_CONCRETE_PANEL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "magenta_concrete"))),
            new MCBlock(ModBlocks.PINK_CONCRETE_PANEL, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "pink_concrete")))
    );

    public static final List<MCBlock> MC_BRICKS = List.of(
            new MCBlock(ModBlocks.WHITE_CONCRETE_BRICKS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "white_concrete"))),
            new MCBlock(ModBlocks.LIGHT_GRAY_CONCRETE_BRICKS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "light_gray_concrete"))),
            new MCBlock(ModBlocks.GRAY_CONCRETE_BRICKS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "gray_concrete"))),
            new MCBlock(ModBlocks.BLACK_CONCRETE_BRICKS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "black_concrete"))),
            new MCBlock(ModBlocks.BROWN_CONCRETE_BRICKS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "brown_concrete"))),
            new MCBlock(ModBlocks.RED_CONCRETE_BRICKS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "red_concrete"))),
            new MCBlock(ModBlocks.ORANGE_CONCRETE_BRICKS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "orange_concrete"))),
            new MCBlock(ModBlocks.YELLOW_CONCRETE_BRICKS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "yellow_concrete"))),
            new MCBlock(ModBlocks.LIME_CONCRETE_BRICKS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "lime_concrete"))),
            new MCBlock(ModBlocks.GREEN_CONCRETE_BRICKS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "green_concrete"))),
            new MCBlock(ModBlocks.CYAN_CONCRETE_BRICKS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "cyan_concrete"))),
            new MCBlock(ModBlocks.LIGHT_BLUE_CONCRETE_BRICKS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "light_blue_concrete"))),
            new MCBlock(ModBlocks.BLUE_CONCRETE_BRICKS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "blue_concrete"))),
            new MCBlock(ModBlocks.PURPLE_CONCRETE_BRICKS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "purple_concrete"))),
            new MCBlock(ModBlocks.MAGENTA_CONCRETE_BRICKS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "magenta_concrete"))),
            new MCBlock(ModBlocks.PINK_CONCRETE_BRICKS, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "pink_concrete")))
    );

    public static final List<MCBlock> MC_BRICK_SLAB = List.of(
            new MCBlock(ModBlocks.WHITE_CONCRETE_BRICK_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "white_concrete"))),
            new MCBlock(ModBlocks.LIGHT_GRAY_CONCRETE_BRICK_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "light_gray_concrete"))),
            new MCBlock(ModBlocks.GRAY_CONCRETE_BRICK_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "gray_concrete"))),
            new MCBlock(ModBlocks.BLACK_CONCRETE_BRICK_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "black_concrete"))),
            new MCBlock(ModBlocks.BROWN_CONCRETE_BRICK_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "brown_concrete"))),
            new MCBlock(ModBlocks.RED_CONCRETE_BRICK_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "red_concrete"))),
            new MCBlock(ModBlocks.ORANGE_CONCRETE_BRICK_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "orange_concrete"))),
            new MCBlock(ModBlocks.YELLOW_CONCRETE_BRICK_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "yellow_concrete"))),
            new MCBlock(ModBlocks.LIME_CONCRETE_BRICK_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "lime_concrete"))),
            new MCBlock(ModBlocks.GREEN_CONCRETE_BRICK_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "green_concrete"))),
            new MCBlock(ModBlocks.CYAN_CONCRETE_BRICK_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "cyan_concrete"))),
            new MCBlock(ModBlocks.LIGHT_BLUE_CONCRETE_BRICK_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "light_blue_concrete"))),
            new MCBlock(ModBlocks.BLUE_CONCRETE_BRICK_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "blue_concrete"))),
            new MCBlock(ModBlocks.PURPLE_CONCRETE_BRICK_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "purple_concrete"))),
            new MCBlock(ModBlocks.MAGENTA_CONCRETE_BRICK_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "magenta_concrete"))),
            new MCBlock(ModBlocks.PINK_CONCRETE_BRICK_SLAB, net.minecraft.core.registries.BuiltInRegistries.BLOCK.getValue(net.minecraft.resources.Identifier.fromNamespaceAndPath("minecraft", "pink_concrete")))
    );


    public static final List<List<MCBlock>> mcGroups = new ArrayList<>();

    static {
        mcGroups.add(MC_STAIRS);
        mcGroups.add(MC_SLAB);
        mcGroups.add(MC_WALL);
        mcGroups.add(MC_BRICKS);
        mcGroups.add(MC_BRICK_SLAB);
        mcGroups.add(MC_FENCE);
        mcGroups.add(MC_GATE);
        mcGroups.add(MC_PANEL);
        mcGroups.add(MC_BUTTON);
    }

    
    public static final List<List<MCBlock>> mcSlabDropGroup = new ArrayList<>();

    static {
        mcSlabDropGroup.add(MC_SLAB);
        mcSlabDropGroup.add(MC_BRICK_SLAB);
    }

}
