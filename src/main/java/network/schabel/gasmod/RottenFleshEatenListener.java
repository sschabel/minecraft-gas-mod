package network.schabel.gasmod;

import lombok.extern.slf4j.Slf4j;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;

@EventBusSubscriber(modid = GasMod.MOD_ID)
@Slf4j
public class RottenFleshEatenListener {

    @SubscribeEvent
    public static void onFinish(LivingEntityUseItemEvent.Finish event) {
        log.debug("LivingEntityUseItemEvent.Finish: {}", event);

        // is it rotten flesh?
        if(!(event.getItem().getItem() == Items.ROTTEN_FLESH)) {
            log.debug("Not rotten flesh...");
            return; // no it's not rotten flesh, so don't do anything
        }

        // is it a player?
        if(!(event.getEntity() instanceof Player)) { 
            log.debug("Not a player...");
            return; // no it's not a player, so don't do anything
        }

        Player player = (Player) event.getEntity();

        if(!player.level().isClientSide()) {
            log.debug("Not client side...");
            // we know the item is rotten flesh and the entity is a player
            Vec3 motion = player.getDeltaMovement();
            player.setDeltaMovement(motion.x, 0.84D, motion.z);
            player.level().playSound(
                null,
                player.getX(), player.getY(), player.getZ(),
                GasSounds.FART.get(),
                net.minecraft.sounds.SoundSource.PLAYERS,
                1.0F,
                1.0F
            );
            player.syncVelocity = true; // tell the server to update the player's motion
            player.level().playSound(
                null,
                player.getX(), player.getY(), player.getZ(),
                GasSounds.GRUNT.get(),
                net.minecraft.sounds.SoundSource.PLAYERS,
                1.0F,
                1.0F
            );
        } else {
            log.debug("Client side...");
        }

    }
}