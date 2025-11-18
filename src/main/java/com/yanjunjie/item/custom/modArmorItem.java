package com.yanjunjie.item.custom;

import com.google.common.collect.ImmutableMap;
import com.yanjunjie.item.modArmormaterial;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.text.Text;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import oshi.annotation.concurrent.Immutable;

import java.util.List;
import java.util.Map;

public class modArmorItem extends ArmorItem {
    private static final ImmutableMap<ArmorMaterial, StatusEffectInstance> armorEffect=
            (new ImmutableMap.Builder<ArmorMaterial,StatusEffectInstance>())
                    .put(modArmormaterial.icer,new StatusEffectInstance(StatusEffects.SPEED,1000,1,
                            false,false,true))
                    .put(modArmormaterial.coppers,new StatusEffectInstance(StatusEffects.NIGHT_VISION,1000,1,false
                    ,false,true)).build();

    public modArmorItem(ArmorMaterial material, Type type, Settings settings) {
        super(material, type, settings);
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        if(!world.isClient()){
            if(entity instanceof PlayerEntity player){
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION,1000,1,
                        false,false,true));
            }

            if(entity instanceof PlayerEntity player && isFullArmor(player)){
                giveEffect(player);
            }
        }

        super.inventoryTick(stack, world, entity, slot, selected);
    }


    private boolean hasCorrectArmorOn(ArmorMaterial armorMaterial, PlayerEntity player) {
        for (ItemStack armorStack : player.getInventory().armor) {
            if (!(armorStack.getItem() instanceof ArmorItem)) {
                return false;
            }
        }

        ArmorItem boots = ((ArmorItem)player.getInventory().getArmorStack(0).getItem());
        ArmorItem leggings = ((ArmorItem)player.getInventory().getArmorStack(1).getItem());
        ArmorItem breastplate = ((ArmorItem)player.getInventory().getArmorStack(2).getItem());
        ArmorItem helmet = ((ArmorItem)player.getInventory().getArmorStack(3).getItem());

        return helmet.getMaterial() == material && breastplate.getMaterial() == material &&
                leggings.getMaterial() == material && boots.getMaterial() == material;
    }

    private void giveEffect(PlayerEntity player) {
        for(Map.Entry<ArmorMaterial,StatusEffectInstance> entry:armorEffect.entrySet()){
            if(hasCorrectArmorOn(entry.getKey(),player)){
                if(!player.hasStatusEffect(entry.getValue().getEffectType())||true){
                    player.addStatusEffect(new StatusEffectInstance(entry.getValue()));
                    if(((ArmorItem)player.getInventory().getArmorStack(0).getItem()).getMaterial()==modArmormaterial.icer){
                        //player.addStatusEffect(new StatusEffectInstance(StatusEffects.HEALTH_BOOST,300,1,false,false,true));
                        player.addStatusEffect(new StatusEffectInstance(StatusEffects.HASTE,300,1,false,false,true));
                        player.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH,300,1,false,false,true));
                        player.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION,300,1,false,false,true));
                        player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE,300,1,false,false,true));
                        //player.addStatusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION,300,1,false,false,true));
                        player.addStatusEffect(new StatusEffectInstance(StatusEffects.GLOWING,300,1,false,false,true));
                    }
                }
            }
        }

    }

    private boolean isFullArmor(PlayerEntity player) {
        ItemStack head=player.getInventory().getArmorStack(0);
        ItemStack h2=player.getInventory().getArmorStack(1);
        ItemStack h3=player.getInventory().getArmorStack(2);
        ItemStack h4=player.getInventory().getArmorStack(3);

        return !head.isEmpty()&&!h3.isEmpty()&&!h2.isEmpty()&&!h4.isEmpty();
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.translatable("item.yjj-mod.icearmor.tooltip"));
        super.appendTooltip(stack, world, tooltip, context);
    }

    public static void register(){

    }
}