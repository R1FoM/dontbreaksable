package dev.mgcode.dontbreaksable;

import com.mojang.logging.LogUtils;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

@Mod(DontBreakSableMod.MOD_ID)
public final class DontBreakSableMod {
    public static final String MOD_ID = "dontbreaksable";
    public static final Logger LOGGER = LogUtils.getLogger();

    public DontBreakSableMod(final ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, DontBreakSableConfig.COMMON_SPEC);
        
        NeoForge.EVENT_BUS.register(new SableProtectionHandler());
        LOGGER.info("Loading mod {} with Sable sub-level protections", MOD_ID);
    }
}
