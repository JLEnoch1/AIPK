package com.bytedance.msdk.core.ws;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.idl.face.platform.common.ConstantHelper;
import com.bytedance.msdk.api.r.up;
import com.bytedance.msdk.j.up.m;
import com.bytedance.msdk.j.up.tl;
import com.bytedance.msdk.m.r;
import com.bytedance.msdk.tl.az;
import com.bytedance.msdk.tl.f;
import com.bytedance.msdk.tl.l;
import com.bytedance.msdk.tl.rn;
import com.bytedance.msdk.tl.s;
import com.bytedance.msdk.tl.x;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.bt;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements tl.j {
    private static volatile boolean j = false;

    @SuppressLint({"StaticFieldLeak"})
    private static volatile xt r;
    private final Context cw;
    private final tl tl;
    private final com.bytedance.msdk.core.ws.j xt;
    private final AtomicInteger up = new AtomicInteger(0);
    private final AtomicBoolean m = new AtomicBoolean(false);
    private final AtomicBoolean ae = new AtomicBoolean(false);
    private final AtomicBoolean g = new AtomicBoolean(false);
    private int oq = -1;

    private class cw extends BroadcastReceiver {
        private cw() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || oq.i().la()) {
                return;
            }
            com.bytedance.msdk.j.up.cw.j("SdkSettingsHelper", "--==-- settings receiver");
            if (intent.getIntExtra("b_msg_id", -1) == 1) {
                try {
                    if (TextUtils.equals(intent.getStringExtra("b_msg_process_name"), s.xt(xt.this.cw))) {
                        com.bytedance.msdk.j.up.cw.j("SdkSettingsHelper", "--==-- settings receiver, same process, return");
                    } else if (xt.this.xt != null) {
                        com.bytedance.msdk.j.up.cw.j("SdkSettingsHelper", "--==-- settings receiver loadData");
                        xt.this.xt.j(false);
                        com.bytedance.msdk.ae.j.cw.j().xt();
                        com.bytedance.msdk.j.up.cw.j("SdkSettingsHelper", "--==-- settings receiver loadData end");
                    }
                } catch (Throwable th) {
                    vl.j(th);
                }
            }
        }
    }

    interface j {
        public static final String j = rn.j() + ".openadsdk.permission.TT_PANGOLIN";
    }

    /* JADX INFO: renamed from: com.bytedance.msdk.core.ws.xt$xt, reason: collision with other inner class name */
    private class RunnableC0241xt implements Runnable {
        private int cw;
        private final up xt;

        RunnableC0241xt(up upVar, int i) {
            this.xt = upVar;
            this.cw = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!x.j(xt.this.cw)) {
                try {
                    xt.this.xt.j(false);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            xt.this.m.set(true);
            boolean zL = com.bytedance.msdk.core.xt.xt().l();
            if (!xt.j) {
                boolean unused2 = xt.j = true;
                r.j(zL);
            }
            if (com.bytedance.msdk.tl.r.j.j()) {
                return;
            }
            xt.this.j(zL, this.xt, this.cw);
        }
    }

    private xt(com.bytedance.msdk.core.ws.j jVar) {
        this.xt = jVar == null ? com.bytedance.msdk.core.xt.xt() : jVar;
        Context context = com.bytedance.msdk.core.xt.getContext();
        this.cw = context;
        this.tl = new tl(Looper.getMainLooper(), this);
        if (com.bytedance.msdk.core.j.qv().jy()) {
            try {
                context.registerReceiver(new cw(), new IntentFilter("com.bytedance.msdk.core.setting.SettingsReceiver"), j.j, null);
            } catch (Throwable th) {
                vl.j(th);
            }
        }
    }

    private JSONObject ae() {
        JSONObject jSONObject = new JSONObject();
        com.bytedance.msdk.m.xt.xt.j();
        List<String> listTl = tl();
        if (listTl != null) {
            for (String str : listTl) {
                com.bytedance.msdk.j.j.r rVarJ = com.bytedance.msdk.m.xt.xt.j().j(str);
                if (rVarJ != null) {
                    try {
                        jSONObject.put(str, rVarJ.xt());
                    } catch (JSONException e) {
                        vl.j(e);
                    }
                }
            }
        }
        return jSONObject;
    }

    private boolean m() {
        long jXt = com.bytedance.msdk.ae.j.j().xt("max_expire_time", 0L);
        if (this.ae.get() && System.currentTimeMillis() > jXt) {
            com.bytedance.msdk.j.up.cw.xt("SdkSettingsHelper", "setting 缓存过期，再次发起请求...");
            this.ae.set(false);
            j();
        }
        return System.currentTimeMillis() > jXt;
    }

    private static List<String> tl() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(MediationConstant.ADN_PANGLE);
        arrayList.add(MediationConstant.ADN_GDT);
        arrayList.add(MediationConstant.ADN_ADMOB);
        arrayList.add(MediationConstant.ADN_UNITY);
        arrayList.add(MediationConstant.ADN_BAIDU);
        arrayList.add(MediationConstant.ADN_SIGMOB);
        arrayList.add(MediationConstant.ADN_MINTEGRAL);
        arrayList.add(MediationConstant.ADN_KS);
        arrayList.add(MediationConstant.ADN_KLEVIN);
        arrayList.add("xiaomi");
        return arrayList;
    }

    private static void up() {
        if (oq.i().la() || com.bytedance.msdk.core.xt.getContext() == null) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setPackage(rn.j());
            intent.setAction("com.bytedance.msdk.core.setting.SettingsReceiver");
            intent.putExtra("b_msg_id", 1);
            intent.putExtra("b_msg_process_name", s.xt(com.bytedance.msdk.core.xt.getContext()));
            com.bytedance.msdk.core.xt.getContext().sendBroadcast(intent, j.j);
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    public void cw(int i) {
        x.j();
        try {
            if (!m()) {
                com.bytedance.msdk.j.up.cw.xt("SdkSettingsHelper", "setting 缓存未过期，无需再次发起请求...");
            } else if (this.m.get()) {
                com.bytedance.msdk.j.up.cw.xt("SdkSettingsHelper", "setting 正在加载，无需再次发起请求...");
            } else {
                m.r(new RunnableC0241xt(null, i));
            }
        } catch (Throwable th) {
            com.bytedance.msdk.j.up.cw.j("SdkSettingsHelper", "load sdk settings error: ", th);
        }
    }

    public void xt(int i) {
        if (this.g.get()) {
            com.bytedance.msdk.j.up.cw.r("SdkSettingsHelper", "setting 正在尝试拉取配置中...");
            return;
        }
        com.bytedance.msdk.j.up.cw.r("SdkSettingsHelper", "setting 尝试拉取配置...");
        j();
        cw(i);
    }

    public static xt j(com.bytedance.msdk.core.ws.j jVar) {
        if (r == null) {
            synchronized (xt.class) {
                if (r == null) {
                    r = new xt(jVar);
                }
            }
        }
        return r;
    }

    private JSONObject xt(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ts", System.currentTimeMillis());
            jSONObject2.put("media_sdk_version", com.bytedance.msdk.xt.xt.xt());
            jSONObject2.put(PluginConstants.KEY_PLUGIN_VERSION, com.bytedance.msdk.xt.xt.r());
            jSONObject2.put("is_fusion", 1);
            jSONObject2.put("app_id", com.bytedance.msdk.core.j.qv().vl());
            jSONObject2.put("package_name", rn.j());
            jSONObject2.put("app_version", rn.cw());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("android_id", x.r());
            jSONObject3.put(Constants.KEY_IMEI, x.tj());
            jSONObject3.put(com.xiaomi.mipush.sdk.Constants.EXTRA_KEY_IMEI_MD5, f.j(x.tj()));
            jSONObject3.put("oaid", x.xt());
            jSONObject3.put("gaid", com.bytedance.msdk.tl.tl.j().xt());
            jSONObject3.put("applog_did", x.j());
            jSONObject3.put("publisher_did", com.bytedance.msdk.core.j.qv().w());
            jSONObject3.put(Constants.KEY_CONN_TYPE, x.up());
            jSONObject3.put("os", x.jy());
            jSONObject3.put(bt.y, x.ws());
            jSONObject3.put("vendor", x.i());
            jSONObject3.put("device_model", x.ae());
            jSONObject3.put("mcc", x.qv());
            jSONObject3.put(DispatchConstants.MNC, x.vl());
            jSONObject3.put("time_zone", x.w());
            jSONObject3.put("ip", x.f());
            jSONObject3.put("locale_language", x.oq());
            jSONObject3.put("total_space", x.av());
            jSONObject3.put("carrier_name", x.kt());
            jSONObject3.put(bt.J, x.tl());
            jSONObject3.put("pb", "");
            jSONObject3.put("boot", x.mi());
            jSONObject3.put("country_code", com.bytedance.msdk.core.xt.xt().tl());
            jSONObject3.put("total_mem", x.az());
            jSONObject3.put(bt.ac, x.ae());
            jSONObject3.put("language", x.g());
            jSONObject3.put("android_os_version_int", Build.VERSION.SDK_INT);
            jSONObject2.put(ConstantHelper.LOG_DE, jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("init_time", com.bytedance.msdk.core.j.qv().cw());
            jSONObject2.put("app", jSONObject4);
            jSONObject2.put("grouping_params", xt());
            JSONObject jSONObjectCw = cw();
            if (jSONObjectCw != null) {
                jSONObject2.put("user_defined_grouping_params", jSONObjectCw);
            }
            if (!com.bytedance.msdk.core.j.qv().ae()) {
                jSONObject2.put("etag", com.bytedance.msdk.core.xt.xt().oq());
            }
            if (com.bytedance.msdk.tl.m.j(this.cw) != null) {
                jSONObject2.put("latitude", r1.j);
                jSONObject2.put("longitude", r1.xt);
            }
            jSONObject2.put("adn_version_list", ae());
            com.bytedance.msdk.core.g.up.r().j(jSONObject2, jSONObject);
            com.bytedance.msdk.core.g.up.r().j(jSONObject2);
            List<String> listRn = com.bytedance.msdk.core.j.qv().rn();
            if (listRn != null && listRn.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = listRn.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject2.put("primerit_list", jSONArray);
            }
            if (!az.j()) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("err_type", 1);
                jSONObject5.put("err_msg", "applog so加载失败");
                jSONObject2.put("monitor_alarm", jSONObject5);
            }
        } catch (Exception e) {
            vl.j(e);
        }
        return jSONObject2;
    }

    public static JSONObject cw() {
        Map<String, String> mapJ;
        JSONObject jSONObject = new JSONObject();
        com.bytedance.msdk.api.r.m mVarL = com.bytedance.msdk.core.j.qv().l();
        if (mVarL != null && (mapJ = mVarL.j()) != null) {
            try {
                for (String str : mapJ.keySet()) {
                    jSONObject.put(str, mapJ.get(str));
                }
                return jSONObject;
            } catch (Exception e) {
                vl.j(e);
            }
        }
        return null;
    }

    public xt j() {
        com.bytedance.msdk.j.up.cw.r("SdkSettingsHelper", "setting resetRetryCount...");
        this.up.set(0);
        this.g.set(false);
        tl tlVar = this.tl;
        if (tlVar != null) {
            tlVar.removeCallbacksAndMessages(null);
        }
        return this;
    }

    private String cw(JSONObject jSONObject) {
        JSONObject jSONObjectJ = rn.j(jSONObject);
        if (jSONObjectJ != null) {
            return jSONObjectJ.toString();
        }
        return null;
    }

    public void j(int i) {
        try {
            if (this.m.get()) {
                this.oq = i;
                com.bytedance.msdk.j.up.cw.xt("SdkSettingsHelper", "setting 正在加载，无需再次发起请求...");
            } else {
                m.r(new RunnableC0241xt(null, i));
            }
        } catch (Throwable th) {
            com.bytedance.msdk.j.up.cw.j("SdkSettingsHelper", "load sdk settings error: ", th);
        }
    }

    private void j(up upVar, com.bytedance.msdk.api.j jVar, int i) throws Throwable {
        long j2;
        com.bytedance.msdk.ae.j.j().m("server_dist_host");
        j(upVar, jVar);
        com.bytedance.msdk.m.cw.up();
        com.bytedance.msdk.j.up.cw.r("SdkSettingsHelper", "setting 配置拉取失败，尝试再次拉取... mLoadingSuccess:" + this.ae.get() + " mRetryCount:" + (this.up.get() + 1));
        this.m.set(false);
        if (this.ae.get()) {
            this.g.set(false);
            this.tl.removeCallbacksAndMessages(null);
            return;
        }
        if (this.up.get() > 3) {
            com.bytedance.msdk.j.up.cw.r("SdkSettingsHelper", "setting 最多尝试四次拉取... ");
            return;
        }
        this.g.set(true);
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.arg1 = this.up.get();
        messageObtain.arg2 = i;
        int i2 = this.up.get();
        if (i2 < 3) {
            long j3 = 1;
            for (int i3 = 0; i3 <= i2; i3++) {
                j3 *= 3;
            }
            j2 = j3 * 1000;
        } else {
            j2 = 120000;
        }
        this.up.incrementAndGet();
        this.tl.removeCallbacksAndMessages(null);
        this.tl.sendMessageDelayed(messageObtain, j2);
        com.bytedance.msdk.j.up.cw.xt("SdkSettingsHelper", "setting 重试次数:" + (i2 + 1) + "  重试间隔：" + j2);
    }

    private Map<String, String> j(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            if (!TextUtils.isEmpty(str)) {
                map2.put(str.toLowerCase(), map.get(str));
            }
        }
        return map2;
    }

    private void j(final up upVar, final com.bytedance.msdk.api.j jVar) {
        m.cw(new Runnable() { // from class: com.bytedance.msdk.core.ws.xt.1
            @Override // java.lang.Runnable
            public void run() {
            }
        });
    }

    public void j(final up upVar) {
        int i = this.oq;
        if (i == 2 || i == 3) {
            this.oq = -1;
            j(i);
        }
        if (upVar != null) {
            final List<String> listRn = com.bytedance.msdk.core.j.qv().rn();
            m.cw(new Runnable() { // from class: com.bytedance.msdk.core.ws.xt.2
                @Override // java.lang.Runnable
                public void run() {
                    upVar.j(com.bytedance.msdk.core.xt.xt().j(listRn));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final boolean z, final up upVar, final int i) {
        final int[] iArr = {0};
        final int[] iArr2 = new int[1];
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, JSONObject> mapXt = com.bytedance.msdk.core.g.up.r().xt(i);
        final JSONObject jSONObject = mapXt.get("event_label_value_root");
        JSONObject jSONObject2 = mapXt.get("config_req_label_value_root");
        com.bytedance.sdk.component.g.xt.up upVarXt = com.bytedance.msdk.r.xt.j().xt().xt();
        upVarXt.j(com.bytedance.msdk.core.cw.j());
        String strTl = com.bytedance.msdk.core.j.qv().tl();
        if (!TextUtils.isEmpty(strTl)) {
            upVarXt.xt("X-Tt-Env", strTl);
            upVarXt.xt("x-use-ppe", "1");
        }
        upVarXt.xt("User-Agent", com.bytedance.msdk.xt.xt.j);
        try {
            JSONObject jSONObjectXt = xt(jSONObject2);
            final boolean z2 = !com.bytedance.msdk.core.xt.xt().r();
            if (z2) {
                upVarXt.xt("x-pglcypher", "4");
                upVarXt.j("application/octet-stream", rn.xt(jSONObjectXt.toString()));
            } else {
                upVarXt.cw(cw(jSONObjectXt));
            }
            upVarXt.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.msdk.core.ws.xt.3
                @Override // com.bytedance.sdk.component.g.j.j
                public void j(com.bytedance.sdk.component.g.xt.r rVar, final com.bytedance.sdk.component.g.xt xtVar) {
                    m.j(new Runnable() { // from class: com.bytedance.msdk.core.ws.xt.3.1
                        /* JADX WARN: Removed duplicated region for block: B:69:0x01e2  */
                        /* JADX WARN: Removed duplicated region for block: B:70:0x01e4  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public void run() {
                            int[] iArr3;
                            JSONObject jSONObject3;
                            JSONObject jSONObject4;
                            int iOptInt;
                            long jElapsedRealtime;
                            String strOptString;
                            String str;
                            String strXt;
                            JSONObject jSONObject5;
                            JSONObject jSONObject6;
                            JSONObject jSONObject7;
                            JSONObject jSONObject8;
                            AnonymousClass3 anonymousClass3;
                            JSONObject jSONObject9 = new JSONObject();
                            int[] iArr4 = {-1};
                            com.bytedance.sdk.component.g.xt xtVar2 = xtVar;
                            if (xtVar2 != null) {
                                iArr2[0] = xtVar2.j();
                                if (rn.j(xtVar)) {
                                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                    String strJ = rn.j(xtVar.oq());
                                    try {
                                        jSONObject9.put("decrypt_time", SystemClock.elapsedRealtime() - jElapsedRealtime2);
                                    } catch (JSONException unused) {
                                    }
                                    if (TextUtils.isEmpty(strJ)) {
                                        iArr3 = iArr4;
                                        jSONObject7 = jSONObject9;
                                        AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                                        iArr2[0] = 81015;
                                        xt.this.j(upVar, i, 81015, "response body is null", z2);
                                    } else {
                                        try {
                                            jSONObject8 = new JSONObject(strJ);
                                            anonymousClass3 = AnonymousClass3.this;
                                        } catch (Throwable th) {
                                            th = th;
                                            iArr3 = iArr4;
                                        }
                                        try {
                                            iArr3 = iArr4;
                                            jSONObject7 = jSONObject9;
                                            try {
                                                xt.this.j(iArr2, iArr, xtVar, jSONObject8, strJ, iArr4, upVar, jSONObject9, i, z2, jCurrentTimeMillis);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                AnonymousClass3 anonymousClass33 = AnonymousClass3.this;
                                                iArr2[0] = 81014;
                                                xt.this.j(upVar, i, 81014, th.getMessage(), z2);
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            iArr3 = iArr4;
                                            jSONObject7 = jSONObject9;
                                            AnonymousClass3 anonymousClass332 = AnonymousClass3.this;
                                            iArr2[0] = 81014;
                                            xt.this.j(upVar, i, 81014, th.getMessage(), z2);
                                            jSONObject3 = jSONObject7;
                                            AnonymousClass3 anonymousClass34 = AnonymousClass3.this;
                                            int i2 = iArr[0];
                                            int i3 = iArr2[0];
                                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                                            AnonymousClass3 anonymousClass35 = AnonymousClass3.this;
                                            r.j(i2, i3, jCurrentTimeMillis2 - jCurrentTimeMillis, z, i != 0, jSONObject, iArr3[0], jSONObject3);
                                        }
                                    }
                                    jSONObject3 = jSONObject7;
                                } else {
                                    iArr3 = iArr4;
                                    if (xtVar.r() != null) {
                                        try {
                                            jSONObject4 = new JSONObject(xtVar.r());
                                            iOptInt = jSONObject4.optInt("cypher", -1);
                                            jElapsedRealtime = SystemClock.elapsedRealtime();
                                        } catch (Throwable th4) {
                                            th = th4;
                                            jSONObject3 = jSONObject9;
                                        }
                                        if (iOptInt == 2) {
                                            strXt = rn.j(jSONObject4.optString("message"));
                                            try {
                                                try {
                                                    if (!TextUtils.isEmpty(strXt)) {
                                                        try {
                                                            jSONObject5 = new JSONObject(strXt);
                                                            str = strXt;
                                                            jSONObject6 = jSONObject5;
                                                        } catch (Throwable th5) {
                                                            com.bytedance.msdk.j.up.cw.j("SdkSettingsHelper", ">>>>> setting data error: " + th5.toString());
                                                            str = strXt;
                                                            jSONObject6 = jSONObject4;
                                                        }
                                                        jSONObject9.put("decrypt_time", SystemClock.elapsedRealtime() - jElapsedRealtime);
                                                        AnonymousClass3 anonymousClass36 = AnonymousClass3.this;
                                                        jSONObject3 = jSONObject9;
                                                        xt.this.j(iArr2, iArr, xtVar, jSONObject6, str, iArr3, upVar, jSONObject9, i, z2, jCurrentTimeMillis);
                                                    }
                                                    xt.this.j(iArr2, iArr, xtVar, jSONObject6, str, iArr3, upVar, jSONObject9, i, z2, jCurrentTimeMillis);
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    AnonymousClass3 anonymousClass37 = AnonymousClass3.this;
                                                    iArr2[0] = 81006;
                                                    xt.this.j(upVar, i, 81006, th.getMessage(), z2);
                                                }
                                                jSONObject9.put("decrypt_time", SystemClock.elapsedRealtime() - jElapsedRealtime);
                                                AnonymousClass3 anonymousClass362 = AnonymousClass3.this;
                                                jSONObject3 = jSONObject9;
                                            } catch (Throwable th7) {
                                                th = th7;
                                                jSONObject3 = jSONObject9;
                                            }
                                            str = strXt;
                                            jSONObject6 = jSONObject4;
                                        } else {
                                            if (iOptInt == 1) {
                                                strXt = com.bytedance.msdk.tl.j.xt(jSONObject4.optString("message"), com.bytedance.msdk.tl.xt.j());
                                                if (!TextUtils.isEmpty(strXt)) {
                                                    try {
                                                        com.bytedance.msdk.j.up.cw.j("SdkSettingsHelper", "setting data : " + strXt.toString());
                                                        jSONObject5 = new JSONObject(strXt);
                                                        str = strXt;
                                                        jSONObject6 = jSONObject5;
                                                    } catch (Throwable th8) {
                                                        com.bytedance.msdk.j.up.cw.j("SdkSettingsHelper", "setting data error: ", th8);
                                                        str = strXt;
                                                        jSONObject6 = jSONObject4;
                                                    }
                                                    jSONObject9.put("decrypt_time", SystemClock.elapsedRealtime() - jElapsedRealtime);
                                                    AnonymousClass3 anonymousClass3622 = AnonymousClass3.this;
                                                    jSONObject3 = jSONObject9;
                                                    xt.this.j(iArr2, iArr, xtVar, jSONObject6, str, iArr3, upVar, jSONObject9, i, z2, jCurrentTimeMillis);
                                                }
                                                str = strXt;
                                                jSONObject6 = jSONObject4;
                                                jSONObject9.put("decrypt_time", SystemClock.elapsedRealtime() - jElapsedRealtime);
                                                AnonymousClass3 anonymousClass36222 = AnonymousClass3.this;
                                                jSONObject3 = jSONObject9;
                                                xt.this.j(iArr2, iArr, xtVar, jSONObject6, str, iArr3, upVar, jSONObject9, i, z2, jCurrentTimeMillis);
                                            } else {
                                                if (iOptInt == 0) {
                                                    strOptString = jSONObject4.optString("message");
                                                    jSONObject4 = new JSONObject(strOptString);
                                                } else {
                                                    strOptString = null;
                                                }
                                                str = strOptString;
                                                jSONObject6 = jSONObject4;
                                                jSONObject9.put("decrypt_time", SystemClock.elapsedRealtime() - jElapsedRealtime);
                                                AnonymousClass3 anonymousClass362222 = AnonymousClass3.this;
                                                jSONObject3 = jSONObject9;
                                                xt.this.j(iArr2, iArr, xtVar, jSONObject6, str, iArr3, upVar, jSONObject9, i, z2, jCurrentTimeMillis);
                                            }
                                            AnonymousClass3 anonymousClass372 = AnonymousClass3.this;
                                            iArr2[0] = 81006;
                                            xt.this.j(upVar, i, 81006, th.getMessage(), z2);
                                        }
                                    } else {
                                        jSONObject3 = jSONObject9;
                                        AnonymousClass3 anonymousClass38 = AnonymousClass3.this;
                                        iArr2[0] = 81013;
                                        xt.this.j(upVar, i, 81013, "response body is null", z2);
                                    }
                                }
                            } else {
                                iArr3 = iArr4;
                                jSONObject3 = jSONObject9;
                                AnonymousClass3 anonymousClass39 = AnonymousClass3.this;
                                iArr2[0] = 81007;
                                xt.this.j(upVar, i, 81007, "response is null", z2);
                            }
                            AnonymousClass3 anonymousClass342 = AnonymousClass3.this;
                            int i22 = iArr[0];
                            int i32 = iArr2[0];
                            long jCurrentTimeMillis22 = System.currentTimeMillis();
                            AnonymousClass3 anonymousClass352 = AnonymousClass3.this;
                            r.j(i22, i32, jCurrentTimeMillis22 - jCurrentTimeMillis, z, i != 0, jSONObject, iArr3[0], jSONObject3);
                        }
                    });
                }

                @Override // com.bytedance.sdk.component.g.j.j
                public void j(com.bytedance.sdk.component.g.xt.r rVar, final IOException iOException) {
                    m.j(new Runnable() { // from class: com.bytedance.msdk.core.ws.xt.3.2
                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.msdk.j.up.cw.r("SdkSettingsHelper", "----网络错误，服务器无响应，稍后会尝试重新拉取配置----，setting request failed..." + iOException.getMessage());
                            xt.this.m.set(false);
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            iArr[0] = 0;
                            iArr2[0] = -2;
                            xt.this.j(upVar, i, -2, "request fail：" + iOException.getMessage(), z2);
                            AnonymousClass3 anonymousClass32 = AnonymousClass3.this;
                            int i2 = iArr[0];
                            int i3 = iArr2[0];
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            AnonymousClass3 anonymousClass33 = AnonymousClass3.this;
                            r.j(i2, i3, jCurrentTimeMillis2 - jCurrentTimeMillis, z, i == 0, jSONObject, -1L, null);
                        }
                    });
                }
            });
        } catch (UnsatisfiedLinkError e) {
            vl.j(e);
            com.bytedance.msdk.core.qv.j.j().j(81017, "GM接口请求异常");
        }
    }

    public static JSONObject xt() {
        String strXt;
        JSONObject jSONObject = new JSONObject();
        com.bytedance.msdk.api.r.m mVarL = com.bytedance.msdk.core.j.qv().l();
        if (mVarL != null) {
            try {
                strXt = mVarL.xt();
            } catch (JSONException e) {
                vl.j(e);
            }
        } else {
            strXt = "";
        }
        jSONObject.put("user_id", strXt);
        jSONObject.put("channel", mVarL != null ? mVarL.cw() : "");
        jSONObject.put("sub_channel", mVarL != null ? mVarL.r() : "");
        jSONObject.put("age", mVarL != null ? mVarL.up() : 0);
        jSONObject.put("gender", mVarL != null ? mVarL.m() : "");
        jSONObject.put("user_value_group", mVarL != null ? mVarL.ae() : "");
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int[] iArr, int[] iArr2, com.bytedance.sdk.component.g.xt xtVar, JSONObject jSONObject, String str, int[] iArr3, up upVar, JSONObject jSONObject2, int i, boolean z, long j2) throws Throwable {
        String str2;
        String str3;
        String str4;
        long jCurrentTimeMillis = System.currentTimeMillis() - j2;
        Map<String, String> mapJ = j(xtVar.cw());
        if (mapJ != null) {
            str3 = mapJ.get("active-control");
            str4 = mapJ.get("ts");
            str2 = mapJ.get("pst");
        } else {
            str2 = null;
            str3 = null;
            str4 = null;
        }
        String strJ = f.j(str + str3 + str4);
        if (!TextUtils.isEmpty(strJ) && strJ.equalsIgnoreCase(str2)) {
            com.bytedance.msdk.core.xt.xt().r(str3);
        }
        j(jSONObject);
        int iOptInt = jSONObject.optInt("state_code", -80000);
        String strOptString = jSONObject.optString("message");
        if (iOptInt == 20000) {
            iArr[0] = 20000;
        }
        if (iOptInt == 30004) {
            iArr[0] = 30004;
            this.m.set(false);
            this.g.set(false);
            this.tl.removeCallbacksAndMessages(null);
            this.xt.j(jSONObject);
            j(upVar);
            com.bytedance.msdk.m.cw.r();
            j(z, jCurrentTimeMillis);
            return;
        }
        if (iOptInt == 20000 && !TextUtils.isEmpty(jSONObject.toString())) {
            iArr2[0] = 1;
            iArr[0] = 20000;
            String strR = xtVar.r();
            if (strR != null) {
                iArr3[0] = strR.length();
            }
            this.g.set(false);
            this.tl.removeCallbacksAndMessages(null);
            this.ae.set(true);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.xt.j(jSONObject, false);
            jSONObject2.put("parse_save_time", SystemClock.elapsedRealtime() - jElapsedRealtime);
            this.m.set(false);
            j(upVar);
            com.bytedance.msdk.m.cw.r();
            if (com.bytedance.msdk.core.j.qv().jy()) {
                up();
            }
            j(z, jCurrentTimeMillis);
            return;
        }
        if (iOptInt != -80000) {
            iArr[0] = iOptInt;
        }
        if (TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(jSONObject.optString("msg"))) {
            strOptString = jSONObject.optString("msg");
        }
        j(upVar, i, iArr[0], strOptString, z);
    }

    private void j(boolean z, long j2) {
        l.j(z ? "v4Enc_config" : "v2Enc_config", true, j2, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(up upVar, int i, int i2, String str, boolean z) {
        if (z) {
            try {
                com.bytedance.msdk.core.xt.xt().xt(true);
            } catch (Throwable th) {
                vl.j(th);
                return;
            }
        }
        l.j(z ? "v4Enc_config" : "v2Enc_config", false, 0L, "code = " + i2 + "，msg = " + str);
        com.bytedance.msdk.j.up.cw.r("SdkSettingsHelper", "----拉取配置失败: " + i2 + " msg = " + str);
        j(upVar, new com.bytedance.msdk.api.j(i2, str), i);
        if (com.bytedance.msdk.core.xt.xt().l()) {
            return;
        }
        com.bytedance.msdk.core.qv.j.j().j(i2, "聚合config请求失败 code = " + i2 + " msg = " + str);
    }

    public static String j(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        try {
            try {
                th.printStackTrace(printWriter);
                String string = stringWriter.toString();
                try {
                    stringWriter.close();
                } catch (IOException unused) {
                }
                printWriter.close();
                return string;
            } catch (IOException unused2) {
                printWriter.close();
                return null;
            }
        } catch (Exception unused3) {
            stringWriter.close();
            printWriter.close();
            return null;
        } catch (Throwable th2) {
            try {
                stringWriter.close();
            } catch (IOException unused4) {
            }
            printWriter.close();
            throw th2;
        }
    }

    private void j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.optBoolean("remote_log_enabled")) {
                com.bytedance.msdk.j.up.cw.j();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.msdk.j.up.tl.j
    public void j(Message message) {
        if (message.what != 1) {
            return;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        if (i == 3) {
            this.g.set(false);
        }
        com.bytedance.msdk.j.up.cw.r("SdkSettingsHelper", "setting 发起尝试拉取配置请求... mLoadingSuccess:" + this.ae.get() + "tryCount:" + (i + 1));
        try {
            if (this.ae.get()) {
                return;
            }
            cw(i2);
        } catch (Throwable unused) {
        }
    }
}
