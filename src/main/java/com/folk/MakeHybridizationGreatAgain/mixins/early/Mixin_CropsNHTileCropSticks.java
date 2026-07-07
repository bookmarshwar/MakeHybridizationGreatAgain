package com.folk.MakeHybridizationGreatAgain.mixins.early;

import static com.folk.MakeHybridizationGreatAgain.util.Utils.calculateOverclock;

import java.util.ArrayList;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.gtnewhorizon.cropsnh.api.SeedPlantingResult;

/**
 * 为 CropsNH 的作物方块 (TileEntityCropSticks) 添加超频(overclock)支持。
 * 对标 IC2 版 Mixin_TitleEntityCrop。
 */
@Mixin(com.gtnewhorizon.cropsnh.tileentity.TileEntityCropSticks.class)
public class Mixin_CropsNHTileCropSticks {

    @Unique
    private int overclock = 0;

    // 从 NBT 读取超频值
    @Inject(method = "readFromNBT", at = @At("RETURN"))
    private void readOverclockFromNBT(NBTTagCompound nbt, CallbackInfo ci) {
        this.overclock = nbt.getInteger("overclock");
    }

    // 将超频值写入 NBT
    @Inject(method = "writeToNBT", at = @At("RETURN"))
    private void writeOverclockToNBT(NBTTagCompound nbt, CallbackInfo ci) {
        nbt.setInteger("overclock", this.overclock);
    }

    // 种植种子时从种子 ItemStack 的 NBT 读取超频值
    @Inject(method = "tryPlantSeed", at = @At("RETURN"), remap = false)
    private void captureOverclockOnPlant(ItemStack seedStack, CallbackInfoReturnable<SeedPlantingResult> cir) {
        if (cir.getReturnValue() == SeedPlantingResult.SUCCESS && seedStack != null && seedStack.hasTagCompound()) {
            this.overclock = seedStack.getTagCompound()
                .getInteger("overclock");
        }
    }

    // 收获时按超频倍率翻倍产出
    @Inject(method = "harvest", at = @At("RETURN"), cancellable = true, remap = false)
    private void applyOverclockToHarvest(double dropMultiplier, CallbackInfoReturnable<ArrayList<ItemStack>> cir) {
        ArrayList<ItemStack> originalDrops = cir.getReturnValue();
        if (originalDrops == null || this.overclock <= 0) return;

        long multiplier = calculateOverclock(this.overclock);
        if (multiplier <= 1) return;

        ArrayList<ItemStack> multipliedDrops = new ArrayList<>();
        for (ItemStack drop : originalDrops) {
            for (long i = 0; i < multiplier; i++) {
                multipliedDrops.add(drop.copy());
            }
        }
        cir.setReturnValue(multipliedDrops);
    }
}
