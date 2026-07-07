package com.folk.MakeHybridizationGreatAgain.loader;

import net.minecraft.item.ItemStack;

import com.folk.MakeHybridizationGreatAgain.blocks.BlockAdaptiveEnvironmentAdapter;

import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.enums.GTValues;

public class BlocksLoader {

    public static BlockAdaptiveEnvironmentAdapter ADAPTIVE_ADAPTER = new BlockAdaptiveEnvironmentAdapter();

    public BlocksLoader(FMLPreInitializationEvent event) {
        IRegistry();
    }

    private static void IRegistry() {
        // 注册方块及 ItemBlock（ItemCasings 支持 meta）

        // 为每个等级注册对应的物品名（供 GT 配方使用）
        for (int meta = BlockAdaptiveEnvironmentAdapter.MIN_TIER; meta
            <= BlockAdaptiveEnvironmentAdapter.MAX_TIER; meta++) {
            GameRegistry
                .registerCustomItemStack("自适应环境适配器" + GTValues.VN[meta], new ItemStack(ADAPTIVE_ADAPTER, 1, meta));
        }
    }
}
