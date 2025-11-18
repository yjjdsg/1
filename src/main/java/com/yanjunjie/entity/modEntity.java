package com.yanjunjie.entity;

import com.yanjunjie.YjjMod;
import com.yanjunjie.block.modBlocks;
import com.yanjunjie.entity.custom.modTiger;
import com.yanjunjie.screen.dryingMachineScreenHander;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;

public class modEntity {


        public static final EntityType<modTiger> TIGER = Registry.register(Registries.ENTITY_TYPE,
                new Identifier(YjjMod.MOD_ID, "tiger"),
                FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, modTiger::new)
                        .dimensions(EntityDimensions.fixed(1f, 1f)).build());
//    // 2 个用法
//

    public static final BlockEntityType<dryingMachineBlockEntity> DRYING_MACHINE_BLOCK_ENTITY =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, new Identifier(YjjMod.MOD_ID, "drying_machine"),
                    FabricBlockEntityTypeBuilder.create(dryingMachineBlockEntity::new,
                            modBlocks.drying_Machine).build());
// 1个用法 新 *
// 1 个用法 新 *

    public static void registerEntities() {
        // 确保注册方法被调用（在Mod主类中调用）
    }
}
