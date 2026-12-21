package dev.warpersan.create_insights.api;

import dev.warpersan.create_insights.api.data.WorldContext;
import dev.warpersan.create_insights.api.interfaces.ITooltipProvider;
import dev.warpersan.create_insights.config.ClientConfig;
import dev.warpersan.create_insights.helpers.reflection.ReflectionHelper;
import net.minecraft.network.chat.Component;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/**
 * Class responsible to collect tooltips
 */
public final class TooltipCollector
{
	private static final List<ITooltipProvider> PROVIDERS = new ArrayList<>();
	private static final Map<ITooltipProvider, Component> HOOKED_PROVIDERS = new IdentityHashMap<>();
	private static final Map<Class<? extends ITooltipProvider>, Component> HOOKS = new HashMap<>();

	/**
	 * Adds the given provider with an enabled setting
	 */
	public static <T extends ITooltipProvider> void addProvider(Class<T> clazz)
	{
		var instance = ReflectionHelper.newInstance(clazz);

		PROVIDERS.add(instance);
	}

	/**
	 * Adds the given provider with a hook and an enabled setting
	 */
	public static <T extends ITooltipProvider> void addHookedProvider(Class<T> clazz)
	{
		var instance = ReflectionHelper.newInstance(clazz);

		var hook = HOOKS.computeIfAbsent(clazz, c -> Component.empty());

		PROVIDERS.add(instance);
		HOOKED_PROVIDERS.put(instance, hook);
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
		var hookedProviders = new ArrayList<ITooltipProvider>();

		for (var provider : PROVIDERS)
		{
			if (!ClientConfig.CONFIG.isProviderEnabled(provider.getClass()))
				continue;

			if (HOOKED_PROVIDERS.containsKey(provider))
			{
				hookedProviders.add(provider);
				continue;
			}

			components.addAll(provider.provide(context));
		}

		for (var provider : hookedProviders)
		{
			var hook = HOOKED_PROVIDERS.get(provider);
			var index = -1;

			for (var i = 0; i < components.size(); i++)
			{
				if (hook != components.get(i))
					continue;

				index = i;
				break;
			}

			if (index == -1)
				continue;

			var subComponents = provider.provide(context);

			components.addAll(index, subComponents);
			components.remove(index + subComponents.size());
		}

		return components;
	}
}