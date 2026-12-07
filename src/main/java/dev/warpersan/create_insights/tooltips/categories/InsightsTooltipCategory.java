package dev.warpersan.create_insights.tooltips.categories;

import com.simibubi.create.foundation.utility.CreateLang;
import dev.warpersan.create_insights.CreateInsights;
import dev.warpersan.create_insights.api.interfaces.ITooltipCategory;
import dev.warpersan.create_insights.tooltips.builders.TextBuilder;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Category used to group providers for Create: Insights
 */
public class InsightsTooltipCategory implements ITooltipCategory
{
	@Override
	public int priority()
	{
		return 200;
	}

	@Override
	public List<Component> header()
	{
		var header = new ArrayList<Component>();

		var label = CreateInsights.TEXT_BUILDER.get()
				.translate("gui.goggles.insights_stats")
				.component();

		CreateLang.builder()
				.add(label)
				.forGoggles(header);

		return header;
	}
}
