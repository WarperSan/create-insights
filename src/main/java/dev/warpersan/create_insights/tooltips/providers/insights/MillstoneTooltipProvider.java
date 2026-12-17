package dev.warpersan.create_insights.tooltips.providers.insights;

import com.simibubi.create.AllRecipeTypes;
import com.simibubi.create.content.kinetics.millstone.MillingRecipe;
import com.simibubi.create.content.kinetics.millstone.MillstoneBlockEntity;
import dev.warpersan.create_insights.CreateInsights;
import dev.warpersan.create_insights.api.data.WorldContext;
import dev.warpersan.create_insights.helpers.RecipeHelper;
import dev.warpersan.create_insights.tooltips.builders.InsightsBuilder;
import dev.warpersan.create_insights.tooltips.builders.ProgressBarBuilder;
import dev.warpersan.create_insights.tooltips.providers.InsightsTooltipProvider;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

import javax.annotation.Nullable;
import java.util.List;

/**
 * Provider responsible to add tooltips to {@link MillstoneBlockEntity}
 */
public class MillstoneTooltipProvider extends InsightsTooltipProvider
{
	@Override
	protected void onProvide(WorldContext context, List<Component> tooltip)
	{
		var millstone = context.getBlockEntity(MillstoneBlockEntity.class);

		if (millstone == null)
			return;

		var recipe = getMillingRecipe(millstone);

		if (recipe == null)
		{
			CreateInsights.LOGGER.debug("Failed to get the recipe of the millstone.");
			return;
		}

		var total = recipe.getProcessingDuration();
		var current = Math.max(total - millstone.timer, 0);

		if (total <= 0)
		{
			throw new IllegalArgumentException(
					String.format(
							"Instance of '%s' has a recipe with a processing duration less than 1.",
							MillstoneBlockEntity.class
					)
			);
		}

		// Add space after KineticBlockEntity
		tooltip.add(CommonComponents.EMPTY);

		var bar = ProgressBarBuilder.forRange(0, current, total)
				.component();

		new InsightsBuilder()
				.translate("tooltip.millstone.information")
				.addTo(tooltip);

		tooltip.add(bar);
	}

	@Nullable
	private static MillingRecipe getMillingRecipe(MillstoneBlockEntity millstone)
	{
		var recipe = RecipeHelper.getRecipe(
				millstone,
				AllRecipeTypes.MILLING,
				millstone.inputInv
		);

		if (recipe instanceof MillingRecipe millingRecipe)
			return millingRecipe;

		return null;
	}
}
