package com.folk.MakeHybridizationGreatAgain.blocks;

import java.util.List;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import gregtech.api.enums.Textures;
import gregtech.api.enums.VoltageIndex;
import gregtech.common.blocks.BlockCasingsAbstract;
import gregtech.common.blocks.ItemCasings;
import gregtech.common.blocks.MaterialCasings;

/**
 * 自适应环境适配器方块。
 * 放入工业农场结构后，可使机器无视所有作物环境需求（群系、光照、湿度等）。
 * 不依赖 CropsNH 的 IFUpgradeElement，由 Mixin 在 checkMachine 中手动识别。
 */
public class BlockAdaptiveEnvironmentAdapter extends BlockCasingsAbstract {

    /** 最大可放置数量 */
    public final static int MAX_COUNT = 1;
    /** 功耗提升倍率 */
    public final static double BASE_POWER_INCREASE = 0.5d;
    /** 最低等级 MV */
    public final static int MIN_TIER = VoltageIndex.MV;
    /** 最高等级 UXV */
    public final static int MAX_TIER = VoltageIndex.UXV;

    @SideOnly(Side.CLIENT)
    protected IIcon[] mTopIcons;
    @SideOnly(Side.CLIENT)
    protected IIcon[] mSideIcons;
    @SideOnly(Side.CLIENT)
    protected IIcon[] mBottomIcons;

    /** 侧面的贴图路径前缀 */
    private final String textureSideBase;
    /** 顶面的贴图路径前缀 */
    private final String textureTopBase;

    public BlockAdaptiveEnvironmentAdapter() {
        super(ItemCasings.class, "adaptiveEnvironmentAdapter", MaterialCasings.INSTANCE);
        // 暂时复用 CropsNH 环境升级模块的贴图
        this.textureSideBase = "cropsnh:industrialFarm/sides/";
        this.textureTopBase = "cropsnh:industrialFarm/environmentalEnhancementUnit/";
        int tierCount = MAX_TIER - MIN_TIER + 1;
        this.mTopIcons = new IIcon[Math.max(16, MAX_TIER + 1)];
        this.mSideIcons = new IIcon[Math.max(16, MAX_TIER + 1)];
        this.mBottomIcons = new IIcon[Math.max(16, MAX_TIER + 1)];
        // 为每个等级注册 meta
        for (int meta = MIN_TIER; meta <= MAX_TIER; meta++) {
            this.register(meta, null);
        }
    }

    @Override
    public void addInformation(ItemStack stack, EntityPlayer player, List<String> tooltip, boolean advancedTooltips) {
        // 功能描述
        tooltip.add("兽人科技,你先别管");
        tooltip.add("为你的机器省去环境要求,你的机器经过该项升级可以获得自适应环境的能力");
        // 数量限制
        tooltip.add("每台机器最多放置一个");
    }

    @Override
    public int damageDropped(int metadata) {
        return Math.max(MIN_TIER, Math.min(MAX_TIER, metadata));
    }

    @Override
    public void getSubBlocks(Item aItem, CreativeTabs aCreativeTab, List<ItemStack> aList) {
        for (int meta = MIN_TIER; meta <= MAX_TIER; meta++) {
            aList.add(new ItemStack(this, 1, meta));
        }
    }

    @Override
    @SideOnly(Side.CLIENT)
    public IIcon getIcon(int side, int meta) {
        // meta 超出范围时使用默认钢外壳贴图
        if (meta < MIN_TIER || meta > MAX_TIER) {
            return Textures.BlockIcons.MACHINE_CASING_SOLID_STEEL.getIcon();
        }
        return switch (side) {
            // 底面
            case 0 -> this.mBottomIcons[meta] != null ? this.mBottomIcons[meta]
                : Textures.BlockIcons.MACHINE_CASING_SOLID_STEEL.getIcon();
            // 顶面
            case 1 -> this.mTopIcons[meta] != null ? this.mTopIcons[meta]
                : Textures.BlockIcons.MACHINE_CASING_SOLID_STEEL.getIcon();
            // 侧面
            default -> this.mSideIcons[meta] != null ? this.mSideIcons[meta]
                : Textures.BlockIcons.MACHINE_CASING_SOLID_STEEL.getIcon();
        };
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void registerBlockIcons(IIconRegister register) {
        // 侧面复用 CropsNH 工业农场的侧面贴图
        for (int tier = MIN_TIER; tier <= MAX_TIER; tier++) {
            this.mSideIcons[tier] = register.registerIcon(this.textureSideBase + tier);
        }
        // 顶底面复用 CropsNH 环境升级模块的贴图
        for (int tier = MIN_TIER; tier <= MAX_TIER; tier++) {
            this.mTopIcons[tier] = register.registerIcon(this.textureTopBase + tier);
        }
        // 底面直接复制顶面
        System.arraycopy(mTopIcons, 0, this.mBottomIcons, 0, this.mTopIcons.length);
    }

}
