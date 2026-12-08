package org.broulf.mixin;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.level.GameType;
import org.broulf.CoinOfFlight;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
abstract class ServerPlayerMixin {
	@Unique
	private boolean coinOfFlight$grantedFlight;

	@Inject(method = "tick", at = @At("HEAD"))
	private void coinOfFlight$updateFlight(CallbackInfo ci) {
		ServerPlayer player = (ServerPlayer) (Object) this;
		if (player.gameMode.getGameModeForPlayer() != GameType.SURVIVAL) {
			// Vanilla sets flight abilities on game mode changes.
			coinOfFlight$grantedFlight = false;
			return;
		}

		Abilities abilities = player.getAbilities();
		if (CoinOfFlight.hasFlightCoin(player)) {
			if (!abilities.mayfly) {
				abilities.mayfly = true;
				coinOfFlight$grantedFlight = true;
				player.onUpdateAbilities();
			}
		} else if (coinOfFlight$grantedFlight) {
			coinOfFlight$grantedFlight = false;
			if (abilities.mayfly || abilities.flying) {
				abilities.mayfly = false;
				abilities.flying = false;
				player.onUpdateAbilities();
			}
		}
	}
}
