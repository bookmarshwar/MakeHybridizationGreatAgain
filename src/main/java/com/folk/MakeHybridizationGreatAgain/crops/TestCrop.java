package com.folk.MakeHybridizationGreatAgain.crops;

import com.gtnewhorizon.cropsnh.crops.abstracts.NHCropCard;

import cpw.mods.fml.common.registry.GameRegistry;

import net.minecraft.item.ItemStack;
import net.minecraftforge.common.BiomeDictionary;

import java.awt.*;

public class TestCrop extends NHCropCard {

    public TestCrop() {

        super("testcrop", new Color(0x00FF00), new Color(0x008800));
        ItemStack silicon = new ItemStack(
            GameRegistry.findItem("GalacticraftCore", "item.basicItem"), 1, 2);
        this.addDrop(silicon, 5_00);
        this.addLikedBiomes(BiomeDictionary.Type.FOREST);
    }

    @Override
    public int getTier() {
        return 8;
    }

    @Override
    public int getGrowthDuration() {
        return 114514;
    }
    @Override
    public String getUnlocalizedName() {
        return "测试";  // "cropsnh_crops.testcrop"
    }
    @Override
    public int getMaxGrowthStage() {
        return 4;
    }

    // 贴图路径改为你的 mod ID

}
