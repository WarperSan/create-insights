package dev.warpersan.create_insights.api.data;

import com.simibubi.create.content.equipment.goggles.GogglesItem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;

import javax.annotation.Nullable;

/**
 * Class holding information related to the world requesting the tooltip
 */
public final class WorldContext
{
	private final Level level;
	private final Player player;
	private final BlockHitResult blockHit;

	public WorldContext(Level level, Player player, BlockHitResult blockHit)
	{
		this.level = level;
		this.player = player;
		this.blockHit = blockHit;
	}

	/**
	 * Gets the level
	 */
	public Level level()
	{
		return level;
	}

	/**
	 * Gets the player
	 */
	public Player player()
	{
		return player;
	}

	/**
	 * Gets the block hit
	 */
	public BlockHitResult hit()
	{
		return blockHit;
	}

	/**
	 * Defines if the player is wearing goggles
	 */
	@SuppressWarnings("BooleanMethodIsAlwaysInverted")
	public boolean isWearingGoggles()
	{
		return GogglesItem.isWearingGoggles(player);
	}

	/**
	 * Gets the targeted block entity
	 */
	@Nullable
	public <T> T getBlockEntity(Class<T> clazz)
	{
		var pos = hit().getBlockPos();
		var blockEntity = level.getBlockEntity(pos);

		if (blockEntity == null)
			return null;

		if (!clazz.isInstance(blockEntity))
			return null;

		return clazz.cast(blockEntity);
	}
}
