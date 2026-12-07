package dev.warpersan.create_insights.tooltips.providers.insights;

import com.simibubi.create.content.fluids.pump.PumpBlockEntity;
import dev.warpersan.create_insights.CreateInsights;
import dev.warpersan.create_insights.api.TooltipContext;
import dev.warpersan.create_insights.tooltips.builders.HeaderBuilder;
import dev.warpersan.create_insights.tooltips.builders.SectionBuilder;
import dev.warpersan.create_insights.tooltips.builders.UnitBuilder;
import dev.warpersan.create_insights.tooltips.providers.InsightsTooltipProvider;
import net.minecraft.SharedConstants;
import net.minecraft.network.chat.Component;

import java.util.List;

/**
 * Provider responsible to display the maximum transfer rate for pumps
 */
public class PumpTooltipProvider extends InsightsTooltipProvider
{
	@Override
	protected void onProvide(TooltipContext context, List<Component> tooltip)
	{
		var pump = context.getBlockEntity(PumpBlockEntity.class);

		if (pump == null)
			return;

		var speed = Math.abs(pump.getSpeed());
		var rate = Math.floor(speed * 0.5 * SharedConstants.TICKS_PER_SECOND);

		var maximumRate = new UnitBuilder()
				.ofUnit(UnitBuilder.UnitType.MILLIBUCKETS)
				.forValue(rate);

		var line = CreateInsights.TEXT_BUILDER.get()
				.label("tooltip.usage.pump")
				.space()
				.value(maximumRate)
				.per(UnitBuilder.UnitType.SECONDS)
				.component();

		new SectionBuilder()
				.ofType(HeaderBuilder.HeaderType.USAGE)
				.line(line)
				.addTo(tooltip);
	}
}
