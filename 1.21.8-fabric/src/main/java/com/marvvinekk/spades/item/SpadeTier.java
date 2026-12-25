package com.marvvinekk.spades.item;

import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.BlockTags;

public enum SpadeTier {
	WOODEN("wooden", false, 65, 1.5F, 2.5F, -3.1F, 15, BlockTags.INCORRECT_FOR_WOODEN_TOOL, ItemTags.WOODEN_TOOL_MATERIALS),
	STONE("stone", false, 144, 3.0F, 3.5F, -3.1F, 5, BlockTags.INCORRECT_FOR_STONE_TOOL, ItemTags.STONE_TOOL_MATERIALS),
	COPPER("copper", false, 209, 3.75F, 3.5F, -3.1F, 18, BlockTags.INCORRECT_FOR_STONE_TOOL, ConventionalItemTags.COPPER_INGOTS),
	GOLDEN("golden", false, 35, 9.0F, 2.5F, -3.1F, 22, BlockTags.INCORRECT_FOR_STONE_TOOL, ItemTags.GOLD_TOOL_MATERIALS),
	IRON("iron", false, 275, 4.5F, 4.5F, -3.1F, 14, BlockTags.INCORRECT_FOR_IRON_TOOL, ItemTags.IRON_TOOL_MATERIALS),
	DIAMOND("diamond", false, 1717, 6.0F, 5.5F, -3.1F, 10, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, ItemTags.DIAMOND_TOOL_MATERIALS),
	NETHERITE("netherite", false, 2234, 7.0F, 6.5F, -3.1F, 15, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, ItemTags.NETHERITE_TOOL_MATERIALS),
	ENHANCED_WOODEN("wooden", true, 77, 2.5F, 3.5F, -3.0F, 17, BlockTags.INCORRECT_FOR_WOODEN_TOOL, ItemTags.WOODEN_TOOL_MATERIALS),
	ENHANCED_STONE("stone", true, 170, 4.5F, 4.5F, -3.0F, 7, BlockTags.INCORRECT_FOR_STONE_TOOL, ItemTags.STONE_TOOL_MATERIALS),
	ENHANCED_COPPER("copper", true, 234, 5.5F, 4.5F, -3.0F, 20, BlockTags.INCORRECT_FOR_STONE_TOOL, ConventionalItemTags.COPPER_INGOTS),
	ENHANCED_GOLDEN("golden", true, 42, 12.5F, 3.5F, -3.0F, 24, BlockTags.INCORRECT_FOR_STONE_TOOL, ItemTags.GOLD_TOOL_MATERIALS),
	ENHANCED_IRON("iron", true, 325, 6.5F, 5.5F, -3.0F, 16, BlockTags.INCORRECT_FOR_IRON_TOOL, ItemTags.IRON_TOOL_MATERIALS),
	ENHANCED_DIAMOND("diamond", true, 2029, 8.5F, 6.5F, -3.0F, 12, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, ItemTags.DIAMOND_TOOL_MATERIALS),
	ENHANCED_NETHERITE("netherite", true, 2640, 9.5F, 7.5F, -3.0F, 17, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, ItemTags.NETHERITE_TOOL_MATERIALS);

	private final String material;
	private final boolean enhanced;
	private final float attackDamage;
	private final float attackSpeed;
	private final ToolMaterial tier;

	SpadeTier(String material, boolean enhanced, int uses, float speed, float attackDamage, float attackSpeed, int enchantability, TagKey<Block> incorrect, TagKey<Item> repair) {
		this.material = material;
		this.enhanced = enhanced;
		this.attackDamage = attackDamage;
		this.attackSpeed = attackSpeed;
		this.tier = new ToolMaterial(incorrect, uses, speed, 0, enchantability, repair);
	}

	public String id() {
		return (enhanced ? "enhanced_" : "") + material + "_spade";
	}

	public ToolMaterial tier() {
		return tier;
	}

	public float attackDamage() {
		return attackDamage;
	}

	public float attackSpeed() {
		return attackSpeed;
	}

	public boolean fireResistant() {
		return "netherite".equals(material);
	}
}
