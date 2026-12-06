package dev.warpersan.create_insights.tooltips.providers.insights;

import com.simibubi.create.content.fluids.pump.PumpBlockEntity;
import dev.warpersan.create_insights.api.TooltipContext;
import dev.warpersan.create_insights.tooltips.builders.HeaderBuilder;
import dev.warpersan.create_insights.tooltips.builders.InsightsBuilder;
import dev.warpersan.create_insights.tooltips.builders.TextBuilder;
import dev.warpersan.create_insights.tooltips.builders.UnitBuilder;
import dev.warpersan.create_insights.tooltips.providers.InsightsTooltipProvider;
import net.minecraft.ChatFormatting;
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

		var header = new HeaderBuilder()
				.ofType(HeaderBuilder.HeaderType.USAGE)
				.component();

		tooltip.add(header);

		var text = new TextBuilder()
				.indent()
				.translate("tooltip.usage.pump")
				.space()
				.number(maximumRate)
				.space()
				.divider()
				.space()
				.unit(UnitBuilder.UnitType.SECONDS)
				.component();
		
		tooltip.add(text);

		var builder = new InsightsBuilder();

		builder.translate("tooltip.usage.pump");
		builder.space();
		builder.add(maximumRate.component());
		builder.space();
		builder.divider();
		builder.space();
		builder.add(UnitBuilder.getUnitComponent(UnitBuilder.UnitType.SECONDS));
		builder.style(ChatFormatting.DARK_GRAY);
		builder.indentInto(tooltip);
	}
}
