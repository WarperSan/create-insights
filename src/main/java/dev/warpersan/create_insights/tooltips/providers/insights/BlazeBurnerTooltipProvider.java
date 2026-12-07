package dev.warpersan.create_insights.tooltips.providers.insights;

import com.simibubi.create.content.processing.burner.BlazeBurnerBlock;
import com.simibubi.create.content.processing.burner.BlazeBurnerBlockEntity;
import dev.warpersan.create_insights.CreateInsights;
import dev.warpersan.create_insights.api.TooltipContext;
import dev.warpersan.create_insights.network.ClientDataCache;
import dev.warpersan.create_insights.tooltips.builders.HeaderBuilder;
import dev.warpersan.create_insights.tooltips.builders.SectionBuilder;
import dev.warpersan.create_insights.tooltips.builders.TimeBuilder;
import dev.warpersan.create_insights.tooltips.providers.InsightsTooltipProvider;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

import java.util.List;

/**
 * Provider responsible to display the heat remaining of the given blaze burner
 */
public class BlazeBurnerTooltipProvider extends InsightsTooltipProvider
{
	@Override
	protected void onProvide(TooltipContext context, List<Component> tooltip)
	{
		var blazeBurner = context.getBlockEntity(BlazeBurnerBlockEntity.class);

		if (blazeBurner == null)
			return;

		if (blazeBurner.stockKeeper)
			return;

		var remainingBurnTime = ClientDataCache.getOrRequest(
				blazeBurner,
				BlazeBurnerBlockEntity.class,
				"remainingBurnTime"
		);

		if (remainingBurnTime == null)
			return;

		var time = Integer.parseInt(remainingBurnTime);
		var fuelType = blazeBurner.getActiveFuel();
		var isCreative = blazeBurner.isCreative();
		var heatLevel = blazeBurner.getHeatLevelFromBlock();

		var fuelTypeDisplay = getFuelTypeDisplay(
				fuelType,
				heatLevel,
				isCreative
		);
		var timeDisplay = getTimeDisplay(time, isCreative);

		var line = CreateInsights.TEXT_BUILDER.get()
				.append(fuelTypeDisplay)
				.space()
				.value(timeDisplay)
				.component();

		new SectionBuilder()
				.ofType(HeaderBuilder.HeaderType.HEATING)
				.line(line)
				.addTo(tooltip);
	}

	/**
	 * Creates a component for the given fuel type
	 */
	private static Component getFuelTypeDisplay(
			BlazeBurnerBlockEntity.FuelType fuelType,
			BlazeBurnerBlock.HeatLevel heatLevel,
			boolean isCreative
	)
	{
		var langKey = "";

		var textColor = ChatFormatting.RESET;

		switch (fuelType)
		{
			case NONE ->
			{
				if (isCreative)
				{
					if (heatLevel == BlazeBurnerBlock.HeatLevel.SEETHING)
						langKey = "tooltip.heating.high";
					else if (heatLevel == BlazeBurnerBlock.HeatLevel.KINDLED)
						langKey = "tooltip.heating.medium";
					else
						langKey = "tooltip.heating.low";

					textColor = ChatFormatting.DARK_PURPLE;
				} else
				{
					langKey = "tooltip.heating.low";
					textColor = ChatFormatting.DARK_GRAY;
				}
			}
			case NORMAL ->
			{
				langKey = "tooltip.heating.medium";
				textColor = ChatFormatting.DARK_RED;
			}
			case SPECIAL ->
			{
				langKey = "tooltip.heating.high";
				textColor = ChatFormatting.DARK_AQUA;
			}
		}

		return CreateInsights.TEXT_BUILDER.get()
				.translate(langKey)
				.component()
				.withStyle(textColor);
	}

	/**
	 * Creates a component for the given time in ticks
	 */
	private static Component getTimeDisplay(int ticks, boolean isCreative)
	{
		if (isCreative)
		{
			//noinspection UnnecessaryUnicodeEscape
			var component = Component.literal("\u221E");

			return CreateInsights.TEXT_BUILDER.get().value(component).component();
		}

		var timeBuilder = new TimeBuilder()
				.addScale(TimeBuilder.TimeScale.HOURS)
				.addScale(TimeBuilder.TimeScale.MINUTES)
				.addScale(TimeBuilder.TimeScale.SECONDS)
				.forTicks(ticks);

		return timeBuilder.component();
	}
}
