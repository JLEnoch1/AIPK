package com.bytedance.sdk.openadsdk.core.rn;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import java.net.URL;
import java.net.URLEncoder;
import org.json.JSONObject;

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
    */
    private static String j(com.bytedance.sdk.openadsdk.core.tj.n nVar, String str, String str2) throws Exception {
        String strOptString;
        int iIntValue;
        if (nVar == null || str == null || !str.contains(str2)) {
            return str;
        }
        Pair<Integer, JSONObject> pairJ = com.bytedance.sdk.openadsdk.core.cw.m.j().j(nVar.os(), false);
        strOptString = "";
        if (pairJ == null) {
            iIntValue = 3;
        } else {
            Object obj = pairJ.second;
            strOptString = obj != null ? ((JSONObject) obj).optString("message") : "";
            Object obj2 = pairJ.first;
            if (obj2 != null) {
                iIntValue = ((Integer) obj2).intValue();
            }
        }
        if (iIntValue != 3) {
            try {
                if (TextUtils.isEmpty(new URL(str).getQuery())) {
                    str = str + "?abort_aes=1";
                } else {
                    str = str + "&abort_aes=1";
                }
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
        }
        return str.replace(str2, URLEncoder.encode(strOptString, "UTF-8"));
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
