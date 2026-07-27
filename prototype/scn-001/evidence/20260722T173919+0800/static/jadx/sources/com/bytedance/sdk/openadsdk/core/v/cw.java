package com.bytedance.sdk.openadsdk.core.v;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.m.av;
import com.bytedance.sdk.component.m.qv;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.kt.ws;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements av<Bitmap> {
    private boolean j;
    private com.bytedance.sdk.openadsdk.core.kt.j.xt xt;

    public cw(boolean z) {
        this.j = z;
        if (z) {
            this.xt = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt();
        }
    }

    public void cw(String str) {
        com.bytedance.sdk.openadsdk.core.kt.j.xt xtVar;
        if (!this.j || (xtVar = this.xt) == null) {
            return;
        }
        xtVar.r(str);
    }

    public void j(String str) {
        com.bytedance.sdk.openadsdk.core.kt.j.xt xtVar;
        if (!this.j || (xtVar = this.xt) == null) {
            return;
        }
        xtVar.cw(str);
    }

    public void r(String str) {
        com.bytedance.sdk.openadsdk.core.kt.j.xt xtVar;
        if (!this.j || (xtVar = this.xt) == null) {
            return;
        }
        xtVar.tl(str);
    }

    public void xt(String str) {
        com.bytedance.sdk.openadsdk.core.kt.j.xt xtVar;
        if (!this.j || (xtVar = this.xt) == null) {
            return;
        }
        xtVar.m(str);
    }

    public void j(int i) {
        com.bytedance.sdk.openadsdk.core.kt.j.xt xtVar;
        if (!this.j || (xtVar = this.xt) == null) {
            return;
        }
        xtVar.j(i);
    }

    @Override // com.bytedance.sdk.component.m.av
    @ATSMethod(1)
    public void j(qv<Bitmap> qvVar) {
        if (!this.j || this.xt == null) {
            return;
        }
        if (qvVar == null || qvVar.cw() == null) {
            this.xt.xt(202).ae(g.j(202));
            ws.j().j(this.xt);
        }
    }

    @Override // com.bytedance.sdk.component.m.av
    @ATSMethod(2)
    public void j(int i, String str, Throwable th) {
        com.bytedance.sdk.openadsdk.core.kt.j.xt xtVar;
        if (!this.j || (xtVar = this.xt) == null) {
            return;
        }
        xtVar.xt(201).ae(g.j(201));
        ws.j().j(this.xt);
    }
}
