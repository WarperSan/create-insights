package dev.warpersan.create_insights;

import dev.warpersan.create_insights.api.registries.TooltipCategoryRegistry;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(value = CreateInsights.MOD_ID, dist = Dist.CLIENT)
public class CreateInsightsClient
{
	public CreateInsightsClient(IEventBus modEventBus)
	{
		TooltipCategoryRegistry.CATEGORIES.register(modEventBus);
	}
}
