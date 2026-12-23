package network.schabel.gasmod;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@EventBusSubscriber(modid = GasMod.MOD_ID)
public class TickScheduler {

    private static final List<ScheduledTask> TASKS = new ArrayList<>();

    private static class ScheduledTask {
        int ticksRemaining;
        final Runnable action;

        ScheduledTask(int ticks, Runnable action) {
            this.ticksRemaining = ticks;
            this.action = action;
        }
    }

    /**
     * Schedules a task to run after a set number of ticks (20 ticks = 1 second).
     */
    public static void schedule(int delayTicks, Runnable action) {
        TASKS.add(new ScheduledTask(delayTicks, action));
    }

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        if (TASKS.isEmpty()) return;

        // Iterate safely so tasks can be removed or even schedule new tasks
        Iterator<ScheduledTask> iterator = TASKS.iterator();
        while (iterator.hasNext()) {
            ScheduledTask task = iterator.next();
            task.ticksRemaining--;

            if (task.ticksRemaining <= 0) {
                iterator.remove();
                task.action.run();
            }
        }
    }
}

