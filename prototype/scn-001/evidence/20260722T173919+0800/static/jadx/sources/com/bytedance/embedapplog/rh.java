package com.bytedance.embedapplog;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
class rh extends l {
    private final rn m;
    private final Context up;

    rh(Context context, rn rnVar) {
        super(false, false);
        this.up = context;
        this.m = rnVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x002b -> B:14:0x002c). Please report as a decompilation issue!!! */
    @Override // com.bytedance.embedapplog.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected boolean j(org.json.JSONObject r9) throws java.lang.Throwable {
        /*
            r8 = this;
            r0 = 0
            com.bytedance.embedapplog.rn r1 = r8.m     // Catch: java.lang.Exception -> L25
            if (r1 == 0) goto L2b
            boolean r1 = r1.rh()     // Catch: java.lang.Exception -> L25
            if (r1 == 0) goto L18
            android.content.Context r1 = r8.up     // Catch: java.lang.Exception -> L25
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: java.lang.Exception -> L25
            java.lang.String r2 = "android_id"
            java.lang.String r1 = android.provider.Settings.Secure.getString(r1, r2)     // Catch: java.lang.Exception -> L25
            goto L2c
        L18:
            com.bytedance.embedapplog.rn r1 = r8.m     // Catch: java.lang.Exception -> L25
            java.lang.String r1 = r1.ol()     // Catch: java.lang.Exception -> L25
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L25
            if (r2 != 0) goto L2b
            goto L2c
        L25:
            r1 = move-exception
            java.lang.String r2 = ""
            com.bytedance.embedapplog.uc.cw(r2, r1)
        L2b:
            r1 = r0
        L2c:
            boolean r2 = com.bytedance.embedapplog.wq.j(r1)
            r3 = 1
            java.lang.String r4 = "openudid"
            if (r2 == 0) goto L3d
            java.lang.String r2 = "9774d56d682e549c"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto Lb3
        L3d:
            android.content.Context r1 = r8.up
            java.lang.String r2 = "snssdk_openudid"
            r5 = 0
            android.content.SharedPreferences r1 = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(r1, r2, r5)
            java.lang.String r2 = "custom_b"
            java.lang.String r6 = r1.getString(r2, r0)
            java.lang.String r6 = com.bytedance.embedapplog.la.xt(r6)
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 == 0) goto L5b
            java.lang.String r0 = r1.getString(r4, r0)
            goto L5c
        L5b:
            r0 = r6
        L5c:
            boolean r6 = com.bytedance.embedapplog.wq.j(r0)
            if (r6 != 0) goto Lb2
            java.security.SecureRandom r0 = new java.security.SecureRandom
            r0.<init>()
            java.math.BigInteger r6 = new java.math.BigInteger
            r7 = 64
            r6.<init>(r7, r0)
            r0 = 16
            java.lang.String r0 = r6.toString(r0)
            char r5 = r0.charAt(r5)
            r6 = 45
            if (r5 != r6) goto L80
            java.lang.String r0 = r0.substring(r3)
        L80:
            int r5 = r0.length()
            int r5 = 13 - r5
            if (r5 <= 0) goto L9e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
        L8d:
            if (r5 <= 0) goto L97
            r7 = 70
            r6.append(r7)
            int r5 = r5 + (-1)
            goto L8d
        L97:
            r6.append(r0)
            java.lang.String r0 = r6.toString()
        L9e:
            java.lang.String r5 = "openudid.dat"
            java.lang.String r0 = r8.j(r5, r0)     // Catch: java.lang.Exception -> La4
        La4:
            java.lang.String r5 = com.bytedance.embedapplog.la.j(r0)
            android.content.SharedPreferences$Editor r1 = r1.edit()
            r1.putString(r2, r5)
            r1.apply()
        Lb2:
            r1 = r0
        Lb3:
            r9.put(r4, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embedapplog.rh.j(org.json.JSONObject):boolean");
    }
}
