package dev.warpersan.create_insights.tooltips.builders;

import dev.warpersan.create_insights.CreateInsights;
import net.createmod.catnip.lang.LangBuilder;
import net.createmod.catnip.lang.LangNumberFormat;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.NotNull;

/**
 * Builder used to convert text into a readable format
 */
public class TextBuilder
{
	/**
	 * Enum used to define the role of a segment of text
	 */
	public enum TextRole
	{
		LABEL(ChatFormatting.DARK_GRAY),
		VALUE(ChatFormatting.AQUA),
		ACCENT(ChatFormatting.GOLD);

		private final ChatFormatting format;

		TextRole(ChatFormatting format)
		{
			this.format = format;
		}
		}

	private final LangBuilder builder;

	public TextBuilder()
	{
		builder = new LangBuilder(CreateInsights.MOD_ID);
	}

	/**
	 * Appends a localized component
	 */
	@SuppressWarnings("UnusedReturnValue")
	public TextBuilder translate(@NotNull String langKey, Object @NotNull ... args)
	{
		builder.translate(langKey, args);
		return this;
	}

	/**
	 * Appends a space
	 */
	@SuppressWarnings("UnusedReturnValue")
	public TextBuilder space()
	{
		builder.space();
		return this;
	}

	/**
	 * Appends a number component as a value
	 */
	@SuppressWarnings("UnusedReturnValue")
	public TextBuilder value(@NotNull Number value)
	{
		var content = LangNumberFormat.format(value.doubleValue());
		var component = Component.literal(content);

		return value(component);
	}

	/**
	 * Appends a unit component as a value
	 */
	@SuppressWarnings("UnusedReturnValue")
	public TextBuilder value(UnitBuilder unit)
	{
		var component = unit.component();

		return value(component);
	}

	/**
	 * Appends a component as a value
	 */
	@SuppressWarnings("UnusedReturnValue")
	public TextBuilder value(Component component)
	{
		return append(TextRole.VALUE, component);
	}

	/**
	 * Appends a divider for fraction-based numbering
	 */
	@SuppressWarnings("UnusedReturnValue")
	public TextBuilder divider()
	{
		builder.text("/");
		return this;
	}

	/**
	 * Appends a text component of the string representation
	 */
	@SuppressWarnings("UnusedReturnValue")
	public TextBuilder text(@NotNull Object value)
	{
		var string = value.toString();

		builder.text(string);
		return this;
	}

	/**
	 * Appends a formatted text componentn
	 */
	@SuppressWarnings("UnusedReturnValue")
	public TextBuilder text(String format, Object... args)
	{
		var string = String.format(format, args);

		builder.text(string);
		return this;
	}

	/**
	 * Appends a unit type component
	 */
	@SuppressWarnings("UnusedReturnValue")
	public TextBuilder unit(UnitBuilder.UnitType type)
	{
		var component = UnitBuilder.getUnitComponent(type);

		builder.add(component);
		return this;
	}

	/**
	 * Appends a component
	 */
	@SuppressWarnings("UnusedReturnValue")
	public TextBuilder add(@NotNull Component component)
	{
		builder.add(component);
		return this;
	}

	/**
	 * Appends a localized label
	 */
	public TextBuilder label(@NotNull String langKey, Object @NotNull ... args)
	{
		return append(TextRole.LABEL, translated(langKey, args));
	}

	/**
	 * Appends the unit of a rate
	 */
	public TextBuilder per(@NotNull UnitBuilder.UnitType unit)
	{
		var unitComponent = UnitBuilder.getUnitComponent(unit);

		return space()
				.divider()
				.space()
				.append(unitComponent);
	}

	/**
	 * Appends the maximum of a fraction
	 */
	public TextBuilder outOf(@NotNull Number max)
	{
		var component = Component.literal(format(max));

		return space()
				.divider()
				.space()
				.append(component);
	}

	/**
	 * Gets the component built
	 */
	public MutableComponent component()
	{
		return builder.component();
	}

	/**
	 * Appends the given component with the given role
	 */
	private TextBuilder append(TextRole role, Component component)
	{
		var newComponent = Component.empty()
				.append(component)
				.withStyle(role.format);

		return append(newComponent);
	}

	/**
	 * Appends the given component
	 */
	private TextBuilder append(Component component)
	{
		builder.add(component);
		return this;
	}

	private static MutableComponent translated(String langKey, Object[] args)
	{
		var builder = new InsightsBuilder()
				.translate(langKey, args);

		return builder.component();
	}

	private static String format(@NotNull Number number)
	{
		return LangNumberFormat.format(number.doubleValue());
	}
}
