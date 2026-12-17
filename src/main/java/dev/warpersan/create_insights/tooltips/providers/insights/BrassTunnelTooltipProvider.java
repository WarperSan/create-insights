package dev.warpersan.create_insights.tooltips.providers.insights;

import com.simibubi.create.content.logistics.tunnel.BrassTunnelBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollOptionBehaviour;
import dev.warpersan.create_insights.api.data.WorldContext;
import dev.warpersan.create_insights.tooltips.builders.InsightsBuilder;
import dev.warpersan.create_insights.tooltips.providers.InsightsTooltipProvider;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

import java.util.List;

/**
 * Provider responsible to display the distribution method on the given brass tunnels
 */
public class BrassTunnelTooltipProvider extends InsightsTooltipProvider
{
	@Override
	protected void onProvide(WorldContext context, List<Component> tooltip)
	{
		var tunnel = context.getBlockEntity(BrassTunnelBlockEntity.class);

		if (tunnel == null)
			return;

		if (!tunnel.hasDistributionBehaviour())
			return;

		var scrollValueBehaviour = tunnel.getBehaviour(ScrollOptionBehaviour.TYPE);

		if (scrollValueBehaviour == null)
			return;

		if (!(scrollValueBehaviour instanceof ScrollOptionBehaviour<?> scrollOptionBehavior))
			return;

		var rawValue = scrollOptionBehavior.get();

		if (!(rawValue instanceof BrassTunnelBlockEntity.SelectionMode value))
			return;

		// Add space after BrassTunnelBlockEntity
		if (!tooltip.isEmpty())
			tooltip.add(CommonComponents.EMPTY);

		var modeComponent = new InsightsBuilder()
				.translatable(value.getTranslationKey())
				.style(ChatFormatting.GOLD)
				.component();

		new InsightsBuilder()
				.translate("tooltip.tunnel.settings")
				.addTo(tooltip);

		new InsightsBuilder()
				.translate("tooltip.tunnel.mode")
				.space()
				.add(modeComponent)
				.style(ChatFormatting.GRAY)
				.addTo(tooltip);
	}
}
