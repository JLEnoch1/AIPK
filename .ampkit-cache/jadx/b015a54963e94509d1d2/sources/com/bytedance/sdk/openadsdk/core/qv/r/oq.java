package com.bytedance.sdk.openadsdk.core.qv.r;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class oq {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.bytedance.sdk.component.g.xt.cw] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.bytedance.sdk.component.g.xt.r] */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.bytedance.sdk.component.g.xt.up] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static void j(int i, String str, Map<String, Object> map, up upVar) {
        ?? Cw;
        if (i == 0) {
            Cw = com.bytedance.sdk.openadsdk.core.v.up.j().xt().cw();
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    Cw.j(entry.getKey(), entry.getValue().toString());
                }
            }
        } else if (i != 1) {
            Cw = 0;
        } else {
            Cw = com.bytedance.sdk.openadsdk.core.v.up.j().xt().xt();
            HashMap map2 = new HashMap();
            for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                map2.put(entry2.getKey(), entry2.getValue().toString());
            }
            Cw.j(map2);
        }
        if (Cw != 0) {
            Cw.j(str);
            j(Cw.j(), upVar);
        }
    }

    public static void j(String str, byte[] bArr, String str2, int i, up upVar) {
        if (bArr == null) {
            if (upVar != null) {
                upVar.j(new Exception("request data is null"));
            }
        } else {
            com.bytedance.sdk.component.g.xt.up upVarXt = com.bytedance.sdk.openadsdk.core.v.up.j().xt().xt();
            upVarXt.j(str);
            upVarXt.j(str2, bArr);
            j(upVarXt.j(), upVar);
        }
    }

    private static void j(com.bytedance.sdk.component.g.xt xtVar, up upVar) {
        String strValueOf;
        if (xtVar != null && xtVar.tl()) {
            if (upVar != null) {
                upVar.j(xtVar.r());
                return;
            }
            return;
        }
        boolean zIsEmpty = true ^ TextUtils.isEmpty(xtVar != null && xtVar.xt() != null ? xtVar.xt() : null);
        if (upVar != null) {
            if (zIsEmpty) {
                strValueOf = xtVar.xt();
            } else {
                strValueOf = xtVar != null ? String.valueOf(xtVar.j()) : "";
            }
            upVar.j(new Exception(strValueOf));
        }
    }
}
