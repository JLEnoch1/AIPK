package com.bytedance.sdk.openadsdk.core.ugeno.express.j;

import com.bytedance.adsdk.ugeno.up.m;
import com.bytedance.sdk.openadsdk.core.i.j.w;
import com.bytedance.sdk.openadsdk.core.nativeexpress.qv;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    public static final HashSet<String> j = new HashSet<>(Arrays.asList("interactiveFinish"));

    public static void j(qv qvVar, n nVar, String str, m.j jVar) {
        if (jVar == null || qvVar == null) {
            return;
        }
        Map<String, String> mapCw = jVar.cw();
        str.hashCode();
        if (str.equals("interactiveFinish")) {
            int iJ = 0;
            if (mapCw != null) {
                try {
                    iJ = w.j(nVar, Integer.parseInt(mapCw.get("reduce_duration")));
                } catch (NumberFormatException unused) {
                }
            }
            qvVar.xt(iJ);
        }
    }
}
