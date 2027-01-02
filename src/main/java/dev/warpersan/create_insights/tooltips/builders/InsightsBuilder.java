package dev.warpersan.create_insights.tooltips.builders;

import dev.warpersan.create_insights.CreateInsights;
import net.createmod.catnip.lang.LangBuilder;
import net.createmod.catnip.lang.LangNumberFormat;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;

/**
 * Builder responsible to provide helpful methods for tooltip creation
 */
public final class InsightsBuilder
{
	private final LangBuilder builder;

	public InsightsBuilder()
	{
		builder = new LangBuilder(CreateInsights.MOD_ID);
	}

	/**
	 * Appends a localized component
	 */
	@NotNull
	public InsightsBuilder translate(@NotNull String langKey, Object @NotNull ... args)
	{
		Objects.requireNonNull(langKey);
		Objects.requireNonNull(args);

		builder.translate(langKey, args);
		return this;
	}

	/**
	 * Appends a space
	 */
	@NotNull
	public InsightsBuilder space()
	{
		builder.space();
		return this;
	}

	/**
	 * Appends a text component
	 */
	@NotNull
	public InsightsBuilder text(@NotNull String text)
	{
		Objects.requireNonNull(text);

		builder.text(text);
		return this;
	}

	/**
	 * Appends a number component
	 */
	@NotNull
	public InsightsBuilder text(@NotNull Number number)
	{
		Objects.requireNonNull(number);

		var content = LangNumberFormat.format(number.doubleValue());

		return text(content);
	}

	/**
	 * Appends a text component with a given format
	 */
	@NotNull
	public InsightsBuilder text(ChatFormatting format, @NotNull String text)
	{
		Objects.requireNonNull(text);

		builder.text(format, text);
		return this;
	}

	/**
	 * Appends a localized component
	 * @apiNote Key must be the full translation key
	 */
	@SuppressWarnings("UnusedReturnValue")
	public InsightsBuilder translatable(String translationKey, Object... args)
	{
		var component = Component.translatable(translationKey, args);

		this.add(component);
		return this;
	}

	/**
	 * Adds a divider for fraction-based numbering
	 */
	@SuppressWarnings("UnusedReturnValue")
	public InsightsBuilder divider()
	{
		text("/");
		return this;
	}

	/**
	 * Appends a number component
	 */
	public InsightsBuilder number(double value)
	{
		text(LangNumberFormat.format(value));
		return this;
	}

	/**
	 * Appends a colored number component
	 */
	public InsightsBuilder number(ChatFormatting format, double value)
	{
		text(format, LangNumberFormat.format(value));
		return this;
	}

	/**
	 * Sets the style of the component
	 */
	@NotNull
	public InsightsBuilder style(ChatFormatting format)
	{
		builder.style(format);
		return this;
	}

	/**
	 * Sets the color of the component
	 */
	@NotNull
	public InsightsBuilder color(int color)
	{
		builder.color(color);
		return this;
	}

	/**
	 * Appends a component
	 */
	@NotNull
	public InsightsBuilder add(Component component)
	{
		builder.add(component);
		return this;
	}

	/**
	 * Adds a builder
	 */
	@NotNull
	public InsightsBuilder add(InsightsBuilder builder)
	{
		var component = builder.component();

		return add(component);
	}

	/**
	 * Adds the component to the given components
	 */
	public void addTo(List<Component> components)
	{
		var component = this.component();

		components.add(component);
	}

	/**
	 * Builds the component
	 */
	@NotNull
	public MutableComponent component()
	{
		return builder.component();
	}
}
