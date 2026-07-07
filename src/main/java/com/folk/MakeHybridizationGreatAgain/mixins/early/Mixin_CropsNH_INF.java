package com.folk.MakeHybridizationGreatAgain.mixins.early;

import static com.folk.MakeHybridizationGreatAgain.util.Utils.calculateOverclock;

import java.util.List;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumChatFormatting;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(com.gtnewhorizon.cropsnh.items.ItemGenericSeed.class)
public class Mixin_CropsNH_INF {

    @Inject(
        method = "addInformation",
        at = @At(
            value = "INVOKE",
            target = "Lcom/gtnewhorizon/cropsnh/api/ICropCard;getCrossingThreshold()F",
            shift = At.Shift.BEFORE),
        remap = false)
    public void addInformation(ItemStack stack, EntityPlayer player, List<String> toolTip,
        boolean showAdvancedItemTooltips, CallbackInfo ci) {
        int overclock = getOverclockFromStack(stack);

        // 使用与原版相似的颜色格式
        toolTip.add(
            String.format("%s- %s: %d%s", EnumChatFormatting.GREEN, "Overclock", overclock, EnumChatFormatting.RESET));
        // 添加一行说明，让玩家知道这是什么
        if (overclock <= 0) {
            overclock = 1;
        }
        toolTip.add("§7超频效果: 产出率" + calculateOverclock(overclock) * 100 + "%");
    }

    @Inject(method = "getSubItems", at = @At("TAIL"))
    public void getSubItems(Item item, CreativeTabs creativeTab, List list, CallbackInfo ci) {
        for (Object obj : list) {
            if (obj instanceof ItemStack) {
                ItemStack stack = (ItemStack) obj;
                if (!stack.hasTagCompound()) {
                    stack.setTagCompound(new NBTTagCompound());
                }
                stack.getTagCompound()
                    .setInteger("overclock", 100);
            }
        }
    }

    private static int getOverclockFromStack(ItemStack is) {

        return is.getTagCompound() == null ? -1
            : is.getTagCompound()
                .getInteger("overclock");
    }
}
