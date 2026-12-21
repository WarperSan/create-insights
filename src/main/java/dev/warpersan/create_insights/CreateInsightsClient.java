package dev.warpersan.create_insights;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = CreateInsights.MOD_ID, dist = Dist.CLIENT)
public class CreateInsightsClient
{
	public CreateInsightsClient(ModContainer modContainer)
	{
		modContainer.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
	}
}