package dev.warpersan.create_insights;

import com.mojang.logging.LogUtils;
import dev.warpersan.create_insights.config.ClientConfig;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(CreateInsights.MOD_ID)
public class CreateInsights
{
	public static final String MOD_ID = "create_insights";
	public static final Logger LOGGER = LogUtils.getLogger();

	public CreateInsights(ModContainer modContainer)
	{
		modContainer.registerConfig(ModConfig.Type.CLIENT, ClientConfig.SPEC);
	}
}
