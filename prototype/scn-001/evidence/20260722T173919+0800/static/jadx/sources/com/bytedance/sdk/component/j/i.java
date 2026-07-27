package com.bytedance.sdk.component.j;

import com.bytedance.component.sdk.annotation.AnyThread;
import com.bytedance.component.sdk.annotation.UiThread;
import com.bytedance.sdk.component.j.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    static f j;
    private final com.bytedance.sdk.component.jy.cw cw;
    private volatile boolean m;
    private final oq r;
    private final List<ws> up;
    private final j xt;

    i(oq oqVar) {
        f fVar;
        ArrayList arrayList = new ArrayList();
        this.up = arrayList;
        this.m = false;
        this.r = oqVar;
        tj tjVarJ = (!oqVar.tl || (fVar = j) == null) ? null : fVar.j(oqVar.qv);
        if (oqVar.j != null) {
            j jVar = oqVar.xt;
            if (jVar == null) {
                this.xt = new ch();
            } else {
                this.xt = jVar;
            }
        } else {
            this.xt = oqVar.xt;
        }
        this.xt.j(oqVar, tjVarJ);
        this.cw = oqVar.j;
        arrayList.add(oqVar.oq);
        g.j(oqVar.m);
        x.j(oqVar.ae);
    }

    public static oq j(com.bytedance.sdk.component.jy.cw cwVar) {
        return new oq(cwVar);
    }

    private void xt() {
        if (this.m) {
            g.j(new IllegalStateException("JsBridge2 is already released!!!"));
        }
    }

    @AnyThread
    public <T> void j(String str, T t) {
        xt();
        this.xt.j(str, t);
    }

    public i j(String str, up<?, ?> upVar) {
        return j(str, (String) null, upVar);
    }

    @UiThread
    public i j(String str, String str2, up<?, ?> upVar) {
        xt();
        this.xt.ae.j(str, upVar);
        return this;
    }

    public i j(String str, r.xt xtVar) {
        return j(str, (String) null, xtVar);
    }

    @UiThread
    public i j(String str, String str2, r.xt xtVar) {
        xt();
        this.xt.ae.j(str, xtVar);
        return this;
    }

    public void j() {
        if (this.m) {
            return;
        }
        this.xt.xt();
        this.m = true;
        Iterator<ws> it = this.up.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }
}
