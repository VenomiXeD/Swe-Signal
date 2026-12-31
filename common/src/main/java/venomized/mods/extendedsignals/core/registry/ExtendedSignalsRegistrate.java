package venomized.mods.extendedsignals.core.registry;

import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.builders.BlockBuilder;
import com.tterrag.registrate.builders.BlockEntityBuilder;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import com.tterrag.registrate.providers.RegistrateItemModelProvider;
import com.tterrag.registrate.util.nullness.*;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import venomized.mods.extendedsignals.core.ExtendedSignals;
import venomized.mods.extendedsignals.core.block.BlockSignal;
import venomized.mods.extendedsignals.core.block.IBlockWithBlockEntityType;
import venomized.mods.extendedsignals.core.block.entity.BlockEntitySignal;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.RendererGeneric;
import venomized.mods.extendedsignals.core.client.blockentityrenderer.RendererSignal;
import venomized.mods.extendedsignals.core.signalling.ISignalAspect;

import java.util.Optional;

@Slf4j
public class ExtendedSignalsRegistrate extends Registrate {

    public ExtendedSignalsRegistrate(String modid) {
        super(modid);
    }

    /**
     * Auto-hooks listeners
     *
     * @param    modId
     * @return
     */

    // Copied from Registrate create method, with the type being replaced
    public static ExtendedSignalsRegistrate create(String modId) {
        var ret = new ExtendedSignalsRegistrate(modId);
        Optional<IEventBus> modEventBus = ModList.get().getModContainerById(modId).map(ModContainer::getEventBus);
        modEventBus.ifPresentOrElse(ret::registerEventListeners, () -> {
            String message = "# [ExtendedSignalsRegistrate] Failed to register eventListeners for mod " + modId + ", This should be reported to this mod's dev #";
            StringBuilder hashtags = new StringBuilder().append("#".repeat(message.length()));
            ExtendedSignals.LOGGER.fatal(hashtags.toString());
            ExtendedSignals.LOGGER.fatal(message);
            ExtendedSignals.LOGGER.fatal(hashtags.toString());
        });
        return ret;
    }

    public <B extends Block & IBlockWithBlockEntityType<E>, E extends BlockEntity> BlockBlockEntityCoBuilder<B, E, ExtendedSignalsRegistrate> plainBlockWithEntity(
            String name,
            NonNullFunction<BlockBehaviour.Properties, B> blockFactory,
            BlockEntityBuilder.BlockEntityFactory<E> blockEntityFactory
    ) {

        BlockEntityBuilder<E, ExtendedSignalsRegistrate> blockEntityBuilder = blockEntity(this, name, blockEntityFactory);
        BlockBuilder<B, ExtendedSignalsRegistrate> blockBuilder = block(this, name, blockFactory)
                .properties(p -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK));
        blockEntityBuilder.validBlock(blockBuilder.asSupplier());
        blockBuilder.onRegisterAfter(blockEntityBuilder.getRegistryKey(), b -> b.setBlockEntityType(blockEntityBuilder.getEntry()));

        return new BlockBlockEntityCoBuilder<>(blockBuilder, blockEntityBuilder);
    }

    public <B extends Block & IBlockWithBlockEntityType<E>, E extends BlockEntity> BlockBlockEntityCoBuilder<B, E, ExtendedSignalsRegistrate> blockWithEntity(
            String nation,
            String assetType,
            String name,
            NonNullFunction<BlockBehaviour.Properties, B> blockFactory,
            BlockEntityBuilder.BlockEntityFactory<E> blockEntityFactory,
            boolean autoBuildItem
    ) {
        nation = nation.isBlank() ? "global" : nation;
        assetType = assetType.isBlank() ? "generic" : assetType;

        BlockEntityBuilder<E, ExtendedSignalsRegistrate> blockEntityBuilder = blockEntity(this, name, blockEntityFactory);
        BlockBuilder<B, ExtendedSignalsRegistrate> blockBuilder = block(this, "%s.%s".formatted(nation, name), blockFactory)
                .properties(p -> BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK))
                .blockstate(customBlockModelProvider(assetType, nation, name));
        if (autoBuildItem) {
            blockBuilder.item()
                    .model(itemSpriteTexture(assetType, nation, name, true))
                    .build();
        }
        blockEntityBuilder.validBlock(blockBuilder.asSupplier());
        blockBuilder.onRegisterAfter(blockEntityBuilder.getRegistryKey(), b -> b.setBlockEntityType(blockEntityBuilder.getEntry()));

        return new BlockBlockEntityCoBuilder<>(blockBuilder, blockEntityBuilder);
    }

    public <B extends Block & IBlockWithBlockEntityType<E>, E extends BlockEntity> BlockBlockEntityCoBuilder<B, E, ExtendedSignalsRegistrate> blockWithEntity(
            String nation,
            String assetType,
            String name,
            NonNullFunction<BlockBehaviour.Properties, B> blockFactory,
            BlockEntityBuilder.BlockEntityFactory<E> blockEntityFactory
    ) {
        return blockWithEntityWithDefaultRenderer(nation, assetType, name, blockFactory, blockEntityFactory);
    }

    public <B extends Block & IBlockWithBlockEntityType<E>, E extends BlockEntity> BlockBlockEntityCoBuilder<B, E, ExtendedSignalsRegistrate> blockWithEntity(
            String name,
            NonNullFunction<BlockBehaviour.Properties, B> blockFactory,
            BlockEntityBuilder.BlockEntityFactory<E> blockEntityFactory
    ) {
        return blockWithEntity("global", "generic", name, blockFactory, blockEntityFactory);
    }

    public <B extends Block & IBlockWithBlockEntityType<E>, E extends BlockEntity> BlockBlockEntityCoBuilder<B, E, ExtendedSignalsRegistrate> blockWithEntity(
            String name,
            NonNullFunction<BlockBehaviour.Properties, B> blockFactory,
            BlockEntityBuilder.BlockEntityFactory<E> blockEntityFactory,
            boolean autoBuildItem
    ) {
        return blockWithEntity("global", "generic", name, blockFactory, blockEntityFactory, autoBuildItem);
    }


    public <R extends BlockEntityRenderer<E>, B extends Block & IBlockWithBlockEntityType<E>, E extends BlockEntity> BlockBlockEntityCoBuilder<B, E, ExtendedSignalsRegistrate> blockWithEntity(
            String nation,
            String assetType,
            String name,
            NonNullFunction<BlockBehaviour.Properties, B> blockFactory,
            BlockEntityBuilder.BlockEntityFactory<E> blockEntityFactory,
            NonNullSupplier<NonNullFunction<Context, R>> renderer
    ) {
        return blockWithEntity(nation, assetType, name, blockFactory, blockEntityFactory)
                .actOnRight(e ->
                        e.renderer(() -> ctx -> renderer.get().apply(ctx))
                );
    }

    public <B extends Block & IBlockWithBlockEntityType<E>, E extends BlockEntity> BlockBlockEntityCoBuilder<B, E, ExtendedSignalsRegistrate> blockWithEntityWithDefaultRenderer(
            String nation,
            String assetType,
            String name,
            NonNullFunction<BlockBehaviour.Properties, B> blockFactory,
            BlockEntityBuilder.BlockEntityFactory<E> blockEntityFactory
    ) {

        BlockBlockEntityCoBuilder<B, E, ExtendedSignalsRegistrate> builder = blockWithEntity(nation, assetType, name, blockFactory, blockEntityFactory, true);
        builder.actOnRight(be -> be.renderer(() -> RendererGeneric::new));
        return builder;
    }

    public <E extends BlockEntitySignal<S>, S extends ISignalAspect, R extends BlockEntityRenderer<E>> BlockBlockEntityCoBuilder<BlockSignal<E>, E, ExtendedSignalsRegistrate> blockSignal(
            String nation,
            String assetType,
            String name,
            BlockEntityBuilder.BlockEntityFactory<E> blockEntityFactory) {
        return blockSignal(
                nation, assetType, name, blockEntityFactory, () -> RendererSignal::new
        );
    }

    public <E extends BlockEntitySignal<S>, S extends ISignalAspect, R extends BlockEntityRenderer<E>> BlockBlockEntityCoBuilder<BlockSignal<E>, E, ExtendedSignalsRegistrate> blockSignal(
            String nation,
            String assetType,
            String name,
            BlockEntityBuilder.BlockEntityFactory<E> blockEntityFactory,
            NonNullSupplier<NonNullFunction<Context, R>> renderer) {
        return this.blockWithEntity(
                nation, assetType, name, BlockSignal::new, blockEntityFactory, renderer
        );
    }

    public <T extends net.minecraft.world.level.block.Block> NonNullBiConsumer<DataGenContext<net.minecraft.world.level.block.Block, T>, RegistrateBlockstateProvider> customBlockModelProvider(final String assetType, final String nation, final String name) {
        return (blockTDataGenContext, registrateBlockstateProvider) -> {
            String path = "block/%s/%s/%s".formatted(assetType, nation, name.replace(".", "/"));
            ResourceLocation loc = registrateBlockstateProvider.modLoc(path);

            if (!registrateBlockstateProvider.models().existingFileHelper.exists(
                    loc, PackType.CLIENT_RESOURCES, ".json", "models")) {
                log.error("Missing model file at {} for {}", loc, path);
                return;
            }

            registrateBlockstateProvider.getVariantBuilder(blockTDataGenContext.get())
                    .forAllStates(blockState -> new ConfiguredModel[]{ConfiguredModel.builder()
                            .modelFile(registrateBlockstateProvider.models().getExistingFile(loc))
                            .buildLast()});
            //}
        };
    }

    public NonNullBiConsumer<DataGenContext<Item, BlockItem>, RegistrateItemModelProvider> itemSpriteTexture(String assetType, String nation, String name, boolean plainTexture) {
        return (ctx, prov) -> {
            if (prov.existingFileHelper.exists(
                    prov.modLoc("item/" + "%s.%s".formatted(nation, name)), PackType.CLIENT_RESOURCES, ".json",
                    "models"
            )) {
                // Custom definition already provided, skip
                return;
            }

            // PLACEMENT: <root>/textures/item/signals/<nation>/<signalblockname>.png
            String path = "item/" + assetType + "/" + "%s/%s".formatted(nation, name.replace(".", "/"));
            ResourceLocation loc = prov.modLoc(path);
            ExtendedSignals.LOGGER.info("Looking for item texture: {}", loc);
            if (prov.existingFileHelper.exists(loc, PackType.CLIENT_RESOURCES, ".png", "textures")) {
                prov.handheld(ctx::get, loc);
                return;
            }
            ExtendedSignals.LOGGER.info("Not found");
            prov.cubeAll(ctx.getName(), prov.mcLoc("block/iron_block"));
        };
    }

    public <I extends BlockItem> NonNullBiConsumer<DataGenContext<Item, I>, RegistrateItemModelProvider> itemMaybeBlockModel() {
        return (ctx, prov) -> {
            try {
                prov.simpleBlockItem(ctx.get().getBlock());
            } catch (IllegalStateException e) {
                log.error("Not found");
            }
        };
    }
}
