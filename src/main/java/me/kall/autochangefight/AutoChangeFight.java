package me.kall.autochangefight;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(AutoChangeFight.MOD_ID)
public final class AutoChangeFight {
    public static final String MOD_ID = "autochangefight";
    public static final Logger LOGGER = LogManager.getLogger(AutoChangeFight.class);

    public AutoChangeFight(FMLJavaModLoadingContext context) {
        IEventBus modBus = context.getModEventBus();
    }
}
