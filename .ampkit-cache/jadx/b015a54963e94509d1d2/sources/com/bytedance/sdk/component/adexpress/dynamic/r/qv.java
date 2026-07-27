package com.bytedance.sdk.component.adexpress.dynamic.r;

import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.r.xt;
import com.bytedance.sdk.component.adexpress.xt.jy;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.vl;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.sdk.robot.model.RobotMsgType;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qv {
    private static final Set<String> j = Collections.unmodifiableSet(new HashSet(Arrays.asList("dislike", "close", "close-fill", "webview-close")));
    private static String xt;

    /* JADX WARN: Removed duplicated region for block: B:218:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0488 A[Catch: Exception -> 0x049a, TryCatch #0 {Exception -> 0x049a, blocks: (B:219:0x047e, B:221:0x0488, B:226:0x0492), top: B:272:0x047e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static xt.cw j(String str, String str2, String str3, boolean z, boolean z2, int i, com.bytedance.sdk.component.adexpress.dynamic.cw.tl tlVar, double d, int i2, double d2, String str4, jy jyVar) {
        String str5;
        int i3;
        int i4;
        int i5;
        float fOptDouble;
        float fOptDouble2;
        float fOptDouble3;
        float f;
        float f2;
        float f3;
        com.bytedance.sdk.component.adexpress.dynamic.cw.m mVarUp;
        String strOptString = str;
        int i6 = i;
        String strM = jyVar.m();
        int iOq = jyVar.oq();
        if (com.bytedance.sdk.component.adexpress.r.j() && i2 != 4 && (TextUtils.equals(str2, "text_star") || TextUtils.equals(str2, "score-count") || TextUtils.equals(str2, "score-count-type-1") || TextUtils.equals(str2, "score-count-type-2"))) {
            return new xt.cw(0.0f, 0.0f);
        }
        xt.cw cwVar = new xt.cw();
        if (strOptString.startsWith("<svg") || j.contains(str2)) {
            try {
                if ("close".equals(str2) || (com.bytedance.sdk.component.adexpress.r.j() && "close-fill".equals(str2))) {
                    float fOptDouble4 = (float) new JSONObject(str3).optDouble("fontSize");
                    cwVar.j = fOptDouble4;
                    cwVar.xt = fOptDouble4;
                    return cwVar;
                }
            } catch (Exception unused) {
            }
            cwVar.j = 10.0f;
            cwVar.xt = 10.0f;
            return cwVar;
        }
        if ("logo".equals(str2)) {
            if (!com.bytedance.sdk.component.adexpress.r.j() && ((!TextUtils.isEmpty(str) && strOptString.contains("adx:")) || xt())) {
                return xt() ? j(cwVar, strOptString, str3, xt) : j(cwVar, strOptString, str3, "");
            }
            cwVar.j = "union".equals(strOptString) ? 10.0f : 20.0f;
            cwVar.xt = 10.0f;
            if (com.bytedance.sdk.component.adexpress.r.j()) {
                String str6 = str2 + strOptString;
                float fXt = (float) xt(str3);
                if (str6.contains("logoad")) {
                    return j(kt.j(com.bytedance.sdk.component.adexpress.r.getContext(), "tt_logo_en"), str3);
                }
                cwVar.xt = fXt;
            }
            return cwVar;
        }
        if ("development-name".equals(str2)) {
            StringBuilder sb = new StringBuilder();
            str5 = "";
            sb.append(kt.j(com.bytedance.sdk.component.adexpress.r.getContext(), "tt_text_privacy_development"));
            sb.append(strOptString);
            strOptString = sb.toString();
        } else {
            str5 = "";
        }
        if ("app-version".equals(str2)) {
            StringBuilder sb2 = new StringBuilder();
            i3 = iOq;
            sb2.append(kt.j(com.bytedance.sdk.component.adexpress.r.getContext(), "tt_text_privacy_app_version"));
            sb2.append(strOptString);
            strOptString = sb2.toString();
        } else {
            i3 = iOq;
        }
        if ("score-count".equals(str2)) {
            try {
                i4 = Integer.parseInt(strOptString);
            } catch (NumberFormatException unused2) {
                i4 = 0;
            }
            if (com.bytedance.sdk.component.adexpress.r.j() && i4 < 0) {
                return new xt.cw(0.0f, 0.0f);
            }
            return j("(" + String.format(kt.j(com.bytedance.sdk.component.adexpress.r.getContext(), "tt_comment_num"), Integer.valueOf(i4)) + ")", str3);
        }
        if ("score-count-type-2".equals(str2)) {
            try {
                i5 = Integer.parseInt(strOptString);
            } catch (NumberFormatException unused3) {
                i5 = 0;
            }
            if (com.bytedance.sdk.component.adexpress.r.j() && i5 < 0) {
                return new xt.cw(0.0f, 0.0f);
            }
            return j("(" + String.format(new DecimalFormat("###,###,###").format(i5), Integer.valueOf(i5)) + ")", str3);
        }
        if ("feedback-dislike".equals(str2)) {
            if (!com.bytedance.sdk.component.adexpress.r.j()) {
                return j(kt.j(com.bytedance.sdk.component.adexpress.r.getContext(), "tt_reward_feedback"), str3);
            }
            xt.cw cwVar2 = new xt.cw();
            float fXt2 = (float) xt(str3);
            cwVar2.j = fXt2;
            cwVar2.xt = fXt2;
            return cwVar2;
        }
        if ("skip-with-time-countdown".equals(str2) || TextUtils.equals("skip-with-countdowns-video-countdown", str2)) {
            return (jyVar.cw() && com.bytedance.sdk.component.adexpress.r.ae.xt(strM)) ? ((int) (d + 0.5d)) - i3 < 10 ? com.bytedance.sdk.component.adexpress.r.j() ? j("0s", str3) : j(String.format(kt.j(com.bytedance.sdk.component.adexpress.r.getContext(), "tt_reward_full_skip"), "0"), str3) : com.bytedance.sdk.component.adexpress.r.j() ? j("00s", str3) : j(String.format(kt.j(com.bytedance.sdk.component.adexpress.r.getContext(), "tt_reward_full_skip"), RobotMsgType.WELCOME), str3) : d < 10.0d ? j("0S", str3) : j("00S", str3);
        }
        if (TextUtils.equals("skip-with-countdowns-skip-btn", str2)) {
            return j("| " + kt.j(com.bytedance.sdk.component.adexpress.r.getContext(), "tt_reward_screen_skip_tx"), str3);
        }
        if (TextUtils.equals("skip-with-countdowns-skip-countdown", str2)) {
            return j("| ".concat(String.valueOf(String.format(kt.j(com.bytedance.sdk.component.adexpress.r.getContext(), "tt_reward_full_skip_count_down"), RobotMsgType.WELCOME))), str3);
        }
        if ("skip-with-time-skip-btn".equals(str2)) {
            xt.cw cwVarJ = j("| " + kt.j(com.bytedance.sdk.component.adexpress.r.getContext(), "tt_reward_screen_skip_tx"), str3);
            if (com.bytedance.sdk.component.adexpress.r.j()) {
                try {
                    cwVarJ.xt = (float) ((((double) cwVarJ.xt) * new JSONObject(str3).optDouble("lineHeight")) / 1.2d);
                } catch (Throwable unused4) {
                }
                cwVarJ.j = cwVarJ.xt;
            }
            return cwVarJ;
        }
        if ("skip".equals(str2)) {
            return j(kt.j(com.bytedance.sdk.component.adexpress.r.getContext(), "tt_reward_screen_skip_tx"), str3);
        }
        if ("timedown".equals(str2)) {
            return j("0.0", str3);
        }
        if ("text_star".equals(str2)) {
            return (!com.bytedance.sdk.component.adexpress.r.j() || (d2 >= 0.0d && d2 <= 5.0d)) ? j("0.0", str3) : new xt.cw(0.0f, 0.0f);
        }
        if (TextUtils.equals("privacy-detail", str2)) {
            return j("功能 | 权限 | 隐私", str3);
        }
        if ("arrowButton".equals(str2)) {
            return j("Download", str3);
        }
        if ("text".equals(str2) && com.bytedance.sdk.component.adexpress.r.j() && TextUtils.isEmpty(strOptString) && (mVarUp = tlVar.oq().up()) != null) {
            strOptString = mVarUp.rr() != null ? tlVar.oq().up().rr().optString(com.bytedance.sdk.component.adexpress.r.tl.r(com.bytedance.sdk.component.adexpress.r.getContext())) : str5;
        }
        if ("fillButton".equals(str2) || "text".equals(str2) || "button".equals(str2) || "downloadWithIcon".equals(str2) || "downloadButton".equals(str2) || "laceButton".equals(str2) || "cardButton".equals(str2) || "colourMixtureButton".equals(str2) || "arrowButton".equals(str2) || (("source".equals(str2) && !(com.bytedance.sdk.component.adexpress.r.j() && "open_ad".equals(strM))) || TextUtils.equals("app-version", str2) || TextUtils.equals("development-name", str2))) {
            return j(strOptString, str3);
        }
        try {
            JSONObject jSONObject = new JSONObject(str3);
            int length = strOptString.length();
            fOptDouble = (float) jSONObject.optDouble("fontSize");
            float fOptDouble5 = (float) jSONObject.optDouble("letterSpacing");
            fOptDouble2 = (float) jSONObject.optDouble("lineHeight");
            fOptDouble3 = (float) jSONObject.optDouble("maxWidth");
            f = (length * (fOptDouble + fOptDouble5)) - fOptDouble5;
            vl.r("DynamicBaseWidget", "getDomSizeFromNative letterSpacing==" + fOptDouble5 + ",lineHeight==" + fOptDouble2 + ",maxWidth ==" + fOptDouble3 + ",totalStrLength" + f);
        } catch (JSONException e) {
            vl.j(e);
        }
        if ("muted".equals(str2)) {
            cwVar.j = fOptDouble;
            cwVar.xt = fOptDouble;
            return cwVar;
        }
        if ("star".equals(str2)) {
            if (com.bytedance.sdk.component.adexpress.r.j() && (d2 < 0.0d || d2 > 5.0d || i2 != 4)) {
                return new xt.cw(0.0f, 0.0f);
            }
            xt.cw cwVarJ2 = j("str", str3);
            cwVarJ2.j = fOptDouble * 5.0f;
            return cwVarJ2;
        }
        if (RemoteMessageConst.Notification.ICON.equals(str2)) {
            cwVar.j = fOptDouble;
            cwVar.xt = fOptDouble;
            return cwVar;
        }
        if (z) {
            int i7 = ((int) (f / fOptDouble3)) + 1;
            if (z2 && i7 >= i6) {
                i7 = i6;
            }
            f2 = (float) (((double) (fOptDouble2 * fOptDouble * i7)) * 1.2d);
        } else {
            f2 = (float) (((double) (fOptDouble2 * fOptDouble)) * 1.2d);
            if (f <= fOptDouble3) {
                f3 = f;
                if (!"title".equals(str2) || (com.bytedance.sdk.component.adexpress.r.j() && "open_ad".equals(strM) && "source".equals(str2))) {
                    try {
                        xt.cw cwVarJ3 = j(strOptString.replace('\n', ' '), str3, false);
                        if (z) {
                            int i8 = ((int) (f / fOptDouble3)) + 1;
                            if (!z2 || i8 < i6) {
                                i6 = i8;
                            }
                            cwVarJ3.xt *= i6;
                        }
                        return cwVarJ3;
                    } catch (Exception unused5) {
                    }
                }
                cwVar.j = f3;
                cwVar.xt = f2;
                return cwVar;
            }
        }
        f3 = fOptDouble3;
        if (!"title".equals(str2)) {
            xt.cw cwVarJ32 = j(strOptString.replace('\n', ' '), str3, false);
            if (z) {
            }
            return cwVarJ32;
        }
        return cwVar;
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
