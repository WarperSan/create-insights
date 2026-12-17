package dev.warpersan.create_insights.tooltips.providers.insights;

import com.simibubi.create.content.processing.burner.BlazeBurnerBlock;
import com.simibubi.create.content.processing.burner.BlazeBurnerBlockEntity;
import dev.warpersan.create_insights.api.data.WorldContext;
import dev.warpersan.create_insights.network.ServerField;
import dev.warpersan.create_insights.network.cache.ClientDataCache;
import dev.warpersan.create_insights.tooltips.builders.InsightsBuilder;
import dev.warpersan.create_insights.tooltips.builders.TimeBuilder;
import dev.warpersan.create_insights.tooltips.providers.InsightsTooltipProvider;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

import java.util.List;

/**
 * Provider responsible to display the heat remaining of the given blaze burner
 */
public class BlazeBurnerTooltipProvider extends InsightsTooltipProvider
{
	@Override
	protected void onProvide(WorldContext context, List<Component> tooltip)
	{
		var blazeBurner = context.getBlockEntity(BlazeBurnerBlockEntity.class);

		if (blazeBurner == null)
			return;

		if (blazeBurner.stockKeeper)
			return;

		var remainingBurnTime = ClientDataCache.getOrRequest(
				blazeBurner,
				ServerField.BLAZE_BURNER_REMAINING_BURN_TIME
		);

		if (remainingBurnTime == null)
			return;

		var time = Integer.parseInt(remainingBurnTime);
		var fuelType = blazeBurner.getActiveFuel();
		var isCreative = blazeBurner.isCreative();
		var heatLevel = blazeBurner.getHeatLevelFromBlock();

		new InsightsBuilder()
				.translate("tooltip.blaze.heating")
				.addTo(tooltip);

		var fuelTypeDisplay = getFuelTypeDisplay(
				fuelType,
				heatLevel,
				isCreative
		);
		var timeDisplay = getTimeDisplay(time, isCreative);

		new InsightsBuilder()
				.translate("tooltip.blaze.stage")
				.space()
				.add(fuelTypeDisplay)
				.style(ChatFormatting.GRAY)
				.addTo(tooltip);

		new InsightsBuilder()
				.translate("tooltip.blaze.time.remaining")
				.space()
				.add(timeDisplay)
				.style(ChatFormatting.GRAY)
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
						langKey = "tooltip.blaze.stage.high";
					else if (heatLevel == BlazeBurnerBlock.HeatLevel.KINDLED)
						langKey = "tooltip.blaze.stage.medium";
					else
						langKey = "tooltip.blaze.stage.low";

					textColor = ChatFormatting.DARK_PURPLE;
				} else
				{
					langKey = "tooltip.blaze.stage.low";
					textColor = ChatFormatting.DARK_GRAY;
				}
			}
			case NORMAL ->
			{
				langKey = "tooltip.blaze.stage.medium";
				textColor = ChatFormatting.DARK_RED;
			}
			case SPECIAL ->
			{
				langKey = "tooltip.blaze.stage.high";
				textColor = ChatFormatting.DARK_AQUA;
			}
		}

		return new InsightsBuilder()
				.translate(langKey)
				.style(textColor)
				.component();
	}

	/**
	 * Creates a component for the given time in ticks
	 */
	private static Component getTimeDisplay(int ticks, boolean isCreative)
	{
		MutableComponent component;

		if (!isCreative)
		{
			var timeBuilder = TimeBuilder.forTicks(
					ticks,
					TimeBuilder.TimeScale.MINUTES,
					TimeBuilder.TimeScale.SECONDS
			);

			component = timeBuilder.component();
		} else
		{
			//noinspection UnnecessaryUnicodeEscape
			component = Component.literal("\u221E");
		}

		return component.withStyle(ChatFormatting.AQUA);
	}
}
