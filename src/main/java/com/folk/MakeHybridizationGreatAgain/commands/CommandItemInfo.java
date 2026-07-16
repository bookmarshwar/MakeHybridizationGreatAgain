package com.folk.MakeHybridizationGreatAgain.commands;

import com.folk.MakeHybridizationGreatAgain.loader.SeedsLoader;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentText;
import net.minecraftforge.oredict.OreDictionary;

import cpw.mods.fml.common.registry.GameRegistry;

public class CommandItemInfo extends CommandBase {

    @Override
    public String getCommandName() {
        return "iteminfo";
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "/iteminfo <meta>";
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        // 拿手里的物品
        ItemStack held = getCommandSenderAsPlayer(sender).getHeldItem();
        if (held == null) {
            sender.addChatMessage(new ChatComponentText("§c手里没有物品"));
            return;
        }

        String regName = GameRegistry.findUniqueIdentifierFor(held.getItem())
            .toString();
        String modId = GameRegistry.findUniqueIdentifierFor(held.getItem()).modId;
        String itemName = GameRegistry.findUniqueIdentifierFor(held.getItem()).name;
        int meta = held.getItemDamage();

        sender.addChatMessage(new ChatComponentText("§6Mod: §e" + modId));
        sender.addChatMessage(new ChatComponentText("§6注册名: §e" + itemName));
        sender.addChatMessage(new ChatComponentText("§6完整ID: §e" + regName));
        sender.addChatMessage(new ChatComponentText("§6Meta: §e" + meta));
        sender.addChatMessage(new ChatComponentText("§6未本地化名: §e" + held.getUnlocalizedName()));

        // 矿物词典
        int[] oreIds = OreDictionary.getOreIDs(held);
        if (oreIds.length > 0) {
            sender.addChatMessage(new ChatComponentText("§6OreDict:"));
            for (int id : oreIds) {
                sender.addChatMessage(new ChatComponentText("  §b" + OreDictionary.getOreName(id)));
            }
        }

    }
}
