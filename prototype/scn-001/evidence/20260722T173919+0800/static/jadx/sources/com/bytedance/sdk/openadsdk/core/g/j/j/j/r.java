package com.bytedance.sdk.openadsdk.core.g.j.j.j;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.rn.la;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class r extends j {
    public r(n nVar, Context context, String str, com.bytedance.sdk.openadsdk.core.qv.cw.cw.cw cwVar, String str2) {
        this.j = nVar;
        this.xt = context;
        this.cw = str;
        this.r = cwVar;
        this.up = str2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.g.j.j.j.j
    public boolean cw(int i) {
        Function<SparseArray<Object>, Object> function = this.g;
        return function != null && com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(function, i) == 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.g.j.j.j.j
    public com.bytedance.sdk.openadsdk.core.qv.j.up j(Map<String, Object> map, final la<String, Object> laVar) {
        final int iCw = j.cw(laVar);
        return new com.bytedance.sdk.openadsdk.core.qv.j.up() { // from class: com.bytedance.sdk.openadsdk.core.g.j.j.j.r.2
            @Override // com.bytedance.sdk.openadsdk.core.qv.j.up
            public void onItemClick() {
                if (r.this.ae || r.this.j.mz()) {
                    com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.xt(1, iCw);
                    laVar.remove("itemClickListener");
                    r.this.g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(17).j(Void.class).j(0, laVar).xt());
                    return;
                }
                r rVar = r.this;
                n nVar = rVar.j;
                Context context = rVar.xt;
                String str = rVar.cw;
                com.bytedance.sdk.openadsdk.core.g.j.j.xt.j jVar = new com.bytedance.sdk.openadsdk.core.g.j.j.xt.j(nVar, context, str, uf.xt(str));
                jVar.cw(true);
                jVar.j((Map<String, Object>) new HashMap());
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.core.g.j.j.j.j
    public com.bytedance.sdk.openadsdk.core.qv.j.xt r(final Map<String, Object> map) {
        final int iCw = j.cw(map);
        String str = this.cw;
        com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(str, str, uf.mi(this.j), iCw);
        map.put("action_type_button", 2);
        n nVar = this.j;
        if (nVar != null && !TextUtils.isEmpty(nVar.fs())) {
            map.put("id", Long.valueOf(Double.valueOf(this.j.fs()).longValue()));
        }
        if (!cw(iCw)) {
            j(map, true);
            return null;
        }
        com.bytedance.sdk.openadsdk.core.qv.j.xt xtVar = new com.bytedance.sdk.openadsdk.core.qv.j.xt() { // from class: com.bytedance.sdk.openadsdk.core.g.j.j.j.r.1
            @Override // com.bytedance.sdk.openadsdk.core.qv.j.xt, defpackage.v75
            public void j() {
                if (map == null) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(0, iCw);
                r rVar = r.this;
                rVar.r.j(rVar.xt(iCw));
                map.remove("downloadButtonClickListener");
                if (r.this.j((com.bytedance.sdk.openadsdk.core.tj.r) null, (com.bytedance.sdk.openadsdk.core.qv.j.xt) null, map)) {
                    return;
                }
                r.this.j(map, true);
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.j.xt, defpackage.v75
            public void j(boolean z) {
            }
        };
        com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(map, xtVar);
        return xtVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.g.j.j.j.j
    public void xt(boolean z, int i) {
        com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(z, com.bytedance.sdk.openadsdk.core.qv.cw.xt.xt.j(this.j, this.m), i);
    }
}
