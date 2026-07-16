package com.folk.MakeHybridizationGreatAgain.loader;

import com.folk.MakeHybridizationGreatAgain.api.MHGACrops;
import com.folk.MakeHybridizationGreatAgain.crops.TestCrop;
import com.gtnewhorizon.cropsnh.farming.registries.CropRegistry;

public class SeedsLoader {

    public static void preInit() {
        CropRegistry.instance.register(MHGACrops.TestCrop = new TestCrop());
    }

}
