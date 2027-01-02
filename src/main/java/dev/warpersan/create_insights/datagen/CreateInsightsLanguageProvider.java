package dev.warpersan.create_insights.datagen;

import dev.warpersan.create_insights.CreateInsights;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.common.data.LanguageProvider;
import org.jetbrains.annotations.NotNull;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/**
 * Class that generates the language file of the mod
 */
public final class CreateInsightsLanguageProvider extends LanguageProvider
{
	private static final String MOD_ID = CreateInsights.MOD_ID;

	private final ExistingFileHelper existingFileHelper;

	public CreateInsightsLanguageProvider(PackOutput output, ExistingFileHelper existingFileHelper)
	{
		super(output, MOD_ID, "en_us");
		this.existingFileHelper = existingFileHelper;
	}

	private void addOwn(String key, String value)
	{
		add(MOD_ID + "." + key, value);
	}

	/**
	 * Gets the text lines of the given file
	 */
	private List<String> getTextLines(@NotNull String file)
	{
		Objects.requireNonNull(file);

		var path = Path.of("texts", file);
		var location = ResourceLocation.fromNamespaceAndPath(MOD_ID, path.toString());

		if (!existingFileHelper.exists(location, PackType.CLIENT_RESOURCES))
			return List.of();

		try (BufferedReader reader = existingFileHelper.getResource(location, PackType.CLIENT_RESOURCES).openAsReader())
		{
			return reader.lines()
					.map(String::strip)
					.toList();
		} catch (IOException e)
		{
			throw new UncheckedIOException("Failed to read " + location, e);
		}
	}

	@Override
	protected void addTranslations()
	{
		addConfigTranslations();
		addTooltipTranslations();
		addDataTranslations();
	}
	
	private void addConfigTranslations()
	{
		addOwn("configuration.title", "Create: Insights Config");
		addOwn("configuration.section.create.insights.client.toml", "Create: Insights Client Config");
		addOwn("configuration.section.create.insights.client.toml.title", "Create: Insights Client Config");

		addOwn("configuration.overlay", "Overlay");
		addOwn("configuration.overlay.tooltip", "Overlay settings.");
		
		addOwn("configuration.enableCustom", "Enable Custom Overlay");

		addOwn("configuration.providers", "Tooltip Providers");
		addOwn("configuration.providers.tooltip", "Toggle individual tooltip providers.");
		
		addOwn("configuration.create", "Create");
		addOwn("configuration.create.tooltip", "Providers added by 'Create'.");

		addOwn("configuration.have_goggle_information", "Standard Goggles");
		addOwn("configuration.have_hovering_information", "Standard Hover");
		addOwn("configuration.display_assembly_exceptions", "Assembly Exceptions");
		addOwn("configuration.piston_extension_pole", "Piston Extension Pole");

		addOwn("configuration.create_insights", "Create: Insights");
		addOwn("configuration.create_insights.tooltip", "Providers added by 'Create: Insights'.");

		addOwn("configuration.blaze_burner", "Blaze Burner");
		addOwn("configuration.brass_tunnel", "Brass Tunnel");
		addOwn("configuration.crushing_wheel", "Crushing Wheel");
		addOwn("configuration.deployer", "Deployer");
		addOwn("configuration.depot", "Depot");
		addOwn("configuration.encased_fan", "Encased Fan");
		addOwn("configuration.factory_gauge", "Factory Gauge");
		addOwn("configuration.mechanical_arm", "Mechanical Arm");
		addOwn("configuration.mechanical_pump", "Mechanical Pump");
		addOwn("configuration.millstone", "Millstone");
		addOwn("configuration.pulse_extender", "Pulse Extender");
		addOwn("configuration.pulse_repeater", "Pulse Repeater");
		addOwn("configuration.pulse_timer", "Pulse Timer");
		addOwn("configuration.stock_link", "Stock Link");
		addOwn("configuration.stock_ticker", "Stock Ticker");
	}
	
	private void addTooltipTranslations()
	{
		addOwn("tooltip.generic.unit.ticks", "t");
		addOwn("tooltip.generic.unit.seconds", "s");
		addOwn("tooltip.generic.unit.minutes", "m");
		addOwn("tooltip.generic.unit.hour", "h");

		addOwn("tooltip.fan.stats", "Fan Stats:");
		addOwn("tooltip.fan.push", "Push:");
		addOwn("tooltip.fan.pull", "Pull:");
		addOwn("tooltip.fan.push.distance", "To");
		addOwn("tooltip.fan.pull.distance", "From");
		addOwn("tooltip.fan.distance.unit", "blocks");

		addOwn("tooltip.blaze.heating", "Heating:");
		addOwn("tooltip.blaze.stage", "Stage:");
		addOwn("tooltip.blaze.stage.low", "Smouldering");
		addOwn("tooltip.blaze.stage.medium", "Kindled");
		addOwn("tooltip.blaze.stage.high", "Seething");
		addOwn("tooltip.blaze.time.remaining", "Burn Time:");

		addOwn("tooltip.millstone.information", "Milling Information:");

		addOwn("tooltip.crushing.information", "Crushing Information:");

		addOwn("tooltip.repeater.information", "Redstone Information:");
		addOwn("tooltip.repeater.pulse", "Pulse:");
		addOwn("tooltip.repeater.wait", "Awaiting");
		addOwn("tooltip.repeater.next", "Next in");

		addOwn("tooltip.timer.information", "Redstone Information:");
		addOwn("tooltip.timer.pulse", "Pulse:");
		addOwn("tooltip.timer.next", "Next in");
		addOwn("tooltip.timer.disabled", "Disabled while powered:");

		addOwn("tooltip.extender.information", "Redstone Information:");
		addOwn("tooltip.extender.signal", "Signal:");
		addOwn("tooltip.extender.wait", "Awaiting pulse");
		addOwn("tooltip.extender.stop", "Stop in");

		addOwn("tooltip.depot.contents", "Depot Contents:");

		addOwn("tooltip.deployer.durability", "Durability:");

		addOwn("tooltip.pump.flow", "Volumetric Flow:");
		addOwn("tooltip.pump.rate", "Rate:");

		addOwn("tooltip.tunnel.settings", "Settings:");
		addOwn("tooltip.tunnel.mode", "Mode:");

		addOwn("tooltip.arm.settings", "Settings:");
		addOwn("tooltip.arm.mode", "Mode:");
		addOwn("tooltip.arm.inputs", "Inputs:");
		addOwn("tooltip.arm.outputs", "Outputs:");

		addOwn("tooltip.ticker.settings", "Logistics Settings:");
		addOwn("tooltip.ticker.network", "Network:");

		addOwn("tooltip.link.settings", "Logistics Settings:");
		addOwn("tooltip.link.network", "Network:");

		addOwn("tooltip.gauge.settings", "Logistics Settings:");
		addOwn("tooltip.gauge.network", "Network:");
	}
	
	private void addDataTranslations()
	{
		var adjectives = getTextLines("adjectives.txt");

		for (int i = 0; i < adjectives.size(); i++)
		{
			var adjective = adjectives.get(i);

			if (!adjective.isEmpty())
				adjective = adjective.substring(0, 1).toUpperCase(Locale.ROOT) + adjective.substring(1);

			addOwn("data.adjective." + i, adjective);
		}

		var nouns = getTextLines("nouns.txt");

		for (int i = 0; i < nouns.size(); i++)
		{
			var noun = nouns.get(i);

			if (!noun.isEmpty())
				noun = noun.substring(0, 1).toUpperCase(Locale.ROOT) + noun.substring(1);

			addOwn("data.noun." + i, noun);
		}
	}
}
