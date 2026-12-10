package dev.warpersan.create_insights.events.client;

import dev.warpersan.create_insights.CreateInsights;
import dev.warpersan.create_insights.api.TooltipCollector;
import dev.warpersan.create_insights.api.interfaces.ITooltipProvider;
import dev.warpersan.create_insights.overlays.goggles.GoggleOverlayRenderer;
import dev.warpersan.create_insights.tooltips.providers.create.DisplayAssemblyExceptionsTooltipProvider;
import dev.warpersan.create_insights.tooltips.providers.create.HaveGoggleInformationTooltipProvider;
import dev.warpersan.create_insights.tooltips.providers.create.HaveHoveringInformationTooltipProvider;
import dev.warpersan.create_insights.tooltips.providers.create.PistonExtensionPoleTooltipProvider;
import dev.warpersan.create_insights.tooltips.providers.insights.*;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

import java.util.List;

/**
 * Events ran on the client side related to the modding framework
 */
@EventBusSubscriber(value = Dist.CLIENT)
public final class ClientModEvents
{
	@SubscribeEvent
	private static void registerGuiEvents(RegisterGuiLayersEvent event)
	{
		event.registerAbove(
				VanillaGuiLayers.HOTBAR,
				ResourceLocation.fromNamespaceAndPath(CreateInsights.MOD_ID, "goggle_info"),
				GoggleOverlayRenderer.OVERLAY
		);
	}

	@SubscribeEvent
	private static void onClientSetup(FMLClientSetupEvent event)
	{
		// Create
		TooltipCollector.addProvider(HaveGoggleInformationTooltipProvider::new);
		TooltipCollector.addProvider(HaveHoveringInformationTooltipProvider::new);
		TooltipCollector.addProvider(DisplayAssemblyExceptionsTooltipProvider::new);
		TooltipCollector.addProvider(PistonExtensionPoleTooltipProvider::new);

		// Custom
		TooltipCollector.addProvider(BlazeBurnerTooltipProvider::new);
		TooltipCollector.addProvider(CrushingWheelTooltipProvider::new);
		TooltipCollector.addProvider(DepotTooltipProvider::new);
		TooltipCollector.addProvider(EncasedFanTooltipProvider::new);
		TooltipCollector.addProvider(MillstoneTooltipProvider::new);
		TooltipCollector.addProvider(PulseExtenderTooltipProvider::new);
		TooltipCollector.addProvider(PulseTimerTooltipProvider::new);
		TooltipCollector.addProvider(PulseRepeaterTooltipProvider::new);
		TooltipCollector.addProvider(DeployerTooltipProvider::new);
		TooltipCollector.addProvider(PumpTooltipProvider::new);
		TooltipCollector.addProvider(BrassTunnelTooltipProvider::new);
		TooltipCollector.addProvider(MechanicalArmTooltipProvider::new);
	}
}

