package venomized.mods.extendedsignals.core.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.simibubi.create.compat.trainmap.TrainMapManager;
import com.simibubi.create.compat.trainmap.TrainMapRenderer;
import com.simibubi.create.content.trains.entity.Train;
import com.simibubi.create.content.trains.graph.TrackEdge;
import com.simibubi.create.content.trains.graph.TrackGraph;
import com.simibubi.create.content.trains.graph.TrackNode;
import com.simibubi.create.content.trains.graph.TrackNodeLocation;
import com.simibubi.create.content.trains.signal.TrackEdgePoint;
import com.simibubi.create.foundation.gui.AllGuiTextures;
import it.unimi.dsi.fastutil.objects.ReferenceArrayList;
import net.createmod.catnip.data.Couple;
import net.createmod.catnip.data.Iterate;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import venomized.mods.extendedsignals.core.client.MiscTrainDataClientSync;
import venomized.mods.extendedsignals.core.trains.tracks.points.ITrackEdgePointExtension;
import venomized.mods.extendedsignals.core.trains.tracks.points.ISignal;
import venomized.mods.extendedsignals.core.mixin_interfaces.IEdgePointStorage;
import venomized.mods.extendedsignals.core.signalling.SignalStateNode;
import venomized.mods.extendedsignals.core.util.MathHelp;

import java.util.List;

@Mixin(TrainMapManager.class)
public abstract class MixinTrainMapManager {
    @ModifyReturnValue(method = "listTrainDetails", at = @At("RETURN"))
    private static List<FormattedText> extendedSignals$addListTrainDetails(List<FormattedText> original, @Local(name = "train") Train train) {
        final int blue = 0xD3DEDC;
        final int darkBlue = 0x92A9BD;
        final int bright = 0xFFEFEF;
        final int orange = 0xFFAD60;

        MiscTrainDataClientSync.TrainData trainData = MiscTrainDataClientSync.getTrainData(train.id);


        original.add(Component.literal(" >> %.2f Km/h".formatted(MathHelp.KphFromMs(trainData.speed()))).withColor(darkBlue));
        original.add(
                Component.literal(" >> ")
                        .append(Component.translatable("train_map.extended_signals.train.operating_mode")
                                .append(trainData.signalPolicyMode() == null ? Component.literal("???") : trainData.signalPolicyMode().getTranslatedName())
                        )
                        .withColor(darkBlue)
        );

        return original;
    }

    @Inject(method = "drawPoints", at = @At(value = "INVOKE", target = "Lcom/simibubi/create/content/trains/graph/TrackGraph;getPoints(Lcom/simibubi/create/content/trains/graph/EdgePointType;)Ljava/util/Collection;"))
    private static void extendedSignals$drawAdvancedPoints(GuiGraphics graphics, int mouseX, int mouseY, Object hoveredElement, Rect2i bounds, CallbackInfoReturnable<Object> cir, @Local(name = "graph") TrackGraph graph, @Local(name = "pose") PoseStack pose, @Local(name = "hoveredElement", index = 0, ordinal = 0, argsOnly = true) LocalRef<Object> hElement) {
        IEdgePointStorage.from(graph).listEdgePoints().forEach(edgePoint -> {
            if (edgePoint instanceof ITrackEdgePointExtension) {
                extendedSignals$drawExtendedSignalEdgePoint(graphics, mouseX, mouseY, hoveredElement, bounds, graph, pose, hElement, edgePoint);
            }
        });
    }

    @Unique
    private static void extendedSignals$drawExtendedSignalEdgePoint(GuiGraphics graphics, int mouseX, int mouseY, Object hoveredElement, Rect2i bounds, TrackGraph graph, PoseStack pose, LocalRef<Object> hElement, TrackEdgePoint signal) {
        ITrackEdgePointExtension extendedEdgePoint = (ITrackEdgePointExtension) signal;
        Couple<TrackNodeLocation> edgeLocation = signal.edgeLocation;
        TrackNode node = graph.locateNode(edgeLocation.getFirst());
        TrackNode other = graph.locateNode(edgeLocation.getSecond());
        if (node == null || other == null)
            return;
        if (node.getLocation().dimension != TrainMapRenderer.INSTANCE.trackingDim)
            return;

        TrackEdge edge = graph.getConnection(Couple.create(node, other));
        if (edge == null)
            return;

        double tLength = signal.getLocationOn(edge);
        double t = tLength / edge.getLength();
        Vec3 position = edge.getPosition(graph, t);

        int x = Mth.floor(position.x());
        int y = Mth.floor(position.z());

        if (!bounds.contains(x, y))
            return;

        Vec3 diff = edge.getDirectionAt(tLength)
                .normalize();
        for (boolean side : Iterate.falseAndTrue) {
            if (!extendedEdgePoint.aligned(side))
                continue;
            int rotation = Mth.positiveModulo(Mth.floor(0.5
                            + (Math.atan2(diff.z, diff.x) * Mth.RAD_TO_DEG + 90 + (!side ? 180 : 0)) / 45),
                    8);

            AllGuiTextures sprite = AllGuiTextures.TRAINMAP_STATION_ORTHO;
            AllGuiTextures highlightSprite = AllGuiTextures.TRAINMAP_STATION_ORTHO_HIGHLIGHT;
            if (rotation % 2 != 0) {
                sprite = AllGuiTextures.TRAINMAP_STATION_DIAGO;
                highlightSprite = AllGuiTextures.TRAINMAP_STATION_DIAGO_HIGHLIGHT;
            }

            boolean highlight = hoveredElement == null && Math.max(Math.abs(mouseX - x), Math.abs(mouseY - y)) < 3;

            pose.pushPose();
            pose.translate(x - 2, y - 2, 5);

            pose.translate(sprite.getWidth() / 2.0, sprite.getHeight() / 2.0, 0);
            pose.mulPose(Axis.ZP.rotationDegrees(90 * (rotation / 2)));
            pose.translate(-sprite.getWidth() / 2.0, -sprite.getHeight() / 2.0, 0);

            sprite.render(graphics, 0, 0);
            sprite.render(graphics, 0, 0);

            if (highlight) {
                pose.translate(0, 0, 5);
                highlightSprite.render(graphics, -1, -1);
                hElement.set(signal);
            }
            pose.popPose();
        }
    }

    @Inject(method = "renderAndPick", at = @At(value = "RETURN"), cancellable = true)
    private static void extendedSignals$additionalRenderAndPick(GuiGraphics graphics, int mouseX, int mouseY, boolean linearFiltering, Rect2i bounds, CallbackInfoReturnable<List<FormattedText>> cir, @Local(name = "hoveredElement") Object hoveredElement) {
        List<FormattedText> texts = new ReferenceArrayList<>();
        List<FormattedText> original = cir.getReturnValue() == null ? List.of() : cir.getReturnValue();
        if (hoveredElement instanceof ITrackEdgePointExtension point) {
            extendedSignals$commonExtendedPointDetails(texts, point);
            if (point instanceof ISignal signal)
                extendedSignals$listSignalDetails(texts, signal);
            else {
                texts.addAll(original);
            }
        }

        if (!texts.isEmpty())
            cir.setReturnValue(texts);
    }

    @Unique
    private static void extendedSignals$listSignalDetails(final List<FormattedText> text, ISignal signal) {
        // text.add(Component.translatable("train_map.extended_signals.signal.id", ((TrackEdgePoint) signal).getId().toString()));
        for (boolean side : Iterate.falseAndTrue) {
            text.add(Component.literal("-".repeat(10)));
            SignalStateNode state = signal.currentSignalState(side);
            extendedSignals$populateSignalDetails(text, signal, state, side, 0);
            if (Screen.hasShiftDown()) {
                text.add(Component.translatable("train_map.extended_signals.signal.distance_next",
                        state.getDistanceToNextSignal() == -1 ? "N/A" : "%.2f".formatted(state.getDistanceToNextSignal())));

                if (state.getNextState() != null)
                    extendedSignals$populateSignalDetails(text, signal, state.getNextState(), side, 1);
            }
        }
    }

    @Unique
    private static void extendedSignals$populateSignalDetails(final List<FormattedText> text, ISignal signalNode, SignalStateNode state, boolean side, int depth) {
        text.add(Component.literal("    ".repeat(depth)).append(signalNode.signalLabel(side).isBlank()
                        ? Component.translatable("train_map.extended_signals.signal.label.blank")
                        : Component.literal(signalNode.signalLabel(side)).withStyle(ChatFormatting.BOLD)
                )
        );
        text.add(Component.literal("    ".repeat(depth)).append(
                        Component.translatable(
                                "train_map.extended_signals.signal.is_main",
                                signalNode.isMainSignal(side) ?
                                        Component.translatable("train_map.extended_signals.signal.is_main.true").getString() : Component.translatable("train_map.extended_signals.signal.is_main.false").getString())
                )
        );
        text.add(Component.literal("    ".repeat(depth)).append(
                        Component.translatable(
                                "train_map.extended_signals.signal.signalling_mode",
                                signalNode.isBlockSignalMode(side) ?
                                        Component.translatable("train_map.extended_signals.signal.signalling_mode.block").getString() : Component.translatable("train_map.extended_signals.signal.signalling_mode.interlocked").getString())
                )
        );
        if (!signalNode.isMainSignal(side)) {
            return;
        }
        text.add(Component.literal("    ".repeat(depth)).append(Component.translatable("train_map.extended_signals.signal.direction", side ? "Positive " : "Negative")));
        text.add(Component.literal("    ".repeat(depth)).append(Component.translatable("train_map.extended_signals.signal.state", state.isStop() ? "Stop" : "Proceed")));
        if (state.isJourneyPermitted()) {
            text.add(Component.literal("    ".repeat(depth))
                    .append(Component.translatable(
                            "train_map.extended_signals.signal.max_speed",
                            state.getMaxProceedSpeed() == Double.MAX_VALUE ? "Any" : "%.2f".formatted(state.getMaxProceedSpeed())
                    ))
            );
        }
    }

    @Unique
    private static void extendedSignals$commonExtendedPointDetails(final List<FormattedText> text, ITrackEdgePointExtension point) {
        text.add(point.getName().copy().withStyle(ChatFormatting.BOLD));
        text.add(Component.literal(((TrackEdgePoint) point).getId().toString()).withStyle(ChatFormatting.GRAY));
        text.addAll(point.getDescription(Screen.hasShiftDown()));
    }
}
