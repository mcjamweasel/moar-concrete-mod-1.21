package net.mcjamweasel.moarconcrete;

import net.mcjamweasel.moarconcrete.block.ModBlocks;
import net.mcjamweasel.moarconcrete.block.PlatformBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(MoarConcrete.MOD_ID)
public class MoarConcrete {
    public static final String MOD_ID = "moarconcrete";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public MoarConcrete(IEventBus bus) {
        bus.addListener(this::register);
        bus.addListener(this::creative);
    }

    private void register(RegisterEvent event) {
        if (event.getRegistryKey().equals(Registries.BLOCK)) {
            ModBlocks.registerModBlocks();
        } else if (event.getRegistryKey().equals(Registries.ITEM)) {
            PlatformBlocks.registerItems(event);
        } else if (event.getRegistryKey().equals(Registries.CREATIVE_MODE_TAB)) {
            event.register(Registries.CREATIVE_MODE_TAB, helper -> helper.register(
                Identifier.fromNamespaceAndPath(MOD_ID, "moar_concrete_block"),
                CreativeModeTab.builder()
                    .title(Component.translatable("itemgroup.moarconcrete.blocks_group"))
                    .icon(() -> new ItemStack(ModBlocks.CYAN_CONCRETE_STAIRS))
                    .displayItems((context, output) -> ModBlockGroups.mcGroups.forEach(
                        group -> group.forEach(block -> output.accept(block.customBlock()))))
                    .build()));
        }
    }

    private void creative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey().equals(CreativeModeTabs.COLORED_BLOCKS)) {
            ModBlockGroups.mcGroups.stream().filter(group -> group != ModBlockGroups.MC_BUTTON)
                .forEach(group -> group.forEach(block -> event.accept(block.customBlock())));
        } else if (event.getTabKey().equals(CreativeModeTabs.REDSTONE_BLOCKS)) {
            ModBlockGroups.MC_BUTTON.forEach(block -> event.accept(block.customBlock()));
        }
    }
}
