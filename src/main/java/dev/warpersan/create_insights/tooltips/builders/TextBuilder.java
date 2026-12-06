package dev.warpersan.create_insights.tooltips.builders;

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
	private LangBuilder builder;

	public TextBuilder()
	{
		builder = new InsightsBuilder();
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
	 * Appends a colored number component
	 */
	@SuppressWarnings("UnusedReturnValue")
	public TextBuilder number(@NotNull Number value)
	{
		var format = LangNumberFormat.format(value.doubleValue());
		builder.text(ChatFormatting.DARK_AQUA, format);
		return this;
	}

	/**
	 * Appends a unit component as a number
	 */
	@SuppressWarnings("UnusedReturnValue")
	public TextBuilder number(UnitBuilder unit)
	{
		var component = unit.component();
		component.withStyle(ChatFormatting.DARK_AQUA);

		builder.add(component);
		return this;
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
	 * Stylizes the component with a muted style
	 */
	@SuppressWarnings("UnusedReturnValue")
	public TextBuilder muted()
	{
		builder.style(ChatFormatting.DARK_GRAY);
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
	 * Appends an indentation
	 */
	@SuppressWarnings("UnusedReturnValue")
	public TextBuilder indent()
	{
		builder.space();
		return this;
	}

	/**
	 * Gets the component built
	 */
	public MutableComponent component()
	{
		return builder.component();
	}
}
