package dev.warpersan.create_insights.tooltips.builders;

import com.simibubi.create.foundation.item.TooltipHelper;
import dev.warpersan.create_insights.CreateInsights;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.MutableComponent;

/**
 * Builder used to convert a percentage into a progress bar
 */
public class ProgressBarBuilder
{
	private int length;
	private double percentage;
	private int precision;

	public ProgressBarBuilder()
	{
	}

	/**
	 * Sets the length of the progress bar
	 */
	public ProgressBarBuilder ofLength(int length)
	{
		if (length <= 0)
			throw new IllegalArgumentException("Length must be at least one.");

		this.length = length;
		return this;
	}

	/**
	 * Sets the percentage of the progress bar
	 */
	public ProgressBarBuilder forPercentage(double percentage)
	{
		if (percentage < 0.0 || percentage > 1.0)
			throw new IllegalArgumentException("Percentage must be between 0 and 1.");

		this.percentage = percentage;
		return this;
	}

	/**
	 * Sets the precision of the progress bar
	 */
	public ProgressBarBuilder withPrecision(int precision)
	{
		if (precision < 0)
			throw new IllegalArgumentException("Precision cannot be less than zero.");

		this.precision = precision;
		return this;
	}

	/**
	 * Gets the progress bar of the given length for the given percentage 
	 */
	private static MutableComponent getProgressBar(int length, double percentage, int precision)
	{
		var bar = TooltipHelper.makeProgressBar(
				length,
				(int) (length * percentage)
		).trim();

		var format = "%3." + precision + "f%%";

		var component = CreateInsights.TEXT_BUILDER.get()
				.text(bar)
				.space()
				.text(format, percentage * 100)
				.component();

		ChatFormatting color;

		if (percentage <= 0.25)
			color = ChatFormatting.DARK_RED;
		else if (percentage <= 0.50)
			color = ChatFormatting.RED;
		else if (percentage <= 0.75)
			color = ChatFormatting.GOLD;
		else if (percentage < 1)
			color = ChatFormatting.GREEN;
		else
			color = ChatFormatting.DARK_GREEN;

		return component.withStyle(color);
	}

	/**
	 * Creates a component with the gathered information
	 */
	public MutableComponent component()
	{
		return getProgressBar(
				this.length,
				this.percentage,
				this.precision
		);
	}
}
