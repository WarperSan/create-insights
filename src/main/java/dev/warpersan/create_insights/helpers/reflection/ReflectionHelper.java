package dev.warpersan.create_insights.helpers.reflection;

import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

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

	/**
	 * Creates a new instance of the given class
	 */
	@Nullable
	public static <T> T newInstance(@NotNull Class<T> clazz, Object... args)
	{
		Constructor<T> constructor;

		try
		{
			var types = Arrays.stream(args)
					.map(Object::getClass)
					.toArray(Class<?>[]::new);

			constructor = clazz.getConstructor(types);
		} catch (NoSuchMethodException e)
		{
			return null;
		}

		try
		{
			return constructor.newInstance(args);
		} catch (InstantiationException | IllegalAccessException | InvocationTargetException e)
		{
			return null;
		}
	}
}
