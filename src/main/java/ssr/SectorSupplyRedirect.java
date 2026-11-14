package ssr;
import arc.Core;
import arc.Events;
import mindustry.game.EventType.ClientLoadEvent;
import mindustry.game.EventType.WorldLoadEvent;
import mindustry.mod.Mod;
import static mindustry.Vars.*;
public final class SectorSupplyRedirect extends Mod {
    private FloatingSupplyButton button;
    @Override public void init(){
        if(headless) return;
        Events.on(ClientLoadEvent.class, e -> Core.app.post(this::install));
        Events.on(WorldLoadEvent.class, e -> Core.app.post(() -> { if(button != null) button.refresh(); }));
    }
    private void install(){
        if(ui == null || ui.hudGroup == null || button != null) return;
        button=new FloatingSupplyButton(); ui.hudGroup.addChild(button);
    }
}
