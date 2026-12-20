package dev.warpersan.create_insights.tooltips.builders;

import dev.warpersan.create_insights.CreateInsights;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

import java.util.UUID;

/**
 * Builder used to convert a {@link UUID} into a readable format
 */
public final class UUIDBuilder
{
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

			var adjective = Component.translatableWithFallback(
					CreateInsights.MOD_ID + ".data.adjective." + upperIndex,
					"???"
			);

			var noun = Component.translatableWithFallback(
					CreateInsights.MOD_ID + ".data.noun." + lowerIndex,
					"???"
			);

			return new InsightsBuilder()
					.add(adjective)
					.space()
					.add(noun)
					.component();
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
