package com.folk.MakeHybridizationGreatAgain.mixins.early;

import net.minecraft.world.biome.BiomeGenBase;
import net.minecraftforge.common.BiomeDictionary;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import com.folk.MakeHybridizationGreatAgain.util.AdapterCounter;
import com.gtnewhorizon.cropsnh.tileentity.multi.MTEIndustrialFarm;

/**
 * 自适应环境适配器效果：当检测到适配器存在时，让机器认为身处所有群系。
 */
@Mixin(MTEIndustrialFarm.class)
public class Mixin_MTEIndustrialFarm_EnvEffect {

    @Redirect(
        method = "getNutrientScore",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraftforge/common/BiomeDictionary;getTypesForBiome(Lnet/minecraft/world/biome/BiomeGenBase;)[Lnet/minecraftforge/common/BiomeDictionary$Type;"),
        remap = false)
    private BiomeDictionary.Type[] mhga$allBiomesAreAvailable(BiomeGenBase biome) {
        MTEIndustrialFarm self = (MTEIndustrialFarm) (Object) this;
        if (AdapterCounter.getCount(self) > 0) {
            return BiomeDictionary.Type.values();
        }
        return BiomeDictionary.getTypesForBiome(biome);
    }
}
