package dev.warpersan.create_insights.tooltips.providers.insights;

import com.simibubi.create.content.kinetics.fan.EncasedFanBlockEntity;
import dev.warpersan.create_insights.api.WorldContext;
import dev.warpersan.create_insights.tooltips.builders.InsightsBuilder;
import dev.warpersan.create_insights.tooltips.providers.InsightsTooltipProvider;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Provider responsible to display how far the fans push
 */
public class EncasedFanTooltipProvider extends InsightsTooltipProvider
{
	@Override
	protected void onProvide(WorldContext context, List<Component> tooltip)
	{
		var encasedFan = context.getBlockEntity(EncasedFanBlockEntity.class);

		if (encasedFan == null)
			return;

		@Nullable var direction = encasedFan.getAirFlowDirection();

		//noinspection ConstantValue
		if (direction == null)
			return;

		// Add space after KineticBlockEntity
		tooltip.add(CommonComponents.EMPTY);

		var facing = encasedFan.getBlockState().getValue(BlockStateProperties.FACING);
		var isPushing = facing == direction;

		var maxDistance = encasedFan.getAirCurrent().maxDistance;

		new InsightsBuilder()
				.translate("tooltip.fan.stats")
				.addTo(tooltip);

		var unitComponent = new InsightsBuilder()
				.text(String.format("%.0f", maxDistance))
				.style(ChatFormatting.AQUA)
				.component();

		var distanceComponent = new InsightsBuilder()
				.translate(isPushing ? "tooltip.fan.push.distance" : "tooltip.fan.pull.distance")
				.space()
				.add(unitComponent)
				.space()
				.translate("tooltip.fan.distance.unit")
				.style(ChatFormatting.DARK_GRAY);

		new InsightsBuilder()
				.translate(isPushing ? "tooltip.fan.push" : "tooltip.fan.pull")
				.style(ChatFormatting.GRAY)
				.addTo(tooltip);

		new InsightsBuilder()
				.space()
				.add(distanceComponent)
				.addTo(tooltip);
	}
}
