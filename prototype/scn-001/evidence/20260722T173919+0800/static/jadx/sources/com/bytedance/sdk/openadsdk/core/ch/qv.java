package com.bytedance.sdk.openadsdk.core.ch;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.ats.AutoService;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class qv {
    private static final HashMap<String, vl> j = new HashMap<>();

    public static void j(n nVar) {
        cw cwVar = (cw) AutoService.j(cw.class);
        if (cwVar != null && cwVar.r() && cwVar.cw() && oq.xt() && nVar != null && nVar.rr() != null) {
            String strEj = nVar.ej();
            String strSo = nVar.so();
            String strR = nVar.rr().r();
            if (TextUtils.isEmpty(strR)) {
                return;
            }
            vl vlVar = new vl();
            vlVar.j(1);
            vlVar.j(strEj);
            vlVar.xt(strSo);
            j.put(strR, vlVar);
        }
    }
}
