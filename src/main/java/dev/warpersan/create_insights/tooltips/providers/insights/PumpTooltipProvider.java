package dev.warpersan.create_insights.tooltips.providers.insights;

import com.simibubi.create.content.fluids.pump.PumpBlockEntity;
import dev.warpersan.create_insights.api.WorldContext;
import dev.warpersan.create_insights.tooltips.builders.InsightsBuilder;
import dev.warpersan.create_insights.tooltips.builders.UnitBuilder;
import dev.warpersan.create_insights.tooltips.providers.InsightsTooltipProvider;
import net.minecraft.ChatFormatting;
import net.minecraft.SharedConstants;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

import java.util.List;

/**
 * Provider responsible to display the maximum transfer rate for pumps
 */
public class PumpTooltipProvider extends InsightsTooltipProvider
{
	@Override
	protected void onProvide(WorldContext context, List<Component> tooltip)
	{
		var pump = context.getBlockEntity(PumpBlockEntity.class);

		if (pump == null)
			return;

		// Add space after KineticBlockEntity
		tooltip.add(CommonComponents.EMPTY);

		var speed = Math.abs(pump.getSpeed());
		var rate = Math.floor(speed * 0.5 * SharedConstants.TICKS_PER_SECOND);

		var rateComponent = new UnitBuilder()
				.ofUnit(UnitBuilder.UnitType.MILLIBUCKETS)
				.forValue(rate)
				.component()
				.withStyle(ChatFormatting.BLUE);

		new InsightsBuilder()
				.translate("tooltip.pump.flow")
				.addTo(tooltip);

		new InsightsBuilder()
				.translate("tooltip.pump.rate")
				.space()
				.add(rateComponent)
				.text(ChatFormatting.GRAY, "/")
				.add(UnitBuilder.getUnitComponent(UnitBuilder.UnitType.SECONDS).withStyle(ChatFormatting.DARK_GRAY))
				.style(ChatFormatting.GRAY)
				.addTo(tooltip);
	}
}
