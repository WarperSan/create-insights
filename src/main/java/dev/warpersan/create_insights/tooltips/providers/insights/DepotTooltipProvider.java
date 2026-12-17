package dev.warpersan.create_insights.tooltips.providers.insights;

import com.simibubi.create.content.logistics.depot.DepotBehaviour;
import com.simibubi.create.content.logistics.depot.DepotBlockEntity;
import dev.warpersan.create_insights.api.data.WorldContext;
import dev.warpersan.create_insights.api.data.ItemStackBag;
import dev.warpersan.create_insights.tooltips.builders.InsightsBuilder;
import dev.warpersan.create_insights.tooltips.providers.InsightsTooltipProvider;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

import java.util.List;

/**
 * Provider responsible to add tooltips to {@link DepotBlockEntity}
 */
public class DepotTooltipProvider extends InsightsTooltipProvider
{
	@Override
	protected void onProvide(WorldContext context, List<Component> tooltip)
	{
		var depot = context.getBlockEntity(DepotBlockEntity.class);

		if (depot == null)
			return;

		var behavior = depot.getBehaviour(DepotBehaviour.TYPE);

		if (behavior == null)
			return;

		var bag = new ItemStackBag();

		bag.addAll(behavior.itemHandler);

		if (bag.isEmpty())
			return;

		new InsightsBuilder()
				.translate("tooltip.depot.contents")
				.addTo(tooltip);

		for (var stack : bag.stacks())
		{
			var nameComponent = new InsightsBuilder()
					.translatable(stack.getDescriptionId())
					.style(ChatFormatting.GRAY)
					.component();

			var countComponent = new InsightsBuilder()
					.text("x")
					.text(String.valueOf(stack.getCount()))
					.style(ChatFormatting.GREEN)
					.component();

			new InsightsBuilder()
					.add(nameComponent)
					.space()
					.add(countComponent)
					.addTo(tooltip);
		}
	}
}
