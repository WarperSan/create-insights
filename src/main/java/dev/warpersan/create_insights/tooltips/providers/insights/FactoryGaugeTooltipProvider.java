package dev.warpersan.create_insights.tooltips.providers.insights;

import com.simibubi.create.content.logistics.factoryBoard.FactoryPanelBehaviour;
import com.simibubi.create.content.logistics.factoryBoard.FactoryPanelBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BehaviourType;
import dev.warpersan.create_insights.api.data.WorldContext;
import dev.warpersan.create_insights.tooltips.builders.InsightsBuilder;
import dev.warpersan.create_insights.tooltips.builders.UUIDBuilder;
import dev.warpersan.create_insights.tooltips.providers.InsightsTooltipProvider;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.phys.BlockHitResult;

import java.util.List;

/**
 * Provides tooltips for {@link FactoryPanelBlockEntity}
 */
public final class FactoryGaugeTooltipProvider extends InsightsTooltipProvider
{
	@Override
	protected void onProvide(WorldContext context, List<Component> tooltip)
	{
		var factoryGauge = context.getBlockEntity(FactoryPanelBlockEntity.class);

		if (factoryGauge == null)
			return;

		var panelType = getPanelType(context.hit());

		if (panelType == null)
			return;

		var behaviour = factoryGauge.getBehaviour(panelType);

		if (!(behaviour instanceof FactoryPanelBehaviour panelBehaviour))
			return;

		var idComponent = UUIDBuilder.human(panelBehaviour.network)
				.component()
				.withStyle(ChatFormatting.GOLD);

		new InsightsBuilder()
				.translate("tooltip.gauge.settings")
				.addTo(tooltip);

		new InsightsBuilder()
				.translate("tooltip.gauge.network")
				.space()
				.add(idComponent)
				.style(ChatFormatting.GRAY)
				.addTo(tooltip);
	}

	/**
	 * Gets the panel targetted by the given hit
	 */
	private static BehaviourType<FactoryPanelBehaviour> getPanelType(BlockHitResult hit)
	{
		var pos = hit.getBlockPos();

		var local = hit.getLocation().subtract(
				pos.getX(),
				pos.getY(),
				pos.getZ()
		);

		double u, v;

		switch (hit.getDirection())
		{
			case NORTH ->
			{
				u = 1.0 - local.x;
				v = local.y;
			}
			case SOUTH ->
			{
				u = local.x;
				v = local.y;
			}
			case EAST ->
			{
				u = 1.0 - local.z;
				v = local.y;
			}
			case WEST ->
			{
				u = local.z;
				v = local.y;
			}
			case UP ->
			{
				u = local.x;
				v = 1.0 - local.z;
			}
			case DOWN ->
			{
				u = local.x;
				v = local.z;
			}
			default -> throw new IllegalStateException();
		}


		final var THRESHOLD = 0.5;

		boolean left = u < THRESHOLD;
		boolean top = v >= THRESHOLD;

		if (top)
			return left ? FactoryPanelBehaviour.TOP_LEFT : FactoryPanelBehaviour.TOP_RIGHT;

		if (left)
			return FactoryPanelBehaviour.BOTTOM_LEFT;

		return FactoryPanelBehaviour.BOTTOM_RIGHT;
	}
}
