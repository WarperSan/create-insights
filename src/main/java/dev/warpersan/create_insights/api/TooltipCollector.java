package dev.warpersan.create_insights.api;

import dev.warpersan.create_insights.CreateInsights;
import dev.warpersan.create_insights.api.interfaces.ITooltipProvider;
import dev.warpersan.create_insights.helpers.reflection.ReflectionHelper;
import net.minecraft.network.chat.Component;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Class responsible to collect tooltips
 */
public final class TooltipCollector
{
	private record Provider(ITooltipProvider instance, Component hook)
	{
		/**
		 * Gets the components for the provider
		 */
		public List<Component> components(WorldContext context)
		{
			return instance.provide(context);
		}

		/**
		 * Finds the index of the hook in the given components
		 */
		public int findHook(ArrayList<Component> components)
		{
			if (hook == null)
				return -1;

			for (var i = 0; i < components.size(); i++)
			{
				if (hook == components.get(i))
					return i;
			}

			return -1;
		}
	}

	private static final List<Provider> PROVIDERS = new ArrayList<>();
	private static final Map<Class<? extends ITooltipProvider>, Component> HOOKS = new HashMap<>();

	/**
	 * Adds the given provider
	 */
	public static <T extends ITooltipProvider> void addProvider(Class<T> clazz)
	{
		var instance = ReflectionHelper.newInstance(clazz);

		PROVIDERS.add(new Provider(instance, null));
	}

	/**
	 * Adds the given provider with a hook
	 */
	public static <T extends ITooltipProvider> void addHookedProvider(Class<T> clazz)
	{
		var instance = ReflectionHelper.newInstance(clazz);

		var hook = HOOKS.computeIfAbsent(clazz, c -> Component.empty());

		PROVIDERS.add(new Provider(instance, hook));
	}

	/**
	 * Gets the hook for the given provider
	 */
	@Nullable
	public static Component getHook(Class<? extends ITooltipProvider> clazz)
	{
		return HOOKS.get(clazz);
	}

	/**
	 * Collects the tooltips shown for the given context
	 */
	public static List<Component> collect(WorldContext context)
	{
		var components = new ArrayList<Component>();
		var hookedProviders = new ArrayList<Provider>();

		for (var provider : TooltipCollector.PROVIDERS)
		{
			if (provider.hook != null)
			{
				hookedProviders.add(provider);
				continue;
			}

			components.addAll(provider.components(context));
		}

		for (var provider : hookedProviders)
		{
			var subComponents = provider.components(context);

			if (subComponents.isEmpty())
				continue;

			var index = provider.findHook(components);

			if (index == -1)
			{
				CreateInsights.LOGGER.warn(
						"Failed to find the hook for the provider '{}'.",
						provider.instance.getClass()
				);
				continue;
			}

			components.addAll(index, subComponents);
			components.remove(index + subComponents.size());
		}

		return components;
	}
}