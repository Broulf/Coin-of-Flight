package org.broulf;

import eu.pb4.trinkets.api.TrinketAttachment;
import eu.pb4.trinkets.api.TrinketsApi;
import net.minecraft.server.level.ServerPlayer;

final class TrinketsIntegration {
	private TrinketsIntegration() {
	}

	static boolean hasEquippedCoin(ServerPlayer player) {
		TrinketAttachment inventory = TrinketsApi.getAttachment(player);
		return inventory != null && inventory.isEquipped(CoinOfFlight.COIN, true);
	}
}
