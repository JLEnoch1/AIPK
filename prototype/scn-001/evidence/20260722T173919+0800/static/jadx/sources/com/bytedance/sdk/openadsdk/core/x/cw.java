package com.bytedance.sdk.openadsdk.core.x;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public final class cw {
    private static final String j = "cw";

    private cw() {
    }

    private static boolean cw(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }

    public static boolean j(Context context, String str) {
        return xt(context, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean xt(android.content.Context r6, java.lang.String r7) {
        /*
            java.lang.String r0 = com.bytedance.sdk.openadsdk.core.x.cw.j
            java.lang.String r1 = java.lang.String.valueOf(r7)
            java.lang.String r2 = "checkPermissinKITKATNew，permission："
            java.lang.String r1 = r2.concat(r1)
            com.bytedance.sdk.component.utils.vl.r(r0, r1)
            r1 = 1
            int r2 = r7.hashCode()     // Catch: java.lang.Exception -> La1
            r3 = -1888586689(0xffffffff8f6e743f, float:-1.1756694E-29)
            r4 = 0
            r5 = 2
            if (r2 == r3) goto L3a
            r3 = -63024214(0xfffffffffc3e53aa, float:-3.9529332E36)
            if (r2 == r3) goto L30
            r3 = -5573545(0xffffffffffaaf457, float:NaN)
            if (r2 == r3) goto L26
            goto L44
        L26:
            java.lang.String r2 = "android.permission.READ_PHONE_STATE"
            boolean r2 = r7.equals(r2)     // Catch: java.lang.Exception -> La1
            if (r2 == 0) goto L44
            r2 = 2
            goto L45
        L30:
            java.lang.String r2 = "android.permission.ACCESS_COARSE_LOCATION"
            boolean r2 = r7.equals(r2)     // Catch: java.lang.Exception -> La1
            if (r2 == 0) goto L44
            r2 = 0
            goto L45
        L3a:
            java.lang.String r2 = "android.permission.ACCESS_FINE_LOCATION"
            boolean r2 = r7.equals(r2)     // Catch: java.lang.Exception -> La1
            if (r2 == 0) goto L44
            r2 = 1
            goto L45
        L44:
            r2 = -1
        L45:
            if (r2 == 0) goto L5e
            if (r2 == r1) goto L5b
            if (r2 == r5) goto L58
            java.lang.String r2 = "android.permission."
            java.lang.String r3 = "android:"
            java.lang.String r7 = r7.replaceFirst(r2, r3)     // Catch: java.lang.Exception -> La1
            java.lang.String r7 = r7.toLowerCase()     // Catch: java.lang.Exception -> La1
            goto L60
        L58:
            java.lang.String r7 = "android:read_phone_state"
            goto L60
        L5b:
            java.lang.String r7 = "android:fine_location"
            goto L60
        L5e:
            java.lang.String r7 = "android:coarse_location"
        L60:
            java.lang.String r2 = "appops"
            java.lang.Object r2 = r6.getSystemService(r2)     // Catch: java.lang.Exception -> La1
            android.app.AppOpsManager r2 = (android.app.AppOpsManager) r2     // Catch: java.lang.Exception -> La1
            int r3 = android.os.Binder.getCallingUid()     // Catch: java.lang.Exception -> La1
            java.lang.String r6 = r6.getPackageName()     // Catch: java.lang.Exception -> La1
            int r6 = r2.checkOp(r7, r3, r6)     // Catch: java.lang.Exception -> La1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> La1
            java.lang.String r3 = "checkPermissinKITKATNew，locationOp,permission："
            r2.<init>(r3)     // Catch: java.lang.Exception -> La1
            r2.append(r6)     // Catch: java.lang.Exception -> La1
            java.lang.String r3 = ","
            r2.append(r3)     // Catch: java.lang.Exception -> La1
            r2.append(r7)     // Catch: java.lang.Exception -> La1
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> La1
            com.bytedance.sdk.component.utils.vl.r(r0, r2)     // Catch: java.lang.Exception -> La1
            if (r6 == 0) goto Lb1
            java.lang.String r6 = "checkPermissinKITKATNew，false,permission："
            java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch: java.lang.Exception -> L9e
            java.lang.String r6 = r6.concat(r7)     // Catch: java.lang.Exception -> L9e
            com.bytedance.sdk.component.utils.vl.r(r0, r6)     // Catch: java.lang.Exception -> L9e
            r1 = 0
            goto Lb1
        L9e:
            r6 = move-exception
            r1 = 0
            goto La2
        La1:
            r6 = move-exception
        La2:
            java.lang.String r7 = com.bytedance.sdk.openadsdk.core.x.cw.j
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r0 = "权限检查出错时默认返回有权限，异常代码："
            java.lang.String r6 = r0.concat(r6)
            com.bytedance.sdk.component.utils.vl.r(r7, r6)
        Lb1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.x.cw.xt(android.content.Context, java.lang.String):boolean");
    }
}
