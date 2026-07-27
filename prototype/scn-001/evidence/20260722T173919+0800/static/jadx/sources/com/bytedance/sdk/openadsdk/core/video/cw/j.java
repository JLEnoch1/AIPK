package com.bytedance.sdk.openadsdk.core.video.cw;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.android.metrics.ActionType;
import com.bytedance.android.metrics.EnterFromMerge;
import com.bytedance.android.metrics.EnterMethod;
import com.bytedance.android.metrics.LiveMetrics;
import com.bytedance.android.metrics.LiveMetricsBuilder;
import com.bytedance.sdk.component.m.av;
import com.bytedance.sdk.component.m.qv;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.cw;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.kt;
import com.bytedance.sdk.openadsdk.core.m;
import com.bytedance.sdk.openadsdk.core.rn.ch;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.f;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.uf;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.g.xt;
import com.bytedance.sdk.openadsdk.l.ae;
import com.litepal_n.crud.LitePalSupport;
import com.umeng.analytics.pro.bt;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private static String cw(int i) {
        return i != 120 ? i != 160 ? i != 240 ? i != 320 ? i != 480 ? i != 640 ? "mdpi" : "xxxhdpi" : "xxhdpi" : "xhdpi" : "hdpi" : "mdpi" : "ldpi";
    }

    public static void j(final String str, final n nVar, final long j) {
        ae.xt(new g("csj_live_log_event") { // from class: com.bytedance.sdk.openadsdk.core.video.cw.j.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    uf ufVarYv = nVar.yv();
                    String strRe = nVar.re();
                    if (TextUtils.isEmpty(strRe) && ufVarYv != null) {
                        strRe = ufVarYv.xt();
                    }
                    if (TextUtils.isEmpty(strRe)) {
                        return;
                    }
                    String strM = ufVarYv != null ? ufVarYv.m() : null;
                    if (TextUtils.isEmpty(strM)) {
                        strM = nVar.ej();
                    }
                    JSONObject jSONObjectFilterParam = LiveMetrics.filterParam(new LiveMetricsBuilder().roomId(Long.parseLong(strRe)).anchorId(ufVarYv != null ? ufVarYv.j() : "").requestId(strM).enterFromMerge(j.xt(com.bytedance.sdk.openadsdk.core.rn.uf.tl(nVar))).enterMethod(j.j(com.bytedance.sdk.openadsdk.core.rn.uf.tl(nVar))).actionType(ActionType.CLICK).duration(j).build(), j.j(v.getContext()));
                    jSONObjectFilterParam.put("tob_extra", nVar.os());
                    m.xt(str, jSONObjectFilterParam);
                } catch (Throwable th) {
                    vl.cw("TTLiveVideoUtil", "Throwable : ", th);
                }
            }
        });
    }

    public static EnterFromMerge xt(int i) {
        return i == 7 ? EnterFromMerge.AD_UNION_EXCITATION : i == 8 ? EnterFromMerge.AD_UNION_INSERT : i == 5 ? EnterFromMerge.AD_UNION_FEED : i == 9 ? EnterFromMerge.AD_UNION_DRAW : EnterFromMerge.NO_VALUE;
    }

    public static Map<String, String> j(Context context) {
        HashMap map = new HashMap();
        map.put("device_id", kt.cw());
        map.put("sdk_version", h.cw);
        map.put("os", AnalyticsConstants.SDK_TYPE);
        map.put(bt.y, Build.VERSION.RELEASE);
        map.put("device_model", kt.v());
        map.put("resolution", ed.up(context) + "x" + ed.r(context));
        map.put("language", Locale.getDefault().getLanguage());
        map.put(bt.M, String.valueOf(xt()));
        map.put(bt.Q, ws.ae(context));
        map.put("openudid", kt.m());
        map.put("aid", "1371");
        map.put(bt.s, com.bytedance.sdk.openadsdk.core.tl.j.up());
        map.put("app_version", com.bytedance.sdk.openadsdk.core.tl.j.r());
        map.put("package", com.bytedance.sdk.openadsdk.core.rn.uf.g());
        map.put("region", Locale.getDefault().getCountry());
        map.put("tz_name", Calendar.getInstance().getTimeZone().getID());
        map.put("tz_offset", String.valueOf(Calendar.getInstance().getTimeZone().getOffset(System.currentTimeMillis()) / 1000));
        map.put("rom", j());
        String str = Build.MANUFACTURER;
        map.put(bt.H, str);
        ArrayList<String> arrayListJ = cw.j(context, LitePalSupport.MD5);
        if (arrayListJ != null && !arrayListJ.isEmpty()) {
            map.put("sig_hash", str);
        }
        map.put("display_density", cw(ed.tl(context)));
        map.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
        map.put("density_dpi", String.valueOf(ed.tl(context)));
        map.put(bt.F, Build.BRAND);
        map.put("build_serial", kt.vl());
        map.put("version_code", com.bytedance.sdk.openadsdk.core.rn.uf.oq());
        map.put("udid", kt.ae());
        map.put("cpu_abi", Build.CPU_ABI);
        map.put("oaid", f.j(false));
        return map;
    }

    public static void xt(n nVar) {
        if (nVar != null && j(nVar)) {
            String strTl = com.bytedance.sdk.openadsdk.core.tj.ed.tl(nVar);
            String strG = com.bytedance.sdk.openadsdk.core.tj.ed.g(nVar);
            if (!TextUtils.isEmpty(strTl)) {
                xt.j(strTl).j(new av() { // from class: com.bytedance.sdk.openadsdk.core.video.cw.j.2
                    @Override // com.bytedance.sdk.component.m.av
                    @ATSMethod(2)
                    public void j(int i, String str, Throwable th) {
                    }

                    @Override // com.bytedance.sdk.component.m.av
                    @ATSMethod(1)
                    public void j(qv qvVar) {
                    }
                });
            }
            if (TextUtils.isEmpty(strG)) {
                return;
            }
            xt.j(strG).j(new av() { // from class: com.bytedance.sdk.openadsdk.core.video.cw.j.3
                @Override // com.bytedance.sdk.component.m.av
                @ATSMethod(2)
                public void j(int i, String str, Throwable th) {
                }

                @Override // com.bytedance.sdk.component.m.av
                @ATSMethod(1)
                public void j(qv qvVar) {
                }
            });
        }
    }

    private static int xt() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    public static EnterMethod j(int i) {
        if (i == 5) {
            return EnterMethod.LIVE_CARD;
        }
        if (i != 7 && i != 8 && i != 9) {
            return EnterMethod.NO_VALUE;
        }
        return EnterMethod.LIVE_CELL;
    }

    public static boolean j(n nVar) {
        return h.r() && com.bytedance.sdk.openadsdk.core.tj.ed.j(nVar);
    }

    private static String j() {
        StringBuilder sb = new StringBuilder();
        try {
            if (ch.av()) {
                sb.append("MIUI-");
            } else if (ch.kt()) {
                sb.append("FLYME-");
            } else {
                String strTj = ch.tj();
                if (ch.j(strTj)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(strTj)) {
                    sb.append(strTj);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }
}
