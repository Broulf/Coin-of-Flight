package org.broulf.mixin;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.level.GameType;
import org.broulf.CoinOfFlight;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
abstract class ServerPlayerMixin {
	@Inject(method = "tick", at = @At("HEAD"))
	private void coinOfFlight$updateFlight(CallbackInfo ci) {
		ServerPlayer player = (ServerPlayer) (Object) this;
		if (player.gameMode() != GameType.SURVIVAL) {
			// Vanilla sets flight abilities on game mode changes.
			player.removeAttached(CoinOfFlight.GRANTED_FLIGHT);
			return;
		}

		Abilities abilities = player.getAbilities();
		if (CoinOfFlight.hasFlightCoin(player)) {
			if (!abilities.mayfly) {
				abilities.mayfly = true;
				player.setAttached(CoinOfFlight.GRANTED_FLIGHT, true);
				player.onUpdateAbilities();
			}
		} else if (player.hasAttached(CoinOfFlight.GRANTED_FLIGHT)) {
			player.removeAttached(CoinOfFlight.GRANTED_FLIGHT);
			if (abilities.mayfly || abilities.flying) {
				abilities.mayfly = false;
				abilities.flying = false;
				player.onUpdateAbilities();
			}
		}
	}
}
