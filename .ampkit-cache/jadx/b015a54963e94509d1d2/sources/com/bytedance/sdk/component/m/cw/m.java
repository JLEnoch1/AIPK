package com.bytedance.sdk.component.m.cw;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.m.i;
import com.bytedance.sdk.component.m.jy;
import com.bytedance.sdk.component.m.mi;
import com.bytedance.sdk.component.m.tj;
import com.bytedance.sdk.component.m.vl;
import com.bytedance.sdk.component.m.w;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private vl ae;
    private i g;
    private com.bytedance.sdk.component.m.r m;
    private ExecutorService tl;
    private final jy xt;
    private Map<String, List<cw>> j = new ConcurrentHashMap();
    private Map<String, w> cw = new HashMap();
    private Map<String, mi> r = new HashMap();
    private Map<String, com.bytedance.sdk.component.m.cw> up = new HashMap();

    public m(Context context, jy jyVar) {
        this.xt = (jy) tl.j(jyVar);
        com.bytedance.sdk.component.m.cw.j.j.j(context, jyVar.g());
    }

    private com.bytedance.sdk.component.m.r g() {
        com.bytedance.sdk.component.m.r rVarR = this.xt.r();
        return rVarR == null ? com.bytedance.sdk.component.m.xt.xt.j() : rVarR;
    }

    private com.bytedance.sdk.component.m.cw m(com.bytedance.sdk.component.m.xt xtVar) {
        com.bytedance.sdk.component.m.cw cwVarAe = this.xt.ae();
        return cwVarAe != null ? cwVarAe : new com.bytedance.sdk.component.m.cw.j.j.xt(xtVar.up(), xtVar.j(), m());
    }

    private vl oq() {
        vl vlVarJ = this.xt.j();
        return vlVarJ != null ? vlVarJ : com.bytedance.sdk.component.m.j.xt.j();
    }

    private ExecutorService qv() {
        ExecutorService executorServiceXt = this.xt.xt();
        return executorServiceXt != null ? executorServiceXt : com.bytedance.sdk.component.m.j.cw.j();
    }

    private w r(com.bytedance.sdk.component.m.xt xtVar) {
        w wVarUp = this.xt.up();
        return wVarUp != null ? com.bytedance.sdk.component.m.cw.j.xt.j.j(wVarUp) : com.bytedance.sdk.component.m.cw.j.xt.j.j(xtVar.xt());
    }

    private mi up(com.bytedance.sdk.component.m.xt xtVar) {
        mi miVarM = this.xt.m();
        return miVarM != null ? miVarM : com.bytedance.sdk.component.m.cw.j.xt.up.j(xtVar.tl());
    }

    private i vl() {
        i iVarTl = this.xt.tl();
        return iVarTl == null ? new ae() : iVarTl;
    }

    public Map<String, List<cw>> ae() {
        return this.j;
    }

    public Collection<com.bytedance.sdk.component.m.cw> cw() {
        return this.up.values();
    }

    public Collection<w> j() {
        return this.cw.values();
    }

    public i tl() {
        if (this.g == null) {
            this.g = vl();
        }
        return this.g;
    }

    public Collection<mi> xt() {
        return this.r.values();
    }

    public com.bytedance.sdk.component.m.cw cw(com.bytedance.sdk.component.m.xt xtVar) {
        if (xtVar == null) {
            xtVar = com.bytedance.sdk.component.m.cw.j.j.g();
        }
        String string = xtVar.up().toString();
        com.bytedance.sdk.component.m.cw cwVar = this.up.get(string);
        if (cwVar != null) {
            return cwVar;
        }
        com.bytedance.sdk.component.m.cw cwVarM = m(xtVar);
        this.up.put(string, cwVarM);
        return cwVarM;
    }

    public w j(com.bytedance.sdk.component.m.xt xtVar) {
        if (xtVar == null) {
            xtVar = com.bytedance.sdk.component.m.cw.j.j.g();
        }
        String string = xtVar.up().toString();
        w wVar = this.cw.get(string);
        if (wVar != null) {
            return wVar;
        }
        w wVarR = r(xtVar);
        this.cw.put(string, wVarR);
        return wVarR;
    }

    public mi xt(com.bytedance.sdk.component.m.xt xtVar) {
        if (xtVar == null) {
            xtVar = com.bytedance.sdk.component.m.cw.j.j.g();
        }
        String string = xtVar.up().toString();
        mi miVar = this.r.get(string);
        if (miVar != null) {
            return miVar;
        }
        mi miVarUp = up(xtVar);
        this.r.put(string, miVarUp);
        return miVarUp;
    }

    public ExecutorService m() {
        ExecutorService executorServiceJ;
        tj tjVarCw = this.xt.cw();
        if (tjVarCw != null && (executorServiceJ = tjVarCw.j()) != null) {
            return executorServiceJ;
        }
        if (this.tl == null) {
            this.tl = qv();
        }
        return this.tl;
    }

    public vl up() {
        if (this.ae == null) {
            this.ae = oq();
        }
        return this.ae;
    }

    public com.bytedance.sdk.component.m.r r() {
        if (this.m == null) {
            this.m = g();
        }
        return this.m;
    }

    public com.bytedance.sdk.component.m.cw j(String str) {
        return cw(com.bytedance.sdk.component.m.cw.j.j.j(new File(str)));
    }

    public com.bytedance.sdk.component.m.cw.xt.j j(cw cwVar) {
        ImageView.ScaleType scaleTypeUp = cwVar.up();
        if (scaleTypeUp == null) {
            scaleTypeUp = com.bytedance.sdk.component.m.cw.xt.j.j;
        }
        ImageView.ScaleType scaleType = scaleTypeUp;
        Bitmap.Config configVl = cwVar.vl();
        if (configVl == null) {
            configVl = com.bytedance.sdk.component.m.cw.xt.j.xt;
        }
        return new com.bytedance.sdk.component.m.cw.xt.j(cwVar.cw(), cwVar.r(), scaleType, configVl, cwVar.g(), cwVar.oq());
    }
}
