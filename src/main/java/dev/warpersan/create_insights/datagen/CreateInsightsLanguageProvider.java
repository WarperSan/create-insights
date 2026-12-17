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

	private static final String[] ADJECTIVES = new String[]{
			"long",
			"little",
			"small",
			"large",
			"second",
			"better",
			"best",
			"possible",
			"able",
			"known",
			"early",
			"present",
			"general",
			"common",
			"specific",
			"kind",
			"white",
			"close",
			"single",
			"similar",
			"required",
			"likely",
			"big",
			"strong",
			"natural",
			"personal",
			"physical",
			"positive",
			"private",
			"complete",
			"standard",
			"direct",
			"entire",
			"modern",
			"primary",
			"basic",
			"previous",
			"giving",
			"active",
			"equal",
			"hot",
			"useful",
			"glass",
			"pretty",
			"perfect",
			"popular",
			"powerful",
			"double",
			"proper",
			"finished",
			"medium",
			"focused",
			"fresh",
			"linear",
			"empty",
			"regular",
			"familiar",
			"quiet",
			"thick",
			"detailed",
			"willing",
			"fluid",
			"flat",
			"brief",
			"liquid",
			"advanced",
			"bright",
			"parallel",
			"famous",
			"cool",
			"visible",
			"careful",
			"concrete",
			"narrow",
			"sharp",
			"silent",
			"angry",
			"hidden",
			"silver",
			"steel",
			"smooth",
			"absolute",
			"attached",
			"creative",
			"accurate",
			"nervous",
			"calm",
			"valuable",
			"uniform",
			"helpful",
			"trained",
			"composed",
			"massive",
			"friendly",
			"plain",
			"favorite",
			"expert",
			"unusual",
			"proud",
			"frequent",
			"golden",
			"ultimate",
			"rough",
			"distant",
			"virtual",
			"honest",
			"guilty",
			"remote",
			"confused",
			"intent",
			"gentle",
			"reliable",
			"enormous",
			"amazing",
			"classic",
			"giant",
			"orange",
			"devoted",
			"genuine",
			"assured",
			"pleasant",
			"strict",
			"worthy",
			"circular",
			"shocked",
			"subtle",
			"mature",
			"educated",
			"discrete",
			"damaged",
			"handsome",
			"monthly",
			"exciting",
			"artistic",
			"purple",
			"robust",
			"cooked",
			"fitting",
			"generous",
			"super",
			"fancy",
			"lasting",
			"bold",
			"brave",
			"notable",
			"probable",
			"vague",
			"grounded",
			"elegant",
			"troubled",
			"loyal",
			"clever",
			"damp",
			"glorious",
			"boiling",
			"immense",
			"humble",
			"decisive",
			"costly",
			"heavenly",
			"gorgeous",
			"jealous",
			"metallic",
			"unaware",
			"admired",
			"cute",
			"exotic",
			"vivid",
			"polished",
			"tangible",
			"bronze",
			"cautious",
			"puzzled",
			"rotating",
			"deserted",
			"amused",
			"swift",
			"thankful",
			"crisp",
			"vicious",
			"moist",
			"honored",
			"awesome",
			"athletic",
			"stunning",
			"vigorous",
			"gifted",
			"cheerful",
			"daring",
			"splendid",
			"colorful",
			"worldly",
			"aromatic",
			"trusting",
			"tempting",
			"hopeful",
			"cultured",
			"acidic",
			"vibrant",
			"vacant",
			"anchored",
			"piercing",
			"gracious",
			"fruitful",
			"virtuous",
			"skinny",
			"agitated",
			"playful",
			"roasted",
			"alarmed",
			"eminent",
			"graceful",
			"gleaming",
			"wretched",
			"gripping",
			"sleepy",
			"gigantic",
			"unfolded",
			"slippery",
			"fabulous",
			"gloomy",
			"hairy",
			"violet",
			"creamy",
			"radiant",
			"joyful",
			"exalted",
			"subdued",
			"alarming",
			"merry",
			"canine",
			"terrific",
			"granular",
			"buzzing",
			"clumsy",
			"forceful",
			"pristine",
			"humming",
			"outgoing",
			"fragrant",
			"dazzling",
			"spirited",
			"frank",
			"chilly",
			"haunting",
			"luminous",
			"truthful",
			"dearest",
			"bulky",
			"lavish",
			"adept",
			"ornate",
			"serene",
			"scented",
			"majestic",
			"cloudy"
	};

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

		for (int i = 0; i < ADJECTIVES.length; i++)
		{
			var adjective = ADJECTIVES[i];

			if (!adjective.isEmpty())
				adjective = adjective.substring(0, 1).toUpperCase() + adjective.substring(1);

			addOwn("data.adjective." + i, adjective);
		}
	}
}
