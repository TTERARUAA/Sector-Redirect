package ssr;
import arc.struct.ObjectSet;
import arc.util.Log;
import mindustry.type.Sector;
import static mindustry.Vars.*;

public final class SupplyRedirectService {
    public static Sector target(){
        if(state == null || net == null || net.client() || !state.isGame() || state.isEditor() || state.gameOver || !state.isCampaign()) return null;
        Sector s = state.getSector();
        return s != null && s.planet != null && s.info != null && s.hasBase() ? s : null;
    }
    public String redirect(){
        Sector target = target();
        if(target == null) return "Перенаправление недоступно в этом режиме";
        int changed=0, failed=0, candidates=0;
        ObjectSet<Sector> refresh = new ObjectSet<>();
        for(Sector s : target.planet.sectors){
            // Zero-valued export entries can be created by the game without a launch pad.
            // Avoid changing unrelated sectors when there is no reliable pad inventory.
            if(!SupplyStatusService.eligible(s,target) || !s.info.anyExports()) continue;
            candidates++;
            if(s.info.destination == target) continue;
            Sector previous = s.info.destination;
            try{
                s.info.destination = target;
                s.saveInfo();
                changed++;
                if(previous != null && previous.planet == target.planet) refresh.add(previous);
                refresh.add(target);
            }catch(Exception ex){
                s.info.destination = previous;
                failed++;
                Log.err(ex);
            }
        }
        boolean cacheFailed = false;
        for(Sector s : refresh){
            try{ s.info.refreshImportRates(target.planet); }
            catch(Exception ex){ cacheFailed = true; Log.err(ex); }
        }
        if(failed > 0 || cacheFailed) return "Изменено маршрутов: " + changed + "; ошибок: " + failed + (cacheFailed ? "; ошибка обновления импорта" : "");
        if(candidates == 0) return "Нет известных секторов с экспортом";
        if(changed == 0) return "Все известные поставки уже направлены сюда";
        return "Поставки перенаправлены: " + changed + " секторов";
    }
}
