package network.schabel.gasmod;

import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class GasSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(Registries.SOUND_EVENT, GasMod.MOD_ID);

    public static final DeferredHolder<SoundEvent, SoundEvent> FART =
            SOUND_EVENTS.register("fart", SoundEvent::createVariableRangeEvent);

    public static final DeferredHolder<SoundEvent, SoundEvent> GRUNT =
            SOUND_EVENTS.register("grunt", SoundEvent::createVariableRangeEvent);
}
