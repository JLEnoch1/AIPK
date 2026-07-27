package com.bytedance.adsdk.ugeno;

import android.content.Context;
import com.bytedance.adsdk.ugeno.up.oq;
import com.bytedance.adsdk.ugeno.up.tl;
import com.bytedance.adsdk.ugeno.up.up;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    private static volatile r j;
    private com.bytedance.adsdk.ugeno.cw.j.j ae;
    private com.bytedance.adsdk.ugeno.cw.cw cw;
    private com.bytedance.adsdk.ugeno.cw.xt.r m;
    private j r;
    private com.bytedance.adsdk.ugeno.r.j up;
    private List<com.bytedance.adsdk.ugeno.cw.xt> xt;

    private r() {
    }

    public static r j() {
        if (j == null) {
            synchronized (r.class) {
                if (j == null) {
                    j = new r();
                }
            }
        }
        return j;
    }

    private void m() {
        ArrayList arrayList = new ArrayList();
        this.xt = arrayList;
        com.bytedance.adsdk.ugeno.cw.cw cwVar = this.cw;
        if (cwVar != null) {
            arrayList.addAll(cwVar.j());
        }
        com.bytedance.adsdk.ugeno.cw.r.j(this.xt);
    }

    public com.bytedance.adsdk.ugeno.r.j cw() {
        return this.up;
    }

    public com.bytedance.adsdk.ugeno.cw.xt.r r() {
        return this.m;
    }

    public com.bytedance.adsdk.ugeno.cw.j.j up() {
        return this.ae;
    }

    public j xt() {
        return this.r;
    }

    public void j(Context context, com.bytedance.adsdk.ugeno.cw.cw cwVar, j jVar) {
        this.cw = cwVar;
        this.r = jVar;
        m();
    }

    public void j(com.bytedance.adsdk.ugeno.r.j jVar) {
        this.up = jVar;
    }

    public void j(tl tlVar) {
        ArrayList arrayList = new ArrayList(new com.bytedance.adsdk.ugeno.up.j().j());
        if (tlVar != null) {
            arrayList.addAll(tlVar.j());
        }
        oq.j(arrayList);
    }

    public void j(com.bytedance.adsdk.ugeno.up.cw cwVar) {
        ArrayList arrayList = new ArrayList(new up().j());
        if (cwVar != null) {
            arrayList.addAll(cwVar.j());
        }
        com.bytedance.adsdk.ugeno.up.r.j(arrayList);
    }

    public void j(com.bytedance.adsdk.ugeno.cw.xt.r rVar) {
        this.m = rVar;
    }

    public void j(com.bytedance.adsdk.ugeno.cw.j.j jVar) {
        this.ae = jVar;
    }
}
