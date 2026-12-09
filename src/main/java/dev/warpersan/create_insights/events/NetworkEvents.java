package dev.warpersan.create_insights.events;

import dev.warpersan.create_insights.network.cache.ClientDataCache;
import dev.warpersan.create_insights.network.payloads.RequestDataPayload;
import dev.warpersan.create_insights.network.payloads.ResponseDataPayload;
import dev.warpersan.create_insights.network.cache.ServerDataCache;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

@EventBusSubscriber
public final class NetworkEvents
{
	@SubscribeEvent
	private static void registerPayloads(RegisterPayloadHandlersEvent event)
	{
		var registrar = event.registrar("1");

		registrar.playToServer(
				RequestDataPayload.TYPE,
				RequestDataPayload.CODEC,
				ServerDataCache::handleRequest
		);

		registrar.playToClient(
				ResponseDataPayload.TYPE,
				ResponseDataPayload.CODEC,
				(payload, context) -> ClientDataCache.handleResponse(payload)
		);
	}
}
