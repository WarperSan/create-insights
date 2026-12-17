package dev.warpersan.create_insights.tooltips.providers.insights;

import com.simibubi.create.content.redstone.diodes.BrassDiodeBlockEntity;
import com.simibubi.create.content.redstone.diodes.PulseRepeaterBlockEntity;
import dev.warpersan.create_insights.api.data.WorldContext;
import dev.warpersan.create_insights.tooltips.builders.InsightsBuilder;
import dev.warpersan.create_insights.tooltips.builders.TimeBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

import java.util.List;

/**
 * Provider responsible to display the time until the next pules for pulse repeaters
 */
public class PulseRepeaterTooltipProvider extends BrassDiodeTooltipProvider
{
	@Override
	protected void onProvide(BrassDiodeBlockEntity blockEntity, WorldContext context, List<Component> tooltip)
	{
		if (!(blockEntity instanceof PulseRepeaterBlockEntity pulseRepeater))
			return;

		var maxTime = getMaxTime(pulseRepeater);

		if (maxTime == null)
			return;

		var percent = 1 - pulseRepeater.getProgress();

		new InsightsBuilder()
				.translate("tooltip.repeater.information")
				.addTo(tooltip);

		Component timeComponent;

		if (percent <= 0.0 || percent >= 1.0)
		{
			timeComponent = new InsightsBuilder()
					.translate("tooltip.repeater.wait")
					.component();
		} else
			timeComponent = getTimeDisplay(maxTime, percent);

		var time = new InsightsBuilder()
				.add(timeComponent)
				.style(ChatFormatting.DARK_GRAY)
				.component();

		new InsightsBuilder()
				.translate("tooltip.repeater.pulse")
				.space()
				.add(time)
				.style(ChatFormatting.GRAY)
				.addTo(tooltip);
	}

	/**
	 * Creates a component for the given time in ticks
	 */
	private static Component getTimeDisplay(int ticks, float progress)
	{
		var currentTicks = (int) Math.floor(ticks * progress);

		var timeBuilder = TimeBuilder.forTicks(
				currentTicks,
				TimeBuilder.TimeScale.MINUTES,
				TimeBuilder.TimeScale.SECONDS,
				TimeBuilder.TimeScale.TICKS
		);

		var time = timeBuilder.component()
				.withStyle(ChatFormatting.AQUA);

		return new InsightsBuilder()
				.translate("tooltip.repeater.next")
				.space()
				.add(time)
				.component();
	}
}
