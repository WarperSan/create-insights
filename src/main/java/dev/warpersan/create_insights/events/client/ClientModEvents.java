package dev.warpersan.create_insights.events.client;

import dev.warpersan.create_insights.CreateInsights;
import dev.warpersan.create_insights.api.TooltipCollector;
import dev.warpersan.create_insights.api.registries.TooltipCategoryRegistry;
import dev.warpersan.create_insights.network.ClientDataCache;
import dev.warpersan.create_insights.network.ResponseDataPayload;
import dev.warpersan.create_insights.overlays.goggles.GoggleOverlayRenderer;
import dev.warpersan.create_insights.tooltips.providers.create.DisplayAssemblyExceptionsTooltipProvider;
import dev.warpersan.create_insights.tooltips.providers.create.HaveGoggleInformationTooltipProvider;
import dev.warpersan.create_insights.tooltips.providers.create.HaveHoveringInformationTooltipProvider;
import dev.warpersan.create_insights.tooltips.providers.create.PistonExtensionPoleTooltipProvider;
import dev.warpersan.create_insights.tooltips.providers.insights.*;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.registries.NewRegistryEvent;

/**
 * Events ran on the client side related to the modding framework
 */
@EventBusSubscriber(value = Dist.CLIENT, modid = CreateInsights.MOD_ID)
public final class ClientModEvents
{
	public ClientModEvents(ModContainer container)
	{
		var eventBus = container.getEventBus();

		if (eventBus == null)
			return;

		TooltipCategoryRegistry.CATEGORIES.register(eventBus);
	}

	@SubscribeEvent
	private static void registerPayloadEvents(RegisterPayloadHandlersEvent event)
	{
		var registrar = event.registrar("1");

		registrar.playToClient(
				ResponseDataPayload.TYPE,
				ResponseDataPayload.CODEC,
				(payload, context) -> ClientDataCache.handleResponse(payload)
		);
	}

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
	private static void registerRegistries(NewRegistryEvent event)
	{
		event.register(TooltipCategoryRegistry.REGISTRY);
	}

	@SubscribeEvent
	private static void onClientSetup(FMLClientSetupEvent event)
	{
		// Create
		TooltipCollector.addProvider(TooltipCategoryRegistry.CREATE, HaveGoggleInformationTooltipProvider::new);
		TooltipCollector.addProvider(TooltipCategoryRegistry.CREATE, HaveHoveringInformationTooltipProvider::new);
		TooltipCollector.addProvider(TooltipCategoryRegistry.CREATE, DisplayAssemblyExceptionsTooltipProvider::new);
		TooltipCollector.addProvider(TooltipCategoryRegistry.CREATE, PistonExtensionPoleTooltipProvider::new);

		// Custom
		TooltipCollector.addProvider(TooltipCategoryRegistry.INSIGHTS, BlazeBurnerTooltipProvider::new);
		TooltipCollector.addProvider(TooltipCategoryRegistry.INSIGHTS, CrushingWheelTooltipProvider::new);
		TooltipCollector.addProvider(TooltipCategoryRegistry.INSIGHTS, DepotTooltipProvider::new);
		TooltipCollector.addProvider(TooltipCategoryRegistry.INSIGHTS, EncasedFanTooltipProvider::new);
		TooltipCollector.addProvider(TooltipCategoryRegistry.INSIGHTS, MillstoneTooltipProvider::new);
		TooltipCollector.addProvider(TooltipCategoryRegistry.INSIGHTS, PulseExtenderTooltipProvider::new);
		TooltipCollector.addProvider(TooltipCategoryRegistry.INSIGHTS, PulseTimerTooltipProvider::new);
		TooltipCollector.addProvider(TooltipCategoryRegistry.INSIGHTS, PulseRepeaterTooltipProvider::new);
		TooltipCollector.addProvider(TooltipCategoryRegistry.INSIGHTS, DeployerTooltipProvider::new);
		TooltipCollector.addProvider(TooltipCategoryRegistry.INSIGHTS, PumpTooltipProvider::new);
		TooltipCollector.addProvider(TooltipCategoryRegistry.INSIGHTS, BrassTunnelTooltipProvider::new);
		TooltipCollector.addProvider(TooltipCategoryRegistry.INSIGHTS, MechanicalArmTooltipProvider::new);
	}
}

