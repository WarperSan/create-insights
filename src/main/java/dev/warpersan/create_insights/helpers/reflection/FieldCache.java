package dev.warpersan.create_insights.helpers.reflection;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Cache for storing and retrieving fields by their name
 */
public final class FieldCache
{
	private final Map<String, Field> map = new ConcurrentHashMap<>();

	/**
	 * Gets the field with the given name from the given class
	 */
	@Nullable
	public Field get(@NotNull String className, @NotNull String fieldName)
	{
		var key = className + "#" + fieldName;

		return map.computeIfAbsent(key, k -> compute(className, fieldName));
	}

	/**
	 * Computes the field of the given path
	 */
	@Nullable
	private static Field compute(@NotNull String className, @NotNull String fieldName)
	{
		try
		{
			var clazz = Class.forName(className);
			var field = clazz.getDeclaredField(fieldName);

			field.setAccessible(true);

			return field;
		} catch (ClassNotFoundException | NoSuchFieldException e)
		{
			return null;
		}
	}
}
