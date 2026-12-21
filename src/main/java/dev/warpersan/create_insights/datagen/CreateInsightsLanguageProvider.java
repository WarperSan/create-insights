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
		addOwn("configuration.title", "Create: Insights Configs");
		addOwn("configuration.section.create_insights.common.toml", "Create: Insights Configs");
		addOwn("configuration.section.create_insights.common.toml.title", "Create: Insights Configs");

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

		addOwn("tooltip.ticker.settings", "Logistics Settings:");
		addOwn("tooltip.ticker.network", "Network:");

		addOwn("tooltip.link.settings", "Logistics Settings:");
		addOwn("tooltip.link.network", "Network:");

		addOwn("tooltip.gauge.settings", "Logistics Settings:");
		addOwn("tooltip.gauge.network", "Network:");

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
