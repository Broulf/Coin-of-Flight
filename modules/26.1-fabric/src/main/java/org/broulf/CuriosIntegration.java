package org.broulf;

import java.lang.reflect.Method;
import java.util.Optional;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import org.slf4j.LoggerFactory;

final class CuriosIntegration {
	private static final String API_PACKAGE = "dev.arakiel.curiosfabric.api.";
	private static Api api = findApi();

	private CuriosIntegration() {
	}

	// Curios Fabric's published 1.21.1 jar targets obfuscated Minecraft. Resolve
	// these methods only when a Curios Fabric build is present at runtime.
	private static Api findApi() {
		try {
			return new Api(
					Class.forName(API_PACKAGE + "CuriosApi").getMethod("getCuriosInventory", LivingEntity.class),
					Class.forName(API_PACKAGE + "type.capability.ICuriosItemHandler")
							.getMethod("findFirstCurio", Item.class));
		} catch (ReflectiveOperationException | LinkageError exception) {
			logIncompatibleApi(exception);
			return null;
		}
	}

	static boolean hasEquippedCoin(ServerPlayer player) {
		Api methods = api;
		if (methods == null) {
			return false;
		}

		try {
			Optional<?> inventory = (Optional<?>) methods.getInventory().invoke(null, player);
			return inventory.isPresent()
					&& ((Optional<?>) methods.findCoin().invoke(inventory.get(), CoinOfFlight.COIN)).isPresent();
		} catch (ReflectiveOperationException | LinkageError exception) {
			api = null;
			logIncompatibleApi(exception);
			return false;
		}
	}

	private static void logIncompatibleApi(Throwable exception) {
		LoggerFactory.getLogger(CoinOfFlight.MOD_ID).warn("Could not use the Curios Fabric API", exception);
	}

	private record Api(Method getInventory, Method findCoin) {
	}
}
