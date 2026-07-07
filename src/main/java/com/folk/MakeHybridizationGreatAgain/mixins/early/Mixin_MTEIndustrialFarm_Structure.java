package com.folk.MakeHybridizationGreatAgain.mixins.early;

import static com.gtnewhorizon.structurelib.structure.StructureUtility.ofBlock;
import static com.gtnewhorizon.structurelib.structure.StructureUtility.ofChain;
import static com.gtnewhorizon.structurelib.structure.StructureUtility.onElementPass;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

import net.minecraft.block.Block;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.folk.MakeHybridizationGreatAgain.blocks.BlockAdaptiveEnvironmentAdapter;
import com.folk.MakeHybridizationGreatAgain.loader.BlocksLoader;
import com.folk.MakeHybridizationGreatAgain.util.AdapterCounter;
import com.gtnewhorizon.cropsnh.tileentity.multi.MTEIndustrialFarm;
import com.gtnewhorizon.structurelib.structure.IStructureDefinition;
import com.gtnewhorizon.structurelib.structure.IStructureElement;
import com.gtnewhorizon.structurelib.structure.IStructureElementChain;
import com.gtnewhorizon.structurelib.structure.StructureDefinition;

/**
 * 为工业农场的 STRUCTURE_DEFINITION 追加自适应环境适配器升级项。
 * 绕过 private 的 IFUpgradeElement，用 StructureLib 公开 API 直接构造等效元素。
 */
@Mixin(MTEIndustrialFarm.class)
public class Mixin_MTEIndustrialFarm_Structure {

    private static boolean mhga$patched = false;

    @Inject(method = "getStructureDefinition", at = @At("RETURN"), cancellable = true, remap = false)
    private void mhga$addUpgradeElement(CallbackInfoReturnable<IStructureDefinition<MTEIndustrialFarm>> cir) {

        if (mhga$patched) return;
        mhga$patched = true;

        // 1. 获取当前结构定义
        StructureDefinition<MTEIndustrialFarm> def = (StructureDefinition<MTEIndustrialFarm>) cir.getReturnValue();

        // 2. 获取 elements map，取出 'U' 的 ofChain
        Map<Character, IStructureElement<MTEIndustrialFarm>> elements = def.getElements();
        IStructureElement<MTEIndustrialFarm> uElem = elements.get('U');

        if (!(uElem instanceof IStructureElementChain)) return;
        IStructureElementChain<MTEIndustrialFarm> uChain = (IStructureElementChain<MTEIndustrialFarm>) uElem;
        IStructureElement<MTEIndustrialFarm>[] oldFallbacks = uChain.fallbacks();

        // 3. 为你的方块每个有效 meta 创建 ofBlock + onElementPass
        Block block = BlocksLoader.ADAPTIVE_ADAPTER;
        int minTier = BlockAdaptiveEnvironmentAdapter.MIN_TIER;
        int maxTier = BlockAdaptiveEnvironmentAdapter.MAX_TIER;
        int count = maxTier - minTier + 1;

        @SuppressWarnings("unchecked")
        IStructureElement<MTEIndustrialFarm>[] metaElements = new IStructureElement[count];
        for (int meta = minTier; meta <= maxTier; meta++) {
            final int m = meta;
            metaElements[meta - minTier] = onElementPass(
                (Consumer<MTEIndustrialFarm>) te -> AdapterCounter.increment(te),
                ofBlock(block, m));
        }
        IStructureElement<MTEIndustrialFarm> adapterElement = ofChain(metaElements);

        // 4. 拼进 'U' 的 fallbacks
        IStructureElement<MTEIndustrialFarm>[] newFallbacks = Arrays.copyOf(oldFallbacks, oldFallbacks.length + 1);
        newFallbacks[oldFallbacks.length] = adapterElement;
        elements.put('U', ofChain(newFallbacks));

        // 5. 重新编译 structures 数组
        rebuildStructures(def, elements);

        // 6. 反射移除 STRUCTURE_DEFINITION 的 final 并回写
        try {
            Field sdf = MTEIndustrialFarm.class.getDeclaredField("STRUCTURE_DEFINITION");
            sdf.setAccessible(true);

            Field modifiersField = Field.class.getDeclaredField("modifiers");
            modifiersField.setAccessible(true);
            modifiersField.setInt(sdf, sdf.getModifiers() & ~Modifier.FINAL);

            sdf.set(null, def);
        } catch (Exception e) {
            e.printStackTrace();
        }

        cir.setReturnValue(def);
    }

    @SuppressWarnings("unchecked")
    private static void rebuildStructures(StructureDefinition<MTEIndustrialFarm> def,
        Map<Character, IStructureElement<MTEIndustrialFarm>> elements) {
        Map<String, String> shapes = def.getShapes();
        Map<String, IStructureElement<MTEIndustrialFarm>[]> newStructures = new HashMap<>();

        for (Map.Entry<String, String> entry : shapes.entrySet()) {
            String compiled = entry.getValue();
            IStructureElement<MTEIndustrialFarm>[] array = compiled.chars()
                .mapToObj(c -> elements.get((char) c))
                .toArray(IStructureElement[]::new);
            newStructures.put(entry.getKey(), array);
        }

        try {
            Field sf = StructureDefinition.class.getDeclaredField("structures");
            sf.setAccessible(true);
            sf.set(def, newStructures);
        } catch (Exception ignored) {}
    }
}
