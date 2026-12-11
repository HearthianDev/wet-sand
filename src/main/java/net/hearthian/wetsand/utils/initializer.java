package net.hearthian.wetsand.utils;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.hearthian.wetsand.blocks.*;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.MapColor;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.*;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import net.minecraft.block.enums.Instrument;

import static net.hearthian.wetsand.WetSand.MOD_ID;

public class initializer {
    public static final Block SAND = new WettableFallingBlock(
            Wettable.HumidityLevel.UNAFFECTED,
            AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).instrument(Instrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND)
    );
    public static final Block MOIST_SAND = new WettableFallingBlock(
            Wettable.HumidityLevel.MOIST,
            AbstractBlock.Settings.copy(SAND)
    );
    public static final Block WET_SAND = new WettableBlock(
            Wettable.HumidityLevel.WET,
            AbstractBlock.Settings.copy(SAND)
    );
    public static final Block SOAKED_SAND = new SoakedBlock(
            Wettable.HumidityLevel.SOAKED,
            AbstractBlock.Settings.copy(SAND)
    );
    public static final Block SLIMED_SAND = new WettableFallingBlock(
            Wettable.HumidityLevel.UNAFFECTED,
            AbstractBlock.Settings.copy(SAND)
    );
    public static final Block SLIMED_MOIST_SAND = new WettableFallingBlock(
            Wettable.HumidityLevel.MOIST,
            AbstractBlock.Settings.copy(SLIMED_SAND)
    );
    public static final Block SLIMED_WET_SAND = new WettableBlock(
            Wettable.HumidityLevel.WET,
            AbstractBlock.Settings.copy(SLIMED_SAND)
    );
    public static final Block SLIMED_SOAKED_SAND = new SoakedBlock(
            Wettable.HumidityLevel.SOAKED,
            AbstractBlock.Settings.copy(SLIMED_SAND)
    );

    public static final Block RED_SAND = new WettableFallingBlock(
            Wettable.HumidityLevel.UNAFFECTED,
            AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(Instrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND)
    );
    public static final Block MOIST_RED_SAND = new WettableFallingBlock(
            Wettable.HumidityLevel.MOIST,
            AbstractBlock.Settings.copy(RED_SAND)
    );
    public static final Block WET_RED_SAND = new WettableBlock(
            Wettable.HumidityLevel.WET,
            AbstractBlock.Settings.copy(RED_SAND)
    );
    public static final Block SOAKED_RED_SAND = new SoakedBlock(
            Wettable.HumidityLevel.SOAKED,
            AbstractBlock.Settings.copy(RED_SAND)
    );
    public static final Block SLIMED_RED_SAND = new WettableFallingBlock(
            Wettable.HumidityLevel.UNAFFECTED,
            AbstractBlock.Settings.copy(RED_SAND)
    );
    public static final Block SLIMED_MOIST_RED_SAND = new WettableFallingBlock(
            Wettable.HumidityLevel.MOIST,
            AbstractBlock.Settings.copy(SLIMED_RED_SAND)
    );
    public static final Block SLIMED_WET_RED_SAND = new WettableBlock(
            Wettable.HumidityLevel.WET,
            AbstractBlock.Settings.copy(SLIMED_RED_SAND)
    );
    public static final Block SLIMED_SOAKED_RED_SAND = new SoakedBlock(
            Wettable.HumidityLevel.SOAKED,
            AbstractBlock.Settings.copy(SLIMED_RED_SAND)
    );

    public static final Block SUSPICIOUS_SAND = new WettableBrushableBlock(
            Wettable.HumidityLevel.UNAFFECTED, SAND, SoundEvents.ITEM_BRUSH_BRUSHING_SAND, SoundEvents.ITEM_BRUSH_BRUSHING_SAND,
            AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).instrument(Instrument.SNARE).strength(0.25F).sounds(BlockSoundGroup.SUSPICIOUS_SAND).pistonBehavior(PistonBehavior.DESTROY)
    );
    public static final Block MOIST_SUSPICIOUS_SAND = new WettableBrushableBlock(
            Wettable.HumidityLevel.MOIST, MOIST_SAND, SoundEvents.ITEM_BRUSH_BRUSHING_SAND, SoundEvents.ITEM_BRUSH_BRUSHING_SAND,
            AbstractBlock.Settings.copy(SUSPICIOUS_SAND)
    );
    public static final Block WET_SUSPICIOUS_SAND = new WettableBrushableBlock(
            Wettable.HumidityLevel.WET, WET_SAND, SoundEvents.ITEM_BRUSH_BRUSHING_SAND, SoundEvents.ITEM_BRUSH_BRUSHING_SAND,
            AbstractBlock.Settings.copy(SUSPICIOUS_SAND)
    );
    public static final Block SOAKED_SUSPICIOUS_SAND = new SoakedBrushableBlock(
            Wettable.HumidityLevel.SOAKED, SOAKED_SAND, SoundEvents.ITEM_BRUSH_BRUSHING_SAND, SoundEvents.ITEM_BRUSH_BRUSHING_SAND,
            AbstractBlock.Settings.copy(SUSPICIOUS_SAND)
    );
    public static final Block SLIMED_SUSPICIOUS_SAND = new WettableBrushableBlock(
            Wettable.HumidityLevel.UNAFFECTED, SLIMED_SAND, SoundEvents.ITEM_BRUSH_BRUSHING_SAND, SoundEvents.ITEM_BRUSH_BRUSHING_SAND,
            AbstractBlock.Settings.copy(SUSPICIOUS_SAND)
    );
    public static final Block SLIMED_MOIST_SUSPICIOUS_SAND = new WettableBrushableBlock(
            Wettable.HumidityLevel.MOIST, SLIMED_MOIST_SAND, SoundEvents.ITEM_BRUSH_BRUSHING_SAND, SoundEvents.ITEM_BRUSH_BRUSHING_SAND,
            AbstractBlock.Settings.copy(SLIMED_SUSPICIOUS_SAND)
    );
    public static final Block SLIMED_WET_SUSPICIOUS_SAND = new WettableBrushableBlock(
            Wettable.HumidityLevel.WET, SLIMED_WET_SAND, SoundEvents.ITEM_BRUSH_BRUSHING_SAND, SoundEvents.ITEM_BRUSH_BRUSHING_SAND,
            AbstractBlock.Settings.copy(SLIMED_SUSPICIOUS_SAND)
    );
    public static final Block SLIMED_SOAKED_SUSPICIOUS_SAND = new SoakedBrushableBlock(
            Wettable.HumidityLevel.SOAKED, SLIMED_SOAKED_SAND, SoundEvents.ITEM_BRUSH_BRUSHING_SAND, SoundEvents.ITEM_BRUSH_BRUSHING_SAND,
            AbstractBlock.Settings.copy(SLIMED_SUSPICIOUS_SAND)
    );

    public static final Block SLIMED_BLACK_CONCRETE_POWDER = new Block(AbstractBlock.Settings.create().mapColor(DyeColor.BLACK.getMapColor()).instrument(Instrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
    public static final Block SLIMED_BLUE_CONCRETE_POWDER = new Block(AbstractBlock.Settings.create().mapColor(DyeColor.BLUE.getMapColor()).instrument(Instrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
    public static final Block SLIMED_BROWN_CONCRETE_POWDER = new Block(AbstractBlock.Settings.create().mapColor(DyeColor.BROWN.getMapColor()).instrument(Instrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
    public static final Block SLIMED_CYAN_CONCRETE_POWDER = new Block(AbstractBlock.Settings.create().mapColor(DyeColor.CYAN.getMapColor()).instrument(Instrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
    public static final Block SLIMED_GRAY_CONCRETE_POWDER = new Block(AbstractBlock.Settings.create().mapColor(DyeColor.GRAY.getMapColor()).instrument(Instrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
    public static final Block SLIMED_GREEN_CONCRETE_POWDER = new Block(AbstractBlock.Settings.create().mapColor(DyeColor.GREEN.getMapColor()).instrument(Instrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
    public static final Block SLIMED_LIGHT_BLUE_CONCRETE_POWDER = new Block(AbstractBlock.Settings.create().mapColor(DyeColor.LIGHT_BLUE.getMapColor()).instrument(Instrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
    public static final Block SLIMED_LIGHT_GRAY_CONCRETE_POWDER = new Block(AbstractBlock.Settings.create().mapColor(DyeColor.LIGHT_GRAY.getMapColor()).instrument(Instrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
    public static final Block SLIMED_LIME_CONCRETE_POWDER = new Block(AbstractBlock.Settings.create().mapColor(DyeColor.LIME.getMapColor()).instrument(Instrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
    public static final Block SLIMED_MAGENTA_CONCRETE_POWDER = new Block(AbstractBlock.Settings.create().mapColor(DyeColor.MAGENTA.getMapColor()).instrument(Instrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
    public static final Block SLIMED_ORANGE_CONCRETE_POWDER = new Block(AbstractBlock.Settings.create().mapColor(DyeColor.ORANGE.getMapColor()).instrument(Instrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
    public static final Block SLIMED_PINK_CONCRETE_POWDER = new Block(AbstractBlock.Settings.create().mapColor(DyeColor.PINK.getMapColor()).instrument(Instrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
    public static final Block SLIMED_PURPLE_CONCRETE_POWDER = new Block(AbstractBlock.Settings.create().mapColor(DyeColor.PURPLE.getMapColor()).instrument(Instrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
    public static final Block SLIMED_RED_CONCRETE_POWDER = new Block(AbstractBlock.Settings.create().mapColor(DyeColor.RED.getMapColor()).instrument(Instrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
    public static final Block SLIMED_WHITE_CONCRETE_POWDER = new Block(AbstractBlock.Settings.create().mapColor(DyeColor.WHITE.getMapColor()).instrument(Instrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));
    public static final Block SLIMED_YELLOW_CONCRETE_POWDER = new Block(AbstractBlock.Settings.create().mapColor(DyeColor.YELLOW.getMapColor()).instrument(Instrument.SNARE).strength(0.5F).sounds(BlockSoundGroup.SAND));

    public static TagKey<Block> ConcretePowderTag = TagKey.of(RegistryKeys.BLOCK, Identifier.of("wet-sand", "concrete_powder"));
    public static TagKey<Block> WettableTag = TagKey.of(RegistryKeys.BLOCK, Identifier.of("wet-sand", "wettable"));
    public static TagKey<Block> DriableTag = TagKey.of(RegistryKeys.BLOCK, Identifier.of("wet-sand", "driable"));
    public static TagKey<Block> SlimedTag = TagKey.of(RegistryKeys.BLOCK, Identifier.of("wet-sand", "slimed"));
    public static TagKey<Block> ConcretePowderSlimedTag = TagKey.of(RegistryKeys.BLOCK, Identifier.of("wet-sand", "slimed_concrete_powder"));
    public static TagKey<Block> SuspiciousSlimedTag = TagKey.of(RegistryKeys.BLOCK, Identifier.of("wet-sand", "suspicious_slimed"));

    private static void registerBlockItem(String path, Block block) {
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, path));
        RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(MOD_ID, path));

        Registry.register(Registries.BLOCK, blockKey, block);
        Registry.register(Registries.ITEM, itemKey, new BlockItem(block, new Item.Settings()));
    }

    public static void initBlockItems() {
        registerBlockItem("moist_sand", MOIST_SAND);
        registerBlockItem("wet_sand", WET_SAND);
        registerBlockItem("soaked_sand", SOAKED_SAND);
        registerBlockItem("slimed_sand", SLIMED_SAND);
        registerBlockItem("slimed_moist_sand", SLIMED_MOIST_SAND);
        registerBlockItem("slimed_wet_sand", SLIMED_WET_SAND);
        registerBlockItem("slimed_soaked_sand", SLIMED_SOAKED_SAND);
        registerBlockItem("moist_red_sand", MOIST_RED_SAND);
        registerBlockItem("wet_red_sand", WET_RED_SAND);
        registerBlockItem("soaked_red_sand", SOAKED_RED_SAND);
        registerBlockItem("slimed_red_sand", SLIMED_RED_SAND);
        registerBlockItem("slimed_moist_red_sand", SLIMED_MOIST_RED_SAND);
        registerBlockItem("slimed_wet_red_sand", SLIMED_WET_RED_SAND);
        registerBlockItem("slimed_soaked_red_sand", SLIMED_SOAKED_RED_SAND);
        registerBlockItem("moist_suspicious_sand", MOIST_SUSPICIOUS_SAND);
        registerBlockItem("wet_suspicious_sand", WET_SUSPICIOUS_SAND);
        registerBlockItem("soaked_suspicious_sand", SOAKED_SUSPICIOUS_SAND);
        registerBlockItem("slimed_suspicious_sand", SLIMED_SUSPICIOUS_SAND);
        registerBlockItem("slimed_moist_suspicious_sand", SLIMED_MOIST_SUSPICIOUS_SAND);
        registerBlockItem("slimed_wet_suspicious_sand", SLIMED_WET_SUSPICIOUS_SAND);
        registerBlockItem("slimed_soaked_suspicious_sand", SLIMED_SOAKED_SUSPICIOUS_SAND);

        registerBlockItem("slimed_black_concrete_powder", SLIMED_BLACK_CONCRETE_POWDER);
        registerBlockItem("slimed_blue_concrete_powder", SLIMED_BLUE_CONCRETE_POWDER);
        registerBlockItem("slimed_brown_concrete_powder", SLIMED_BROWN_CONCRETE_POWDER);
        registerBlockItem("slimed_cyan_concrete_powder", SLIMED_CYAN_CONCRETE_POWDER);
        registerBlockItem("slimed_gray_concrete_powder", SLIMED_GRAY_CONCRETE_POWDER);
        registerBlockItem("slimed_green_concrete_powder", SLIMED_GREEN_CONCRETE_POWDER);
        registerBlockItem("slimed_light_blue_concrete_powder", SLIMED_LIGHT_BLUE_CONCRETE_POWDER);
        registerBlockItem("slimed_light_gray_concrete_powder", SLIMED_LIGHT_GRAY_CONCRETE_POWDER);
        registerBlockItem("slimed_lime_concrete_powder", SLIMED_LIME_CONCRETE_POWDER);
        registerBlockItem("slimed_magenta_concrete_powder", SLIMED_MAGENTA_CONCRETE_POWDER);
        registerBlockItem("slimed_orange_concrete_powder", SLIMED_ORANGE_CONCRETE_POWDER);
        registerBlockItem("slimed_pink_concrete_powder", SLIMED_PINK_CONCRETE_POWDER);
        registerBlockItem("slimed_purple_concrete_powder", SLIMED_PURPLE_CONCRETE_POWDER);
        registerBlockItem("slimed_red_concrete_powder", SLIMED_RED_CONCRETE_POWDER);
        registerBlockItem("slimed_white_concrete_powder", SLIMED_WHITE_CONCRETE_POWDER);
        registerBlockItem("slimed_yellow_concrete_powder", SLIMED_YELLOW_CONCRETE_POWDER);
    }

    public static void initCreativePlacement() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(content -> {
            content.addAfter(Items.SAND, MOIST_SAND);
            content.addAfter(MOIST_SAND, WET_SAND);
            content.addAfter(WET_SAND, SOAKED_SAND);
            content.addAfter(SOAKED_SAND, SLIMED_SAND);
            content.addAfter(SLIMED_SAND, SLIMED_MOIST_SAND);
            content.addAfter(SLIMED_MOIST_SAND, SLIMED_WET_SAND);
            content.addAfter(SLIMED_WET_SAND, SLIMED_SOAKED_SAND);
            content.addAfter(Items.RED_SAND, MOIST_RED_SAND);
            content.addAfter(MOIST_RED_SAND, WET_RED_SAND);
            content.addAfter(WET_RED_SAND, SOAKED_RED_SAND);
            content.addAfter(SOAKED_RED_SAND, SLIMED_RED_SAND);
            content.addAfter(SLIMED_RED_SAND, SLIMED_MOIST_RED_SAND);
            content.addAfter(SLIMED_MOIST_RED_SAND, SLIMED_WET_RED_SAND);
            content.addAfter(SLIMED_WET_RED_SAND, SLIMED_SOAKED_RED_SAND);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(content -> {
            content.addAfter(Items.SUSPICIOUS_SAND, MOIST_SUSPICIOUS_SAND);
            content.addAfter(MOIST_SUSPICIOUS_SAND, WET_SUSPICIOUS_SAND);
            content.addAfter(WET_SUSPICIOUS_SAND, SOAKED_SUSPICIOUS_SAND);
            content.addAfter(SOAKED_SUSPICIOUS_SAND, SLIMED_SUSPICIOUS_SAND);
            content.addAfter(SLIMED_SUSPICIOUS_SAND, SLIMED_MOIST_SUSPICIOUS_SAND);
            content.addAfter(SLIMED_MOIST_SUSPICIOUS_SAND, SLIMED_WET_SUSPICIOUS_SAND);
            content.addAfter(SLIMED_WET_SUSPICIOUS_SAND, SLIMED_SOAKED_SUSPICIOUS_SAND);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COLORED_BLOCKS).register(content -> {
            content.addAfter(Blocks.PINK_CONCRETE_POWDER, SLIMED_WHITE_CONCRETE_POWDER);
            content.addAfter(SLIMED_WHITE_CONCRETE_POWDER, SLIMED_LIGHT_GRAY_CONCRETE_POWDER);
            content.addAfter(SLIMED_LIGHT_GRAY_CONCRETE_POWDER, SLIMED_GRAY_CONCRETE_POWDER);
            content.addAfter(SLIMED_GRAY_CONCRETE_POWDER, SLIMED_BLACK_CONCRETE_POWDER);
            content.addAfter(SLIMED_BLACK_CONCRETE_POWDER, SLIMED_BROWN_CONCRETE_POWDER);
            content.addAfter(SLIMED_BROWN_CONCRETE_POWDER, SLIMED_RED_CONCRETE_POWDER);
            content.addAfter(SLIMED_RED_CONCRETE_POWDER, SLIMED_ORANGE_CONCRETE_POWDER);
            content.addAfter(SLIMED_ORANGE_CONCRETE_POWDER, SLIMED_YELLOW_CONCRETE_POWDER);
            content.addAfter(SLIMED_YELLOW_CONCRETE_POWDER, SLIMED_LIME_CONCRETE_POWDER);
            content.addAfter(SLIMED_LIME_CONCRETE_POWDER, SLIMED_GREEN_CONCRETE_POWDER);
            content.addAfter(SLIMED_GREEN_CONCRETE_POWDER, SLIMED_CYAN_CONCRETE_POWDER);
            content.addAfter(SLIMED_CYAN_CONCRETE_POWDER, SLIMED_LIGHT_BLUE_CONCRETE_POWDER);
            content.addAfter(SLIMED_LIGHT_BLUE_CONCRETE_POWDER, SLIMED_BLUE_CONCRETE_POWDER);
            content.addAfter(SLIMED_BLUE_CONCRETE_POWDER, SLIMED_PURPLE_CONCRETE_POWDER);
            content.addAfter(SLIMED_PURPLE_CONCRETE_POWDER, SLIMED_MAGENTA_CONCRETE_POWDER);
            content.addAfter(SLIMED_MAGENTA_CONCRETE_POWDER, SLIMED_PINK_CONCRETE_POWDER);
        });
    }
}
