package com.bytedance.sdk.openadsdk.core.j;

import com.bytedance.sdk.openadsdk.core.s;

/* JADX INFO: loaded from: classes3.dex */
public class j implements s.xt {
    private s.xt j;
    private int xt;

    public j(s.xt xtVar) {
        this.j = xtVar;
    }

    public void j(int i) {
        this.xt = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.s.xt
    public void j(int i, String str, com.bytedance.sdk.openadsdk.core.tj.xt xtVar) {
        s.xt xtVar2 = this.j;
        if (xtVar2 != null) {
            xtVar2.j(i, str, xtVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.s.xt
    public void j(final com.bytedance.sdk.openadsdk.core.tj.j jVar, final com.bytedance.sdk.openadsdk.core.tj.xt xtVar) {
        int i = this.xt;
        boolean z = true;
        boolean z2 = i == 3 || i == 4;
        if (z2) {
            z = (com.bytedance.sdk.openadsdk.core.cw.up.j().vl() & 1) != 1;
        }
        if (z) {
            if (this.j != null) {
                Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.j.j.1
                    @Override // java.lang.Runnable
                    public void run() {
                        j.this.j.j(jVar, xtVar);
                    }
                };
                if (z2) {
                    com.bytedance.sdk.openadsdk.l.ae.j(runnable);
                    return;
                } else {
                    com.bytedance.sdk.openadsdk.l.ae.xt(runnable);
                    return;
                }
            }
            return;
        }
        s.xt xtVar2 = this.j;
        if (xtVar2 != null) {
            xtVar2.j(jVar, xtVar);
        }
    }
}
