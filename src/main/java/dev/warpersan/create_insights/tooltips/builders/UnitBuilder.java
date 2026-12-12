package dev.warpersan.create_insights.tooltips.builders;

import com.simibubi.create.foundation.utility.CreateLang;
import net.minecraft.network.chat.MutableComponent;

/**
 * Builder used to convert a number into a readable format
 */
public final class UnitBuilder
{
	/**
	 * Enum used to define the unit of the number
	 */
	@SuppressWarnings("SpellCheckingInspection")
	private enum UnitType
	{
		MILLIBUCKETS,
		TICKS,
		SECONDS,
		MINUTES,
	}

	private final UnitType unit;
	private final Number value;

	private UnitBuilder(Number value, UnitType unit)
	{
		this.unit = unit;
		this.value = value;
	}

	/**
	 * Creates a new builder with the given unit
	 */
	private static UnitBuilder of(Number value, UnitType unit)
	{
		return new UnitBuilder(value, unit);
	}

	/**
	 * Creates a builder for displaying a value in millibuckets
	 */
	@SuppressWarnings("SpellCheckingInspection")
	public static UnitBuilder millibuckets(Number value)
	{
		return of(value, UnitType.MILLIBUCKETS);
	}

	/**
	 * Creates a builder for displaying a value in ticks
	 */
	public static UnitBuilder ticks(Number value)
	{
		return of(value, UnitType.TICKS);
	}

	/**
	 * Creates a builder for displaying a value in seconds
	 */
	public static UnitBuilder seconds(Number value)
	{
		return of(value, UnitType.SECONDS);
	}

	/**
	 * Creates a builder for displaying a value in minutes
	 */
	public static UnitBuilder minutes(Number value)
	{
		return of(value, UnitType.MINUTES);
	}

	/**
	 * Gets the component for seconds
	 */
	public static MutableComponent secondsUnitComponent()
	{
		return getUnitComponent(UnitType.SECONDS);
	}

	private static MutableComponent getUnitComponent(UnitType type)
	{
		return switch (type)
		{
			case MILLIBUCKETS -> CreateLang.translate("generic.unit.millibuckets").component();
			case TICKS -> new InsightsBuilder().translate("tooltip.generic.unit.ticks").component();
			case SECONDS -> new InsightsBuilder().translate("tooltip.generic.unit.seconds").component();
			case MINUTES -> new InsightsBuilder().translate("tooltip.generic.unit.minutes").component();
		};
	}

	/**
	 * Creates a component with the gathered information
	 */
	public MutableComponent component()
	{
		var unitComponent = getUnitComponent(unit);

		var builder = new InsightsBuilder();

		builder.number(value.doubleValue());
		builder.add(unitComponent);

		return builder.component();
	}
}
