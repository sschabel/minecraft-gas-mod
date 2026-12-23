package network.schabel.gasmod;

import lombok.extern.slf4j.Slf4j;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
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

            TickScheduler.schedule(40, () -> {
                // Ensure the player is still alive and in a valid level before playing the sound
                if (player.isAlive() && !player.level().isClientSide()) {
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
                    spawnGreenCloud((ServerLevel) player.level(), player);
                }
            }); 

            TickScheduler.schedule(80, () -> {
                // Ensure the player is still alive and in a valid level before playing the sound
                if (player.isAlive() && !player.level().isClientSide()) {
                    player.level().playSound(
                        null,
                        player.getX(), player.getY(), player.getZ(),
                        GasSounds.GRUNT.get(),
                        net.minecraft.sounds.SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                    );
                }
            });

        } else {
            log.debug("Client side...");
        }

    }

    private static void spawnGreenCloud(ServerLevel level, Player player) {
        DustParticleOptions green = new DustParticleOptions(0x4CFF4C, 3.2F);
        double x = player.getX();
        double y = player.getY();
        double z = player.getZ();
        // wrapped around the body at the moment they leave the ground
        level.sendParticles(green, x, y + 0.9, z, 40, 0.55, 0.45, 0.55, 0.02);
        // left behind under their feet
        level.sendParticles(green, x, y + 0.1, z, 30, 0.7, 0.12, 0.7, 0.01);
    }
}