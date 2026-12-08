package dev.warpersan.create_insights;

import com.mojang.logging.LogUtils;
import dev.warpersan.create_insights.events.ServerEvents;
import dev.warpersan.create_insights.events.client.ClientGameEvents;
import dev.warpersan.create_insights.events.client.ClientModEvents;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

@Mod(CreateInsights.MOD_ID)
public class CreateInsights
{
	public static final String MOD_ID = "create_insights";
	public static final Logger LOGGER = LogUtils.getLogger();

	public CreateInsights(IEventBus modEventBus)
	{
		modEventBus.register(ClientModEvents.class);
		modEventBus.register(ServerEvents.class);
		NeoForge.EVENT_BUS.register(ClientGameEvents.class);
	}
}
