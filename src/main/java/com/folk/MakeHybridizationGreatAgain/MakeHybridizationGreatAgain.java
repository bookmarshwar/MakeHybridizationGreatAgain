package com.folk.MakeHybridizationGreatAgain;

import net.minecraftforge.common.MinecraftForge;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.folk.MakeHybridizationGreatAgain.commands.CommandItemInfo;
import com.folk.MakeHybridizationGreatAgain.loader.BlocksLoader;
import com.folk.MakeHybridizationGreatAgain.loader.CropConfigLoader;
import com.folk.MakeHybridizationGreatAgain.loader.MachineLoader;
import com.folk.MakeHybridizationGreatAgain.loader.MutationConfigLoader;
import com.folk.MakeHybridizationGreatAgain.loader.RecipeLoader;
import com.folk.MakeHybridizationGreatAgain.materials.WerkstoffLoader;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLServerStartingEvent;

@Mod(
    modid = MakeHybridizationGreatAgain.MODID,
    version = Tags.VERSION,
    name = "MakeHybridizationGreatAgain",
    acceptedMinecraftVersions = "[1.7.10]")

public class MakeHybridizationGreatAgain {

    public static final boolean isInDevMode = true;
    public static final String MODID = "mhga";
    public static final Logger LOG = LogManager.getLogger(MODID);

    @SidedProxy(
        clientSide = "com.folk.MakeHybridizationGreatAgain.ClientProxy",
        serverSide = "com.folk.MakeHybridizationGreatAgain.CommonProxy")
    public static CommonProxy proxy;

    @Mod.EventHandler
    // preInit "Run before anything else. Read your config, create blocks, items, etc, and register them with the
    // GameRegistry." (Remove if not needed)
    public void preInit(FMLPreInitializationEvent event) {
        proxy.preInit(event);
        WerkstoffLoader.init();
        // SeedsLoader.preInit();
        new BlocksLoader(event);
    }

    @Mod.EventHandler
    // load "Do your mod setup. Build whatever data structures you care about. Register recipes." (Remove if not needed)
    public void init(FMLInitializationEvent event) {

        proxy.init(event);

        MinecraftForge.EVENT_BUS.register(this);
        MachineLoader.loadMachines();
        RecipeLoader.addRecipes();
    }

    @Mod.EventHandler
    // postInit "Handle interaction with other mods, complete your setup based on this." (Remove if not needed)
    public void postInit(FMLPostInitializationEvent event) {
        proxy.postInit(event);
        CropConfigLoader.load();
        MutationConfigLoader.load();
    }

    @Mod.EventHandler
    // register server commands in this event handler (Remove if not needed)
    public void serverStarting(FMLServerStartingEvent event) {
        proxy.serverStarting(event);
        event.registerServerCommand(new CommandItemInfo());
    }

    public void getImage() {

    }
}
