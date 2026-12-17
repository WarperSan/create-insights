package dev.warpersan.create_insights.tooltips.builders;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

import java.util.UUID;

public final class UUIDBuilder
{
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

	/**
	 * Enum used to define the format of the UUID
	 */
	@SuppressWarnings("SpellCheckingInspection")
	private enum UUIDFormat
	{
		HUMAN,
		RAW
	}

	private final UUID uuid;
	private final UUIDFormat format;

	private UUIDBuilder(UUID uuid, UUIDFormat format)
	{
		this.uuid = uuid;
		this.format = format;
	}

	/**
	 * Creates a builder for a human readable UUID
	 */
	public static UUIDBuilder human(UUID uuid)
	{
		return new UUIDBuilder(uuid, UUIDFormat.HUMAN);
	}

	private static MutableComponent getFormatted(UUID uuid, UUIDFormat format)
	{
		if (format == UUIDFormat.RAW)
			return Component.literal(uuid.toString());

		if (format == UUIDFormat.HUMAN)
		{
			var upperIndex = Math.toIntExact(uuid.getMostSignificantBits() & 0xFF);
			var lowerIndex = Math.toIntExact(uuid.getLeastSignificantBits() & 0xFF);

			var adjective = ADJECTIVES[upperIndex % ADJECTIVES.length];
			var noun = ADJECTIVES[lowerIndex % ADJECTIVES.length];

			if (!adjective.isEmpty())
				adjective = adjective.substring(0, 1).toUpperCase() + adjective.substring(1);

			if (!noun.isEmpty())
				noun = noun.substring(0, 1).toUpperCase() + noun.substring(1);

			return Component.literal(adjective + " " + noun);
		}

		throw new IllegalArgumentException("Invalid UUID format");
	}

	/**
	 * Creates a component with the gathered information
	 */
	public MutableComponent component()
	{
		return getFormatted(uuid, format);
	}
}
