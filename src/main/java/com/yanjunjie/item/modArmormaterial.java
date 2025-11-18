package com.yanjunjie.item;

import com.yanjunjie.YjjMod;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Lazy;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Util;

import java.util.EnumMap;
import java.util.function.Supplier;

public enum modArmormaterial implements ArmorMaterial, StringIdentifiable {
    icer(
            "icer",  // 材料唯一名称
            20,     // 耐用性乘数
            // 各部位防护值映射（明确泛型为 ArmorItem.Type -> Integer）
            Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                map.put(ArmorItem.Type.BOOTS, 2);    // 靴子防护值
                map.put(ArmorItem.Type.LEGGINGS, 5); // 护腿防护值
                map.put(ArmorItem.Type.CHESTPLATE, 6);// 胸甲防护值
                map.put(ArmorItem.Type.HELMET, 2);   // 头盔防护值
            }),
            15,     // 附魔能力
            SoundEvents.ITEM_ARMOR_EQUIP_GENERIC, // 装备音效
            1.0F,   // 韧性
            0.0F,   // 击退抗性
            () -> Ingredient.ofItems(yjjitems.ice)  // 修复材料的延迟加载 Supplier
    ),
    coppers(
            "copper",  // 材料唯一名称
                    20,     // 耐用性乘数
            // 各部位防护值映射（明确泛型为 ArmorItem.Type -> Integer）
            Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
        map.put(ArmorItem.Type.BOOTS, 1);    // 靴子防护值
        map.put(ArmorItem.Type.LEGGINGS, 2); // 护腿防护值
        map.put(ArmorItem.Type.CHESTPLATE, 3);// 胸甲防护值
        map.put(ArmorItem.Type.HELMET, 1);   // 头盔防护值
    }),
            10,     // 附魔能力
    SoundEvents.ITEM_ARMOR_EQUIP_GENERIC, // 装备音效
            0.1F,   // 韧性
            0.1F,   // 击退抗性
            () -> Ingredient.ofItems(Items.COPPER_INGOT)  // 修复材料的延迟加载 Supplier
            );

    // 修正：CODEC 泛型为当前枚举类 modArmormaterial
    public static final StringIdentifiable.Codec<modArmormaterial> CODEC =
            StringIdentifiable.createCodec(modArmormaterial::values);

    // 各部位基础耐用性（原版逻辑，用于计算最终耐用性）
    private static final EnumMap<ArmorItem.Type, Integer> BASE_DURABILITY =
            Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                map.put(ArmorItem.Type.BOOTS, 13);
                map.put(ArmorItem.Type.LEGGINGS, 15);
                map.put(ArmorItem.Type.CHESTPLATE, 16);
                map.put(ArmorItem.Type.HELMET, 11);
            });

    // 成员变量修正：
    private final String name;
    private final int durabilityMultiplier;
    private final EnumMap<ArmorItem.Type, Integer> protectionAmounts; // 改为 EnumMap 存储各部位防护值
    private final int enchantability;
    private final SoundEvent equipSound;
    private final float toughness;
    private final float knockbackResistance;
    private final Lazy<Ingredient> repairIngredientSupplier; // 改为 Lazy 延迟加载修复材料

    // 构造函数修正：参数类型与枚举常量完全匹配
    modArmormaterial(String name,
                     int durabilityMultiplier,
                     EnumMap<ArmorItem.Type, Integer> protectionAmounts,
                     int enchantability,
                     SoundEvent equipSound,
                     float toughness,
                     float knockbackResistance,
                     Supplier<Ingredient> repairIngredientSupplier) {
        this.name = name;
        this.durabilityMultiplier = durabilityMultiplier;
        this.protectionAmounts = protectionAmounts;
        this.enchantability = enchantability;
        this.equipSound = equipSound;
        this.toughness = toughness;
        this.knockbackResistance = knockbackResistance;
        this.repairIngredientSupplier = new Lazy<>(repairIngredientSupplier); // 用 Lazy 包装延迟加载
    }

    // 方法修正：getDurability 需结合基础耐用性和乘数计算
    @Override
    public int getDurability(ArmorItem.Type type) {
        return BASE_DURABILITY.get(type) * this.durabilityMultiplier;
    }

    // 方法修正：getProtection 需从 EnumMap 中获取对应部位的防护值
    @Override
    public int getProtection(ArmorItem.Type type) {
        return this.protectionAmounts.get(type);
    }

    @Override
    public int getEnchantability() {
        return this.enchantability;
    }

    @Override
    public SoundEvent getEquipSound() {
        return this.equipSound;
    }

    // 方法修正：从 Lazy 中获取修复材料
    @Override
    public Ingredient getRepairIngredient() {
        return this.repairIngredientSupplier.get();
    }

    @Override
    public String getName() {
        return YjjMod.MOD_ID+":"+ name;
    }

    @Override
    public float getToughness() {
        return toughness;
    }

    @Override
    public float getKnockbackResistance() {
        return knockbackResistance;
    }

    @Override
    public String asString() {
        return YjjMod.MOD_ID+":"+ name;
    }
}