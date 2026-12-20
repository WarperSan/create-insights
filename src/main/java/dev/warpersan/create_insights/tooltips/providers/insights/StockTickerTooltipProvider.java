package dev.warpersan.create_insights.tooltips.providers.insights;

import com.simibubi.create.content.logistics.stockTicker.StockTickerBlockEntity;
import dev.warpersan.create_insights.api.data.WorldContext;
import dev.warpersan.create_insights.tooltips.builders.InsightsBuilder;
import dev.warpersan.create_insights.tooltips.builders.UUIDBuilder;
import dev.warpersan.create_insights.tooltips.providers.InsightsTooltipProvider;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

import java.util.List;

/**
 * Provides tooltips for {@link StockTickerBlockEntity}
 */
public final class StockTickerTooltipProvider extends InsightsTooltipProvider
{
	@Override
	protected void onProvide(WorldContext context, List<Component> tooltip)
	{
		var stockTicker = context.getBlockEntity(StockTickerBlockEntity.class);

		if (stockTicker == null)
			return;

		var idComponent = UUIDBuilder.human(stockTicker.behaviour.freqId)
				.component()
				.withStyle(ChatFormatting.GOLD);

		new InsightsBuilder()
				.translate("tooltip.ticker.settings")
				.addTo(tooltip);

		new InsightsBuilder()
				.translate("tooltip.ticker.network")
				.space()
				.add(idComponent)
				.style(ChatFormatting.GRAY)
				.addTo(tooltip);
	}
}
