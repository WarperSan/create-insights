package dev.warpersan.create_insights.tooltips.builders;

import com.simibubi.create.foundation.utility.CreateLang;
import net.createmod.catnip.lang.LangBuilder;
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
		BUCKETS,
		DEGREES,
		RPM,
		STRESS,
		TICKS,
		SECONDS,
		MINUTES,
		HOURS,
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
	 * Creates a builder for displaying a value in buckets
	 */
	public static UnitBuilder buckets(Number value)
	{
		return of(value, UnitType.BUCKETS);
	}

	/**
	 * Creates a builder for displaying a value in degrees
	 */
	public static UnitBuilder degrees(Number value)
	{
		return of(value, UnitType.DEGREES);
	}

	/**
	 * Creates a builder for displaying a value in RPM
	 */
	public static UnitBuilder rpm(Number value)
	{
		return of(value, UnitType.RPM);
	}

	/**
	 * Creates a builder for displaying a value in stress units
	 */
	public static UnitBuilder stress(Number value)
	{
		return of(value, UnitType.STRESS);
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
	 * Creates a builder for displaying a value in hours
	 */
	public static UnitBuilder hours(Number value)
	{
		return of(value, UnitType.HOURS);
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
		LangBuilder builder;

		switch (type)
		{
			case MILLIBUCKETS -> builder = CreateLang.translate("generic.unit.millibuckets");
			case BUCKETS -> builder = CreateLang.translate("generic.unit.buckets");
			case DEGREES -> builder = CreateLang.translate("generic.unit.degrees");
			case RPM -> builder = CreateLang.translate("generic.unit.rpm");
			case STRESS -> builder = CreateLang.translate("generic.unit.stress");
			case TICKS -> builder = new InsightsBuilder().translate("tooltip.generic.unit.ticks");
			case SECONDS -> builder = new InsightsBuilder().translate("tooltip.generic.unit.seconds");
			case MINUTES -> builder = new InsightsBuilder().translate("tooltip.generic.unit.minutes");
			case HOURS -> builder = new InsightsBuilder().translate("tooltip.generic.unit.hours");
			default -> throw new IllegalStateException("Unexpected value: " + type);
		}

		return builder.component();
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
