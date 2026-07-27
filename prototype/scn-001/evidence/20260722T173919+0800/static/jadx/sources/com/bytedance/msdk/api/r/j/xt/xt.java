package com.bytedance.msdk.api.r.j.xt;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.msdk.api.r.az;
import com.bytedance.msdk.api.r.j.ae.oq;
import com.bytedance.msdk.api.r.j.xt.tl.ae;
import com.bytedance.msdk.api.r.j.xt.tl.m;
import com.bytedance.msdk.api.r.j.xt.tl.r;
import com.bytedance.msdk.api.r.j.xt.tl.tl;
import com.bytedance.msdk.api.r.j.xt.tl.up;
import com.bytedance.msdk.xt.cw;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends cw {
    private ae av;
    private com.bytedance.msdk.api.r.j.xt.tl.cw az;
    private com.bytedance.msdk.api.r.j.xt.xt.j g;
    private com.bytedance.msdk.api.r.j.xt.tl.xt i;
    private m jy;
    private com.bytedance.sdk.openadsdk.kt.j.xt.j.j oq;
    private r qv;
    private az vl;
    private up w;
    private tl ws;

    @Override // com.bytedance.msdk.xt.cw
    @Nullable
    public String ae() {
        com.bytedance.msdk.api.r.j.xt.tl.xt xtVar = this.i;
        if (xtVar != null) {
            return xtVar.j();
        }
        return null;
    }

    @Override // com.bytedance.msdk.xt.cw
    public void av() {
        super.av();
    }

    @Override // com.bytedance.msdk.xt.cw
    public com.bytedance.msdk.api.r.j.cw.j az() {
        return this.m;
    }

    @Override // com.bytedance.msdk.xt.cw
    public void cw() {
    }

    @Override // com.bytedance.msdk.xt.cw
    @Nullable
    public View g() {
        com.bytedance.msdk.api.r.j.xt.xt.j jVar = this.g;
        if (jVar != null && (jVar instanceof com.bytedance.msdk.api.r.j.xt.j.j)) {
            return ((com.bytedance.msdk.api.r.j.xt.j.j) jVar).j();
        }
        m mVar = this.jy;
        if (mVar != null) {
            return mVar.j();
        }
        return null;
    }

    @Override // com.bytedance.msdk.xt.cw
    public void i() {
        super.i();
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j() {
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j(@NonNull Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, oq oqVar, List<View> list4) {
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j(Activity activity, Object obj, String str) {
        com.bytedance.msdk.api.r.j.xt.xt.j jVar = this.g;
        if (jVar == null || !(jVar instanceof com.bytedance.msdk.api.r.j.xt.xt.xt)) {
            return;
        }
        ((com.bytedance.msdk.api.r.j.xt.xt.xt) jVar).j(activity);
    }

    @Override // com.bytedance.msdk.xt.cw
    public com.bytedance.msdk.api.r.j.ae.tl jy() {
        return this.xt;
    }

    @Override // com.bytedance.msdk.xt.cw
    public boolean kt() {
        try {
            com.bytedance.msdk.api.r.j.xt.tl.cw cwVar = this.az;
            if (cwVar != null) {
                return cwVar.j();
            }
        } catch (Exception unused) {
        }
        return super.kt();
    }

    @Override // com.bytedance.msdk.xt.cw
    public final Integer m() {
        ae aeVar = this.av;
        if (aeVar != null) {
            return aeVar.j();
        }
        com.bytedance.msdk.api.r.j.xt.xt.j jVar = this.g;
        return jVar != null ? jVar.cw() : super.m();
    }

    @Override // com.bytedance.msdk.xt.cw
    public com.bytedance.sdk.openadsdk.kt.j.xt.j.j mi() {
        return this.oq;
    }

    @Override // com.bytedance.msdk.xt.cw
    public View oq() {
        com.bytedance.msdk.api.r.j.xt.tl.xt xtVar = this.i;
        return xtVar != null ? xtVar.cw() : super.oq();
    }

    @Override // com.bytedance.msdk.xt.cw
    public void qv() {
    }

    @Override // com.bytedance.msdk.xt.cw
    public int r() {
        up upVar = this.w;
        if (upVar != null) {
            return upVar.j();
        }
        return -1;
    }

    @Override // com.bytedance.msdk.xt.cw
    @Nullable
    public com.bytedance.msdk.api.r.j.ae.up tl() {
        com.bytedance.msdk.api.r.j.xt.tl.xt xtVar = this.i;
        if (xtVar != null) {
            return xtVar.xt();
        }
        return null;
    }

    @Override // com.bytedance.msdk.xt.cw
    public boolean up() {
        return false;
    }

    @Override // com.bytedance.msdk.xt.cw
    public com.bytedance.msdk.api.r.j.ae.xt vl() {
        return this.j;
    }

    @Override // com.bytedance.msdk.xt.cw
    public void w() {
        super.w();
    }

    @Override // com.bytedance.msdk.xt.cw
    public com.bytedance.msdk.api.r.j.xt ws() {
        return this.cw;
    }

    @Override // com.bytedance.msdk.xt.cw
    public void xt() {
    }

    @Override // com.bytedance.msdk.xt.cw
    public void xt(Map<String, Object> map) {
        if (this.g != null) {
            t();
        }
        if (this.vl != null) {
            t();
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j(ViewGroup viewGroup) {
        com.bytedance.msdk.api.r.j.xt.xt.j jVar = this.g;
        if (jVar == null || !(jVar instanceof com.bytedance.msdk.api.r.j.xt.oq.j)) {
            return;
        }
        ((com.bytedance.msdk.api.r.j.xt.oq.j) jVar).j(viewGroup);
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j(Activity activity, com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar) {
        this.oq = jVar;
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        try {
            Object obj = map.get("bidding_lose_reason_NUM");
            if (obj instanceof Integer) {
                ((Integer) obj).intValue();
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public com.bytedance.sdk.openadsdk.i.cw.xt.ae j(Activity activity) {
        r rVar = this.qv;
        if (rVar != null) {
            return rVar.j(activity);
        }
        return super.j(activity);
    }
}
