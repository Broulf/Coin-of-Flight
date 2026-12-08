package org.broulf;

import dev.arakiel.curiosfabric.api.CuriosApi;
import net.minecraft.server.level.ServerPlayer;

final class CuriosIntegration {
	private CuriosIntegration() {
	}

	static boolean hasEquippedCoin(ServerPlayer player) {
		return CuriosApi.getCuriosInventory(player)
				.flatMap(inventory -> inventory.findFirstCurio(CoinOfFlight.COIN))
				.isPresent();
	}
}
