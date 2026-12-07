package dev.warpersan.create_insights.tooltips.builders;

import dev.warpersan.create_insights.CreateInsights;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.MutableComponent;

import javax.annotation.Nullable;

/**
 * Builder used to convert headers into a readable format
 */
public class HeaderBuilder
{
	/**
	 * Enum used to define the type of the header
	 */
	public enum HeaderType
	{
		PROGRESS("tooltip.progress"),
		HEATING("tooltip.heating"),
		TIMING("tooltip.timing"),
		CONTENT("tooltip.content"),
		USAGE("tooltip.usage");

		private final String langKey;

		HeaderType(String langKey)
		{
			this.langKey = langKey;
		}
	}

	private @Nullable HeaderType type;

	public HeaderBuilder()
	{
		this.type = null;
	}

	/**
	 * Sets the header type to the given type
	 */
	public HeaderBuilder ofType(HeaderType type)
	{
		this.type = type;
		return this;
	}

	/**
	 * Creates a component with the gathered information
	 */
	public MutableComponent component()
	{
		if (this.type == null)
			throw new IllegalStateException("No header type was specified to builder");

		return CreateInsights.TEXT_BUILDER.get()
				.translate(this.type.langKey)
				.component()
				.withStyle(ChatFormatting.GRAY);
	}
}
