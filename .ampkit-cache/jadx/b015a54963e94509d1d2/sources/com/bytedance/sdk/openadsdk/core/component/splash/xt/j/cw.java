package com.bytedance.sdk.openadsdk.core.component.splash.xt.j;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae;
import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m;
import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.up;
import com.bytedance.sdk.openadsdk.core.s;
import com.bytedance.sdk.openadsdk.core.v;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    private ae j = new ae();
    private int cw = 3;
    private final s xt = v.j();

    public void j(final up upVar, final com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.xt<m, ae> xtVar) {
        if (this.xt == null || upVar == null) {
            return;
        }
        this.j.xt(false);
        this.xt.j(upVar.r(), upVar.up(), this.cw, new s.xt() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.xt.j.cw.1
            @Override // com.bytedance.sdk.openadsdk.core.s.xt
            public void j(int i, String str, com.bytedance.sdk.openadsdk.core.tj.xt xtVar2) {
                cw.this.j.xt(i);
                cw.this.j.cw(xtVar2 != null ? xtVar2.cw() : 0);
                if (TextUtils.isEmpty(str)) {
                    str = "load ad error";
                }
                cw.this.j.j(str);
                xtVar.j(cw.this.j);
            }

            @Override // com.bytedance.sdk.openadsdk.core.s.xt
            public void j(com.bytedance.sdk.openadsdk.core.tj.j jVar, com.bytedance.sdk.openadsdk.core.tj.xt xtVar2) {
                if (jVar == null || jVar.xt() == null) {
                    cw.this.j.xt(1);
                    cw.this.j.j("no ad or material");
                    xtVar.j(cw.this.j);
                    return;
                }
                m mVar = new m(jVar, false);
                mVar.xt(xtVar2.g());
                mVar.cw(xtVar2.oq());
                mVar.r(xtVar2.qv());
                mVar.up(xtVar2.vl());
                mVar.j(upVar.j());
                mVar.j(upVar.cw());
                xtVar.xt(mVar);
            }
        });
    }
}
