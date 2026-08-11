package com.hlysine.seethingcatalysts;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(SeethingCatalysts.MODID)
public final class SeethingCatalysts {
    public static final String MODID = "create_connected";

    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    private static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final DeferredBlock<Block> EMPTY_FAN_CATALYST = registerBlock("empty_fan_catalyst",
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.COPPER)
                    .requiresCorrectToolForDrops()
                    .noOcclusion());

    public static final DeferredBlock<Block> FAN_BLASTING_CATALYST = registerCatalyst("fan_blasting_catalyst", MapColor.FIRE, 12);
    public static final DeferredBlock<Block> FAN_SMOKING_CATALYST = registerCatalyst("fan_smoking_catalyst", MapColor.COLOR_BROWN, 0);
    public static final DeferredBlock<Block> FAN_SPLASHING_CATALYST = registerCatalyst("fan_splashing_catalyst", MapColor.WATER, 0);
    public static final DeferredBlock<Block> FAN_HAUNTING_CATALYST = registerCatalyst("fan_haunting_catalyst", MapColor.COLOR_BROWN, 4);
    public static final DeferredBlock<Block> FAN_FREEZING_CATALYST = registerCatalyst("fan_freezing_catalyst", MapColor.ICE, 0);
    public static final DeferredBlock<Block> FAN_SEETHING_CATALYST = registerBlock("fan_seething_catalyst",
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(3.0F, 6.0F)
                    .lightLevel(state -> 8)
                    .sound(SoundType.COPPER)
                    .requiresCorrectToolForDrops()
                    .noOcclusion());
    public static final DeferredBlock<Block> FAN_SANDING_CATALYST = registerCatalyst("fan_sanding_catalyst", MapColor.SAND, 0);
    public static final DeferredBlock<Block> FAN_ENRICHED_CATALYST = registerCatalyst("fan_enriched_catalyst", MapColor.EMERALD, 0);
    public static final DeferredBlock<Block> FAN_ENDING_CATALYST_DRAGONS_BREATH = registerCatalyst("fan_ending_catalyst_dragons_breath", MapColor.COLOR_PURPLE, 6);
    public static final DeferredBlock<Block> FAN_ENDING_CATALYST_DRAGON_HEAD = registerCatalyst("fan_ending_catalyst_dragon_head", MapColor.COLOR_BLACK, 0);
    public static final DeferredBlock<Block> FAN_WITHERING_CATALYST = registerCatalyst("fan_withering_catalyst", MapColor.COLOR_BLACK, 0);
    public static final DeferredBlock<Block> FAN_CHOCOLATE_COATING_CATALYST = registerCatalyst("fan_chocolate_coating_catalyst", MapColor.COLOR_BROWN, 0);
    public static final DeferredBlock<Block> FAN_HONEY_COATING_CATALYST = registerCatalyst("fan_honey_coating_catalyst", MapColor.GOLD, 0);
    public static final DeferredBlock<Block> FAN_EXPLODING_CATALYST = registerCatalyst("fan_exploding_catalyst", MapColor.FIRE, 0);
    public static final DeferredBlock<Block> FAN_RESONANCE_CATALYST = registerCatalyst("fan_resonance_catalyst", MapColor.COLOR_PURPLE, 4);
    public static final DeferredBlock<Block> FAN_SCULKING_CATALYST = registerCatalyst("fan_sculking_catalyst", MapColor.COLOR_CYAN, 4);
    public static final DeferredBlock<Block> FAN_PURIFYING_CATALYST = registerCatalyst("fan_purifying_catalyst", MapColor.QUARTZ, 0);
    public static final DeferredBlock<Block> FAN_TRANSMUTATION_CATALYST = registerCatalyst("fan_transmutation_catalyst", MapColor.COLOR_PURPLE, 4);
    public static final DeferredBlock<Block> FAN_GLOOMING_CATALYST = registerCatalyst("fan_glooming_catalyst", MapColor.COLOR_BLACK, 0);
    public static final DeferredBlock<Block> FAN_SOUL_STRIPPING_CATALYST = registerCatalyst("fan_soul_stripping_catalyst", MapColor.COLOR_BROWN, 2);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB = CREATIVE_TABS.register("seething_catalysts",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.create_connected.seething_catalysts"))
                    .icon(() -> FAN_SEETHING_CATALYST.asItem().getDefaultInstance())
                    .displayItems((params, output) -> {
                        output.accept(EMPTY_FAN_CATALYST);
                        output.accept(FAN_BLASTING_CATALYST);
                        output.accept(FAN_SMOKING_CATALYST);
                        output.accept(FAN_SPLASHING_CATALYST);
                        output.accept(FAN_HAUNTING_CATALYST);
                        output.accept(FAN_FREEZING_CATALYST);
                        output.accept(FAN_SEETHING_CATALYST);
                        output.accept(FAN_SANDING_CATALYST);
                        output.accept(FAN_ENRICHED_CATALYST);
                        output.accept(FAN_ENDING_CATALYST_DRAGONS_BREATH);
                        output.accept(FAN_ENDING_CATALYST_DRAGON_HEAD);
                        output.accept(FAN_WITHERING_CATALYST);
                        output.accept(FAN_CHOCOLATE_COATING_CATALYST);
                        output.accept(FAN_HONEY_COATING_CATALYST);
                        output.accept(FAN_EXPLODING_CATALYST);
                        output.accept(FAN_RESONANCE_CATALYST);
                        output.accept(FAN_SCULKING_CATALYST);
                        output.accept(FAN_PURIFYING_CATALYST);
                        output.accept(FAN_TRANSMUTATION_CATALYST);
                        output.accept(FAN_GLOOMING_CATALYST);
                        output.accept(FAN_SOUL_STRIPPING_CATALYST);
                    })
                    .build());

    public SeethingCatalysts(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        CREATIVE_TABS.register(modEventBus);
    }

    private static DeferredBlock<Block> registerBlock(String name, BlockBehaviour.Properties properties) {
        DeferredBlock<Block> block = BLOCKS.register(name, () -> new Block(properties));
        registerBlockItem(name, block);
        return block;
    }

    private static DeferredBlock<Block> registerCatalyst(String name, MapColor color, int light) {
        return registerBlock(name, BlockBehaviour.Properties.of()
                .mapColor(color)
                .strength(3.0F, 6.0F)
                .lightLevel(state -> light)
                .sound(SoundType.COPPER)
                .requiresCorrectToolForDrops()
                .noOcclusion());
    }

    private static DeferredItem<BlockItem> registerBlockItem(String name, DeferredBlock<Block> block) {
        return ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}
