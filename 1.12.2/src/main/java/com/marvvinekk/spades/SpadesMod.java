package com.marvvinekk.spades;

import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.Mod;

import net.minecraft.item.ItemStack;

import com.marvvinekk.spades.init.SpadesItems;

@Mod(modid = SpadesMod.MODID, name = "Spades 3x3!", version = SpadesMod.VERSION, acceptedMinecraftVersions = "[1.12.2]")
public class SpadesMod {
	public static final String MODID = "spades";
	public static final String VERSION = "2.3";

	@Mod.EventHandler
	public void init(FMLInitializationEvent event) {
		OreDictionary.registerOre("es", new ItemStack(SpadesItems.ENHANCED_STICK, 1, OreDictionary.WILDCARD_VALUE));
	}
}
