package dev.warpersan.create_insights.tooltips.providers.insights;

import com.simibubi.create.content.redstone.diodes.BrassDiodeBlockEntity;
import com.simibubi.create.content.redstone.diodes.PulseRepeaterBlockEntity;
import dev.warpersan.create_insights.CreateInsights;
import dev.warpersan.create_insights.api.TooltipContext;
import dev.warpersan.create_insights.tooltips.builders.HeaderBuilder;
import dev.warpersan.create_insights.tooltips.builders.SectionBuilder;
import dev.warpersan.create_insights.tooltips.builders.TimeBuilder;
import net.minecraft.network.chat.Component;

import java.util.List;

/**
 * Provider responsible to display the time until the next pules for pulse repeaters
 */
public class PulseRepeaterTooltipProvider extends BrassDiodeTooltipProvider
{
	@Override
	protected void onProvide(BrassDiodeBlockEntity blockEntity, TooltipContext context, List<Component> tooltip)
	{
		if (!(blockEntity instanceof PulseRepeaterBlockEntity pulseRepeater))
			return;

		var time = getMaxTime(pulseRepeater);

		if (time == null)
			return;

		var percent = 1 - pulseRepeater.getProgress();

		var section = new SectionBuilder()
				.ofType(HeaderBuilder.HeaderType.TIMING);

		if (percent > 0.0 && percent < 1.0)
		{
			var currentTicks = (int) Math.floor(time * percent);

			var timeBuilder = new TimeBuilder()
					.addScale(TimeBuilder.TimeScale.HOURS)
					.addScale(TimeBuilder.TimeScale.MINUTES)
					.addScale(TimeBuilder.TimeScale.SECONDS)
					.addScale(TimeBuilder.TimeScale.TICKS)
					.forTicks(currentTicks);

			var timeComponent = timeBuilder.component();

			var line = CreateInsights.TEXT_BUILDER.get()
					.label("tooltip.timing.pulse")
					.space()
					.value(timeComponent)
					.component();

			section.line(line);
		} else
		{
			var line = CreateInsights.TEXT_BUILDER.get()
					.label("tooltip.timing.wait")
					.component();

			section.line(line);
		}

		section.addTo(tooltip);
	}
}
