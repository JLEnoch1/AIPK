package com.bytedance.msdk.m.xt;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.msdk.m.j.jy;
import com.bytedance.msdk.m.j.oq;
import com.bytedance.msdk.m.j.vl;
import com.bytedance.msdk.m.j.ws;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private boolean ae;
    protected com.bytedance.msdk.core.m.xt cw;
    private boolean tl;
    private static final com.bytedance.msdk.core.m.j r = new com.bytedance.msdk.core.m.j();
    private static Map<String, Pair<Boolean, String>> up = new ConcurrentHashMap();
    private static Map<String, com.bytedance.msdk.m.j.cw> m = new ConcurrentHashMap();
    protected final AtomicBoolean j = new AtomicBoolean(false);
    protected final AtomicBoolean xt = new AtomicBoolean(false);

    protected j() {
    }

    public static synchronized void cw() {
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.m.xt.j.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.j.up.cw.xt("TTMediationSDK_SDK_Init", "------------------ GroMore 支持ADN初始化信息 start ---------------------");
                for (Map.Entry entry : j.up.entrySet()) {
                    if (entry.getValue() != null) {
                        if (!((Boolean) ((Pair) entry.getValue()).first).booleanValue()) {
                            com.bytedance.msdk.j.up.cw.r("TTMediationSDK_SDK_Init", "adnName = " + ((String) entry.getKey()) + " 初始化失败 " + ((String) ((Pair) entry.getValue()).second));
                        } else if (com.bytedance.msdk.core.xt.xt().cw((String) entry.getKey())) {
                            com.bytedance.msdk.j.up.cw.r("TTMediationSDK_SDK_Init", "adnName = " + ((String) entry.getKey()) + " 自定义ADN调用初始化方法成功，请开发者确保接入的自定义ADN初始化结果");
                        } else {
                            com.bytedance.msdk.j.up.cw.xt("TTMediationSDK_SDK_Init", "adnName = " + ((String) entry.getKey()) + " 初始化成功");
                        }
                    }
                }
                com.bytedance.msdk.j.up.cw.xt("TTMediationSDK_SDK_Init", "------------------ GroMore 支持ADN初始化信息 end ---------------------");
            }
        });
    }

    public static void j(String str, Pair<Boolean, String> pair) {
        up.put(str, pair);
    }

    public static void jy() {
        com.bytedance.msdk.m.j.cw cwVarCw = cw(MediationConstant.ADN_UNITY);
        if (cwVarCw != null) {
            cwVarCw.m();
        }
    }

    public static com.bytedance.msdk.core.m.j r() {
        return r;
    }

    private void w() {
        com.bytedance.msdk.m.j.cw cwVarCw = cw(MediationConstant.ADN_GDT);
        if (cwVarCw != null) {
            cwVarCw.m();
        }
    }

    public static void ws() {
        com.bytedance.msdk.m.j.cw cwVarCw = cw("xiaomi");
        if (cwVarCw != null) {
            cwVarCw.m();
        }
    }

    public static j xt() {
        return new j();
    }

    protected void ae() {
        com.bytedance.msdk.m.j.cw cwVarCw = cw(MediationConstant.ADN_BAIDU);
        if (cwVarCw != null) {
            cwVarCw.m();
        }
    }

    protected void av() {
        if (!this.ae && this.tl && this.j.get() && this.xt.get()) {
            com.bytedance.msdk.m.j.j();
            cw();
        }
    }

    protected void az() {
        com.bytedance.msdk.j.up.m.j(new Runnable() { // from class: com.bytedance.msdk.m.xt.j.4
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.msdk.core.m.xt xtVar = j.this.cw;
                if (xtVar != null) {
                    xtVar.j();
                }
            }
        });
    }

    protected void g() {
        com.bytedance.msdk.m.j.cw cwVarCw = cw(MediationConstant.ADN_ADMOB);
        if (cwVarCw != null) {
            cwVarCw.m();
        }
    }

    protected void m() {
        com.bytedance.msdk.m.j.cw cwVarCw = cw(MediationConstant.ADN_MINTEGRAL);
        if (cwVarCw != null) {
            cwVarCw.m();
        }
    }

    protected void oq() {
        w();
    }

    protected void qv() {
        com.bytedance.msdk.m.j.cw cwVarCw = cw(MediationConstant.ADN_SIGMOB);
        if (cwVarCw != null) {
            cwVarCw.m();
        }
    }

    protected void tl() {
        com.bytedance.msdk.m.j.cw cwVarCw = cw(MediationConstant.ADN_PANGLE);
        if (cwVarCw != null) {
            cwVarCw.m();
        }
    }

    protected void up() {
        com.bytedance.msdk.m.j.cw cwVarCw = cw(MediationConstant.ADN_KLEVIN);
        if (cwVarCw != null) {
            cwVarCw.m();
        }
    }

    protected void vl() {
        com.bytedance.msdk.m.j.cw cwVarCw = cw(MediationConstant.ADN_KS);
        if (cwVarCw != null) {
            cwVarCw.m();
        }
    }

    public static int j() {
        return up.size();
    }

    public static Map<String, Object> xt(Map<String, Object> map, String str) {
        return r.xt(com.bytedance.msdk.core.xt.getContext(), map, str);
    }

    public static String j(Map<String, Object> map, String str) {
        return r.j(com.bytedance.msdk.core.xt.getContext(), map, str);
    }

    protected void cw(Context context) {
        xt(context);
        j(context);
    }

    protected void xt(final Context context) {
        oq();
        com.bytedance.msdk.j.up.m.r(new Runnable() { // from class: com.bytedance.msdk.m.xt.j.3
            @Override // java.lang.Runnable
            public void run() {
                j.this.vl();
                j.this.ae();
                j.this.tl();
                j.this.az();
                j.this.g();
                j.this.qv();
                j.jy();
                j.ws();
                com.bytedance.msdk.m.xt.j(context);
                j.this.xt.set(true);
                j.this.av();
            }
        });
    }

    public static com.bytedance.msdk.api.r.j.xt.m.j j(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return r.j(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static synchronized com.bytedance.msdk.m.j.cw cw(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.bytedance.msdk.m.j.cw cwVarG = m.get(str);
        if (cwVarG != null) {
            return cwVarG;
        }
        if (com.bytedance.msdk.core.xt.xt().j(str) == null) {
            return null;
        }
        switch (str) {
            case "pangle":
            case "pangle_custom":
                cwVarG = oq.g();
                break;
            case "gdt":
                cwVarG = new com.bytedance.msdk.m.j.up();
                break;
            case "baidu":
                cwVarG = new com.bytedance.msdk.m.j.xt();
                break;
            case "ks":
                cwVarG = new com.bytedance.msdk.m.j.ae();
                break;
            case "klevin":
                cwVarG = new com.bytedance.msdk.m.j.m();
                break;
            case "mintegral":
                cwVarG = new com.bytedance.msdk.m.j.tl();
                break;
            case "admob":
                cwVarG = new com.bytedance.msdk.m.j.j();
                break;
            case "sigmob":
                cwVarG = new vl();
                break;
            case "unity":
                cwVarG = new jy();
                break;
            case "xiaomi":
                cwVarG = new ws();
                break;
        }
        if (cwVarG != null) {
            m.put(str, cwVarG);
        }
        return cwVarG;
    }

    public static void xt(String str) {
        final com.bytedance.msdk.m.j.cw cwVarCw;
        if (TextUtils.equals(MediationConstant.ADN_PANGLE, str) || (cwVarCw = cw(str)) == null) {
            return;
        }
        if ((TextUtils.equals(MediationConstant.ADN_MINTEGRAL, str) || TextUtils.equals(MediationConstant.ADN_KLEVIN, str)) && !com.bytedance.msdk.j.up.m.up()) {
            if (cwVarCw.up()) {
                return;
            }
            com.bytedance.msdk.j.up.m.xt(new Runnable() { // from class: com.bytedance.msdk.m.xt.j.5
                @Override // java.lang.Runnable
                public void run() {
                    cwVarCw.tl();
                }
            });
            return;
        }
        cwVarCw.tl();
    }

    protected void j(Context context) {
        Runnable runnable = new Runnable() { // from class: com.bytedance.msdk.m.xt.j.2
            @Override // java.lang.Runnable
            public void run() {
                j.this.up();
                j.this.m();
                j.this.j.set(true);
                j.this.av();
            }
        };
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            runnable.run();
        } else {
            com.bytedance.msdk.j.up.m.cw(runnable);
        }
    }

    public void j(Context context, boolean z, boolean z2, com.bytedance.msdk.core.m.xt xtVar) {
        this.cw = xtVar;
        this.j.set(false);
        this.xt.set(false);
        this.ae = z;
        this.tl = z2;
        cw(context);
    }
}
