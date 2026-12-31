package net.hibiscus.hibiscus_extras.datagen;

import com.mojang.datafixers.util.Function12;
import com.mojang.datafixers.util.Function4;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.hibiscus.hibiscus_extras.HibiscusExtras;
import net.hibiscus.hibiscus_extras.block.HibexRotatableBlock;
import net.hibiscus.hibiscus_extras.registration.HibexBlocks;
import net.hibiscus.hibiscus_extras.registration.sets.BlockSet;
import net.hibiscus.hibiscus_extras.util.NSBlockItemHolder;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.blockstates.*;
import net.minecraft.data.models.model.*;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.block.state.properties.StairsShape;
import org.w3c.dom.Text;


import java.util.Optional;
import java.util.function.BiFunction;

import static net.hibiscus.hibiscus_extras.HibiscusExtras.MOD_ID;
import static net.hibiscus.hibiscus_extras.datagensets.BlockstateModels.*;
import static net.minecraft.data.models.BlockModelGenerators.createSimpleBlock;
import static net.minecraft.data.models.model.TexturedModel.createDefault;

public class HibexModels extends FabricModelProvider {
    public HibexModels(FabricDataOutput output) {
        super(output);
    }

    public static ResourceLocation getId(Block block) {
        ResourceLocation identifier = BuiltInRegistries.BLOCK.getKey(block);
        return identifier.withPrefix("block/");
    }
    private static ModelTemplate block(String parent, TextureSlot... requiredTextureKeys) {
        return new ModelTemplate(Optional.of(ResourceLocation.fromNamespaceAndPath(MOD_ID, "block/" + parent)), Optional.empty(), requiredTextureKeys);
    }


    private static final ModelTemplate LARGE_LANTERN = block("template_large_lantern",TextureSlot.TOP,TextureSlot.SIDE,TextureSlot.BOTTOM);

    private static TextureMapping largeLantern(Block block){
        return new TextureMapping().put(TextureSlot.SIDE, getId(block)).put(TextureSlot.BOTTOM, getId(block).withSuffix("_bottom")).put(TextureSlot.TOP, getId(block).withSuffix("_top"));
    }
    public TextureMapping orientableBlockAllSame(Block block) {
        return new TextureMapping().put(TextureSlot.SIDE, getId(block)).put(TextureSlot.FRONT, getId(block)).put(TextureSlot.TOP, getId(block));
    }

    public static final TexturedModel.Provider TEMPLATE_LARGE_LANTERN = createDefault(HibexModels::largeLantern, LARGE_LANTERN);



    private void createRotatableSlab(String blockName, Block slab, BlockModelGenerators blockStateModelGenerator){

        TextureMapping textures = new TextureMapping()
                .put(TextureSlot.BOTTOM, HibiscusExtras.id("block/"+blockName))
                .put(TextureSlot.TOP, HibiscusExtras.id("block/"+blockName))
                .put(TextureSlot.SIDE, HibiscusExtras.id("block/"+blockName));

        ResourceLocation bottomModelId = ModelTemplates.SLAB_BOTTOM.create(slab, textures, blockStateModelGenerator.modelOutput);
        ResourceLocation topModelId = ModelTemplates.SLAB_TOP.create(slab, textures, blockStateModelGenerator.modelOutput);
        ResourceLocation doubleModelId = ModelTemplates.CUBE_BOTTOM_TOP.createWithSuffix(slab,"_double", textures, blockStateModelGenerator.modelOutput);

        BiFunction<ResourceLocation, VariantProperties.Rotation, Variant> createVariant = (modelId, yRot) -> Variant.variant().with(VariantProperties.MODEL, modelId).with(VariantProperties.Y_ROT, yRot);

        PropertyDispatch variantMap = PropertyDispatch.properties(BlockStateProperties.SLAB_TYPE, BlockStateProperties.HORIZONTAL_FACING)
                .select(SlabType.BOTTOM, Direction.NORTH, createVariant.apply(bottomModelId, VariantProperties.Rotation.R0))
                .select(SlabType.BOTTOM, Direction.EAST, createVariant.apply(bottomModelId, VariantProperties.Rotation.R90))
                .select(SlabType.BOTTOM, Direction.SOUTH, createVariant.apply(bottomModelId, VariantProperties.Rotation.R180))
                .select(SlabType.BOTTOM, Direction.WEST, createVariant.apply(bottomModelId, VariantProperties.Rotation.R270))

                .select(SlabType.TOP, Direction.NORTH, createVariant.apply(topModelId, VariantProperties.Rotation.R0))
                .select(SlabType.TOP, Direction.EAST, createVariant.apply(topModelId, VariantProperties.Rotation.R90))
                .select(SlabType.TOP, Direction.SOUTH, createVariant.apply(topModelId, VariantProperties.Rotation.R180))
                .select(SlabType.TOP, Direction.WEST, createVariant.apply(topModelId, VariantProperties.Rotation.R270))

                .select(SlabType.DOUBLE, Direction.NORTH, createVariant.apply(doubleModelId, VariantProperties.Rotation.R0))
                .select(SlabType.DOUBLE, Direction.EAST, createVariant.apply(doubleModelId, VariantProperties.Rotation.R90))
                .select(SlabType.DOUBLE, Direction.SOUTH, createVariant.apply(doubleModelId, VariantProperties.Rotation.R180))
                .select(SlabType.DOUBLE, Direction.WEST, createVariant.apply(doubleModelId, VariantProperties.Rotation.R270));
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(slab).with(variantMap));
        blockStateModelGenerator.delegateItemModel(slab, bottomModelId);
    }

    private void createRotatableStairs(Block block, Block stairs, BlockModelGenerators blockStateModelGenerator){
        TexturedModel texturedModel = TexturedModel.CUBE.get(block);
        ResourceLocation resourceLocation = ModelTemplates.STAIRS_INNER.create(stairs, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        ResourceLocation resourceLocation2 = ModelTemplates.STAIRS_STRAIGHT.create(stairs, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        ResourceLocation resourceLocation3 = ModelTemplates.STAIRS_OUTER.create(stairs, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        Function4<Block, ResourceLocation, ResourceLocation , ResourceLocation, BlockStateGenerator> rotStair = (stairsBlock, innerModelLocation,  straightModelLocation,  outerModelLocation) -> MultiVariantGenerator.multiVariant(stairsBlock).with(PropertyDispatch.properties(BlockStateProperties.HORIZONTAL_FACING, BlockStateProperties.HALF, BlockStateProperties.STAIRS_SHAPE)
                .select(Direction.EAST, Half.BOTTOM, StairsShape.STRAIGHT, Variant.variant().with(VariantProperties.MODEL, straightModelLocation))
                .select(Direction.WEST, Half.BOTTOM, StairsShape.STRAIGHT, Variant.variant().with(VariantProperties.MODEL, straightModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, Half.BOTTOM, StairsShape.STRAIGHT, Variant.variant().with(VariantProperties.MODEL, straightModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, Half.BOTTOM, StairsShape.STRAIGHT, Variant.variant().with(VariantProperties.MODEL, straightModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.EAST, Half.BOTTOM, StairsShape.OUTER_RIGHT, Variant.variant().with(VariantProperties.MODEL, outerModelLocation))
                .select(Direction.WEST, Half.BOTTOM, StairsShape.OUTER_RIGHT, Variant.variant().with(VariantProperties.MODEL, outerModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, Half.BOTTOM, StairsShape.OUTER_RIGHT, Variant.variant().with(VariantProperties.MODEL, outerModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, Half.BOTTOM, StairsShape.OUTER_RIGHT, Variant.variant().with(VariantProperties.MODEL, outerModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.EAST, Half.BOTTOM, StairsShape.OUTER_LEFT, Variant.variant().with(VariantProperties.MODEL, outerModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, Half.BOTTOM, StairsShape.OUTER_LEFT, Variant.variant().with(VariantProperties.MODEL, outerModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.SOUTH, Half.BOTTOM, StairsShape.OUTER_LEFT, Variant.variant().with(VariantProperties.MODEL, outerModelLocation))
                .select(Direction.NORTH, Half.BOTTOM, StairsShape.OUTER_LEFT, Variant.variant().with(VariantProperties.MODEL, outerModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, Half.BOTTOM, StairsShape.INNER_RIGHT, Variant.variant().with(VariantProperties.MODEL, innerModelLocation))
                .select(Direction.WEST, Half.BOTTOM, StairsShape.INNER_RIGHT, Variant.variant().with(VariantProperties.MODEL, innerModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, Half.BOTTOM, StairsShape.INNER_RIGHT, Variant.variant().with(VariantProperties.MODEL, innerModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, Half.BOTTOM, StairsShape.INNER_RIGHT, Variant.variant().with(VariantProperties.MODEL, innerModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.EAST, Half.BOTTOM, StairsShape.INNER_LEFT, Variant.variant().with(VariantProperties.MODEL, innerModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.WEST, Half.BOTTOM, StairsShape.INNER_LEFT, Variant.variant().with(VariantProperties.MODEL, innerModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.SOUTH, Half.BOTTOM, StairsShape.INNER_LEFT, Variant.variant().with(VariantProperties.MODEL, innerModelLocation))
                .select(Direction.NORTH, Half.BOTTOM, StairsShape.INNER_LEFT, Variant.variant().with(VariantProperties.MODEL, innerModelLocation).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))

                .select(Direction.EAST, Half.TOP, StairsShape.STRAIGHT, Variant.variant().with(VariantProperties.MODEL, straightModelLocation).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180))
                .select(Direction.WEST, Half.TOP, StairsShape.STRAIGHT, Variant.variant().with(VariantProperties.MODEL, straightModelLocation).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, Half.TOP, StairsShape.STRAIGHT, Variant.variant().with(VariantProperties.MODEL, straightModelLocation).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, Half.TOP, StairsShape.STRAIGHT, Variant.variant().with(VariantProperties.MODEL, straightModelLocation).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.EAST, Half.TOP, StairsShape.OUTER_RIGHT, Variant.variant().with(VariantProperties.MODEL, outerModelLocation).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, Half.TOP, StairsShape.OUTER_RIGHT, Variant.variant().with(VariantProperties.MODEL, outerModelLocation).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.SOUTH, Half.TOP, StairsShape.OUTER_RIGHT, Variant.variant().with(VariantProperties.MODEL, outerModelLocation).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.NORTH, Half.TOP, StairsShape.OUTER_RIGHT, Variant.variant().with(VariantProperties.MODEL, outerModelLocation).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, Half.TOP, StairsShape.OUTER_LEFT, Variant.variant().with(VariantProperties.MODEL, outerModelLocation).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180))
                .select(Direction.WEST, Half.TOP, StairsShape.OUTER_LEFT, Variant.variant().with(VariantProperties.MODEL, outerModelLocation).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, Half.TOP, StairsShape.OUTER_LEFT, Variant.variant().with(VariantProperties.MODEL, outerModelLocation).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, Half.TOP, StairsShape.OUTER_LEFT, Variant.variant().with(VariantProperties.MODEL, outerModelLocation).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.EAST, Half.TOP, StairsShape.INNER_RIGHT, Variant.variant().with(VariantProperties.MODEL, innerModelLocation).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.WEST, Half.TOP, StairsShape.INNER_RIGHT, Variant.variant().with(VariantProperties.MODEL, innerModelLocation).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                .select(Direction.SOUTH, Half.TOP, StairsShape.INNER_RIGHT, Variant.variant().with(VariantProperties.MODEL, innerModelLocation).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.NORTH, Half.TOP, StairsShape.INNER_RIGHT, Variant.variant().with(VariantProperties.MODEL, innerModelLocation).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180))
                .select(Direction.EAST, Half.TOP, StairsShape.INNER_LEFT, Variant.variant().with(VariantProperties.MODEL, innerModelLocation).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180))
                .select(Direction.WEST, Half.TOP, StairsShape.INNER_LEFT, Variant.variant().with(VariantProperties.MODEL, innerModelLocation).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                .select(Direction.SOUTH, Half.TOP, StairsShape.INNER_LEFT, Variant.variant().with(VariantProperties.MODEL, innerModelLocation).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                .select(Direction.NORTH, Half.TOP, StairsShape.INNER_LEFT, Variant.variant().with(VariantProperties.MODEL, innerModelLocation).with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270)));

        blockStateModelGenerator.blockStateOutput.accept(rotStair.apply(stairs, resourceLocation, resourceLocation2, resourceLocation3));
        blockStateModelGenerator.delegateItemModel(stairs, resourceLocation2);
    }

    private void createSlab(Block block, Block slab, BlockModelGenerators blockStateModelGenerator) {
        ResourceLocation resourceLocation = ModelLocationUtils.getModelLocation(block);
        TexturedModel texturedModel = TexturedModel.CUBE.get(block);
        ResourceLocation resourceLocation2 = ModelTemplates.SLAB_BOTTOM.create(slab, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        ResourceLocation resourceLocation3 = ModelTemplates.SLAB_TOP.create(slab, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createSlab(slab, resourceLocation2, resourceLocation3, resourceLocation));
    }

    private void createStairs(Block block, Block stairs, BlockModelGenerators blockStateModelGenerator) {
        TexturedModel texturedModel = TexturedModel.CUBE.get(block);
        ResourceLocation resourceLocation = ModelTemplates.STAIRS_INNER.create(stairs, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        ResourceLocation resourceLocation2 = ModelTemplates.STAIRS_STRAIGHT.create(stairs, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        ResourceLocation resourceLocation3 = ModelTemplates.STAIRS_OUTER.create(stairs, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createStairs(stairs, resourceLocation, resourceLocation2, resourceLocation3));
        blockStateModelGenerator.delegateItemModel(stairs, resourceLocation2);
    }
    private void createWall(Block block, Block wallBlock, BlockModelGenerators blockStateModelGenerator) {
        TexturedModel texturedModel = TexturedModel.CUBE.get(block);
        ResourceLocation identifier = ModelTemplates.WALL_POST.create(wallBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        ResourceLocation identifier2 = ModelTemplates.WALL_LOW_SIDE.create(wallBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        ResourceLocation identifier3 = ModelTemplates.WALL_TALL_SIDE.create(wallBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createWall(wallBlock, identifier, identifier2, identifier3));
        ResourceLocation identifier4 = ModelTemplates.WALL_INVENTORY.create(wallBlock, texturedModel.getMapping(), blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.delegateItemModel(wallBlock, identifier4);
    }

    private void generateDerivedBlocks(BlockSet bs, BlockModelGenerators blockModelGenerators){
        for(BlockSet.Variant v : bs.getVariants()) {
            if (bs.hasSlab(v)) {
                if(bs.isRotatableBase()) createRotatableSlab(bs.getNameWithS(), bs.getSlab(v).get(), blockModelGenerators);
                else createSlab(bs.getBase(v).get(), bs.getSlab(v).get(), blockModelGenerators);
            }
            if (bs.hasStairs(v)) {
                if(bs.isRotatableBase()) createRotatableStairs(bs.getBase().get(), bs.getStairs(v).get(), blockModelGenerators);
                else createStairs(bs.getBase(v).get(), bs.getStairs(v).get(), blockModelGenerators);
            }
            if (bs.hasWall(v)) createWall(bs.getBase(v).get(), bs.getWall(v).get(), blockModelGenerators);
        }
    }

    public final void registerLargeLantern(Block lantern, BlockModelGenerators blockStateModelGenerator) {
        ResourceLocation identifier = TEMPLATE_LARGE_LANTERN.create(lantern, blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.createSimpleFlatItemModel(lantern.asItem());
        blockStateModelGenerator.blockStateOutput.accept(createSimpleBlock(lantern, identifier));
    }


    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        for(BlockSet blockSet : DERIVED) {
            generateDerivedBlocks(blockSet, blockModelGenerators);
        }

        for(NSBlockItemHolder<?> block : SIMPLE_CUBES){
            blockModelGenerators.createTrivialCube(block.get());
        }

        for(NSBlockItemHolder<?> block : ROTATABLE_CUBES){
            blockModelGenerators.createHorizontallyRotatedBlock(block.get(), createDefault(this::orientableBlockAllSame, ModelTemplates.CUBE_ORIENTABLE));
        }

        for(NSBlockItemHolder<?> block : SIMPLE_COLUMNS){
            blockModelGenerators.createRotatedPillarWithHorizontalVariant(block.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);
        }

        registerLargeLantern(HibexBlocks.LARGE_LANTERN.get(), blockModelGenerators);
        registerLargeLantern(HibexBlocks.LARGE_SOUL_LANTERN.get(), blockModelGenerators);
    }


    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {

    }
}
