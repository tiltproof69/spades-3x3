package com.marvvinekk.spades;

import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ClientModInitializer;

import com.marvvinekk.spades.area.AreaPreviewClient;

@Environment(EnvType.CLIENT)
public class SpadesClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		AreaPreviewClient.init();
	}
}
