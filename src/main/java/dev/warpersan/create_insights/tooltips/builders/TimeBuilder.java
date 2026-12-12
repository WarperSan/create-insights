package dev.warpersan.create_insights.tooltips.builders;

import net.minecraft.SharedConstants;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Objects;

/**
 * Builder used to convert ticks into a readable format
 */
public final class TimeBuilder
{
	/**
	 * Enum used to define the scale of the time
	 */
	public enum TimeScale
	{
		TICKS,
		SECONDS,
		MINUTES
	}

	private final EnumSet<TimeScale> scale;
	private final int ticks;

	private TimeBuilder(EnumSet<TimeScale> scale, int ticks)
	{
		this.scale = scale.clone();
		this.ticks = ticks;
	}

	/**
	 * Creates a builder for the given time and display scales
	 */
	public static TimeBuilder forTicks(int ticks, TimeScale... scales)
	{
		if (ticks < 0)
			throw new IllegalArgumentException("Time cannot be negative.");

		if (scales.length == 0)
			throw new IllegalArgumentException("At least one scale must be provided.");

		Objects.requireNonNull(scales);

		var scaleSet = EnumSet.noneOf(TimeScale.class);
		scaleSet.addAll(Arrays.asList(scales));

		return new TimeBuilder(scaleSet, ticks);
	}

	/**
	 * Gets the display time of the given amount using the given scale
	 */
	private static MutableComponent getTime(int totalTicks, EnumSet<TimeScale> scale)
	{
		var components = new ArrayList<Component>();

		var millisecondsPerTick = 1.0 / SharedConstants.TICKS_PER_SECOND * 1000;
		var totalMilliseconds = (int) Math.floor(totalTicks * millisecondsPerTick);
		var totalSeconds = totalMilliseconds / 1000;

		// Display minutes
		if (scale.contains(TimeScale.MINUTES))
		{
			var minutes = totalSeconds / 60;

			if (minutes > 0)
			{
				components.add(UnitBuilder.minutes(minutes).component());
			}
		}

		// Display seconds
		if (scale.contains(TimeScale.SECONDS))
		{
			var seconds = totalSeconds % 60;

			if (seconds > 0)
			{
				components.add(UnitBuilder.seconds(seconds).component());
			}
		}

		// Fallback if too small
		if (totalTicks < SharedConstants.TICKS_PER_SECOND)
		{
			if (scale.contains(TimeScale.TICKS))
				components.add(UnitBuilder.ticks(totalTicks).component());
			else
				components.add(UnitBuilder.seconds(0).component());
		}

		var builder = new InsightsBuilder();

		for (int i = 0; i < components.size(); i++)
		{
			var component = components.get(i);

			builder.add(component);

			if (i != components.size() - 1)
				builder.space();
		}

		return builder.component();
	}

	/**
	 * Creates a component with the gathered information
	 */
	public MutableComponent component()
	{
		return getTime(this.ticks, this.scale);
	}
}
