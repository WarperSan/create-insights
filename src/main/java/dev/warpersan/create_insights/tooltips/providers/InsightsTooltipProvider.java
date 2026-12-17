package dev.warpersan.create_insights.tooltips.providers;

import dev.warpersan.create_insights.api.data.WorldContext;
import dev.warpersan.create_insights.api.interfaces.ITooltipProvider;
import net.createmod.catnip.lang.LangBuilder;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Class that handles insights related things for other providers
 */
public abstract class InsightsTooltipProvider implements ITooltipProvider
{
	@Override
	public List<Component> provide(WorldContext context)
	{
		// Skip if not wearing goggles
		if (!context.isWearingGoggles())
			return List.of();

		var childTooltip = new ArrayList<Component>();

		onProvide(context, childTooltip);

		var tooltip = new ArrayList<Component>();

		for (var component : childTooltip)
		{
			if (component == CommonComponents.EMPTY)
			{
				tooltip.add(component);
				continue;
			}

			new LangBuilder("")
					.add(component)
					.forGoggles(tooltip);
		}

		return tooltip;
	}

	protected abstract void onProvide(WorldContext context, List<Component> tooltip);
}
