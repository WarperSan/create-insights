package dev.warpersan.create_insights.tooltips.providers.insights;

import com.simibubi.create.content.kinetics.mechanicalArm.ArmBlockEntity;
import com.simibubi.create.content.kinetics.mechanicalArm.ArmInteractionPoint;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollOptionBehaviour;
import dev.warpersan.create_insights.api.data.WorldContext;
import dev.warpersan.create_insights.helpers.reflection.ReflectionHelper;
import dev.warpersan.create_insights.tooltips.builders.InsightsBuilder;
import dev.warpersan.create_insights.tooltips.providers.InsightsTooltipProvider;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Provider responsible to add tooltips to {@link ArmBlockEntity}
 */
public class MechanicalArmTooltipProvider extends InsightsTooltipProvider
{
	@Override
	protected void onProvide(WorldContext context, List<Component> tooltip)
	{
		var arm = context.getBlockEntity(ArmBlockEntity.class);

		if (arm == null)
			return;

		var subTooltip = new ArrayList<Component>();

		addModeTooltip(arm, subTooltip);
		addTargetsTooltip(arm, subTooltip);

		if (subTooltip.isEmpty())
			return;

		// Add space after KineticBlockEntity
		tooltip.add(CommonComponents.EMPTY);

		new InsightsBuilder()
				.translate("tooltip.arm.settings")
				.addTo(tooltip);

		tooltip.addAll(subTooltip);
	}

	private static void addModeTooltip(ArmBlockEntity arm, List<Component> tooltip)
	{
		var scrollValueBehaviour = arm.getBehaviour(ScrollOptionBehaviour.TYPE);

		if (scrollValueBehaviour == null)
			return;

		if (!(scrollValueBehaviour instanceof ScrollOptionBehaviour<?> scrollOptionBehavior))
			return;

		var rawValue = scrollOptionBehavior.get();

		if (!(rawValue instanceof ArmBlockEntity.SelectionMode value))
			return;

		var modeComponent = new InsightsBuilder()
				.translatable(value.getTranslationKey())
				.style(ChatFormatting.GOLD)
				.component();

		new InsightsBuilder()
				.translate("tooltip.arm.mode")
				.space()
				.add(modeComponent)
				.style(ChatFormatting.GRAY)
				.addTo(tooltip);
	}

	private static void addTargetsTooltip(ArmBlockEntity arm, List<Component> tooltip)
	{
		//noinspection unchecked
		var inputs = ReflectionHelper.getValue(
				arm,
				ArmBlockEntity.class,
				"inputs",
				(Class<List<ArmInteractionPoint>>) (Class<?>) List.class
		);

		//noinspection unchecked
		var outputs = ReflectionHelper.getValue(
				arm,
				ArmBlockEntity.class,
				"outputs",
				(Class<List<ArmInteractionPoint>>) (Class<?>) List.class
		);
		
		if (inputs == null || outputs == null)
			return;
		
		if (!inputs.isEmpty())
		{
			var countComponent = new InsightsBuilder()
					.text(inputs.size())
					.color(ArmInteractionPoint.Mode.TAKE.getColor())
					.component();

			new InsightsBuilder()
					.translate("tooltip.arm.inputs")
					.space()
					.add(countComponent)
					.style(ChatFormatting.GRAY)
					.addTo(tooltip);
		}
		
		if (!outputs.isEmpty())
		{
			var countComponent = new InsightsBuilder()
					.text(outputs.size())
					.color(ArmInteractionPoint.Mode.DEPOSIT.getColor())
					.component();

			new InsightsBuilder()
					.translate("tooltip.arm.outputs")
					.space()
					.add(countComponent)
					.style(ChatFormatting.GRAY)
					.addTo(tooltip);
		}
	}
}
