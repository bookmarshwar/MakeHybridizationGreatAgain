package com.folk.MakeHybridizationGreatAgain.api;

import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.client.event.RenderWorldEvent;
import net.minecraftforge.client.event.RenderWorldLastEvent;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
//提供渲染方法
@SideOnly(value = Side.CLIENT)
public interface IRender {

    //在世界渲染之后渲染
    @SideOnly(Side.CLIENT)
    public void onRenderWorldLast(TileEntity te, RenderWorldLastEvent event);
    @SideOnly(Side.CLIENT)
    public void onRenderBlockPre(TileEntity te, RenderWorldEvent event);
}
