package dev.warpersan.create_insights.helpers;

import dev.warpersan.create_insights.helpers.reflection.FieldCache;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;

/**
 * Class responsible to offer functions for reflection
 */
public class ReflectionHelper
{
	private static final FieldCache FIELD_CACHE = new FieldCache();

	/**
	 * Gets the instance value of the given field
	 */
	@Nullable
	public static <T> T getValue(
			@NotNull Object object,
			@NotNull Class<?> targetClass,
			@NotNull String fieldName,
			@NotNull Class<? extends T> targetClassValue
	)
	{
		var value = getValue(object, targetClass, fieldName);

		if (value == null)
			return null;

		return targetClassValue.cast(value);
	}

	/**
	 * Gets the instance value of the given field
	 */
	@Nullable
	public static Object getValue(@NotNull Object object, @NotNull Class<?> targetClass, @NotNull String fieldName)
	{
		return getValue(object, targetClass.getName(), fieldName);
	}

	/**
	 * Gets the instance value of the given field
	 */
	@Nullable
	public static Object getValue(@NotNull Object object, @NotNull String className, @NotNull String fieldName)
	{
		var parts = fieldName.split("\\.", 2);
		var field = FIELD_CACHE.get(className, parts[0]);

		if (field == null)
			return null;

		try
		{
			var value = field.get(object);

			if (parts.length == 1)
				return value;

			var subClassName = field.getType().getName();

			return getValue(value, subClassName, parts[1]);
		} catch (IllegalAccessException e)
		{
			return null;
		}
	}
}
