package dev.warpersan.create_insights.network;

import com.simibubi.create.content.processing.burner.BlazeBurnerBlockEntity;
import com.simibubi.create.content.redstone.diodes.BrassDiodeBlockEntity;
import dev.warpersan.create_insights.CreateInsights;
import dev.warpersan.create_insights.helpers.reflection.ReflectionHelper;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.Objects;
import java.util.function.IntFunction;

/**
 * List of every field that a client can request from the server
 */
public enum ServerField
{
	/**
	 * Value used exclusively to handle unknown fields
	 * @implNote Never send this value
	 */
	UNKNOWN(-1, null, null),

	BLAZE_BURNER_REMAINING_BURN_TIME(1, BlazeBurnerBlockEntity.class, "remainingBurnTime"),
	BRASS_DIODE_MAX_TIME_VALUE(2, BrassDiodeBlockEntity.class, "maxState.value");

	private final int id;

	@Nullable
	private final Class<?> clazz;

	@Nullable
	private final String field;

	ServerField(int id, @Nullable Class<?> clazz, @Nullable String field)
	{
		this.id = id;
		this.clazz = clazz;
		this.field = field;
	}

	/**
	 * Gets the id of this field
	 */
	public int id()
	{
		return id;
	}

	/**
	 * Gets the value of the field on the given object
	 */
	@Nullable
	public Object getValue(@NotNull Object object)
	{
		Objects.requireNonNull(object);

		if (clazz == null || field == null)
		{
			CreateInsights.LOGGER.warn(
					"Tried to read '{}', but no class or field was specified.",
					this.name()
			);
			return null;
		}

		return ReflectionHelper.getValue(object, clazz, field);
	}

	private static final IntFunction<ServerField> BY_ID = ByIdMap.sparse(
			ServerField::id,
			ServerField.values(),
			UNKNOWN
	);

	public static final StreamCodec<ByteBuf, ServerField> CODEC = ByteBufCodecs.idMapper(
			ServerField.BY_ID,
			ServerField::id
	);
}
