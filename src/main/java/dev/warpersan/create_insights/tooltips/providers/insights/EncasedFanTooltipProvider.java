package dev.warpersan.create_insights.tooltips.providers.insights;

import com.simibubi.create.content.kinetics.fan.EncasedFanBlockEntity;
import dev.warpersan.create_insights.CreateInsights;
import dev.warpersan.create_insights.api.TooltipContext;
import dev.warpersan.create_insights.tooltips.builders.HeaderBuilder;
import dev.warpersan.create_insights.tooltips.builders.SectionBuilder;
import dev.warpersan.create_insights.tooltips.providers.InsightsTooltipProvider;
import net.minecraft.network.chat.Component;

import java.util.List;

/**
 * Provider responsible to display how far the fans push
 */
public class EncasedFanTooltipProvider extends InsightsTooltipProvider
{
	@Override
	protected void onProvide(TooltipContext context, List<Component> tooltip)
	{
		var encasedFan = context.getBlockEntity(EncasedFanBlockEntity.class);

		if (encasedFan == null)
			return;

		var maxDistance = encasedFan.airCurrent.maxDistance;

		var line = CreateInsights.TEXT_BUILDER.get()
				.label("tooltip.usage.push")
				.space()
				.value(maxDistance)
				.space()
				.label("tooltip.usage.push.unit")
				.component();

		new SectionBuilder()
				.ofType(HeaderBuilder.HeaderType.USAGE)
				.line(line)
				.addTo(tooltip);
	}
}
