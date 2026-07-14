package com.folk.MakeHybridizationGreatAgain.crops;

import com.gtnewhorizon.cropsnh.crops.abstracts.NHCropCard;
import com.gtnewhorizon.cropsnh.loaders.CropLoader;
import com.gtnewhorizon.cropsnh.utility.OreDictHelper;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.BiomeDictionary;

import java.awt.*;

public class TestCrop extends NHCropCard {
    public TestCrop() {
        super("testcrop", new Color(0x00FF00), new Color(0x008800));
        this.addDrop(OreDictHelper.getCopiedOreStack("gemDiamond", 1), 100_00);
        this.addLikedBiomes(BiomeDictionary.Type.FOREST);
    }

    @Override
    public int getTier() {
        return 2;
    }

    @Override
    public int getGrowthDuration() {
        return 800;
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
