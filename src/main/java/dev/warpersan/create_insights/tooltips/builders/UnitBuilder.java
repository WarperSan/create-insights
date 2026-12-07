package dev.warpersan.create_insights.tooltips.builders;

import com.simibubi.create.foundation.utility.CreateLang;
import dev.warpersan.create_insights.CreateInsights;
import net.minecraft.network.chat.MutableComponent;

import javax.annotation.Nullable;

/**
 * Builder used to convert a number into a readable format
 */
public class UnitBuilder
{
	/**
	 * Enum used to define the unit of the number
	 */
	@SuppressWarnings("SpellCheckingInspection")
	public enum UnitType
	{
		MILLIBUCKETS,
		BUCKETS,
		DEGREES,
		RPM,
		STRESS,
		TICKS,
		SECONDS,
		MINUTES,
		HOURS,
	}

	private @Nullable UnitType unit;
	private double value;

	public UnitBuilder()
	{
		this.unit = null;
		this.value = 0;
	}

	/**
	 * Sets the unit type to the given type
	 */
	public UnitBuilder ofUnit(UnitType unit)
	{
		this.unit = unit;
		return this;
	}

	/**
	 * Sets the value to the given value
	 */
	public UnitBuilder forValue(double value)
	{
		this.value = value;
		return this;
	}

	/**
	 * Gets the component related to the given unit
	 */
	public static MutableComponent getUnitComponent(UnitType type)
	{
		MutableComponent component;

		switch (type)
		{
			case MILLIBUCKETS -> component = CreateLang.translate("generic.unit.millibuckets").component();
			case BUCKETS -> component = CreateLang.translate("generic.unit.buckets").component();
			case DEGREES -> component = CreateLang.translate("generic.unit.degrees").component();
			case RPM -> component = CreateLang.translate("generic.unit.rpm").component();
			case STRESS -> component = CreateLang.translate("generic.unit.stress").component();
			case TICKS -> component = CreateInsights.TEXT_BUILDER.get().translate("tooltip.generic.unit.ticks").component();
			case SECONDS -> component = CreateInsights.TEXT_BUILDER.get().translate("tooltip.generic.unit.seconds").component();
			case MINUTES -> component = CreateInsights.TEXT_BUILDER.get().translate("tooltip.generic.unit.minutes").component();
			case HOURS -> component = CreateInsights.TEXT_BUILDER.get().translate("tooltip.generic.unit.hours").component();
			default -> throw new IllegalStateException("Unexpected value: " + type);
		}

		return component;
	}

	/**
	 * Gets the display unit of the given type for the given value 
	 */
	private static MutableComponent getUnitComponent(UnitType type, double value)
	{
		return CreateInsights.TEXT_BUILDER.get()
				.value(value)
				.unit(type)
				.component();
	}

	/**
	 * Creates a component with the gathered information
	 */
	public MutableComponent component()
	{
		if (this.unit == null)
			throw new IllegalStateException("No unit was specified to builder");

		return getUnitComponent(
				this.unit,
				this.value
		);
	}
}
