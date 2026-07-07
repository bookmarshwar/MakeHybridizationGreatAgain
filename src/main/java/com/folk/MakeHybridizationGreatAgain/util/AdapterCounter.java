package com.folk.MakeHybridizationGreatAgain.util;

import java.util.Map;
import java.util.WeakHashMap;

import com.gtnewhorizon.cropsnh.tileentity.multi.MTEIndustrialFarm;

public class AdapterCounter {

    private static final Map<MTEIndustrialFarm, Integer> counts = new WeakHashMap<>();

    public static int getCount(MTEIndustrialFarm machine) {
        return counts.getOrDefault(machine, 0);
    }

    public static void increment(MTEIndustrialFarm machine) {
        counts.merge(machine, 1, Integer::sum);
    }
}
