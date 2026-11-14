package ssr;
import mindustry.type.Sector;

/** Uses the same activity threshold as SectorInfo.eachImport. */
public final class SupplyStatusService {
    public enum Color { RED, YELLOW, GREEN }
    public static final class Status {
        public final int total, directed;
        public final Color color;
        Status(int total, int directed){
            this.total = total; this.directed = directed;
            color = total == 0 || directed == 0 ? Color.RED : directed == total ? Color.GREEN : Color.YELLOW;
        }
        public String text(){
            if(total == 0) return "Нет известных действующих источников поставок";
            return (color == Color.GREEN ? "Все поставки направлены сюда" : color == Color.YELLOW ? "Поставки частичные" : "Поставки отсутствуют") + " (" + directed + "/" + total + ")";
        }
    }
    public static boolean eligible(Sector s, Sector target){
        return s != null && s != target && s.planet == target.planet && s.info != null && s.hasBase() && s.isCaptured();
    }
    public Status read(Sector target){
        int total=0, directed=0;
        if(target != null && target.planet != null){
            for(Sector s : target.planet.sectors){
                if(eligible(s, target) && s.info.anyExports()){
                    total++;
                    if(s.info.destination == target) directed++;
                }
            }
        }
        return new Status(total, directed);
    }
}
