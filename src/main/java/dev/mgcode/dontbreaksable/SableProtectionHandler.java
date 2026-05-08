package dev.mgcode.dontbreaksable;

import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.SubLevel;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

public final class SableProtectionHandler {
    private static final String ACTION_DENIED_BREAK = "message.dontbreaksable.break_denied";
    private static final String ACTION_DENIED_PLACE = "message.dontbreaksable.place_denied";
    private static final String ACTION_DENIED_INTERACT = "message.dontbreaksable.interact_denied";

    @SubscribeEvent
    public void onRightClickBlock(final PlayerInteractEvent.RightClickBlock event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }

        if (isExempt(player)) {
            return;
        }

        if (isOnSubLevel(player.level(), event.getPos())) {
            if (!DontBreakSableConfig.COMMON.allowInteracting()) {
                player.displayClientMessage(Component.translatable(ACTION_DENIED_INTERACT).withStyle(ChatFormatting.RED), true);
                event.setCanceled(true);
            }
        }
    }

    @SubscribeEvent
    public void onLeftClickBlock(final PlayerInteractEvent.LeftClickBlock event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }

        if (isExempt(player)) {
            return;
        }

        if (isOnSubLevel(player.level(), event.getPos())) {
            BlockState state = player.level().getBlockState(event.getPos());
            if (!canBreakBlock(state)) {
                player.displayClientMessage(Component.translatable(ACTION_DENIED_BREAK).withStyle(ChatFormatting.RED), true);
                event.setCanceled(true);
            }
        }
    }

    @SubscribeEvent
    public void onBreakBlock(final BlockEvent.BreakEvent event) {
        if (!(event.getPlayer() instanceof ServerPlayer player)) {
            return;
        }

        if (isExempt(player)) {
            return;
        }

        if (isOnSubLevel(player.level(), event.getPos())) {
            if (!canBreakBlock(event.getState())) {
                player.displayClientMessage(Component.translatable(ACTION_DENIED_BREAK).withStyle(ChatFormatting.RED), true);
                event.setCanceled(true);
            }
        }
    }

    @SubscribeEvent
    public void onPlaceBlock(final BlockEvent.EntityPlaceEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }

        if (isExempt(player)) {
            return;
        }

        if (isOnSubLevel(player.level(), event.getPos())) {
            if (!DontBreakSableConfig.COMMON.allowPlacing()) {
                player.displayClientMessage(Component.translatable(ACTION_DENIED_PLACE).withStyle(ChatFormatting.RED), true);
                event.setCanceled(true);
            }
        }
    }

    private boolean canBreakBlock(BlockState state) {
        if (DontBreakSableConfig.COMMON.allowBreaking()) {
            return true;
        }
        ResourceLocation registryName = BuiltInRegistries.BLOCK.getKey(state.getBlock());
        if (registryName == null) return false;
        return DontBreakSableConfig.COMMON.breakWhitelist().contains(registryName.toString());
    }

    private boolean isOnSubLevel(final Level level, final BlockPos physicalBlockPos) {
        final SubLevel subLevel = Sable.HELPER.getContaining(level, physicalBlockPos);
        return subLevel != null;
    }

    private boolean isExempt(ServerPlayer player) {
        return player.isCreative() && player.hasPermissions(2);
    }
}
