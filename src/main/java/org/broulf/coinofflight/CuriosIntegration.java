package org.broulf.coinofflight;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import top.theillusivec4.curios.api.CuriosApi;

final class CuriosIntegration {
    private CuriosIntegration() {
    }

    static boolean hasEquippedCoin(ServerPlayer player, Item coin) {
        return CuriosApi.getCuriosInventory(player)
                .map(inventory -> inventory.isEquipped(coin))
                .orElse(false);
    }
}
