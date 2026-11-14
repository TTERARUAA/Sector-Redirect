package ssr;
import arc.Core;
import arc.math.Mathf;
final class ModSettings {
    static final String X="ssr-position-x", Y="ssr-position-y";
    static float x(){ return Mathf.clamp(Core.settings.getFloat(X, 0.9f)); }
    static float y(){ return Mathf.clamp(Core.settings.getFloat(Y, 0.5f)); }
    static void save(float x,float y){ Core.settings.put(X,Mathf.clamp(x)); Core.settings.put(Y,Mathf.clamp(y)); Core.settings.forceSave(); }
}

