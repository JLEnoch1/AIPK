package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.core.content.FileProvider;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bykv.vk.component.ttvideo.log.VideoEventEngineUploader;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.bytedance.dutexplorer.tmapcloak;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.qq.e.comm.managers.status.SDKStatus;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.o95;
import java.io.Serializable;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import kotlin.Result;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class cw implements Function<SparseArray<Object>, Object> {
    private static int j;
    private static AtomicBoolean m;
    private static Boolean xt;
    private final la cw = new la();
    private volatile boolean r = false;
    private AtomicBoolean up = new AtomicBoolean(false);

    public cw(Bundle bundle) {
        if (bundle == null || !bundle.containsKey(PluginConstants.KEY_PL_UPDATE_EVENT_LISTENER)) {
            return;
        }
        Serializable serializable = bundle.getSerializable(PluginConstants.KEY_PL_UPDATE_EVENT_LISTENER);
        if (serializable instanceof Function) {
            com.bytedance.sdk.openadsdk.core.s.j.xt.j().j((Function<SparseArray<Object>, Object>) serializable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String ae() {
        try {
            Class.forName("com.unity3d.player.UnityPlayer");
            try {
                Class.forName("com.bytedance.android.NativeAdManager");
                return MediationConstant.ADN_UNITY;
            } catch (Throwable unused) {
                return "unity_pure";
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean m() {
        if (xt == null) {
            try {
                Result.a aVar = Result.Companion;
                xt = Boolean.TRUE;
            } catch (Throwable unused) {
                xt = Boolean.FALSE;
            }
        }
        return xt.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int up() {
        if (j == 0) {
            try {
                try {
                    int i = FileProvider.f1411a;
                    j = 1;
                } catch (Throwable unused) {
                    j = -1;
                }
            } catch (Throwable unused2) {
                int i2 = FileProvider.f1411a;
                j = 2;
            }
        }
        return j;
    }

    public la xt() {
        return this.cw;
    }

    private void xt(@ForbidWrapParam PluginValueSet pluginValueSet) {
        try {
            Boolean bool = (Boolean) pluginValueSet.objectValue(14, Boolean.class);
            if (bool != null) {
                h.j = bool.booleanValue();
            }
        } catch (Exception unused) {
        }
    }

    private static void j(com.bytedance.sdk.openadsdk.i.cw.cw.j jVar, boolean z) {
        if (j(jVar)) {
            com.bytedance.sdk.openadsdk.tools.xt.cw(1, z ? "1" : "0");
            j(jVar.qv());
            com.bytedance.sdk.openadsdk.tools.xt.xt(2, jVar.j());
            try {
                Thread.currentThread().getContextClassLoader().loadClass("com.bytedance.sdk.openadsdk.core.GlobalInfo");
                com.bytedance.sdk.openadsdk.tools.xt.cw(2, "0");
            } catch (Exception unused) {
                com.bytedance.sdk.openadsdk.tools.xt.cw(2, "1");
            }
            com.bytedance.sdk.openadsdk.tools.xt.xt(0, h.cw);
        }
    }

    private void xt(@ForbidWrapParam com.bytedance.sdk.openadsdk.i.cw.cw.j jVar, @ForbidWrapParam PluginValueSet pluginValueSet) {
        if (jVar == null) {
            return;
        }
        String strXt = jVar.xt();
        if (strXt == null || strXt.isEmpty()) {
            strXt = com.bytedance.sdk.openadsdk.core.tl.j.xt(v.getContext());
        }
        oq.i().j((Function<SparseArray<Object>, Object>) pluginValueSet.objectValue(16, Function.class));
        oq.i().r(strXt);
        oq.i().cw(jVar.j());
        oq.i().cw(jVar.cw());
        oq.i().up(jVar.r());
        oq.i().m(jVar.up());
        oq.i().xt(jVar.m());
        oq.i().up(jVar.ws());
        oq.i().r(jVar.ae());
        oq.i().j(jVar.g());
        oq.i().ae(jVar.av());
        oq.i().j(jVar.qv());
        if (h.xt >= 5500) {
            oq.i().r(jVar.jy());
            oq.i().j(jVar.vl());
        } else {
            oq.i().r(pluginValueSet.intValue(7));
            oq.i().j(pluginValueSet.intValue(8));
        }
        if (j(jVar)) {
            com.bytedance.sdk.component.utils.vl.xt();
            com.bytedance.sdk.openadsdk.tools.xt.xt();
            com.ss.android.socialbase.downloader.m.j.j(2);
        }
    }

    private static void j(com.bytedance.sdk.openadsdk.i.cw.cw.r rVar) {
        String str;
        if (rVar == null || rVar.jy()) {
            rVar = oq.j;
        }
        com.bytedance.sdk.openadsdk.tools.xt.cw(19, rVar.jy() ? "1" : "0");
        com.bytedance.sdk.openadsdk.tools.xt.cw(7, String.valueOf(rVar.j() ? 1 : 0));
        com.bytedance.sdk.openadsdk.i.cw.cw.cw cwVarG = rVar.g();
        String strTrim = "";
        if (cwVarG != null) {
            str = cwVarG.j() + Constants.ACCEPT_TIME_SEPARATOR_SP + cwVarG.xt();
        } else {
            str = "";
        }
        com.bytedance.sdk.openadsdk.tools.xt.cw(8, str);
        com.bytedance.sdk.openadsdk.tools.xt.cw(9, String.valueOf(rVar.cw() ? 1 : 0));
        String strOq = rVar.oq();
        com.bytedance.sdk.openadsdk.tools.xt.cw(10, strOq != null ? strOq.trim() : "");
        com.bytedance.sdk.openadsdk.tools.xt.cw(11, String.valueOf(rVar.r() ? 1 : 0));
        com.bytedance.sdk.openadsdk.tools.xt.cw(12, String.valueOf(rVar.up() ? 1 : 0));
        com.bytedance.sdk.openadsdk.tools.xt.cw(17, String.valueOf(rVar.xt() ? 1 : 0));
        if (h.xt >= 4600) {
            com.bytedance.sdk.openadsdk.tools.xt.cw(22, String.valueOf(rVar.m() ? 1 : 0));
        }
        if (h.xt >= 7000) {
            com.bytedance.sdk.openadsdk.tools.xt.cw(24, String.valueOf(rVar.tl() ? 1 : 0));
        }
        String strQv = rVar.qv();
        com.bytedance.sdk.openadsdk.tools.xt.cw(18, strQv != null ? strQv.trim() : "");
        try {
            if (rVar.vl() != null) {
                strTrim = rVar.vl().trim();
            }
            com.bytedance.sdk.openadsdk.tools.xt.cw(13, strTrim);
        } catch (Exception unused) {
            com.bytedance.sdk.component.utils.vl.cw("Get oaid from controller failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(@ForbidWrapParam final Context context, final long j2, final long j3, final long j4, final ch chVar, final boolean z, final com.bytedance.sdk.openadsdk.i.cw.cw.j jVar, final String str, final int i, @ForbidWrapParam final PluginValueSet pluginValueSet, @ForbidWrapParam final com.bytedance.sdk.openadsdk.core.p.ae aeVar) {
        tj.cw();
        if (v.xt().ry()) {
            com.bytedance.sdk.openadsdk.core.kt.ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.cw.6
                @Override // com.bytedance.sdk.openadsdk.vl.j.j
                public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                    boolean zTj = oq.i().tj();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", j2);
                    jSONObject.put("is_async", z);
                    jSONObject.put("is_multi_process", jVar.oq());
                    jSONObject.put("is_debug", cw.j(jVar));
                    jSONObject.put("is_activate_init", zTj);
                    jSONObject.put("is_plugin", h.j());
                    jSONObject.put("has_kotlin", cw.m());
                    jSONObject.put("use_mediation", jVar.av());
                    jSONObject.put("is_androidx", cw.up());
                    jSONObject.put("host_abi", com.bytedance.sdk.openadsdk.core.s.xt.xt.j());
                    jSONObject.put("minSdkVersion", com.bytedance.sdk.openadsdk.core.rn.uf.r(context));
                    jSONObject.put("targetSdkVersion", com.bytedance.sdk.openadsdk.core.rn.uf.cw(context));
                    jSONObject.put("ttvideo_plugin_config", true);
                    jSONObject.put("ttvideo_can_use", h.r());
                    jSONObject.put("is_keva_init_success", com.bytedance.sdk.openadsdk.core.rn.h.xt());
                    jSONObject.put(CrashHianalyticsData.THREAD_NAME, str);
                    jSONObject.put("thread_priority", i);
                    jSONObject.put("is_boost", com.bytedance.sdk.openadsdk.core.r.j.r());
                    jSONObject.put("opt_config", String.valueOf(aeVar));
                    oq.i().xt(false);
                    Object objObjectValue = pluginValueSet.objectValue(9, Object.class);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("main_cost", j2);
                    jSONObject2.put("callback_cost", j3);
                    jSONObject2.put("total_cost", j4);
                    if (objObjectValue != null) {
                        jSONObject2.put("plugin", objObjectValue);
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    chVar.j(jSONObject3, 20L);
                    jSONObject2.put("init", jSONObject3);
                    jSONObject.put("cost", jSONObject2);
                    if (!jVar.av()) {
                        try {
                            Object objInvoke = Class.forName("com.baidu.mobads.sdk.api.AdSettings").getMethod("getSDKVersion", new Class[0]).invoke(null, new Object[0]);
                            if (objInvoke instanceof String) {
                                jSONObject.put("baidu_version", objInvoke);
                            }
                        } catch (Throwable unused) {
                        }
                        try {
                            Object objInvoke2 = SDKStatus.class.getMethod("getIntegrationSDKVersion", new Class[0]).invoke(null, new Object[0]);
                            if (objInvoke2 instanceof String) {
                                jSONObject.put("gdt_version", objInvoke2);
                            }
                        } catch (Throwable unused2) {
                        }
                        try {
                            Object objInvoke3 = Class.forName(AMPSConstants.CHANNEL_SDK_KS_CLASSNAME).getMethod("getSDKVersion", new Class[0]).invoke(null, new Object[0]);
                            if (objInvoke3 instanceof String) {
                                jSONObject.put("ks_version", objInvoke3);
                            }
                        } catch (Throwable unused3) {
                        }
                    }
                    Object objAe = cw.this.ae();
                    if (objAe != null) {
                        jSONObject.put("develop_type", objAe);
                    }
                    com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarXt = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("pangle_sdk_init").xt(jSONObject.toString());
                    StringBuilder sb = new StringBuilder();
                    sb.append(j3);
                    return xtVarXt.up(sb.toString());
                }
            }, "pangle_sdk_init");
        }
    }

    public static boolean j(com.bytedance.sdk.openadsdk.i.cw.cw.j jVar) {
        AtomicBoolean atomicBoolean = m;
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        boolean z = jVar.tl() && com.bytedance.sdk.openadsdk.core.rn.tl.j();
        m = new AtomicBoolean(z);
        return z;
    }

    public boolean j() {
        return this.r;
    }

    public void j(final Context context, @ForbidWrapParam final PluginValueSet pluginValueSet, @ForbidWrapParam final com.bytedance.sdk.openadsdk.core.wq.cw cwVar) {
        com.bytedance.sdk.openadsdk.core.wq.cw cwVar2;
        SparseArray<Object> sparseArray;
        long jElapsedRealtime;
        String name;
        int priority;
        try {
            if (pluginValueSet != null) {
                try {
                    sparseArray = pluginValueSet.sparseArray();
                } catch (Throwable th) {
                    th = th;
                    cwVar2 = cwVar;
                }
            } else {
                sparseArray = new SparseArray<>();
            }
            final com.bytedance.sdk.openadsdk.i.cw.cw.j jVar = new com.bytedance.sdk.openadsdk.i.cw.cw.j(sparseArray);
            v.j(context);
            try {
                jElapsedRealtime = pluginValueSet.longValue(1, SystemClock.elapsedRealtime());
            } catch (Exception unused) {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            if (jElapsedRealtime == 0) {
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            final long j2 = jElapsedRealtime;
            final ch chVarJ = ch.j("duration");
            Thread threadCurrentThread = Thread.currentThread();
            try {
                name = pluginValueSet.stringValue(2, threadCurrentThread.getName());
            } catch (Exception unused2) {
                name = threadCurrentThread.getName();
            }
            final String str = name;
            try {
                priority = pluginValueSet.intValue(3, threadCurrentThread.getPriority());
            } catch (Exception unused3) {
                priority = threadCurrentThread.getPriority();
            }
            final int i = priority;
            xt(pluginValueSet);
            oq.i().az();
            if (this.r) {
                j(cwVar);
                return;
            }
            j(jVar, pluginValueSet);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            j(pluginValueSet);
            chVarJ.j("init_thread_cost", SystemClock.elapsedRealtime() - jElapsedRealtime2);
            final long jElapsedRealtime3 = SystemClock.elapsedRealtime() - j2;
            chVarJ.xt("sync_cost");
            com.bytedance.sdk.component.oq.qv.xt.vl().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.cw.1
                @Override // java.lang.Runnable
                public void run() {
                    chVarJ.xt("async_wait_cost");
                    if (cw.this.j(context, jVar, cwVar, chVarJ)) {
                        chVarJ.xt("async_done_cost");
                        long jElapsedRealtime4 = SystemClock.elapsedRealtime() - j2;
                        chVarJ.j();
                        cw.this.j(context, jElapsedRealtime3, jElapsedRealtime4, SystemClock.elapsedRealtime() - j2, chVarJ, true, jVar, str, i, pluginValueSet, v.xt().fk());
                    }
                }
            });
            com.bytedance.sdk.component.oq.ae.j(-1);
            com.bytedance.sdk.openadsdk.j.xt.xt.j();
            com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("init Async") { // from class: com.bytedance.sdk.openadsdk.core.cw.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (cw.this.up.get()) {
                            return;
                        }
                        cw.this.up.set(true);
                        m.j();
                        com.bytedance.sdk.openadsdk.core.rn.oq.cw();
                        com.bytedance.sdk.openadsdk.j.j.j.j(false);
                        com.bytedance.sdk.component.panglearmor.g.j();
                        com.bytedance.sdk.openadsdk.av.xt.j(context);
                        com.bytedance.sdk.openadsdk.av.xt.xt();
                    } catch (Throwable th2) {
                        com.bytedance.sdk.component.utils.vl.xt("Init sync exception: ".concat(String.valueOf(th2)));
                    }
                }
            });
            tj.j = true;
            return;
        } catch (Throwable th2) {
            th = th2;
            cwVar2 = cwVar;
        }
        j(cwVar2, th);
        j(new com.bytedance.sdk.openadsdk.i.cw.cw.j(pluginValueSet != null ? pluginValueSet.sparseArray() : new SparseArray<>()), this.r);
    }

    private void j(@ForbidWrapParam com.bytedance.sdk.openadsdk.core.wq.cw cwVar, Throwable th) {
        if (cwVar != null) {
            String message = th != null ? th.getMessage() : null;
            if (message == null) {
                message = "init error";
            }
            cwVar.j(1, com.bytedance.sdk.openadsdk.i.up.j().j(false).j(4000).j(message).xt());
            com.bytedance.sdk.component.utils.vl.cw("TTAdSdk", " init fail, msg = ", message);
        }
        this.r = false;
    }

    private void j(@ForbidWrapParam PluginValueSet pluginValueSet) {
        try {
            com.bytedance.sdk.openadsdk.core.h.j.j();
        } catch (Exception unused) {
        }
    }

    private void j(com.bytedance.sdk.openadsdk.core.wq.cw cwVar) {
        com.bytedance.sdk.openadsdk.core.cw.j.j();
        if (cwVar != null) {
            cwVar.j(8001, com.bytedance.sdk.openadsdk.i.up.j().j(true).j(com.bytedance.sdk.openadsdk.i.r.j().j(20, com.bytedance.sdk.component.oq.qv.xt.g()).xt()).xt());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(@ForbidWrapParam Context context, @ForbidWrapParam com.bytedance.sdk.openadsdk.i.cw.cw.j jVar, @ForbidWrapParam com.bytedance.sdk.openadsdk.core.wq.cw cwVar, ch chVar) {
        if (this.r) {
            j(cwVar);
            return false;
        }
        try {
            if (com.bytedance.sdk.openadsdk.core.r.j.cw()) {
                if (!tmapcloak.loadLibSuccess) {
                    j(cwVar, new Exception("load maparmor fail"));
                    return false;
                }
                chVar.xt("maparmor_load_cost");
            }
            j(context, jVar, chVar);
            this.r = true;
            j(context, jVar);
            chVar.xt("async_init_cost");
            com.bytedance.sdk.component.utils.vl.r("TTAdSdk", "Init done finish: 7012");
            j(cwVar);
        } catch (Throwable th) {
            j(cwVar, th);
        }
        j(jVar, this.r);
        return true;
    }

    private void j(@ForbidWrapParam Context context, @ForbidWrapParam com.bytedance.sdk.openadsdk.i.cw.cw.j jVar, ch chVar) {
        try {
            if (j(jVar)) {
                com.bytedance.sdk.openadsdk.core.rn.w.j();
                com.bykv.vk.openvk.component.video.api.m.cw.j();
                com.bytedance.sdk.component.g.j.j();
                com.bytedance.sdk.openadsdk.tools.xt.xt();
            }
        } catch (Throwable unused) {
        }
        chVar.xt("debug_set_cost");
        com.bytedance.sdk.openadsdk.core.multipro.r.j(context);
        chVar.xt("web_dir_cost");
        com.bytedance.sdk.component.g.cw.j.j((ThreadPoolExecutor) com.bytedance.sdk.component.oq.ae.j());
        chVar.xt("thread_pool_cost");
        com.bykv.vk.openvk.component.video.api.cw.j(jVar.oq());
        if (jVar.oq()) {
            com.bytedance.sdk.openadsdk.core.multipro.xt.j();
            oq.i().gq();
        } else {
            com.bytedance.sdk.openadsdk.core.multipro.xt.xt();
        }
        chVar.xt("multi_cost");
        com.bykv.vk.openvk.component.video.api.cw.j(context, null);
        com.bykv.vk.openvk.component.video.j.j.j(context);
        chVar.xt("video_config_cost");
        tj.up();
        chVar.xt("dyna_init_cost");
        com.bytedance.sdk.openadsdk.core.rn.v.j(context);
        chVar.xt("armor_init_cost");
    }

    private void j(@ForbidWrapParam com.bytedance.sdk.openadsdk.i.cw.cw.j jVar, @ForbidWrapParam PluginValueSet pluginValueSet) {
        xt(jVar, pluginValueSet);
        tj.r();
        com.bytedance.sdk.openadsdk.core.kt.xt.xt();
        try {
            com.bytedance.sdk.openadsdk.core.ugeno.up.j();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
        if (jVar.oq()) {
            com.bytedance.sdk.openadsdk.core.rn.h.j();
        }
        com.bytedance.sdk.openadsdk.core.cw.cw.j().j(jVar.oq());
    }

    private void j(@ForbidWrapParam final Context context, @ForbidWrapParam final com.bytedance.sdk.openadsdk.i.cw.cw.j jVar) {
        com.bytedance.sdk.component.oq.ae.j(new com.bytedance.sdk.component.oq.g("init sync") { // from class: com.bytedance.sdk.openadsdk.core.cw.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.bytedance.sdk.openadsdk.core.qv.g.up();
                    com.bytedance.sdk.openadsdk.core.p.oq oqVarXt = v.xt();
                    if (!oqVarXt.kk()) {
                        synchronized (oqVarXt) {
                            if (!oqVarXt.kk()) {
                                oqVarXt.j();
                            }
                        }
                    }
                    cw.this.j(jVar.oq(), context, true, ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT);
                    com.bytedance.sdk.component.utils.tl.j().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.cw.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (oq.i().la()) {
                                return;
                            }
                            com.bytedance.sdk.openadsdk.av.xt.cw();
                        }
                    }, 120000L);
                    com.bykv.vk.openvk.component.video.api.cw.j(com.bytedance.sdk.openadsdk.core.v.up.j().xt().m());
                    com.bytedance.sdk.openadsdk.core.kt.xt.j(context, jVar.oq());
                    com.bytedance.sdk.openadsdk.core.qv.xt.cw();
                    wq.cw();
                    com.bykv.vk.openvk.component.video.j.j.j(com.bytedance.sdk.openadsdk.l.g.j(0));
                    if (oqVarXt.vl()) {
                        final com.bykv.vk.openvk.component.video.api.j.xt xtVarJ = com.bytedance.sdk.openadsdk.l.g.j(1);
                        com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("preloadTTVideo") { // from class: com.bytedance.sdk.openadsdk.core.cw.3.2
                            @Override // java.lang.Runnable
                            public void run() {
                                com.bytedance.sdk.component.vl.xt.xt.j(context, xtVarJ.r(), 52428800, com.bytedance.sdk.openadsdk.l.g.xt(), com.bytedance.sdk.openadsdk.l.g.cw(), cw.j(jVar), new VideoEventEngineUploader() { // from class: com.bytedance.sdk.openadsdk.core.cw.3.2.1
                                    @Override // com.bykv.vk.component.ttvideo.log.VideoEventEngineUploader
                                    public void onEvent(String str, JSONObject jSONObject) {
                                        m.j().j(str, jSONObject);
                                    }
                                });
                            }
                        });
                    }
                    com.bytedance.sdk.openadsdk.core.rn.oq.az();
                    tj.j(context);
                    com.bytedance.sdk.component.oq.ae.j(true);
                    com.bytedance.sdk.component.oq.ae.j(new com.bytedance.sdk.openadsdk.core.kt.xt.j());
                    com.bytedance.sdk.openadsdk.core.dislike.xt.j();
                    com.bytedance.sdk.openadsdk.core.rn.oq.j(context);
                    com.bytedance.sdk.openadsdk.j.xt.xt.cw(context);
                    com.bytedance.sdk.openadsdk.core.rn.oq.up(context);
                    com.bytedance.sdk.openadsdk.jy.r.j(context);
                    if (Build.VERSION.SDK_INT >= 29) {
                        try {
                            com.bytedance.sdk.component.utils.mi.j();
                            com.bytedance.sdk.component.utils.ws.j(new com.bytedance.sdk.openadsdk.l.up());
                        } catch (Exception unused) {
                        }
                    }
                    com.bytedance.sdk.openadsdk.core.rn.jy.j();
                    com.bytedance.sdk.openadsdk.core.rn.tl.j(jVar);
                    com.bytedance.sdk.openadsdk.core.rn.v.j();
                    com.bytedance.sdk.openadsdk.core.uf.j.j().j(context);
                    com.bytedance.sdk.openadsdk.core.rn.rn.j();
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.vl.xt("TTAdSdk", "Unexpected asyn init error: ".concat(String.valueOf(th)));
                }
            }
        }, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final boolean z, @ForbidWrapParam final Context context, final boolean z2, long j2) {
        com.bytedance.sdk.component.utils.tl.j().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.cw.4
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.core.live.xt.j();
                if (!z) {
                    com.bytedance.sdk.openadsdk.core.p.tl.j(v.xt()).cw();
                } else if (com.bytedance.sdk.component.utils.i.j(context)) {
                    com.bytedance.sdk.openadsdk.core.p.tl.j(v.xt()).cw();
                    com.bytedance.sdk.component.utils.vl.j("TTAdSdk", "Load setting in main process");
                }
                if (z2) {
                    com.bytedance.sdk.openadsdk.core.kt.xt.r();
                }
            }
        }, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(@ForbidWrapParam final Context context, final long j2, final long j3, final long j4, final ch chVar, final boolean z, final com.bytedance.sdk.openadsdk.i.cw.cw.j jVar, final String str, final int i, @ForbidWrapParam final PluginValueSet pluginValueSet, @ForbidWrapParam final com.bytedance.sdk.openadsdk.core.p.ae aeVar) {
        com.bytedance.sdk.component.utils.tl.j().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.cw.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    cw.this.xt(context, j2, j3, j4, chVar, z, jVar, str, i, pluginValueSet, aeVar);
                } catch (Throwable unused) {
                }
            }
        }, PushUIConfig.dismissTime);
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        switch (pluginValueSetK.intValue(-99999987)) {
            case -999002:
                return Boolean.valueOf(j());
            case -999001:
                j((Context) pluginValueSetK.objectValue(-998000, Context.class), pluginValueSetK, new com.bytedance.sdk.openadsdk.core.wq.cw((Function) pluginValueSetK.objectValue(15, Function.class)));
                return null;
            case -999000:
                return this.cw;
            default:
                return null;
        }
    }
}
