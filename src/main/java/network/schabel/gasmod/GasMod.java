package network.schabel.gasmod;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(GasMod.MOD_ID)
public class GasMod {
    public static final String MOD_ID = "gasmod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public GasMod(IEventBus modBus) {
        LOGGER.info("Gas Mod initializing");
        LOGGER.debug("Hello, world!");
        GasSounds.SOUND_EVENTS.register(modBus);
    }
}
