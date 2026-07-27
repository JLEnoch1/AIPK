package com.bytedance.sdk.openadsdk.core.kt;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.bytedance.embedapplog.util.TTEncryptUtils;
import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.kt;
import com.bytedance.sdk.openadsdk.core.p;
import com.bytedance.sdk.openadsdk.core.rn.ch;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.f;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.litepal_n.crud.LitePalSupport;
import com.umeng.analytics.pro.bd;
import com.umeng.analytics.pro.bt;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j implements com.bytedance.sdk.component.tl.j.tl {
    public static final j j = new j();
    private int cw;
    private String r;
    private long xt;

    private j() {
    }

    public static String j(int i) {
        return i != 120 ? i != 160 ? i != 240 ? i != 320 ? i != 480 ? i != 640 ? "mdpi" : "xxxhdpi" : "xxhdpi" : "xhdpi" : "hdpi" : "mdpi" : "ldpi";
    }

    public static String qv() {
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

    public static int vl() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    @Override // com.bytedance.sdk.component.tl.j.tl
    public String ae() {
        return uf.g("/api/ad/union/sdk/stats/batch/");
    }

    @Override // com.bytedance.sdk.component.tl.j.tl
    public long cw() {
        long jV = v.xt().v();
        return (jV < 0 || jV == 2147483647L) ? PushUIConfig.dismissTime : jV;
    }

    @Override // com.bytedance.sdk.component.tl.j.tl
    public JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_id", kt.cw());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public String j(Context context) {
        try {
            return com.bytedance.sdk.openadsdk.core.rn.oq.cw(context) ? "tv" : com.bytedance.sdk.openadsdk.core.rn.oq.xt(context) ? "android_pad" : "android";
        } catch (Throwable unused) {
            return "android";
        }
    }

    @Override // com.bytedance.sdk.component.tl.j.tl
    public String m() {
        return uf.x();
    }

    @Override // com.bytedance.sdk.component.tl.j.tl
    public int oq() {
        return v.xt().ik() ? 4 : 3;
    }

    @Override // com.bytedance.sdk.component.tl.j.tl
    public int r() {
        int iX = v.xt().x();
        if (iX < 0 || iX == Integer.MAX_VALUE) {
            return 10;
        }
        return iX;
    }

    @Override // com.bytedance.sdk.component.tl.j.tl
    public boolean tl() {
        return h.j();
    }

    @Override // com.bytedance.sdk.component.tl.j.tl
    public com.bytedance.sdk.component.tl.j.j.m up() {
        return new vl(com.bytedance.sdk.openadsdk.core.v.up.j().xt().xt());
    }

    @Override // com.bytedance.sdk.component.tl.j.tl
    public byte[] xt(JSONObject jSONObject, int i) throws Throwable {
        byte[] bArrXt = xt(jSONObject);
        if (bArrXt == null || !com.bytedance.sdk.component.panglearmor.g.xt() || i <= 3) {
            return null;
        }
        byte[] bArrJ = com.bytedance.sdk.component.panglearmor.g.j().j(bArrXt);
        if (bArrJ != null) {
            return bArrJ;
        }
        ws.j().j(3, -1L, "stats");
        return bArrJ;
    }

    @SuppressLint({"HardwareIds"})
    private JSONObject j(List<com.bytedance.sdk.component.tl.j.xt> list, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        Context context = v.getContext();
        int i = 0;
        if (z) {
            try {
                jSONObject.put("sdk_version", h.cw);
                jSONObject.put(bt.s, com.bytedance.sdk.openadsdk.core.tl.j.up());
                jSONObject.put("app_version", com.bytedance.sdk.openadsdk.core.tl.j.r());
                jSONObject.put("package", uf.g());
                jSONObject.put("region", Locale.getDefault().getCountry());
                jSONObject.put("tz_name", Calendar.getInstance().getTimeZone().getID());
                jSONObject.put("tz_offset", Calendar.getInstance().getTimeZone().getOffset(System.currentTimeMillis()) / 1000);
                ArrayList<String> arrayListJ = com.bytedance.sdk.component.utils.cw.j(context, LitePalSupport.MD5);
                if (arrayListJ != null && !arrayListJ.isEmpty()) {
                    jSONObject.put("sig_hash", arrayListJ.get(0));
                }
                jSONObject.put("version_code", uf.oq());
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.r("log_net", th.getMessage());
            }
        }
        jSONObject.put(bd.d, uf.ae());
        com.bytedance.sdk.openadsdk.av.xt.j(context, jSONObject);
        jSONObject.put("openudid", kt.m());
        jSONObject.put("oaid", f.j(false));
        jSONObject.put("ad_sdk_version", h.cw);
        jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.0.1.2");
        jSONObject.put("is_plugin", h.j());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("client_ipv4", com.bytedance.sdk.openadsdk.core.rn.oq.j((String) null));
        jSONObject2.put("client_ipv6", com.bytedance.sdk.openadsdk.core.rn.oq.ae());
        jSONObject.put("custom", jSONObject2);
        jSONObject.put("sim_op", kt.az());
        jSONObject.put("root", z2 ? 1 : 0);
        jSONObject.put(bt.M, vl());
        jSONObject.put(bt.Q, com.bytedance.sdk.component.utils.ws.ae(context));
        jSONObject.put("os", AnalyticsConstants.SDK_TYPE);
        jSONObject.put(bt.y, Build.VERSION.RELEASE);
        jSONObject.put("os_api", Build.VERSION.SDK_INT);
        if (TextUtils.isEmpty(this.r)) {
            this.r = j(context);
        }
        jSONObject.put(bt.ac, this.r);
        jSONObject.put("device_model", kt.v());
        jSONObject.put(bt.F, Build.BRAND);
        jSONObject.put(bt.H, Build.MANUFACTURER);
        jSONObject.put("language", Locale.getDefault().getLanguage());
        jSONObject.put("resolution", ed.up(context) + "x" + ed.r(context));
        jSONObject.put("display_density", j(ed.tl(context)));
        jSONObject.put("density_dpi", ed.tl(context));
        jSONObject.put("device_id", kt.cw());
        int iCw = com.bytedance.sdk.component.tl.xt.cw.j.cw(list, com.bytedance.sdk.component.tl.xt.j.up("csj"));
        if (iCw != 0) {
            jSONObject.put("aid", String.valueOf(iCw));
        } else {
            jSONObject.put("aid", "1371");
        }
        jSONObject.put("rom", qv());
        jSONObject.put("cpu_abi", Build.CPU_ABI);
        jSONObject.put("build_serial", kt.vl());
        jSONObject.put("ut", this.cw);
        jSONObject.put("uid", this.xt);
        jSONObject.put("locale_language", com.bytedance.sdk.openadsdk.core.rn.oq.qv());
        jSONObject.put("screen_bright", Math.ceil(com.bytedance.sdk.openadsdk.core.rn.oq.vl() * 10.0f) / 10.0d);
        if (!com.bytedance.sdk.openadsdk.core.rn.oq.j()) {
            i = 1;
        }
        jSONObject.put("is_screen_off", i);
        if (context != null) {
            jSONObject.put("download_channel", com.bytedance.sdk.openadsdk.core.tl.j.j(context));
        }
        if (p.cw() > 0) {
            jSONObject.put("screenshot_time", String.valueOf(p.cw()));
        }
        jSONObject.put(DispatchConstants.MNC, kt.mi());
        jSONObject.put("mcc", kt.i());
        jSONObject.put("pan_code_serial", "1000");
        return jSONObject;
    }

    private byte[] xt(JSONObject jSONObject) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        if (jSONObject == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        try {
            try {
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e) {
                e = e;
            }
        } catch (IOException e2) {
            com.bytedance.sdk.component.utils.vl.j(e2);
        }
        try {
            gZIPOutputStream.write(jSONObject.toString().getBytes());
            gZIPOutputStream.close();
        } catch (Exception e3) {
            e = e3;
            gZIPOutputStream2 = gZIPOutputStream;
            com.bytedance.sdk.component.utils.vl.j(e);
            if (gZIPOutputStream2 != null) {
                gZIPOutputStream2.close();
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream2 = gZIPOutputStream;
            if (gZIPOutputStream2 != null) {
                try {
                    gZIPOutputStream2.close();
                } catch (IOException e4) {
                    com.bytedance.sdk.component.utils.vl.j(e4);
                }
            }
            throw th;
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.bytedance.sdk.component.tl.j.tl
    public String xt() {
        return uf.ch();
    }

    @Override // com.bytedance.sdk.component.tl.j.tl
    public JSONObject j(List<com.bytedance.sdk.component.tl.j.xt> list, boolean z) {
        if (list != null && !list.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            boolean z2 = false;
            try {
                j(list.get(0));
                JSONArray jSONArray = new JSONArray();
                Iterator<com.bytedance.sdk.component.tl.j.xt> it = list.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObjectAe = it.next().ae();
                    if (TextUtils.equals("pangle_live_sdk_monitor", jSONObjectAe.optString(NotificationCompat.CATEGORY_EVENT))) {
                        if (!z2) {
                            z2 = true;
                        }
                        jSONObjectAe.putOpt("nt", Integer.valueOf(com.bytedance.sdk.component.utils.ws.cw(v.getContext())));
                    }
                    jSONArray.put(jSONObjectAe);
                }
                jSONObject.put("header", j(list, z2, z));
                jSONObject.put("event_v3", jSONArray);
                jSONObject.put("magic_tag", "ss_app_log");
                jSONObject.put("_gen_time", System.currentTimeMillis());
                return jSONObject;
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.vl.cw(e.getMessage());
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.tl.j.tl
    public byte[] j(JSONObject jSONObject, int i) throws Throwable {
        byte[] bArrXt = xt(jSONObject);
        if (bArrXt == null) {
            return null;
        }
        if (i > 3) {
            byte[] bArrJ = com.bytedance.sdk.component.panglearmor.g.j().j(bArrXt);
            if (bArrJ != null) {
                return bArrJ;
            }
            ws.j().j(3, -1L, "applog");
            return bArrJ;
        }
        return TTEncryptUtils.a(bArrXt, bArrXt.length);
    }

    @Override // com.bytedance.sdk.component.tl.j.tl
    public boolean j() {
        return com.bytedance.sdk.openadsdk.core.oq.i().hl();
    }

    @Override // com.bytedance.sdk.component.tl.j.tl
    public JSONObject j(JSONObject jSONObject) {
        return com.bytedance.sdk.component.utils.j.j(jSONObject);
    }

    private void j(com.bytedance.sdk.component.tl.j.xt xtVar) {
        String strOptString;
        if (xtVar == null) {
            return;
        }
        JSONObject jSONObjectAe = xtVar.ae();
        JSONObject jSONObjectOptJSONObject = jSONObjectAe.optJSONObject("params");
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString(MediationConstant.EXTRA_LOG_EXTRA, "");
        } else {
            strOptString = jSONObjectAe.optString(MediationConstant.EXTRA_LOG_EXTRA, "");
        }
        long jR = uf.r(strOptString);
        int iUp = uf.up(strOptString);
        if (jR == 0) {
            jR = this.xt;
        }
        this.xt = jR;
        if (iUp == 0) {
            iUp = this.cw;
        }
        this.cw = iUp;
    }
}
