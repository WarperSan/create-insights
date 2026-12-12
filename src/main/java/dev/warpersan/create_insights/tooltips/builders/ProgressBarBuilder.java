package dev.warpersan.create_insights.tooltips.builders;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.MutableComponent;

/**
 * Builder used to convert a percentage into a progress bar
 */
public final class ProgressBarBuilder
{
	private final int length;
	private final double percentage;
	private final int precision;

	private ProgressBarBuilder(int length, double percentage, int precision)
	{
		this.length = length;
		this.percentage = percentage;
		this.precision = precision;
	}

	/**
	 * Creates a builder for the given range
	 */
	public static ProgressBarBuilder forRange(Number min, Number value, Number max)
	{
		if (!Double.isFinite(min.doubleValue()) || !Double.isFinite(value.doubleValue()) || !Double.isFinite(max.doubleValue()))
			throw new IllegalArgumentException("Range must be finite.");

		var minValue = min.doubleValue();
		var maxValue = max.doubleValue();

		if (minValue >= maxValue)
			throw new IllegalArgumentException("Minimum must be less than maximum.");

		var currentValue = Math.clamp(value.doubleValue(), minValue, maxValue);
		var percent = (currentValue - minValue) / (maxValue - minValue);

		return forPercentage(percent);
	}

	/**
	 * Creates a builder for the given percentage
	 */
	public static ProgressBarBuilder forPercentage(double percentage)
	{
		if (!Double.isFinite(percentage))
			throw new IllegalArgumentException("Percentage must be finite.");

		percentage = Math.clamp(percentage, 0.0, 1.0);

		return new ProgressBarBuilder(8, percentage, 0);
	}

	/**
	 * Creates a component with the gathered information
	 */
	public MutableComponent component()
	{
		var filledLength = (int) (length * percentage);
		var bar = new StringBuilder();

		for (int i = 0; i < length; i++)
			bar.append(i < filledLength ? '█' : '▒');

		var format = "%3." + precision + "f%%";

		var builder = new InsightsBuilder()
				.text(bar.toString())
				.space()
				.text(String.format(format, percentage * 100));

		if (percentage <= 0.25)
			builder.style(ChatFormatting.DARK_RED);
		else if (percentage <= 0.50)
			builder.style(ChatFormatting.RED);
		else if (percentage <= 0.75)
			builder.style(ChatFormatting.GOLD);
		else if (percentage < 1.0)
			builder.style(ChatFormatting.GREEN);
		else
			builder.style(ChatFormatting.DARK_GREEN);

		return builder.component();
	}
}
