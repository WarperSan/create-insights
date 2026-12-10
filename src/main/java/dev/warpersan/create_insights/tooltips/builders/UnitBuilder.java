package dev.warpersan.create_insights.tooltips.builders;

import com.simibubi.create.foundation.utility.CreateLang;
import net.createmod.catnip.lang.LangBuilder;
import net.minecraft.network.chat.MutableComponent;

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
	public static UnitBuilder of(Number value, UnitType unit)
	{
		return new UnitBuilder(value, unit);
	}

	/**
	 * Gets the component related to the given unit
	 */
	public static MutableComponent getUnitComponent(UnitType type)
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
