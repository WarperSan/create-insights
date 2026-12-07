package dev.warpersan.create_insights.tooltips.builders;

import dev.warpersan.create_insights.CreateInsights;
import net.minecraft.network.chat.Component;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/**
 * Builder used to display a section of a tooltip
 */
public class SectionBuilder
{
	private @Nullable HeaderBuilder.HeaderType type;
	private final List<Component> lines;

	public SectionBuilder()
	{
		this.type = null;
		this.lines = new ArrayList<>();
	}

	/**
	 * Sets the header type of the section to the given type
	 */
	public SectionBuilder ofType(HeaderBuilder.HeaderType type)
	{
		this.type = type;
		return this;
	}

	/**
	 * Adds the given line to the section
	 */
	public SectionBuilder line(Component line)
	{
		this.lines.add(line);
		return this;
	}

	/**
	 * Adds the section to the given tooltip
	 */
	public void addTo(List<? super Component> tooltip)
	{
		if (this.type == null)
			throw new IllegalStateException("No header type was specified to builder");

		var header = new HeaderBuilder()
				.ofType(this.type)
				.component();

		tooltip.add(header);

		for (var line : this.lines)
		{
			var indented = CreateInsights.TEXT_BUILDER.get()
					.space()
					.append(line)
					.component();

			tooltip.add(indented);
		}
	}
}
