package dev.warpersan.create_insights.api.data;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandler;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Class that holds item stacks
 */
public final class ItemStackBag
{
	private final List<ItemStack> stacks;

	public ItemStackBag()
	{
		this.stacks = new ArrayList<>();
	}

	/**
	 * Adds the given stack
	 */
	public void add(ItemStack stack)
	{
		if (stack.isEmpty())
			return;

		var item = stack.getItem();

		for (var itemStack : this.stacks)
		{
			if (itemStack.getItem() != item)
				continue;

			itemStack.grow(stack.getCount());
			return;
		}

		var copy = stack.copy();

		this.stacks.add(copy);
	}

	/**
	 * Adds all the stacks of the given handler
	 */
	public void addAll(IItemHandler handler)
	{
		for (int i = 0; i < handler.getSlots(); i++)
		{
			var stack = handler.getStackInSlot(i);

			this.add(stack);
		}
	}

	/**
	 * Checks if no item was added
	 */
	public boolean isEmpty()
	{
		return stacks.isEmpty();
	}

	/**
	 * Gets an iterator over the stacks
	 */
	public List<ItemStack> items()
	{
		return Collections.unmodifiableList(stacks);
	}
}
