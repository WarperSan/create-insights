package dev.warpersan.create_insights.config;

import com.simibubi.create.api.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.api.equipment.goggles.IHaveHoveringInformation;
import com.simibubi.create.content.contraptions.IDisplayAssemblyExceptions;
import dev.warpersan.create_insights.api.interfaces.ITooltipProvider;
import dev.warpersan.create_insights.tooltips.providers.create.DisplayAssemblyExceptionsTooltipProvider;
import dev.warpersan.create_insights.tooltips.providers.create.HaveGoggleInformationTooltipProvider;
import dev.warpersan.create_insights.tooltips.providers.create.HaveHoveringInformationTooltipProvider;
import dev.warpersan.create_insights.tooltips.providers.create.PistonExtensionPoleTooltipProvider;
import dev.warpersan.create_insights.tooltips.providers.insights.*;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.Map;
import java.util.function.BooleanSupplier;

/**
 * Client configuration for Create: Insights
 */
public final class ClientConfig
{
	public final ModConfigSpec.BooleanValue CUSTOM_OVERLAY_ENABLED;

	public final ModConfigSpec.BooleanValue HAVE_GOGGLE_INFORMATION_ENABLED;
	public final ModConfigSpec.BooleanValue HAVE_HOVERING_INFORMATION_ENABLED;
	public final ModConfigSpec.BooleanValue DISPLAY_ASSEMBLY_EXCEPTIONS_ENABLED;
	public final ModConfigSpec.BooleanValue PISTON_EXTENSION_POLE_ENABLED;
	public final ModConfigSpec.BooleanValue BLAZE_BURNER_ENABLED;
	public final ModConfigSpec.BooleanValue CRUSHING_WHEEL_ENABLED;
	public final ModConfigSpec.BooleanValue DEPOT_ENABLED;
	public final ModConfigSpec.BooleanValue ENCASED_FAN_ENABLED;
	public final ModConfigSpec.BooleanValue MILLSTONE_ENABLED;
	public final ModConfigSpec.BooleanValue PULSE_EXTENDER_ENABLED;
	public final ModConfigSpec.BooleanValue PULSE_TIMER_ENABLED;
	public final ModConfigSpec.BooleanValue PULSE_REPEATER_ENABLED;
	public final ModConfigSpec.BooleanValue DEPLOYER_ENABLED;
	public final ModConfigSpec.BooleanValue MECHANICAL_PUMP_ENABLED;
	public final ModConfigSpec.BooleanValue BRASS_TUNNEL_ENABLED;
	public final ModConfigSpec.BooleanValue MECHANICAL_ARM_ENABLED;
	public final ModConfigSpec.BooleanValue STOCK_TICKER_ENABLED;
	public final ModConfigSpec.BooleanValue STOCK_LINK_ENABLED;
	public final ModConfigSpec.BooleanValue FACTORY_GAUGE_ENABLED;

	private static Map<Class<? extends ITooltipProvider>, BooleanSupplier> BOUND_PROVIDERS;

	public static final ClientConfig CONFIG;
	public static final ModConfigSpec SPEC;

	static
	{
		var pair = new ModConfigSpec.Builder().configure(ClientConfig::new);

		CONFIG = pair.getLeft();
		SPEC = pair.getRight();
	}

	private ClientConfig(ModConfigSpec.Builder builder)
	{
		builder.push("overlay");
		CUSTOM_OVERLAY_ENABLED = builder
				.comment("Enable to replace Create's native goggle overlay with the custom overlay.")
				.define("enableCustom", true);
		builder.pop();

		builder.push("providers");
		builder.push("create");
		HAVE_GOGGLE_INFORMATION_ENABLED = builder
				.comment("Enable tooltips provided by '" + IHaveGoggleInformation.class.getSimpleName() + "'.")
				.define("have_goggle_information", true);

		HAVE_HOVERING_INFORMATION_ENABLED = builder
				.comment("Enable tooltips provided by '" + IHaveHoveringInformation.class.getSimpleName() + "'.")
				.define("have_hovering_information", true);

		DISPLAY_ASSEMBLY_EXCEPTIONS_ENABLED = builder
				.comment("Enable tooltips provided by '" + IDisplayAssemblyExceptions.class.getSimpleName() + "'.")
				.define("display_assembly_exceptions", true);

		PISTON_EXTENSION_POLE_ENABLED = builder
				.comment("Enable tooltips provided for the Piston Extension Pole.")
				.define("piston_extension_pole", true);
		builder.pop();

		builder.push("create_insights");
		BLAZE_BURNER_ENABLED = builder
				.comment("Enable tooltips provided for the Blaze Burner.")
				.define("blaze_burner", true);

		CRUSHING_WHEEL_ENABLED = builder
				.comment("Enable tooltips provided for the Crushing Wheel.")
				.define("crushing_wheel", true);

		DEPOT_ENABLED = builder
				.comment("Enable tooltips provided for the Depot.")
				.define("depot", true);

		ENCASED_FAN_ENABLED = builder
				.comment("Enable tooltips provided for the Encased Fan.")
				.define("encased_fan", true);

		MILLSTONE_ENABLED = builder
				.comment("Enable tooltips provided for the Millstone.")
				.define("millstone", true);

		PULSE_EXTENDER_ENABLED = builder
				.comment("Enable tooltips provided for the Pulse Extender.")
				.define("pulse_extender", true);

		PULSE_TIMER_ENABLED = builder
				.comment("Enable tooltips provided for the Pulse Timer.")
				.define("pulse_timer", true);

		PULSE_REPEATER_ENABLED = builder
				.comment("Enable tooltips provided for the Pulse Repeater.")
				.define("pulse_repeater", true);

		DEPLOYER_ENABLED = builder
				.comment("Enable tooltips provided for the Deployer.")
				.define("deployer", true);

		MECHANICAL_PUMP_ENABLED = builder
				.comment("Enable tooltips provided for the Mechanical Pump.")
				.define("mechanical_pump", true);

		BRASS_TUNNEL_ENABLED = builder
				.comment("Enable tooltips provided for the Brass Tunnel.")
				.define("brass_tunnel", true);

		MECHANICAL_ARM_ENABLED = builder
				.comment("Enable tooltips provided for the Mechanical Arm.")
				.define("mechanical_arm", true);

		STOCK_TICKER_ENABLED = builder
				.comment("Enable tooltips provided for the Stock Ticker.")
				.define("stock_ticker", true);

		STOCK_LINK_ENABLED = builder
				.comment("Enable tooltips provided for the Stock Link.")
				.define("stock_link", true);

		FACTORY_GAUGE_ENABLED = builder
				.comment("Enable tooltips provided for the Factory Gauge.")
				.define("factory_gauge", true);

		builder.pop();
		builder.pop();

		BOUND_PROVIDERS = Map.ofEntries(
				Map.entry(HaveGoggleInformationTooltipProvider.class, HAVE_GOGGLE_INFORMATION_ENABLED),
				Map.entry(HaveHoveringInformationTooltipProvider.class, HAVE_HOVERING_INFORMATION_ENABLED),
				Map.entry(DisplayAssemblyExceptionsTooltipProvider.class, DISPLAY_ASSEMBLY_EXCEPTIONS_ENABLED),
				Map.entry(PistonExtensionPoleTooltipProvider.class, PISTON_EXTENSION_POLE_ENABLED),
				Map.entry(BlazeBurnerTooltipProvider.class, BLAZE_BURNER_ENABLED),
				Map.entry(CrushingWheelTooltipProvider.class, CRUSHING_WHEEL_ENABLED),
				Map.entry(DepotTooltipProvider.class, DEPOT_ENABLED),
				Map.entry(EncasedFanTooltipProvider.class, ENCASED_FAN_ENABLED),
				Map.entry(MillstoneTooltipProvider.class, MILLSTONE_ENABLED),
				Map.entry(PulseExtenderTooltipProvider.class, PULSE_EXTENDER_ENABLED),
				Map.entry(PulseTimerTooltipProvider.class, PULSE_TIMER_ENABLED),
				Map.entry(PulseRepeaterTooltipProvider.class, PULSE_REPEATER_ENABLED),
				Map.entry(DeployerTooltipProvider.class, DEPLOYER_ENABLED),
				Map.entry(PumpTooltipProvider.class, MECHANICAL_PUMP_ENABLED),
				Map.entry(BrassTunnelTooltipProvider.class, BRASS_TUNNEL_ENABLED),
				Map.entry(MechanicalArmTooltipProvider.class, MECHANICAL_ARM_ENABLED),
				Map.entry(StockTickerTooltipProvider.class, STOCK_TICKER_ENABLED),
				Map.entry(StockLinkTooltipProvider.class, STOCK_LINK_ENABLED),
				Map.entry(FactoryGaugeTooltipProvider.class, FACTORY_GAUGE_ENABLED)
		);
	}

	/**
	 * Checks if the given tooltip provider is enabled
	 */
	public boolean isProviderEnabled(Class<? extends ITooltipProvider> clazz)
	{
		var supplier = BOUND_PROVIDERS.get(clazz);

		return supplier == null || supplier.getAsBoolean();
	}
}