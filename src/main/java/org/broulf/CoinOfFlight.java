package org.broulf;

import com.mojang.serialization.Codec;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;

public class CoinOfFlight implements ModInitializer {
	public static final String MOD_ID = "coin_of_flight";
	private static final ResourceKey<Item> COIN_KEY = ResourceKey.create(Registries.ITEM,
			Identifier.fromNamespaceAndPath(MOD_ID, "coin_of_flight"));

	public static final Item COIN = Registry.register(BuiltInRegistries.ITEM, COIN_KEY,
			new Item(new Item.Properties().setId(COIN_KEY)));
	public static final AttachmentType<Boolean> GRANTED_FLIGHT = AttachmentRegistry.createPersistent(
			Identifier.fromNamespaceAndPath(MOD_ID, "granted_flight"), Codec.BOOL);

	private static final boolean TRINKETS_LOADED = FabricLoader.getInstance().isModLoaded("trinkets_updated");
	private static final boolean CURIOS_LOADED = FabricLoader.getInstance().isModLoaded("curiosfabric");

	@Override
	public void onInitialize() {
		CreativeModeTabEvents.modifyOutputEvent(
				ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.withDefaultNamespace("tools_and_utilities")))
				.register(output -> output.accept(COIN));
	}

	public static boolean hasFlightCoin(ServerPlayer player) {
		return player.getInventory().contains(stack -> stack.is(COIN))
				|| (TRINKETS_LOADED && TrinketsIntegration.hasEquippedCoin(player))
				|| (CURIOS_LOADED && CuriosIntegration.hasEquippedCoin(player));
	}
}
