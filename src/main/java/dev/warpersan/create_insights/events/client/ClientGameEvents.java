package dev.warpersan.create_insights.events.client;

import dev.warpersan.create_insights.network.cache.ClientDataCache;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;

/**
 * Events ran on the client side related to the game
 */
@EventBusSubscriber(value = Dist.CLIENT)
public final class ClientGameEvents
{
	@SubscribeEvent
	private static void onLeave(ClientPlayerNetworkEvent.LoggingOut event)
	{
		var player = event.getPlayer();

		if (player == null)
			return;

		if (!player.isLocalPlayer())
			return;

		ClientDataCache.clear();
	}
}

