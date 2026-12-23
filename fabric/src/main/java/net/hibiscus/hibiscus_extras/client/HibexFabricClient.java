package net.hibiscus.hibiscus_extras.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.hibiscus.hibiscus_extras.platform.FabricRegistryHelper;
import net.hibiscus.hibiscus_extras.util.NSBlockHolder;
import net.minecraft.client.renderer.RenderType;

public class HibexFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        for (NSBlockHolder<?> block : FabricRegistryHelper.CUTOUTS) {
            BlockRenderLayerMap.INSTANCE.putBlock(block.get(), RenderType.cutout());
        }
    }
}
