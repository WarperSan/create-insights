package dev.warpersan.create_insights.api;

import dev.warpersan.create_insights.api.interfaces.ITooltipProvider;
import net.minecraft.network.chat.Component;

import java.util.*;
import java.util.function.Supplier;

/**
 * Class responsible to collect tooltips
 */
public final class TooltipCollector
{
	private static final List<ITooltipProvider> PROVIDERS = new ArrayList<>();

	/**
	 * Adds the given provider
	 */
	public static void addProvider(Supplier<ITooltipProvider> provider)
	{
		PROVIDERS.add(provider.get());
	}

	/**
	 * Collects the tooltips shown for the given context
	 */
	public static List<Component> collect(TooltipContext context)
	{
		var components = new ArrayList<Component>();

		for (var provider : PROVIDERS)
		{
			var providerComponents = provider.provide(context);

			components.addAll(providerComponents);
		}

		return components;
	}
}