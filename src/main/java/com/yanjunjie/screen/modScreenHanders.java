package com.yanjunjie.screen;

import com.yanjunjie.YjjMod;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;

public class modScreenHanders {
    public static final ScreenHandlerType<dryingMachineScreenHander> DRYING_MACHINE_SCREEN_HANDLER =
            Registry.register(Registries.SCREEN_HANDLER,
                    new Identifier(YjjMod.MOD_ID, "drying_machine"), // 正确ID
                    new ExtendedScreenHandlerType<>(dryingMachineScreenHander::new));
    public static final void register(){

    }
}
