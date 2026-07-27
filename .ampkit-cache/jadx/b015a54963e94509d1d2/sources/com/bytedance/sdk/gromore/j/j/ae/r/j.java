package com.bytedance.sdk.gromore.j.j.ae.r;

import android.text.TextUtils;
import com.bytedance.msdk.cw.r.g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class j extends com.bytedance.sdk.openadsdk.mediation.xt.xt.xt.xt {
    private g j;

    public j(g gVar) {
        this.j = gVar;
    }

    public void xt(String str, final com.bytedance.sdk.openadsdk.tj.j.xt.j.cw cwVar) {
        g gVar;
        if (TextUtils.isEmpty(str) || (gVar = this.j) == null || cwVar == null) {
            com.bytedance.msdk.j.up.cw.r("TMe", "adm 参数错误 或者 nativeAdManager is null");
        } else {
            gVar.j(str, new com.bytedance.msdk.api.r.j.ae.r() { // from class: com.bytedance.sdk.gromore.j.j.ae.r.j.1
                @Override // com.bytedance.msdk.api.r.j.ae.r
                public void j(List<com.bytedance.msdk.xt.cw> list) {
                    if (list == null) {
                        cwVar.j(null);
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (com.bytedance.msdk.xt.cw cwVar2 : list) {
                        if (cwVar2 != null) {
                            arrayList.add(new xt(j.this.j, cwVar2, j.this.j.kt()));
                        }
                    }
                    cwVar.j(arrayList);
                }

                @Override // com.bytedance.msdk.api.r.j.ae.r
                public void j(com.bytedance.msdk.api.j jVar) {
                    if (jVar != null) {
                        cwVar.j(jVar.j, jVar.xt);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.xt.xt.xt.xt
    public void j(String str, com.bytedance.sdk.openadsdk.tj.j.xt.j.cw cwVar) {
        xt(str, cwVar);
    }
}
