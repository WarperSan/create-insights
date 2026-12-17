package dev.warpersan.create_insights.tooltips.providers.insights;

import com.simibubi.create.content.logistics.packagerLink.PackagerLinkBlockEntity;
import dev.warpersan.create_insights.api.data.WorldContext;
import dev.warpersan.create_insights.tooltips.builders.InsightsBuilder;
import dev.warpersan.create_insights.tooltips.builders.UUIDBuilder;
import dev.warpersan.create_insights.tooltips.providers.InsightsTooltipProvider;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

import java.util.List;

/**
 * Provides tooltips for {@link PackagerLinkBlockEntity}
 */
public final class StockLinkTooltipProvider extends InsightsTooltipProvider
{
	@Override
	protected void onProvide(WorldContext context, List<Component> tooltip)
	{
		var stockLink = context.getBlockEntity(PackagerLinkBlockEntity.class);

		if (stockLink == null)
			return;

		var idComponent = UUIDBuilder.human(stockLink.behaviour.freqId)
				.component()
				.withStyle(ChatFormatting.GOLD);

		new InsightsBuilder()
				.translate("tooltip.link.settings")
				.addTo(tooltip);

		new InsightsBuilder()
				.translate("tooltip.link.network")
				.space()
				.add(idComponent)
				.style(ChatFormatting.GRAY)
				.addTo(tooltip);
	}
}
