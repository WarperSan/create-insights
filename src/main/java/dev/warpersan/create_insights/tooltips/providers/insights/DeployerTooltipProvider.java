package dev.warpersan.create_insights.tooltips.providers.insights;

import com.simibubi.create.content.kinetics.deployer.DeployerBlockEntity;
import dev.warpersan.create_insights.api.TooltipContext;
import dev.warpersan.create_insights.helpers.ReflectionHelper;
import dev.warpersan.create_insights.tooltips.builders.HeaderBuilder;
import dev.warpersan.create_insights.tooltips.builders.TextBuilder;
import dev.warpersan.create_insights.tooltips.providers.InsightsTooltipProvider;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import java.util.List;

/**
 * Provider responsible to display the durability of the given deployer
 */
public class DeployerTooltipProvider extends InsightsTooltipProvider
{
	@Override
	protected void onProvide(TooltipContext context, List<Component> tooltip)
	{
		var deployer = context.getBlockEntity(DeployerBlockEntity.class);

		if (deployer == null)
			return;

		var item = ReflectionHelper.getValue(
				deployer,
				DeployerBlockEntity.class,
				"heldItem",
				ItemStack.class
		);

		if (item == null || item.isEmpty())
			return;

		var components = item.getComponents();
		var patchComponents = item.getComponentsPatch();

		var maxDamage = components.get(DataComponents.MAX_DAMAGE);
		var currentDamage = patchComponents.get(DataComponents.DAMAGE);

		if (maxDamage == null)
			return;

		var currentDamageValue = 0;

		if (currentDamage != null && currentDamage.isPresent())
			currentDamageValue = currentDamage.get();

		var remainingDurability = maxDamage - currentDamageValue;

		var header = new HeaderBuilder()
				.ofType(HeaderBuilder.HeaderType.USAGE)
				.component();

		tooltip.add(header);

		var text = new TextBuilder()
				.indent()
				.translate("tooltip.usage.durability")
				.space()
				.number(remainingDurability)
				.space()
				.divider()
				.space()
				.text(maxDamage)
				.muted()
				.component();

		tooltip.add(text);
	}
}
