package com.bytedance.sdk.openadsdk.core.component.splash.cw.j;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.aq;
import com.bytedance.sdk.openadsdk.core.tj.h;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.rr;

/* JADX INFO: loaded from: classes3.dex */
public class xt extends j {
    private int ae;
    private int g;
    private boolean jy;
    private int m;
    private boolean oq;
    private com.bytedance.sdk.openadsdk.core.tj.j qv;
    private int r;
    private com.bykv.vk.openvk.component.video.api.cw.cw tl;
    private com.bytedance.sdk.openadsdk.ws.xt up;
    private boolean vl;

    public xt(n nVar, boolean z) {
        if (nVar == null) {
            return;
        }
        this.xt = nVar;
        this.jy = z;
        this.vl = hh.j(nVar) == 2;
        xt(nVar);
    }

    private boolean cw(n nVar) {
        return hh.j(nVar) == 2;
    }

    private boolean j(aq aqVar) {
        return aqVar != null && j(aqVar.tl()) == 2;
    }

    private void m(n nVar) {
        this.tl = ln.ws(nVar);
        this.g = uf.g(nVar);
        this.oq = nVar.ih();
    }

    private void up(n nVar) {
        h hVar;
        if (nVar.fp() == null || (hVar = nVar.fp().get(0)) == null) {
            return;
        }
        String strJ = hVar.j();
        if (TextUtils.isEmpty(strJ)) {
            return;
        }
        this.m = hVar.xt();
        this.ae = hVar.cw();
        this.up = new com.bytedance.sdk.openadsdk.ws.xt(strJ, hVar.ae());
    }

    private void xt(n nVar) {
        int iWf = nVar.wf();
        aq aqVarM = hh.m(nVar);
        rr rrVarAe = hh.ae(nVar);
        if (TextUtils.isEmpty(ln.j(nVar))) {
            this.r = 1;
        } else if (cw(nVar)) {
            if (j(aqVarM) || j(rrVarAe)) {
                this.r = 2;
            } else {
                if (xt(aqVarM) || xt(rrVarAe)) {
                    hh.j(nVar, 1);
                }
                this.r = 1;
            }
        } else if (iWf == 1) {
            this.r = 1;
        } else {
            this.r = 2;
        }
        r(nVar);
    }

    public int ae() {
        return this.ae;
    }

    public int g() {
        return this.g;
    }

    public boolean jy() {
        return this.vl;
    }

    public boolean oq() {
        return this.oq;
    }

    public int qv() {
        return this.r;
    }

    public boolean r() {
        return this.r == 2;
    }

    public com.bykv.vk.openvk.component.video.api.cw.cw tl() {
        return this.tl;
    }

    public com.bytedance.sdk.openadsdk.core.tj.j vl() {
        return this.qv;
    }

    public boolean ws() {
        return this.jy;
    }

    private boolean j(rr rrVar) {
        return rrVar != null && rrVar.ae() == 2;
    }

    private void r(n nVar) {
        up(nVar);
        m(nVar);
    }

    private int j(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public int m() {
        return this.m;
    }

    public void j(com.bytedance.sdk.openadsdk.core.tj.j jVar) {
        this.qv = jVar;
    }

    public void j(boolean z) {
        this.jy = z;
    }

    public com.bytedance.sdk.openadsdk.ws.xt up() {
        return this.up;
    }

    private boolean xt(aq aqVar) {
        return aqVar != null && j(aqVar.tl()) == 0;
    }

    private boolean xt(rr rrVar) {
        return rrVar != null && rrVar.ae() == 0;
    }
}
