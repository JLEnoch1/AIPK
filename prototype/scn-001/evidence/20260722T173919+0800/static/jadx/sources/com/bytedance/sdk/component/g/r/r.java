package com.bytedance.sdk.component.g.r;

import android.content.Context;
import com.bytedance.sdk.component.g.cw.ae;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    public static void j(Context context, int i, String str, int i2) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (i == 1) {
                linkedHashMap.put(j(i2), str);
            }
            cw.xt("MultiProcessFileUtils", "saveData = ".concat(String.valueOf(str)));
            if (ae.j().j(i2).r() != null) {
                ae.j().j(i2).r().j(context, linkedHashMap);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String j(android.content.Context r2, int r3, int r4) {
        /*
            java.lang.String r0 = ""
            r1 = 1
            if (r3 == r1) goto L6
            goto L2a
        L6:
            com.bytedance.sdk.component.g.cw.ae r3 = com.bytedance.sdk.component.g.cw.ae.j()     // Catch: java.lang.Exception -> L29
            com.bytedance.sdk.component.g.cw.up r3 = r3.j(r4)     // Catch: java.lang.Exception -> L29
            com.bytedance.sdk.component.g.cw.xt r3 = r3.r()     // Catch: java.lang.Exception -> L29
            if (r3 == 0) goto L2a
            com.bytedance.sdk.component.g.cw.ae r3 = com.bytedance.sdk.component.g.cw.ae.j()     // Catch: java.lang.Exception -> L29
            com.bytedance.sdk.component.g.cw.up r3 = r3.j(r4)     // Catch: java.lang.Exception -> L29
            com.bytedance.sdk.component.g.cw.xt r3 = r3.r()     // Catch: java.lang.Exception -> L29
            java.lang.String r4 = j(r4)     // Catch: java.lang.Exception -> L29
            java.lang.String r2 = r3.j(r2, r4, r0)     // Catch: java.lang.Exception -> L29
            goto L2b
        L29:
        L2a:
            r2 = r0
        L2b:
            boolean r3 = r2 instanceof java.lang.String
            if (r3 == 0) goto L33
            java.lang.String r0 = java.lang.String.valueOf(r2)
        L33:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.g.r.r.j(android.content.Context, int, int):java.lang.String");
    }

    private static String j(int i) {
        return "tnc_config".concat(String.valueOf(i));
    }
}
