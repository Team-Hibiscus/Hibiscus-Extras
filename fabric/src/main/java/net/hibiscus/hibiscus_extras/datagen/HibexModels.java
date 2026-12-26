package net.hibiscus.hibiscus_extras.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.hibiscus.hibiscus_extras.block.HibexRotatableBlock;
import net.hibiscus.hibiscus_extras.registration.HibexBlocks;
import net.hibiscus.hibiscus_extras.registration.sets.BlockSet;
import net.hibiscus.hibiscus_extras.util.NSBlockItemHolder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.data.models.model.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;


import java.util.Optional;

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
    private static ModelTemplate block(String parent, String variant, TextureSlot... requiredTextureKeys) {
        return new ModelTemplate(Optional.of(ResourceLocation.fromNamespaceAndPath(MOD_ID, "block/" + parent)), Optional.of(variant), requiredTextureKeys);
    }


    private static final ModelTemplate LARGE_LANTERN = block("template_large_lantern",TextureSlot.TOP,TextureSlot.SIDE,TextureSlot.BOTTOM);

    private static TextureMapping largeLantern(Block block){
        return (new TextureMapping()).put(TextureSlot.SIDE, getId(block)).put(TextureSlot.BOTTOM, getId(block).withSuffix("_bottom")).put(TextureSlot.TOP, getId(block).withSuffix("_top"));
    }
    public TextureMapping orientableBlockAllSame(Block block) {
        return (new TextureMapping()).put(TextureSlot.SIDE, getId(block)).put(TextureSlot.FRONT, getId(block)).put(TextureSlot.TOP, getId(block));
    }

    public static final TexturedModel.Provider TEMPLATE_LARGE_LANTERN = createDefault(HibexModels::largeLantern, LARGE_LANTERN);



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
            if (bs.hasSlab(v)) createSlab(bs.getBase(v).get(), bs.getSlab(v).get(), blockModelGenerators);
            if (bs.hasStairs(v)) createStairs(bs.getBase(v).get(), bs.getStairs(v).get(), blockModelGenerators);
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
