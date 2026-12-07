package dev.warpersan.create_insights.tooltips.providers.insights;

import com.simibubi.create.content.redstone.diodes.BrassDiodeBlockEntity;
import com.simibubi.create.content.redstone.diodes.PulseTimerBlockEntity;
import dev.warpersan.create_insights.CreateInsights;
import dev.warpersan.create_insights.api.TooltipContext;
import dev.warpersan.create_insights.tooltips.builders.HeaderBuilder;
import dev.warpersan.create_insights.tooltips.builders.SectionBuilder;
import dev.warpersan.create_insights.tooltips.builders.TimeBuilder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.DiodeBlock;

import java.util.List;

/**
 * Provider responsible to display the time until the next pules for pulse timers
 */
public class PulseTimerTooltipProvider extends BrassDiodeTooltipProvider
{
	@Override
	protected void onProvide(BrassDiodeBlockEntity blockEntity, TooltipContext context, List<Component> tooltip)
	{
		if (!(blockEntity instanceof PulseTimerBlockEntity pulseTimer))
			return;

		var time = getMaxTime(pulseTimer);

		if (time == null)
			return;

		var percent = 1 - pulseTimer.getProgress();

		var section = new SectionBuilder()
				.ofType(HeaderBuilder.HeaderType.TIMING);

		if (pulseTimer.getBlockState().getValue(DiodeBlock.POWERED))
		{
			var line = CreateInsights.TEXT_BUILDER.get()
					.label("tooltip.timing.disabled")
					.component();

			section.line(line);
		} else
		{
			var currentTicks = (int) Math.floor(time * percent);

			var timeComponent = new TimeBuilder()
					.addScale(TimeBuilder.TimeScale.HOURS)
					.addScale(TimeBuilder.TimeScale.MINUTES)
					.addScale(TimeBuilder.TimeScale.SECONDS)
					.addScale(TimeBuilder.TimeScale.TICKS)
					.forTicks(currentTicks)
					.component();

			var line = CreateInsights.TEXT_BUILDER.get()
					.label("tooltip.timing.pulse")
					.space()
					.value(timeComponent)
					.component();

			section.line(line);
		}

		section.addTo(tooltip);
	}
}
