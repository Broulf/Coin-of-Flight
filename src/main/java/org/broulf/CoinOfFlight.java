package org.broulf;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public class CoinOfFlight implements ModInitializer {
	public static final String MOD_ID = "coin_of_flight";
	public static final Item COIN = new Item(new Item.Properties());
	private static final boolean CURIOS_LOADED = FabricLoader.getInstance().isModLoaded("curiosfabric");

	@Override
	public void onInitialize() {
		Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(MOD_ID, "coin_of_flight"), COIN);
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
				.register(entries -> entries.accept(COIN));
	}

	public static boolean hasFlightCoin(ServerPlayer player) {
		return player.getInventory().contains(stack -> stack.is(COIN))
				|| (CURIOS_LOADED && CuriosIntegration.hasEquippedCoin(player));
	}
}
