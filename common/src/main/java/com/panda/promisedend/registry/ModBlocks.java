package com.panda.promisedend.registry;

import com.panda.promisedend.PromisedEnd;
import com.panda.promisedend.platform.registry.DeferredBlock;
import com.panda.promisedend.platform.registry.DeferredItem;
import com.panda.promisedend.platform.registry.DeferredRegister;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.UnaryOperator;
import net.minecraft.core.Direction;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.CeilingHangingSignBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.HugeMushroomBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.ShelfBlock;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.WallHangingSignBlock;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

/**
 * The mod's blocks. Each one's name, model, loot, recipe and tags live under resources by the same id, which must
 * match the name here.
 */
public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(PromisedEnd.MODID);
    private static final List<DeferredItem<? extends BlockItem>> ITEMS = new ArrayList<>();

    /** A stone with its stairs, slab and wall, registered and named together ({@code <base>_stairs} and so on). */
    public record StoneSet(DeferredBlock<Block> base, DeferredBlock<StairBlock> stairs, DeferredBlock<SlabBlock> slab,
                           DeferredBlock<WallBlock> wall) {}

    // ---- the Shattered Rim: Voidstone, end stone darkened by the void
    private static final UnaryOperator<BlockBehaviour.Properties> VOIDSTONE =
            p -> p.mapColor(MapColor.TERRACOTTA_PURPLE).strength(3.0F, 9.0F).sound(BlockSoundSets.STONE).requiresCorrectToolForDrops();
    private static final UnaryOperator<BlockBehaviour.Properties> POLISHED_VOIDSTONE =
            p -> p.mapColor(MapColor.TERRACOTTA_PURPLE).strength(3.0F, 9.0F).sound(BlockSoundSets.POLISHED_DEEPSLATE).requiresCorrectToolForDrops();
    private static final UnaryOperator<BlockBehaviour.Properties> VOIDSTONE_BRICKS =
            p -> p.mapColor(MapColor.TERRACOTTA_PURPLE).strength(3.0F, 9.0F).sound(BlockSoundSets.DEEPSLATE_BRICKS).requiresCorrectToolForDrops();

    public static final StoneSet VOIDSTONE_SET = stoneSet("voidstone", VOIDSTONE);
    public static final StoneSet POLISHED_VOIDSTONE_SET = stoneSet("polished_voidstone", POLISHED_VOIDSTONE);
    public static final StoneSet VOIDSTONE_BRICK_SET = stoneSet("voidstone_brick", "voidstone_bricks", VOIDSTONE_BRICKS);
    public static final DeferredBlock<Block> CHISELED_VOIDSTONE = simple("chiseled_voidstone", VOIDSTONE_BRICKS);

    // ---- the Chorus Thicket: chorus timber, the End's only wood, and the moss under its groves. Like the Nether's
    // stems it doesn't burn
    private static final UnaryOperator<BlockBehaviour.Properties> CHORUS_TIMBER =
            p -> p.mapColor(MapColor.COLOR_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(BlockSoundSets.STEM);
    /** The planks' properties, which the rest of the set shares as vanilla's crimson set does. */
    private static final UnaryOperator<BlockBehaviour.Properties> CHORUS_BOARDS =
            p -> p.mapColor(MapColor.COLOR_PURPLE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(BlockSoundSets.NETHER_WOOD);
    /**
     * Chorus timber's wood type: crimson's sounds (nether wood), its own name for the sign screens' textures
     * ({@code minecraft:textures/gui/signs/promisedend_chorus.png}: the screens put the name in vanilla's namespace).
     */
    public static final WoodType CHORUS_WOOD_TYPE = new WoodType("promisedend_chorus", BlockSetType.CRIMSON,
            WoodType.CRIMSON.blockSoundSet(), WoodType.CRIMSON.hangingSignSoundSet(), WoodType.CRIMSON.fenceGateClose(), WoodType.CRIMSON.fenceGateOpen());
    // in vanilla's creative-tab order for a wood set: each item is registered right after its block
    public static final DeferredBlock<RotatedPillarBlock> CHORUS_LOG = withItem(BLOCKS.registerBlock("chorus_log", RotatedPillarBlock::new, CHORUS_TIMBER));
    public static final DeferredBlock<RotatedPillarBlock> CHORUS_WOOD = withItem(BLOCKS.registerBlock("chorus_wood", RotatedPillarBlock::new, CHORUS_TIMBER));
    public static final DeferredBlock<com.panda.promisedend.block.StrippedChorusBlock> STRIPPED_CHORUS_LOG = withItem(BLOCKS.registerBlock("stripped_chorus_log", com.panda.promisedend.block.StrippedChorusBlock::new, CHORUS_TIMBER));
    public static final DeferredBlock<com.panda.promisedend.block.StrippedChorusBlock> STRIPPED_CHORUS_WOOD = withItem(BLOCKS.registerBlock("stripped_chorus_wood", com.panda.promisedend.block.StrippedChorusBlock::new, CHORUS_TIMBER));
    public static final DeferredBlock<Block> CHORUS_PLANKS = simple("chorus_planks", CHORUS_BOARDS);
    public static final DeferredBlock<StairBlock> CHORUS_STAIRS = withItem(BLOCKS.registerBlock("chorus_stairs",
            p -> new StairBlock(CHORUS_PLANKS.get().defaultBlockState(), p), CHORUS_BOARDS));
    public static final DeferredBlock<SlabBlock> CHORUS_SLAB = withItem(BLOCKS.registerBlock("chorus_slab", SlabBlock::new, CHORUS_BOARDS));
    public static final DeferredBlock<FenceBlock> CHORUS_FENCE = withItem(BLOCKS.registerBlock("chorus_fence", FenceBlock::new, CHORUS_BOARDS));
    public static final DeferredBlock<FenceGateBlock> CHORUS_FENCE_GATE = withItem(BLOCKS.registerBlock("chorus_fence_gate",
            p -> new FenceGateBlock(CHORUS_WOOD_TYPE, p), p -> CHORUS_BOARDS.apply(p).forceSolidOn()));
    public static final DeferredBlock<DoorBlock> CHORUS_DOOR = withItem(BLOCKS.registerBlock("chorus_door", p -> new DoorBlock(BlockSetType.CRIMSON, p),
            p -> CHORUS_BOARDS.apply(p).strength(3.0F).noOcclusion().pushReaction(PushReaction.POPPED)), DoubleHighBlockItem::new, UnaryOperator.identity());
    public static final DeferredBlock<TrapDoorBlock> CHORUS_TRAPDOOR = withItem(BLOCKS.registerBlock("chorus_trapdoor",
            p -> new TrapDoorBlock(BlockSetType.CRIMSON, p), p -> CHORUS_BOARDS.apply(p).strength(3.0F).noOcclusion().isValidSpawn((s, l, pos, t) -> false)));
    public static final DeferredBlock<PressurePlateBlock> CHORUS_PRESSURE_PLATE = withItem(BLOCKS.registerBlock("chorus_pressure_plate",
            p -> new PressurePlateBlock(BlockSetType.CRIMSON, p),
            p -> CHORUS_BOARDS.apply(p).forceSolidOn().noCollision().strength(0.5F).pushReaction(PushReaction.POPPED)));
    public static final DeferredBlock<ButtonBlock> CHORUS_BUTTON = withItem(BLOCKS.registerBlock("chorus_button",
            p -> new ButtonBlock(BlockSetType.CRIMSON, 30, p), p -> p.noCollision().strength(0.5F).pushReaction(PushReaction.POPPED)));
    private static final UnaryOperator<BlockBehaviour.Properties> CHORUS_SIGN_PROPS =
            p -> p.mapColor(MapColor.COLOR_PURPLE).instrument(NoteBlockInstrument.BASS).forceSolidOn().noCollision().strength(1.0F);
    public static final DeferredBlock<StandingSignBlock> CHORUS_SIGN = withItem(BLOCKS.registerBlock("chorus_sign",
            p -> new StandingSignBlock(CHORUS_WOOD_TYPE, p), CHORUS_SIGN_PROPS),
            (sign, p) -> new StandingAndWallBlockItem(sign, ModBlocks.CHORUS_WALL_SIGN.get(), Direction.DOWN, p), p -> p.stacksTo(16).signText());
    /** Drops and is named as the standing sign, as vanilla's wall signs are. */
    public static final DeferredBlock<WallSignBlock> CHORUS_WALL_SIGN = BLOCKS.registerBlock("chorus_wall_sign",
            p -> new WallSignBlock(CHORUS_WOOD_TYPE, p), p -> wallVariant(CHORUS_SIGN_PROPS.apply(p), "chorus_sign"));
    public static final DeferredBlock<CeilingHangingSignBlock> CHORUS_HANGING_SIGN = withItem(BLOCKS.registerBlock("chorus_hanging_sign",
            p -> new CeilingHangingSignBlock(CHORUS_WOOD_TYPE, p), CHORUS_SIGN_PROPS),
            (sign, p) -> new HangingSignItem(sign, ModBlocks.CHORUS_WALL_HANGING_SIGN.get(), p), p -> p.stacksTo(16).signText());
    public static final DeferredBlock<WallHangingSignBlock> CHORUS_WALL_HANGING_SIGN = BLOCKS.registerBlock("chorus_wall_hanging_sign",
            p -> new WallHangingSignBlock(CHORUS_WOOD_TYPE, p), p -> wallVariant(CHORUS_SIGN_PROPS.apply(p), "chorus_hanging_sign"));
    /** Vanilla's shelves catch from lava, crimson's too; chorus timber's doesn't. */
    public static final DeferredBlock<ShelfBlock> CHORUS_SHELF = withItem(BLOCKS.registerBlock("chorus_shelf", ShelfBlock::new,
            p -> p.mapColor(MapColor.COLOR_PURPLE).instrument(NoteBlockInstrument.BASS).sound(BlockSoundSets.SHELF).strength(2.0F, 3.0F)),
            BlockItem::new, p -> p.component(net.minecraft.core.component.DataComponents.CONTAINER, net.minecraft.world.item.component.ItemContainerContents.EMPTY));
    /** End stone grown over, as nylium is netherrack: it drops end stone unless taken with Silk Touch. */
    public static final DeferredBlock<Block> CHORUS_MOSS = simple("chorus_moss",
            p -> p.mapColor(MapColor.COLOR_PURPLE).strength(3.0F, 9.0F).sound(BlockSoundSets.NYLIUM).requiresCorrectToolForDrops());

    // ---- the Lumen Mire: void-water pools in Lumen Moss, Mire Lilies on the water
    /** End stone grown over, as Chorus Moss is; it pays Lumen when broken without Silk Touch (its loot table). */
    public static final DeferredBlock<Block> LUMEN_MOSS = withHint(BLOCKS.registerSimpleBlock("lumen_moss",
            p -> p.mapColor(MapColor.COLOR_YELLOW).strength(3.0F, 9.0F).sound(BlockSoundSets.NYLIUM).requiresCorrectToolForDrops()), 1);
    /**
     * A still pool, not a fluid: no item, nothing drops, a block placed into it replaces it; pistons, pickaxes and
     * explosions don't move or break it (a player holding a lily targets its surface, so it mustn't be minable).
     */
    public static final DeferredBlock<com.panda.promisedend.block.VoidWaterBlock> VOID_WATER = BLOCKS.registerBlock("void_water",
            com.panda.promisedend.block.VoidWaterBlock::new, p -> p.mapColor(MapColor.COLOR_BLACK).replaceable().noCollision().noOcclusion()
                    .strength(-1.0F, 3600000.0F).pushReaction(PushReaction.IMMOVEABLE).noLootTable().noSound());
    public static final DeferredBlock<com.panda.promisedend.block.MireLilyBlock> MIRE_LILY = withHint(BLOCKS.registerBlock("mire_lily",
            com.panda.promisedend.block.MireLilyBlock::new, p -> p.mapColor(MapColor.COLOR_LIGHT_GRAY).noCollision().instabreak()
                    .sound(BlockSoundSets.LILY_PAD).lightLevel(s -> 7).pushReaction(PushReaction.POPPED)), 2);
    // ---- the Skyfall Archipelago: islets on the air, Drift Blossoms on them
    public static final DeferredBlock<com.panda.promisedend.block.DriftBlossomBlock> DRIFT_BLOSSOM = withHint(BLOCKS.registerBlock("drift_blossom",
            com.panda.promisedend.block.DriftBlossomBlock::new, p -> p.mapColor(MapColor.SNOW).noCollision().instabreak()
                    .sound(BlockSoundSets.AZALEA).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.POPPED)), 2);
    /** A Lumen Wisp's light: unseen, no body, no item, gone when its tick comes (block/WispLightBlock). */
    public static final DeferredBlock<com.panda.promisedend.block.WispLightBlock> WISP_LIGHT = BLOCKS.registerBlock("wisp_light",
            com.panda.promisedend.block.WispLightBlock::new, p -> p.replaceable().noCollision().noOcclusion().noLootTable().instabreak()
                    .lightLevel(s -> 13).noSound().pushReaction(PushReaction.POPPED));
    /** The Ancient Waystation's way home: steps a player to their respawn point; no item, can't be broken. */
    public static final DeferredBlock<com.panda.promisedend.block.ReturnGateBlock> RETURN_GATE = BLOCKS.registerBlock("return_gate",
            com.panda.promisedend.block.ReturnGateBlock::new, p -> p.mapColor(MapColor.COLOR_PURPLE).noOcclusion().noLootTable()
                    .strength(-1.0F, 3600000.0F).lightLevel(s -> 12).sound(BlockSoundSets.AMETHYST_BLOCK).pushReaction(PushReaction.IMMOVEABLE));
    /** Lumen's lamp: a full light, as the sea lantern and glowstone, in a polished voidstone cage. */
    public static final DeferredBlock<Block> LUMEN_LAMP = simple("lumen_lamp",
            p -> p.mapColor(MapColor.SAND).strength(1.0F).sound(BlockSoundSets.GLASS).lightLevel(s -> 15));

    /** Lumen's lantern: vanilla's, standing or hanging, light 15, in a polished voidstone frame. */
    public static final DeferredBlock<net.minecraft.world.level.block.LanternBlock> LUMEN_LANTERN = withItem(BLOCKS.registerBlock("lumen_lantern",
            net.minecraft.world.level.block.LanternBlock::new, p -> p.mapColor(MapColor.TERRACOTTA_PURPLE).forceSolidOn().requiresCorrectToolForDrops()
                    .strength(3.5F).sound(BlockSoundSets.LANTERN).lightLevel(s -> 15).noOcclusion().pushReaction(PushReaction.POPPED)));

    // ---- the Resonant Spires: Resonite, amethyst's cousin from the outer End
    public static final DeferredBlock<Block> RESONITE_BLOCK = simple("resonite_block",
            p -> p.mapColor(MapColor.COLOR_CYAN).strength(1.5F).sound(BlockSoundSets.AMETHYST_BLOCK).requiresCorrectToolForDrops());
    /** Grows Resonite Clusters on its open faces; no item, and it drops nothing, as budding amethyst. */
    public static final DeferredBlock<com.panda.promisedend.block.BuddingResoniteBlock> BUDDING_RESONITE = BLOCKS.registerBlock("budding_resonite",
            com.panda.promisedend.block.BuddingResoniteBlock::new, p -> p.mapColor(MapColor.COLOR_CYAN).randomTicks().strength(1.5F)
                    .sound(BlockSoundSets.AMETHYST_BLOCK).requiresCorrectToolForDrops().pushReaction(PushReaction.POPPED).noLootTable());
    public static final DeferredBlock<com.panda.promisedend.block.ResoniteClusterBlock> RESONITE_CLUSTER = withHint(BLOCKS.registerBlock("resonite_cluster",
            com.panda.promisedend.block.ResoniteClusterBlock::new, p -> p.mapColor(MapColor.COLOR_CYAN).forceSolidOn().noOcclusion()
                    .sound(BlockSoundSets.AMETHYST_CLUSTER).strength(1.5F).lightLevel(s -> 5).pushReaction(PushReaction.POPPED)), 1);

    // ---- the Updraft Vent: the item places a crafted one (16 tall); the ancient ones (32) are found on the islands.
    // Landing on it is never a fall: the column clears the fall distance each tick, but a landing's last step comes in
    // the player's move before the vent's tick
    public static final DeferredBlock<com.panda.promisedend.block.UpdraftVentBlock> UPDRAFT_VENT = withHint(BLOCKS.registerBlock("updraft_vent",
            com.panda.promisedend.block.UpdraftVentBlock::new, p -> p.mapColor(MapColor.COLOR_PURPLE).strength(3.0F, 9.0F)
                    .sound(BlockSoundSets.POLISHED_DEEPSLATE).requiresCorrectToolForDrops().lightLevel(s -> 4).fallDistanceReduction(1.0F)), 3);

    // ---- the Voidscar Wastes: rift scars in the islands, Voidsteel Scrap in their walls, worn edges that give way
    /** Voidsteel Scrap in the rift walls: diamond tier and blast-proof, as ancient debris is netherite's; it glows magenta. */
    public static final DeferredBlock<com.panda.promisedend.block.RiftOreBlock> VOIDSTEEL_SCRAP_ORE = withHint(BLOCKS.registerBlock("voidsteel_scrap_ore",
            com.panda.promisedend.block.RiftOreBlock::new, p -> p.mapColor(MapColor.COLOR_MAGENTA).strength(20.0F, 1200.0F)
                    .sound(BlockSoundSets.ANCIENT_DEBRIS).requiresCorrectToolForDrops().lightLevel(s -> 6)), 2);
    // ---- the Starfall: what a fallen star leaves in its crater's walls
    /** Iron tier, as raw gold's ore, on end stone's strength; its flecks lit. */
    public static final DeferredBlock<com.panda.promisedend.block.StarmetalOreBlock> STARMETAL_ORE = withHint(BLOCKS.registerBlock("starmetal_ore",
            com.panda.promisedend.block.StarmetalOreBlock::new, p -> p.mapColor(MapColor.COLOR_LIGHT_BLUE).strength(3.0F, 9.0F)
                    .sound(BlockSoundSets.STONE).requiresCorrectToolForDrops().lightLevel(s -> 7)), 2);
    /** Nine Starmetal kept, as raw gold's block: iron tier, its strength and its bass drum. */
    public static final DeferredBlock<Block> STARMETAL_BLOCK = simple("starmetal_block",
            p -> p.mapColor(MapColor.COLOR_LIGHT_BLUE).instrument(NoteBlockInstrument.BASEDRUM).strength(5.0F, 6.0F).requiresCorrectToolForDrops());
    /** Nine Voidsteel Ingots kept, as netherite's block: diamond tier, its strength and sound, and an item that won't burn. */
    public static final DeferredBlock<Block> VOIDSTEEL_BLOCK = withItem(BLOCKS.registerSimpleBlock("voidsteel_block",
            p -> p.mapColor(MapColor.COLOR_BLACK).strength(50.0F, 1200.0F).sound(BlockSoundSets.NETHERITE_BLOCK).requiresCorrectToolForDrops()),
            BlockItem::new, p -> p.fireResistant());
    public static final DeferredBlock<com.panda.promisedend.block.CrumblingVoidstoneBlock> CRUMBLING_VOIDSTONE = withHint(BLOCKS.registerBlock(
            "crumbling_voidstone", com.panda.promisedend.block.CrumblingVoidstoneBlock::new,
            p -> p.mapColor(MapColor.TERRACOTTA_PURPLE).strength(1.5F, 3.0F).sound(BlockSoundSets.TUFF).requiresCorrectToolForDrops()), 2);

    // ---- the Unfinished Edge's lattice: what the Edge is built of, the Ancients' floor and scaffolding, and
    // the ghost of a torn block
    /** Raw Lattice: as hard as deepslate tiles twice over, blast-proof as obsidian, an iron pickaxe. */
    public static final DeferredBlock<Block> RAW_LATTICE = withHint(BLOCKS.registerSimpleBlock("raw_lattice",
            p -> p.mapColor(MapColor.COLOR_BLACK).strength(7.0F, 1200.0F).sound(BlockSoundSets.DEEPSLATE).requiresCorrectToolForDrops()), 2);
    public static final DeferredBlock<Block> LATTICE_TILE = simple("lattice_tile",
            p -> p.mapColor(MapColor.COLOR_BLACK).strength(7.0F, 1200.0F).sound(BlockSoundSets.DEEPSLATE_TILES).requiresCorrectToolForDrops());
    /** An open frame: seen through, nothing smothers in it. */
    public static final DeferredBlock<Block> LATTICE_SCAFFOLD = simple("lattice_scaffold",
            p -> p.mapColor(MapColor.COLOR_BLACK).strength(4.0F, 1200.0F).sound(BlockSoundSets.CHAIN).requiresCorrectToolForDrops().noOcclusion()
                    .isSuffocating((s, l, pos) -> false).isViewBlocking((s, l, pos, box) -> false).isRedstoneConductor((s, l, pos) -> false));
    /** No item, no drop, nothing to break; faintly lit, it re-forms as what it was (its collision is its form's). */
    public static final DeferredBlock<com.panda.promisedend.block.PhantomLatticeBlock> PHANTOM_LATTICE = BLOCKS.registerBlock("phantom_lattice",
            com.panda.promisedend.block.PhantomLatticeBlock::new, p -> p.mapColor(MapColor.NONE).strength(-1.0F, 3600000.0F).noLootTable()
                    .noOcclusion().lightLevel(s -> 4).sound(BlockSoundSets.AMETHYST_BLOCK).pushReaction(PushReaction.IMMOVEABLE)
                    .isSuffocating((s, l, pos) -> false).isViewBlocking((s, l, pos, box) -> false).isValidSpawn((s, l, pos, e) -> false));

    /**
     * The Unfinished Citadel's way in: a wall of amber nothing breaks, opened for a while by an Amber Key (no item; the
     * Citadel places it). Lit, and lit more while open.
     */
    public static final DeferredBlock<com.panda.promisedend.block.AmberGateBlock> AMBER_GATE = BLOCKS.registerBlock("amber_gate",
            com.panda.promisedend.block.AmberGateBlock::new, p -> p.mapColor(MapColor.COLOR_ORANGE).strength(-1.0F, 3600000.0F).noLootTable()
                    .noOcclusion().lightLevel(s -> s.getValue(com.panda.promisedend.block.AmberGateBlock.OPEN) ? 12 : 7).sound(BlockSoundSets.GLASS)
                    .pushReaction(PushReaction.IMMOVEABLE).isValidSpawn((s, l, pos, e) -> false)
                    .isSuffocating((s, l, pos) -> false).isViewBlocking((s, l, pos, box) -> false).isRedstoneConductor((s, l, pos) -> false));

    /** The Architect's Promise: its fighters' trophy, a keystone on lattice; lit as the keystone was. */
    public static final DeferredBlock<com.panda.promisedend.block.ArchitectsPromiseBlock> ARCHITECTS_PROMISE = withItem(BLOCKS.registerBlock("architects_promise",
            com.panda.promisedend.block.ArchitectsPromiseBlock::new, p -> p.mapColor(MapColor.COLOR_BLACK).strength(3.0F, 1200.0F).noOcclusion()
                    .lightLevel(s -> 10).sound(BlockSoundSets.DEEPSLATE_TILES).requiresCorrectToolForDrops()),
            (b, p) -> new com.panda.promisedend.item.HintBlockItem(b, p, "architects_promise", 2), p -> p.rarity(net.minecraft.world.item.Rarity.EPIC).stacksTo(16));

    // ---- the Shulker Reefs: Ancient Purpur, the purpur the reefs grow as coral, and what the Ancients cut from it
    /** As vanilla's purpur (1.5 / 6, a pickaxe), the grown block with coral's sound. */
    private static final UnaryOperator<BlockBehaviour.Properties> ANCIENT_PURPUR_GROWN =
            p -> p.mapColor(MapColor.COLOR_MAGENTA).strength(1.5F, 6.0F).sound(BlockSoundSets.CORAL_BLOCK).requiresCorrectToolForDrops();
    private static final UnaryOperator<BlockBehaviour.Properties> ANCIENT_PURPUR_CUT =
            p -> p.mapColor(MapColor.COLOR_MAGENTA).strength(1.5F, 6.0F).sound(BlockSoundSets.STONE).requiresCorrectToolForDrops();
    public static final StoneSet ANCIENT_PURPUR_SET = stoneSet("ancient_purpur",
            withHint(BLOCKS.registerSimpleBlock("ancient_purpur", ANCIENT_PURPUR_GROWN), 3), ANCIENT_PURPUR_GROWN);
    public static final StoneSet ANCIENT_PURPUR_BRICK_SET = stoneSet("ancient_purpur_brick", "ancient_purpur_bricks", ANCIENT_PURPUR_CUT);
    public static final DeferredBlock<RotatedPillarBlock> ANCIENT_PURPUR_PILLAR = withItem(BLOCKS.registerBlock("ancient_purpur_pillar",
            RotatedPillarBlock::new, ANCIENT_PURPUR_CUT));
    public static final DeferredBlock<Block> ANCIENT_PURPUR_TILES = simple("ancient_purpur_tiles", ANCIENT_PURPUR_CUT);

    // ---- Bloom Meadows: two glowing flowers in the Wilds' grass, each a dye. The glow is the texture's alone: a block
    // light, a meadow of them, would keep the Endermen off every meadow
    public static final DeferredBlock<com.panda.promisedend.block.EndFlowerBlock> ENDER_BLOOM = withHint(BLOCKS.registerBlock("ender_bloom",
            com.panda.promisedend.block.EndFlowerBlock::new, p -> p.mapColor(MapColor.COLOR_MAGENTA).noCollision().instabreak()
                    .sound(BlockSoundSets.AZALEA).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.POPPED)), 2);
    public static final DeferredBlock<com.panda.promisedend.block.EndFlowerBlock> STARFLOWER = withHint(BLOCKS.registerBlock("starflower",
            com.panda.promisedend.block.EndFlowerBlock::new, p -> p.mapColor(MapColor.COLOR_CYAN).noCollision().instabreak()
                    .sound(BlockSoundSets.AZALEA).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.POPPED)), 2);

    // ---- Void Grass: the outer End's ground cover, short and tall, as vanilla's grass
    public static final DeferredBlock<com.panda.promisedend.block.VoidGrassBlock> VOID_GRASS = withHint(BLOCKS.registerBlock("void_grass",
            com.panda.promisedend.block.VoidGrassBlock::new, p -> p.mapColor(MapColor.COLOR_PURPLE).replaceable().noCollision().instabreak()
                    .sound(BlockSoundSets.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).pushReaction(PushReaction.POPPED)), 1);
    public static final DeferredBlock<com.panda.promisedend.block.VoidGrassBlock.Tall> TALL_VOID_GRASS = withItem(BLOCKS.registerBlock("tall_void_grass",
            com.panda.promisedend.block.VoidGrassBlock.Tall::new, p -> p.mapColor(MapColor.COLOR_PURPLE).replaceable().noCollision().instabreak()
                    .sound(BlockSoundSets.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.POPPED)));

    // ---- the Hollow Highlands: caverns in the big islands, Echo Amber on their walls
    /** Amethyst's cluster in amber: it lights the dark (5), and flares (11) when touched. */
    public static final DeferredBlock<com.panda.promisedend.block.EchoAmberClusterBlock> ECHO_AMBER_CLUSTER = withHint(BLOCKS.registerBlock("echo_amber_cluster",
            com.panda.promisedend.block.EchoAmberClusterBlock::new, p -> p.mapColor(MapColor.COLOR_ORANGE).forceSolidOn().noOcclusion()
                    .sound(BlockSoundSets.AMETHYST_CLUSTER).strength(1.5F).lightLevel(com.panda.promisedend.block.EchoAmberClusterBlock::light)
                    .pushReaction(PushReaction.POPPED)), 2);

    // ---- the Chorus Canopy: trees of chorus timber, their leaves, the sprout they drop, the vines under them
    /** As vanilla's leaves (they decay away from a log; {@code #minecraft:logs} holds the chorus logs), but fireproof as the timber is. */
    public static final DeferredBlock<LeavesBlock> CHORUS_LEAVES = withItem(BLOCKS.registerBlock("chorus_leaves",
            p -> new LeavesBlock(java.util.Optional.empty(), p), p -> p.mapColor(MapColor.COLOR_PURPLE).strength(0.2F)
                    .randomTicks().sound(BlockSoundSets.AZALEA_LEAVES).noOcclusion().isValidSpawn((s, l, pos, e) -> false)
                    .isSuffocating((s, l, pos) -> false)
                    .pushReaction(PushReaction.POPPED).isRedstoneConductor((s, l, pos) -> false)));
    public static final DeferredBlock<com.panda.promisedend.block.ChorusSproutBlock> CHORUS_SPROUT = withHint(BLOCKS.registerBlock("chorus_sprout",
            com.panda.promisedend.block.ChorusSproutBlock::new, p -> p.mapColor(MapColor.COLOR_PURPLE).noCollision().randomTicks()
                    .instabreak().sound(BlockSoundSets.AZALEA).pushReaction(PushReaction.POPPED)), 1);
    public static final DeferredBlock<com.panda.promisedend.block.HangingVineBlock> CHORUS_VINE = withHint(BLOCKS.registerBlock("chorus_vine",
            p -> new com.panda.promisedend.block.HangingVineBlock(ModTags.CHORUS_VINE_ANCHOR, p), p -> p.mapColor(MapColor.COLOR_PURPLE)
                    .noCollision().randomTicks().instabreak().sound(BlockSoundSets.CAVE_VINES).pushReaction(PushReaction.POPPED)), 2);

    // ---- the Void Fungus Barrens: Void Mycelium, the Void Mushroom on it, and the huge ones it grows into
    /** End stone grown over, as the other mosses: it drops end stone without Silk Touch. */
    public static final DeferredBlock<Block> VOID_MYCELIUM = withHint(BLOCKS.registerSimpleBlock("void_mycelium",
            p -> p.mapColor(MapColor.TERRACOTTA_BLUE).strength(3.0F, 9.0F).sound(BlockSoundSets.NYLIUM).requiresCorrectToolForDrops()), 1);
    public static final DeferredBlock<com.panda.promisedend.block.VoidMushroomBlock> VOID_MUSHROOM = withHint(BLOCKS.registerBlock("void_mushroom",
            com.panda.promisedend.block.VoidMushroomBlock::new, p -> p.mapColor(MapColor.COLOR_CYAN).noCollision().randomTicks().instabreak()
                    .sound(BlockSoundSets.FUNGUS).lightLevel(s -> 1).pushReaction(PushReaction.POPPED)), 2);
    public static final DeferredBlock<HugeMushroomBlock> VOID_MUSHROOM_BLOCK = withItem(BLOCKS.registerBlock("void_mushroom_block",
            HugeMushroomBlock::new, p -> p.mapColor(MapColor.COLOR_CYAN).strength(0.2F).sound(BlockSoundSets.WOOD).ignitedByLava()));
    public static final DeferredBlock<HugeMushroomBlock> VOID_MUSHROOM_STEM = withItem(BLOCKS.registerBlock("void_mushroom_stem",
            HugeMushroomBlock::new, p -> p.mapColor(MapColor.TERRACOTTA_WHITE).strength(0.2F).sound(BlockSoundSets.WOOD).ignitedByLava()));

    // ---- the Hanging Gardens: Void Berry vines under the islets; the berries are their item, as glow berries are
    public static final DeferredBlock<com.panda.promisedend.block.VoidBerryVineBlock> VOID_BERRY_VINE = BLOCKS.registerBlock("void_berry_vine",
            p -> new com.panda.promisedend.block.VoidBerryVineBlock(ModTags.VOID_BERRY_VINE_ANCHOR, p), p -> p.mapColor(MapColor.COLOR_MAGENTA)
                    .noCollision().randomTicks().instabreak().sound(BlockSoundSets.CAVE_VINES).lightLevel(com.panda.promisedend.block.VoidBerryVineBlock::light)
                    .pushReaction(PushReaction.POPPED));

    // ---- the Void Shrines: an altar that takes offerings for a boon; it can't be broken in survival or carried off
    public static final DeferredBlock<com.panda.promisedend.block.ShrineAltarBlock> SHRINE_ALTAR = withHint(BLOCKS.registerBlock("shrine_altar",
            com.panda.promisedend.block.ShrineAltarBlock::new, p -> p.mapColor(MapColor.COLOR_PURPLE).noLootTable()
                    .strength(-1.0F, 3600000.0F).lightLevel(s -> 7).sound(BlockSoundSets.AMETHYST_BLOCK).pushReaction(PushReaction.IMMOVEABLE)), 2);
    // ---- the Rift Gates: a 3x3 upright frame round a core; found in the Ancients' places, unbreakable in survival
    public static final DeferredBlock<com.panda.promisedend.block.RiftGateBlock> RIFT_GATE = withHint(BLOCKS.registerBlock("rift_gate",
            com.panda.promisedend.block.RiftGateBlock::new, p -> p.mapColor(MapColor.COLOR_PURPLE).noLootTable()
                    .strength(-1.0F, 3600000.0F).lightLevel(s -> s.getValue(com.panda.promisedend.block.RiftGateBlock.LIT) ? 11 : 3)
                    .sound(BlockSoundSets.AMETHYST_BLOCK).pushReaction(PushReaction.IMMOVEABLE)), 2);
    public static final DeferredBlock<Block> RIFT_GATE_FRAME = withHint(BLOCKS.registerSimpleBlock("rift_gate_frame",
            p -> p.mapColor(MapColor.COLOR_PURPLE).noLootTable().strength(-1.0F, 3600000.0F).sound(BlockSoundSets.STONE).pushReaction(PushReaction.IMMOVEABLE)), 1);
    // ---- the Fallen Observatories: a desk of charts, one to each player; as the altar, it stays where it stands
    public static final DeferredBlock<com.panda.promisedend.block.StarChartDeskBlock> STAR_CHART_DESK = withHint(BLOCKS.registerBlock("star_chart_desk",
            com.panda.promisedend.block.StarChartDeskBlock::new, p -> p.mapColor(MapColor.COLOR_PURPLE).noLootTable().noOcclusion()
                    .strength(-1.0F, 3600000.0F).lightLevel(s -> 4).sound(BlockSoundSets.STONE).pushReaction(PushReaction.IMMOVEABLE)), 2);

    private ModBlocks() {}

    /** Every block item, in registration order: the creative tab lists them. */
    public static List<DeferredItem<? extends BlockItem>> items() {
        return Collections.unmodifiableList(ITEMS);
    }

    /** A wall sign's properties: it drops, and is named, as the sign it is the wall form of. */
    private static BlockBehaviour.Properties wallVariant(BlockBehaviour.Properties p, String standing) {
        var key = net.minecraft.resources.ResourceKey.create(net.minecraft.core.registries.Registries.LOOT_TABLE, PromisedEnd.id("blocks/" + standing));
        return p.overrideLootTable(java.util.Optional.of(key)).overrideDescription("block." + PromisedEnd.MODID + "." + standing);
    }

    private static <B extends Block> DeferredBlock<B> withItem(DeferredBlock<B> block) {
        ITEMS.add(ModItems.ITEMS.registerSimpleBlockItem(block));
        return block;
    }

    /** A block with an item of its own kind (a door's, a sign's), named as the block. */
    private static <B extends Block> DeferredBlock<B> withItem(DeferredBlock<B> block, java.util.function.BiFunction<B, net.minecraft.world.item.Item.Properties, ? extends BlockItem> item,
            UnaryOperator<net.minecraft.world.item.Item.Properties> props) {
        ITEMS.add(ModItems.ITEMS.registerItem(block.getId().getPath(), p -> item.apply(block.get(), p), p -> props.apply(p.useBlockDescriptionPrefix())));
        return block;
    }

    /** A block with an item whose tooltip has {@code lines} lines of hints ({@code tooltip.promisedend.<block>.<n>}). */
    private static <B extends Block> DeferredBlock<B> withHint(DeferredBlock<B> block, int lines) {
        String name = block.getId().getPath();
        ITEMS.add(ModItems.ITEMS.registerItem(name, p -> new com.panda.promisedend.item.HintBlockItem(block.get(), p, name, lines), p -> p.useBlockDescriptionPrefix()));
        return block;
    }

    private static DeferredBlock<Block> simple(String name, UnaryOperator<BlockBehaviour.Properties> properties) {
        DeferredBlock<Block> block = BLOCKS.registerSimpleBlock(name, properties);
        ITEMS.add(ModItems.ITEMS.registerSimpleBlockItem(block));
        return block;
    }

    private static StoneSet stoneSet(String name, UnaryOperator<BlockBehaviour.Properties> properties) {
        return stoneSet(name, name, properties);
    }

    /** {@code prefix} names the variants ("voidstone_brick_stairs"), {@code baseName} the full block ("voidstone_bricks"). */
    private static StoneSet stoneSet(String prefix, String baseName, UnaryOperator<BlockBehaviour.Properties> properties) {
        return stoneSet(prefix, simple(baseName, properties), properties);
    }

    /** As above, round a full block registered already, one with a hint. */
    private static StoneSet stoneSet(String prefix, DeferredBlock<Block> base, UnaryOperator<BlockBehaviour.Properties> properties) {
        DeferredBlock<StairBlock> stairs = BLOCKS.registerBlock(prefix + "_stairs", p -> new StairBlock(base.get().defaultBlockState(), p), properties);
        DeferredBlock<SlabBlock> slab = BLOCKS.registerBlock(prefix + "_slab", SlabBlock::new, properties);
        DeferredBlock<WallBlock> wall = BLOCKS.registerBlock(prefix + "_wall", WallBlock::new, p -> properties.apply(p).forceSolidOn());
        for (DeferredBlock<? extends Block> b : List.of(stairs, slab, wall)) ITEMS.add(ModItems.ITEMS.registerSimpleBlockItem(b));
        return new StoneSet(base, stairs, slab, wall);
    }
}
