package org.broulf.coin_of_flight;

import net.minecraft.server.level.ServerPlayer;
import top.theillusivec4.curios.api.CuriosApi;

final class CuriosIntegration {
    private CuriosIntegration() {
    }

    static boolean hasEquippedCoin(ServerPlayer player) {
        return CuriosApi.getCuriosInventory(player)
                .flatMap(inventory -> inventory.findFirstCurio(stack -> stack.is(Coin_of_flight.COIN_OF_FLIGHT.get())))
                .isPresent();
    }
}
