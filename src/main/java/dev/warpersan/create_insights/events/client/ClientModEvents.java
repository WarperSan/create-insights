package dev.warpersan.create_insights.events.client;

import dev.warpersan.create_insights.CreateInsights;
import dev.warpersan.create_insights.api.TooltipCollector;
import dev.warpersan.create_insights.datagen.CreateInsightsLanguageProvider;
import dev.warpersan.create_insights.overlays.goggles.GoggleOverlayRenderer;
import dev.warpersan.create_insights.tooltips.providers.create.DisplayAssemblyExceptionsTooltipProvider;
import dev.warpersan.create_insights.tooltips.providers.create.HaveGoggleInformationTooltipProvider;
import dev.warpersan.create_insights.tooltips.providers.create.HaveHoveringInformationTooltipProvider;
import dev.warpersan.create_insights.tooltips.providers.create.PistonExtensionPoleTooltipProvider;
import dev.warpersan.create_insights.tooltips.providers.insights.*;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.data.event.GatherDataEvent;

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
	private static void gatherData(GatherDataEvent event)
	{
		var generator = event.getGenerator();
		var output = generator.getPackOutput();
		var existingFileHelper = event.getExistingFileHelper();

		generator.addProvider(
				event.includeDev(),
				new CreateInsightsLanguageProvider(output, existingFileHelper)
		);
	}

	@SubscribeEvent
	private static void onClientSetup(FMLClientSetupEvent event)
	{
		// Create
		TooltipCollector.addProvider(HaveGoggleInformationTooltipProvider.class);
		TooltipCollector.addProvider(HaveHoveringInformationTooltipProvider.class);
		TooltipCollector.addProvider(DisplayAssemblyExceptionsTooltipProvider.class);
		TooltipCollector.addProvider(PistonExtensionPoleTooltipProvider.class);

		// Custom
		TooltipCollector.addProvider(BlazeBurnerTooltipProvider.class);
		TooltipCollector.addProvider(CrushingWheelTooltipProvider.class);
		TooltipCollector.addProvider(DepotTooltipProvider.class);
		TooltipCollector.addProvider(EncasedFanTooltipProvider.class);
		TooltipCollector.addProvider(MillstoneTooltipProvider.class);
		TooltipCollector.addProvider(PulseExtenderTooltipProvider.class);
		TooltipCollector.addProvider(PulseTimerTooltipProvider.class);
		TooltipCollector.addProvider(PulseRepeaterTooltipProvider.class);
		TooltipCollector.addHookedProvider(DeployerTooltipProvider.class);
		TooltipCollector.addProvider(PumpTooltipProvider.class);
		TooltipCollector.addProvider(BrassTunnelTooltipProvider.class);
		TooltipCollector.addProvider(MechanicalArmTooltipProvider.class);
		TooltipCollector.addProvider(StockTickerTooltipProvider.class);
		TooltipCollector.addProvider(StockLinkTooltipProvider.class);
		TooltipCollector.addProvider(FactoryGaugeTooltipProvider.class);
	}
}

