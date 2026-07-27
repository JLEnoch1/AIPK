package com.bytedance.sdk.component.adexpress.dynamic.r;

import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.r.xt;
import com.bytedance.sdk.component.utils.vl;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qv {
    private static final Set<String> j = Collections.unmodifiableSet(new HashSet(Arrays.asList("dislike", "close", "close-fill", "webview-close")));
    private static String xt;

    /* JADX WARN: Removed duplicated region for block: B:218:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0488 A[Catch: Exception -> 0x049a, TryCatch #0 {Exception -> 0x049a, blocks: (B:219:0x047e, B:221:0x0488, B:226:0x0492), top: B:272:0x047e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.sdk.component.adexpress.dynamic.r.xt.cw j(java.lang.String r20, java.lang.String r21, java.lang.String r22, boolean r23, boolean r24, int r25, com.bytedance.sdk.component.adexpress.dynamic.cw.tl r26, double r27, int r29, double r30, java.lang.String r32, com.bytedance.sdk.component.adexpress.xt.jy r33) {
        /*
            Method dump skipped, instruction units count: 1352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.r.qv.j(java.lang.String, java.lang.String, java.lang.String, boolean, boolean, int, com.bytedance.sdk.component.adexpress.dynamic.cw.tl, double, int, double, java.lang.String, com.bytedance.sdk.component.adexpress.xt.jy):com.bytedance.sdk.component.adexpress.dynamic.r.xt$cw");
    }

    public static double xt(String str) {
        try {
            return Double.parseDouble(new JSONObject(str).optString("fontSize"));
        } catch (Throwable unused) {
            return 0.0d;
        }
    }

    public static int[] xt(String str, float f, boolean z) {
        try {
            TextView textView = new TextView(com.bytedance.sdk.component.adexpress.r.getContext());
            textView.setTextSize(f);
            textView.setText(str);
            textView.setIncludeFontPadding(false);
            if (z) {
                textView.setSingleLine();
            }
            textView.measure(-2, -2);
            return new int[]{textView.getMeasuredWidth() + 2, textView.getMeasuredHeight() + 2};
        } catch (Exception unused) {
            return new int[]{0, 0};
        }
    }

    public static boolean xt() {
        return !TextUtils.isEmpty(xt);
    }

    public static String j(String str) {
        String[] strArrSplit;
        return (TextUtils.isEmpty(str) || (strArrSplit = str.split("adx:")) == null || strArrSplit.length < 2) ? "" : strArrSplit[1];
    }

    private static xt.cw j(xt.cw cwVar, String str, String str2, String str3) {
        if (str.contains("union")) {
            cwVar.j = 0.0f;
            cwVar.xt = 0.0f;
        } else {
            if (TextUtils.isEmpty(str3)) {
                str3 = j(str);
            }
            if (TextUtils.isEmpty(str3)) {
                cwVar.j = 0.0f;
                cwVar.xt = 0.0f;
            } else {
                return j(str3, str2);
            }
        }
        return cwVar;
    }

    public static xt.cw j(String str, String str2) {
        return j(str, str2, false);
    }

    public static xt.cw j(String str, String str2, boolean z) {
        xt.cw cwVar = new xt.cw();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            int[] iArrJ = j(str, (float) xt(str2), z);
            cwVar.j = iArrJ[0];
            cwVar.xt = iArrJ[1];
            if (jSONObject.optDouble("lineHeight", 1.0d) == 0.0d) {
                cwVar.xt = 0.0f;
            }
        } catch (Exception e) {
            vl.j(e);
        }
        return cwVar;
    }

    public static int[] j(String str, float f, boolean z) {
        int[] iArrXt = xt(str, f, z);
        return new int[]{com.bytedance.sdk.component.adexpress.r.tl.xt(com.bytedance.sdk.component.adexpress.r.getContext(), iArrXt[0]), com.bytedance.sdk.component.adexpress.r.tl.xt(com.bytedance.sdk.component.adexpress.r.getContext(), iArrXt[1])};
    }

    public static String j() {
        return xt;
    }
}
