package com.bytedance.sdk.gromore.j.j.j;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.msdk.api.r.j.ae.oq;
import com.bytedance.sdk.openadsdk.i.cw.xt.ae;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class r extends com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j {
    private com.bytedance.msdk.api.r.j.j.cw j;

    public r(com.bytedance.msdk.api.r.j.j.cw cwVar) {
        this.j = cwVar;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j
    public List<String> ae() {
        com.bytedance.msdk.api.r.j.j.cw cwVar = this.j;
        if (cwVar != null) {
            return cwVar.m();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j
    public String cw() {
        com.bytedance.msdk.api.r.j.j.cw cwVar = this.j;
        if (cwVar != null) {
            return cwVar.xt();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j
    public int g() {
        com.bytedance.msdk.api.r.j.j.cw cwVar = this.j;
        if (cwVar != null) {
            return cwVar.tl();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j
    public String j() {
        com.bytedance.msdk.api.r.j.j.cw cwVar = this.j;
        if (cwVar != null) {
            return cwVar.j();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j
    public com.bytedance.sdk.openadsdk.i.cw.xt.r jy() {
        com.bytedance.msdk.api.r.j.j.cw cwVar = this.j;
        if (cwVar != null) {
            return cwVar.vl();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j
    public double m() {
        com.bytedance.msdk.api.r.j.j.cw cwVar = this.j;
        if (cwVar != null) {
            return cwVar.up();
        }
        return 0.0d;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j
    public int oq() {
        com.bytedance.msdk.api.r.j.j.cw cwVar = this.j;
        if (cwVar != null) {
            return cwVar.g();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j
    public com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.r qv() {
        com.bytedance.msdk.api.r.j.j.cw cwVar = this.j;
        if (cwVar == null || cwVar.oq() == null) {
            return null;
        }
        return new cw(this.j.oq());
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j
    public String r() {
        com.bytedance.msdk.api.r.j.j.cw cwVar = this.j;
        if (cwVar != null) {
            return cwVar.cw();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j
    public String tl() {
        com.bytedance.msdk.api.r.j.j.cw cwVar = this.j;
        if (cwVar != null) {
            return cwVar.ae();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j
    public String up() {
        com.bytedance.msdk.api.r.j.j.cw cwVar = this.j;
        if (cwVar != null) {
            return cwVar.r();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j
    public boolean vl() {
        com.bytedance.msdk.api.r.j.j.cw cwVar = this.j;
        if (cwVar != null) {
            return cwVar.qv();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j
    public String xt() {
        com.bytedance.msdk.api.r.j.j.cw cwVar = this.j;
        if (cwVar != null) {
            return cwVar.j();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j
    public void j(Activity activity, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j.r rVar) {
        com.bytedance.msdk.api.r.j.j.cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.j(activity, viewGroup, list, list2, list3, oq.j(rVar));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j
    public ae xt(Activity activity) {
        com.bytedance.msdk.api.r.j.j.cw cwVar = this.j;
        if (cwVar != null) {
            return cwVar.xt(activity);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j
    public com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.cw j(Activity activity) {
        com.bytedance.msdk.api.r.j.j.cw cwVar;
        if (activity == null || (cwVar = this.j) == null) {
            return null;
        }
        return new xt(activity, null, cwVar);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j
    public ae xt(Dialog dialog, Integer[] numArr) {
        com.bytedance.msdk.api.r.j.j.cw cwVar = this.j;
        if (cwVar != null) {
            return cwVar.xt(dialog, numArr);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j
    public com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.cw j(Activity activity, Map<String, Object> map) {
        com.bytedance.msdk.api.r.j.j.cw cwVar;
        if (activity == null || map == null || (cwVar = this.j) == null) {
            return null;
        }
        return new xt(activity, map, cwVar);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j
    public void j(Activity activity, com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar) {
        com.bytedance.msdk.api.r.j.j.cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.j(activity, jVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j
    public void j(Dialog dialog, Integer[] numArr) {
        com.bytedance.msdk.api.r.j.j.cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.j(dialog, numArr);
        }
    }
}
