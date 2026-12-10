package org.broulf.coinofflight;

import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.GameType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(CoinofFlight.MODID)
public class CoinofFlight {
    public static final String MODID = "coin_of_flight";

    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    private static final DeferredItem<Item> COIN = ITEMS.registerSimpleItem("coin_of_flight");
    private static final AttributeModifier FLIGHT_MODIFIER = new AttributeModifier(
            Identifier.fromNamespaceAndPath(MODID, "coin_of_flight"), 1, AttributeModifier.Operation.ADD_VALUE);

    private final boolean curiosLoaded;

    public CoinofFlight(IEventBus modEventBus) {
        curiosLoaded = ModList.get().isLoaded("curios");
        ITEMS.register(modEventBus);
        modEventBus.addListener(CoinofFlight::addCreativeTabItems);
        NeoForge.EVENT_BUS.addListener(this::updateFlight);
    }

    private static void addCreativeTabItems(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(COIN);
        }
    }

    private void updateFlight(PlayerTickEvent.Pre event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }

        AttributeInstance flight = player.getAttribute(NeoForgeMod.CREATIVE_FLIGHT);
        Item coin = COIN.get();
        if (player.gameMode() == GameType.SURVIVAL && player.isAlive()
                && (player.getInventory().contains(stack -> stack.is(coin))
                || (curiosLoaded && CuriosIntegration.hasEquippedCoin(player, coin)))) {
            flight.addOrUpdateTransientModifier(FLIGHT_MODIFIER);
        } else {
            flight.removeModifier(FLIGHT_MODIFIER);
        }
    }
}
