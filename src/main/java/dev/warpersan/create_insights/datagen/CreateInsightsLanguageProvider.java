package dev.warpersan.create_insights.datagen;

import dev.warpersan.create_insights.CreateInsights;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

/**
 * Class that generates the language file of the mod
 */
public final class CreateInsightsLanguageProvider extends LanguageProvider
{
	private static final String MOD_ID = CreateInsights.MOD_ID;

	public CreateInsightsLanguageProvider(PackOutput output)
	{
		super(output, MOD_ID, "en_us");
	}

	private void addOwn(String key, String value)
	{
		add(MOD_ID + "." + key, value);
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
	}
}
