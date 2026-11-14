package ssr;
import arc.Core;
import arc.Events;
import arc.util.Timer;
import mindustry.game.EventType.ClientLoadEvent;
import mindustry.game.EventType.ResetEvent;
import mindustry.game.EventType.WorldLoadEvent;
import mindustry.game.EventType.Trigger;
import mindustry.mod.Mod;
import static mindustry.Vars.*;

public final class SectorSupplyRedirect extends Mod {
    private FloatingSupplyButton button;
    private Timer.Task delayedCheck;
    private long worldGeneration;
    private boolean clientReady;

    @Override public void init(){
        if(headless) return;
        Events.on(ClientLoadEvent.class, e -> Core.app.post(() -> {
            clientReady = true;
            ensureButton();
        }));
        Events.on(ResetEvent.class, e -> invalidateWorld());
        Events.on(WorldLoadEvent.class, e -> {
            invalidateWorld();
            final long generation = worldGeneration;
            Core.app.post(() -> checkWorld(generation));
            delayedCheck = Timer.schedule(() -> Core.app.post(() -> {
                if(generation != worldGeneration) return;
                delayedCheck = null;
                checkWorld(generation);
            }), 3f);
        });
        // O(1) attachment check; no sector scan. Also handles a replaced HUD.
        Events.run(Trigger.update, this::ensureButton);
    }

    private void invalidateWorld(){
        worldGeneration++;
        if(delayedCheck != null){
            delayedCheck.cancel();
            delayedCheck = null;
        }
    }

    // Called on the application thread by posted world callbacks or Trigger.update.
    private void ensureButton(){
        if(!clientReady) return;
        if(ui == null || ui.hudGroup == null || Core.scene == null || ui.hudGroup.getScene() != Core.scene){
            if(button != null && button.parent != null) button.remove();
            return;
        }
        if(button == null) button = new FloatingSupplyButton();
        if(button.parent != ui.hudGroup){
            if(button.parent != null) button.remove();
            ui.hudGroup.addChild(button);
        }
    }

    private void checkWorld(long generation){
        if(generation != worldGeneration || SupplyRedirectService.target() == null) return;
        ensureButton();
        if(button != null && ui != null && button.parent == ui.hudGroup){
            button.refresh();
        }
    }
}
