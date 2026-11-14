package ssr;
import arc.Core;
import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.Fill;
import arc.input.KeyCode;
import arc.math.Mathf;
import arc.scene.event.InputEvent;
import arc.scene.event.InputListener;
import arc.scene.ui.ImageButton;
import arc.scene.ui.Tooltip;
import arc.scene.ui.layout.Scl;
import arc.util.Log;
import mindustry.gen.Icon;
import mindustry.ui.Styles;
import static mindustry.Vars.*;

public final class FloatingSupplyButton extends ImageButton {
    private final SupplyStatusService statusService = new SupplyStatusService();
    private final SupplyRedirectService redirectService = new SupplyRedirectService();
    private SupplyStatusService.Status status;
    private float elapsed=999f, nx=ModSettings.x(), ny=ModSettings.y(), lastW=-1, lastH=-1, lastSize=-1;
    private boolean dragging;
    public FloatingSupplyButton(){
        super(Icon.downOpen, Styles.defaulti);
        resizeImage(24f);
        // Group.updateVisibility() also runs for hidden children, unlike act().
        visible(() -> ui != null && ui.hudfrag != null && SupplyRedirectService.target() != null && ui.hudfrag.shown);
        addListener(new Tooltip(t -> t.label(() -> status == null ? "Данные поставок недоступны" : status.text())));
        addListener(new InputListener(){
            float downX,downY,startX,startY; boolean moved;
            @Override public boolean touchDown(InputEvent e,float x,float y,int pointer,KeyCode key){
                if(pointer != 0 || key != KeyCode.mouseLeft) return false;
                downX=e.stageX; downY=e.stageY; startX=FloatingSupplyButton.this.x; startY=FloatingSupplyButton.this.y;
                moved=false; dragging=true; return true;
            }
            @Override public void touchDragged(InputEvent e,float x,float y,int pointer){
                float dx=e.stageX-downX, dy=e.stageY-downY;
                if(dx*dx+dy*dy > Scl.scl(6f)*Scl.scl(6f)) moved=true;
                if(moved){ setPosition(Mathf.clamp(startX+dx,0,Math.max(0,parent.getWidth()-getWidth())), Mathf.clamp(startY+dy,0,Math.max(0,parent.getHeight()-getHeight()))); }
            }
            @Override public void touchUp(InputEvent e,float x,float y,int pointer,KeyCode key){
                dragging=false;
                if(e.isTouchFocusCancel()) return;
                if(moved){
                    nx=parent.getWidth()>getWidth()?FloatingSupplyButton.this.x/(parent.getWidth()-getWidth()):0;
                    ny=parent.getHeight()>getHeight()?FloatingSupplyButton.this.y/(parent.getHeight()-getHeight()):0;
                    ModSettings.save(nx,ny);
                }else if(x>=0 && y>=0 && x<=getWidth() && y<=getHeight()){
                    try{ ui.showInfoFade(redirectService.redirect()); }catch(Exception ex){ Log.err(ex); ui.showInfoFade("Ошибка перенаправления поставок"); }
                    refresh();
                }
            }
        });
    }
    public void refresh(){
        try{ var target=SupplyRedirectService.target(); status=target==null?null:statusService.read(target); }
        catch(Exception ex){ status=null; Log.err(ex); }
        elapsed=0;
    }
    @Override public void act(float delta){
        super.act(delta);
        if(parent == null) return;
        float size=Scl.scl(44f), w=parent.getWidth(), h=parent.getHeight();
        if(w<=0 || h<=0) return;
        if(!dragging && (w!=lastW || h!=lastH || size!=lastSize)){
            setSize(size); setPosition(Mathf.clamp(nx,0,1)*Math.max(0,w-size),Mathf.clamp(ny,0,1)*Math.max(0,h-size));
            lastW=w; lastH=h; lastSize=size;
        }
        boolean available=SupplyRedirectService.target()!=null;
        if(available && (elapsed+=delta)>=1.5f) refresh();
        if(!available) status=null;
    }
    @Override public void draw(){
        super.draw();
        if(status==null) return;
        float cx=x+getWidth()-Scl.scl(4f), cy=y+Scl.scl(4f);
        Draw.color(Color.black); Fill.circle(cx,cy,Scl.scl(4f));
        Draw.color(status.color==SupplyStatusService.Color.GREEN ? Color.valueOf("65d97a") : status.color==SupplyStatusService.Color.YELLOW ? Color.valueOf("ffd25e") : Color.valueOf("ef5555"));
        Fill.circle(cx,cy,Scl.scl(3f)); Draw.reset();
    }
}
