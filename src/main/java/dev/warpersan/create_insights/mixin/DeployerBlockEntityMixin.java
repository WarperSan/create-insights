package dev.warpersan.create_insights.mixin;

import com.simibubi.create.content.kinetics.deployer.DeployerBlockEntity;
import dev.warpersan.create_insights.api.TooltipCollector;
import dev.warpersan.create_insights.tooltips.providers.insights.DeployerTooltipProvider;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(value = DeployerBlockEntity.class, remap = false)
public abstract class DeployerBlockEntityMixin
{
	@Inject(
			method = "addToGoggleTooltip",
			at = @At(
					value = "INVOKE",
					target = "Lcom/simibubi/create/content/kinetics/deployer/DeployerBlockEntity;calculateStressApplied()F",
					shift = At.Shift.BEFORE,
					remap = false
			),
			remap = false
	)
	private void addTooltipHook(List<Component> tooltip, boolean isPlayerSneaking, CallbackInfoReturnable<Boolean> cir)
	{
		var hook = TooltipCollector.getHook(DeployerTooltipProvider.class);

		if (hook != null)
			tooltip.add(hook);
	}
}