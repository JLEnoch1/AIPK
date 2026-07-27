package com.bytedance.sdk.openadsdk.core.rn;

import android.os.Looper;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class l {
    /* JADX INFO: Access modifiers changed from: private */
    public static void cw(com.bytedance.sdk.openadsdk.core.tj.n nVar, Double d) {
        if (nVar == null || nVar.lg() == null) {
            return;
        }
        try {
            Object obj = nVar.lg().get("sdk_bidding_type");
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String strReplace = (String) nVar.lg().get("nurl");
                if (TextUtils.isEmpty(strReplace)) {
                    return;
                }
                if (d != null) {
                    strReplace = strReplace.replace("${AUCTION_BID_TO_WIN}", String.valueOf(d));
                }
                com.bytedance.sdk.openadsdk.core.v.j().j(j(nVar, strReplace, "${AUCTION_EXT}"));
            }
        } catch (Throwable unused) {
        }
    }

    public static void j(final com.bytedance.sdk.openadsdk.core.tj.n nVar, final Double d) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("win") { // from class: com.bytedance.sdk.openadsdk.core.rn.l.1
                @Override // java.lang.Runnable
                public void run() {
                    l.cw(nVar, d);
                }
            });
        } else {
            cw(nVar, d);
        }
    }

    public static void j(final com.bytedance.sdk.openadsdk.core.tj.n nVar, final Double d, final String str, final String str2) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("loss") { // from class: com.bytedance.sdk.openadsdk.core.rn.l.2
                @Override // java.lang.Runnable
                public void run() {
                    l.cw(nVar, d, str, str2);
                }
            });
        } else {
            cw(nVar, d, str, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034 A[PHI: r0
      0x0034: PHI (r0v3 java.lang.String) = (r0v2 java.lang.String), (r0v5 java.lang.String) binds: [B:8:0x001b, B:13:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String j(com.bytedance.sdk.openadsdk.core.tj.n r3, java.lang.String r4, java.lang.String r5) throws java.lang.Exception {
        /*
            if (r3 == 0) goto L79
            if (r4 == 0) goto L79
            boolean r0 = r4.contains(r5)
            if (r0 != 0) goto Lb
            goto L79
        Lb:
            java.lang.String r3 = r3.os()
            com.bytedance.sdk.openadsdk.core.cw.m r0 = com.bytedance.sdk.openadsdk.core.cw.m.j()
            r1 = 0
            android.util.Pair r3 = r0.j(r3, r1)
            java.lang.String r0 = ""
            r1 = 3
            if (r3 == 0) goto L34
            java.lang.Object r2 = r3.second
            if (r2 == 0) goto L29
            org.json.JSONObject r2 = (org.json.JSONObject) r2
            java.lang.String r0 = "message"
            java.lang.String r0 = r2.optString(r0)
        L29:
            java.lang.Object r3 = r3.first
            if (r3 == 0) goto L34
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            goto L35
        L34:
            r3 = 3
        L35:
            if (r3 == r1) goto L6e
            java.net.URL r3 = new java.net.URL     // Catch: java.lang.Exception -> L6a
            r3.<init>(r4)     // Catch: java.lang.Exception -> L6a
            java.lang.String r3 = r3.getQuery()     // Catch: java.lang.Exception -> L6a
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L6a
            if (r3 == 0) goto L58
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6a
            r3.<init>()     // Catch: java.lang.Exception -> L6a
            r3.append(r4)     // Catch: java.lang.Exception -> L6a
            java.lang.String r1 = "?abort_aes=1"
            r3.append(r1)     // Catch: java.lang.Exception -> L6a
            java.lang.String r4 = r3.toString()     // Catch: java.lang.Exception -> L6a
            goto L6e
        L58:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6a
            r3.<init>()     // Catch: java.lang.Exception -> L6a
            r3.append(r4)     // Catch: java.lang.Exception -> L6a
            java.lang.String r1 = "&abort_aes=1"
            r3.append(r1)     // Catch: java.lang.Exception -> L6a
            java.lang.String r4 = r3.toString()     // Catch: java.lang.Exception -> L6a
            goto L6e
        L6a:
            r3 = move-exception
            com.bytedance.sdk.component.utils.vl.j(r3)
        L6e:
            java.lang.String r3 = "UTF-8"
            java.lang.String r3 = java.net.URLEncoder.encode(r0, r3)
            java.lang.String r3 = r4.replace(r5, r3)
            return r3
        L79:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.rn.l.j(com.bytedance.sdk.openadsdk.core.tj.n, java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void cw(com.bytedance.sdk.openadsdk.core.tj.n nVar, Double d, String str, String str2) {
        if (nVar == null || nVar.lg() == null) {
            return;
        }
        try {
            Object obj = nVar.lg().get("sdk_bidding_type");
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String strReplace = (String) nVar.lg().get("lurl");
                if (TextUtils.isEmpty(strReplace)) {
                    return;
                }
                if (d != null) {
                    strReplace = strReplace.replace("${AUCTION_PRICE}", String.valueOf(d));
                }
                if (str != null) {
                    strReplace = strReplace.replace("${AUCTION_LOSS}", str);
                }
                if (str2 != null) {
                    strReplace = strReplace.replace("${AUCTION_WINNER}", str2);
                }
                com.bytedance.sdk.openadsdk.core.v.j().j(j(nVar, strReplace, "${AUCTION_EXT}"));
            }
        } catch (Throwable unused) {
        }
    }
}
