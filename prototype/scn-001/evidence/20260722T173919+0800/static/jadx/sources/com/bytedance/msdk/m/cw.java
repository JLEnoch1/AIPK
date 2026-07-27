package com.bytedance.msdk.m;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.bytedance.msdk.core.xt;
import com.bytedance.msdk.j.up.m;
import com.bytedance.msdk.tl.mi;
import com.bytedance.msdk.tl.rn;
import com.bytedance.msdk.tl.s;
import com.bytedance.msdk.tl.tl;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.j;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.netease.nimlib.sdk.SDKOptions;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private static long ae = 0;
    private static boolean cw = false;
    private static long m;
    private static long xt;
    private static AtomicBoolean r = new AtomicBoolean(false);
    static Runnable j = new Runnable() { // from class: com.bytedance.msdk.m.cw.2
        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.msdk.j.up.cw.j("TMe", "--==-- queueSize: " + ((ThreadPoolExecutor) m.m()).getQueue().size());
            m.j(cw.j, PushUIConfig.dismissTime);
        }
    };
    private static final ComponentCallbacks up = new ComponentCallbacks() { // from class: com.bytedance.msdk.m.cw.3
        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(@NonNull Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            com.bytedance.msdk.core.up.j.j.j().xt();
        }
    };

    private static class j extends BroadcastReceiver {
        private j() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || oq.i().la()) {
                return;
            }
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- event multi receiver");
            if (intent.getIntExtra("b_msg_id", -1) == 1) {
                try {
                    if (s.j(context)) {
                        com.bytedance.msdk.up.cw.cw();
                    } else {
                        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- event multi receiver not in main proc");
                    }
                } catch (Throwable th) {
                    vl.j(th);
                }
            }
        }
    }

    interface xt {
        public static final String j = rn.j() + ".openadsdk.permission.TT_PANGOLIN";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void av() {
        if (com.bytedance.msdk.core.xt.getContext() != null) {
            try {
                Intent intent = new Intent();
                intent.setPackage(rn.j());
                intent.setAction("com.bytedance.msdk.sdkinit.EventMultiFlushReceiver");
                intent.putExtra("b_msg_id", 1);
                com.bytedance.msdk.core.xt.getContext().sendBroadcast(intent, xt.j);
            } catch (Throwable th) {
                vl.j(th);
            }
        }
    }

    private static void az() {
        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "AppStateListener开始注册");
        com.bytedance.sdk.openadsdk.core.rn.j jVarR = oq.i().r();
        if (jVarR != null) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "AppStateListener注册成功");
            jVarR.j(new j.xt() { // from class: com.bytedance.msdk.m.cw.4
                @Override // com.bytedance.sdk.openadsdk.core.rn.j.xt
                public void j() {
                    if (oq.i().la()) {
                        return;
                    }
                    com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- AppStateListener on foreground");
                    long unused = cw.m = SystemClock.elapsedRealtime();
                    com.bytedance.msdk.core.xt.j.cw();
                }

                @Override // com.bytedance.sdk.openadsdk.core.rn.j.xt
                public void xt() {
                    if (oq.i().la()) {
                        return;
                    }
                    com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- AppStateListener on background");
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    long j2 = jElapsedRealtime - cw.m;
                    com.bytedance.msdk.up.m.xt(j2);
                    com.bytedance.msdk.core.j.qv().xt(j2);
                    com.bytedance.msdk.up.xt.xt.j = true;
                    if (jElapsedRealtime - cw.ae < SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL) {
                        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "badkground too frequently ms: " + (jElapsedRealtime - cw.ae));
                    } else if (com.bytedance.msdk.up.cw.xt()) {
                        long unused = cw.ae = jElapsedRealtime;
                        if (s.j(com.bytedance.msdk.core.xt.getContext())) {
                            com.bytedance.msdk.up.cw.cw();
                        } else {
                            cw.av();
                        }
                    }
                }
            });
        }
        if (com.bytedance.msdk.core.j.qv().jy()) {
            try {
                com.bytedance.msdk.core.xt.getContext().registerReceiver(new j(), new IntentFilter("com.bytedance.msdk.sdkinit.EventMultiFlushReceiver"), xt.j, null);
            } catch (Throwable th) {
                vl.j(th);
            }
        }
    }

    private static void cw(Context context) {
        com.bytedance.msdk.up.cw.j(context);
        com.bytedance.msdk.up.cw.j();
    }

    private static void i() {
        try {
            com.bytedance.msdk.core.xt.xt().j(true);
        } catch (Throwable th) {
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "InitHelper-->initSetting->loadData Exception=" + th.toString());
        }
    }

    private static void jy() {
        com.bytedance.msdk.api.r.j.g.j jVarHh;
        if (!cw || (jVarHh = com.bytedance.msdk.core.j.qv().hh()) == null) {
            return;
        }
        jVarHh.j();
        com.bytedance.msdk.core.j.qv().j((com.bytedance.msdk.api.r.j.g.j) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void kt() {
        if (com.bytedance.msdk.core.xt.xt().la()) {
            Map<String, String> mapGq = com.bytedance.msdk.core.xt.xt().gq();
            com.bytedance.msdk.up.m.j((com.bytedance.msdk.xt.cw) null, (com.bytedance.msdk.api.j.xt) null, mi.j(), 1);
            com.bytedance.msdk.up.m.j(mi.j(mapGq));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void mi() {
        if (com.bytedance.msdk.core.xt.xt().l()) {
            kt();
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.bytedance.msdk.m.cw.5
                @Override // java.lang.Runnable
                public void run() {
                    cw.kt();
                }
            }, 2000L);
        }
    }

    public static void r() {
        Context context;
        if (r.get()) {
            return;
        }
        com.bytedance.msdk.j.up.cw.xt("TNCManager_GroMore", "初始化TNC initTTAdNetTNC：supportTNC：" + com.bytedance.msdk.core.xt.xt().h());
        if (com.bytedance.msdk.core.xt.xt().h() && (context = com.bytedance.msdk.core.xt.getContext()) != null) {
            try {
                com.bytedance.msdk.r.xt.j().xt().j(context, true, new com.bytedance.msdk.r.j(context));
            } catch (Exception unused) {
            }
            r.set(true);
        }
    }

    public static void up() {
        com.bytedance.msdk.core.xt.xt().xt(1);
        if (!r.get()) {
            r();
        }
        Context context = com.bytedance.msdk.core.xt.getContext();
        if (context == null) {
            return;
        }
        try {
            com.bytedance.msdk.j.up.cw.xt("TNCManager_GroMore", "尝试刷新TNC tryRefreshTNCConfig");
            com.bytedance.msdk.r.xt.j().xt().j(context, false);
        } catch (Exception unused) {
        }
    }

    private static void w() {
        com.bytedance.msdk.core.ws.xt.j(com.bytedance.msdk.core.xt.xt()).j(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ws() {
        Application applicationJ = xt.j.j();
        if (applicationJ == null) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "lowMemoryListener注册失败, app = null");
            return;
        }
        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "lowMemoryListener注册成功");
        ComponentCallbacks componentCallbacks = up;
        applicationJ.unregisterComponentCallbacks(componentCallbacks);
        applicationJ.registerComponentCallbacks(componentCallbacks);
    }

    public static boolean xt() {
        return cw;
    }

    public static String cw() {
        try {
            com.bytedance.msdk.j.j.r rVarJ = com.bytedance.msdk.m.xt.xt.j().j(MediationConstant.ADN_PANGLE);
            return rVarJ != null ? rVarJ.cw() : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public static long j() {
        return xt;
    }

    private static void xt(final Context context) {
        com.bytedance.msdk.j.up.cw.r("TTMediationSDK_SDK_Init", "msdk_init v1.............");
        j(true);
        xt = SystemClock.elapsedRealtime();
        az();
        r.j(context.getApplicationContext());
        tl.j().cw();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pre_time", jElapsedRealtime - xt);
        } catch (Throwable unused) {
        }
        i();
        try {
            jSONObject.put("cfg_time", SystemClock.elapsedRealtime() - jElapsedRealtime);
        } catch (Throwable unused2) {
        }
        cw(context);
        com.bytedance.msdk.core.xt.xt().j(true, jSONObject, new com.bytedance.msdk.core.m.xt() { // from class: com.bytedance.msdk.m.cw.1
            @Override // com.bytedance.msdk.core.m.xt
            public void j() {
                com.bytedance.msdk.core.xt.xt().j((com.bytedance.msdk.core.m.xt) null);
                m.r(new Runnable() { // from class: com.bytedance.msdk.m.cw.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.msdk.up.cw.xt(com.bytedance.msdk.core.xt.getContext());
                        cw.xt(context, cw.xt);
                        cw.ws();
                    }
                });
                cw.mi();
            }
        });
        w();
    }

    private static void j(boolean z) {
        cw = z;
        jy();
    }

    public static void j(@NonNull com.bytedance.msdk.api.r.j jVar, Context context) {
        j(context);
        j(jVar);
        xt(context);
    }

    @SuppressLint({"WrongConstant"})
    private static void j(com.bytedance.msdk.api.r.j jVar) {
        com.bytedance.msdk.core.j.qv().j(jVar.az());
        com.bytedance.msdk.core.j.qv().j(System.currentTimeMillis());
        com.bytedance.msdk.core.j.qv().cw(jVar.j());
        com.bytedance.msdk.core.j.qv().m(jVar.xt());
        com.bytedance.msdk.core.j.qv().cw(jVar.av());
        com.bytedance.msdk.core.j.qv().up(jVar.m().cw());
        com.bytedance.msdk.core.j.qv().m(jVar.m().r());
        com.bytedance.msdk.core.j.qv().j(jVar.m().xt());
        com.bytedance.msdk.core.j.qv().j(jVar.m().up());
        com.bytedance.msdk.core.j.qv().j(jVar.m().m());
        com.bytedance.msdk.core.j.qv().r(jVar.m().j());
        com.bytedance.msdk.core.j.qv().r(jVar.r());
        com.bytedance.msdk.core.j.qv().xt(jVar.up());
        com.bytedance.msdk.core.j.qv().up(jVar.m().ae());
        com.bytedance.msdk.core.j.qv().j(jVar.m().tl());
        com.bytedance.msdk.core.j.qv().j(jVar.g(), true);
        com.bytedance.msdk.core.j.qv().ae(jVar.m().g());
        com.bytedance.msdk.core.j.qv().xt(jVar.oq());
        com.bytedance.msdk.core.j.qv().cw(jVar.ws());
        com.bytedance.msdk.core.j.qv().ae(jVar.qv());
        com.bytedance.msdk.core.j.qv().tl(jVar.vl());
        com.bytedance.msdk.core.j.qv().j(jVar.jy());
        com.bytedance.msdk.core.j.qv().g(jVar.ae().xt());
        com.bytedance.msdk.core.j.qv().tl(jVar.ae().j());
        com.bytedance.msdk.core.j.qv().oq(jVar.ae().cw());
        com.bytedance.msdk.core.j.qv().qv(jVar.ae().r());
        if (jVar.ws() != null) {
            try {
                com.bytedance.msdk.core.j.qv().j((List<String>) jVar.ws().get(MediationConstant.GM_EXTRA_KEY_PRIME_RIT_LIST));
            } catch (Throwable unused) {
            }
        }
        if (jVar.tl() != null) {
            com.bytedance.msdk.core.j.qv().xt(jVar.tl().j());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(Context context, long j2) {
        if (!r.j()) {
            com.bytedance.msdk.j.up.cw.j("TMe", "-----==---- 延时上报sdk_init");
            r.j(j2);
        } else {
            com.bytedance.msdk.j.up.cw.j("TMe", "-----==---- 正常上报sdk_init");
            r.xt(j2);
        }
    }

    public static void j(SparseArray<Object> sparseArray) {
        for (com.bytedance.msdk.j.j.r rVar : com.bytedance.msdk.m.xt.xt.j().cw()) {
            if (rVar != null) {
                try {
                    rVar.j(com.bytedance.msdk.core.j.qv().p(), sparseArray);
                } catch (Throwable th) {
                    vl.j(th);
                }
            }
        }
    }

    public static void j(Context context) {
        if (context != null) {
            com.bytedance.msdk.core.xt.j(context);
        }
    }
}
