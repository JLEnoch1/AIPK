package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;
import com.bytedance.sdk.openadsdk.ats.AutoService;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.ga5;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class wq {
    private Function<SparseArray<Object>, Object> tl;
    private static final wq r = new wq();
    private static int ae = -1;
    private static String g = "ext_plugin";
    private volatile Function<SparseArray<Object>, Object> j = null;
    private volatile Function<SparseArray<Object>, Object> xt = null;
    private volatile Function<SparseArray<Object>, Object> cw = null;
    private AtomicBoolean up = new AtomicBoolean(false);
    private AtomicBoolean m = new AtomicBoolean(false);

    private wq() {
    }

    private Function<SparseArray<Object>, Object> ae() {
        com.bytedance.sdk.openadsdk.core.ch.cw cwVar = (com.bytedance.sdk.openadsdk.core.ch.cw) AutoService.j(com.bytedance.sdk.openadsdk.core.ch.cw.class);
        if (cwVar == null || !cwVar.cw()) {
            com.bytedance.sdk.component.utils.vl.r(g, "can use pitaya false");
            return null;
        }
        if (!r() || m().intValue() < 1100) {
            return null;
        }
        if (this.cw == null) {
            synchronized (wq.class) {
                if (this.cw == null) {
                    try {
                        Function<SparseArray<Object>, Object> functionJy = jy();
                        if (functionJy != null) {
                            Object objApply = functionJy.apply(com.bytedance.sdk.openadsdk.i.r.j().j(10003).j(Function.class).xt());
                            if (objApply instanceof Function) {
                                this.cw = (Function) objApply;
                            }
                        }
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.vl.r(g, "getBridge:" + th.getMessage());
                    }
                }
            }
        }
        return this.cw;
    }

    public static void cw() {
        if (h.xt < 5001) {
            return;
        }
        if (!v.xt().ch()) {
            JSONObject jSONObjectRn = oq.i().rn();
            if (jSONObjectRn != null) {
                jSONObjectRn.remove("com.byted.csj.ext");
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        Bundle bundleJ = j(oq.i().f());
        if (bundleJ != null) {
            bundle.putBundle("com.byted.csj.ext", bundleJ);
        }
        oq.i().j(bundle);
    }

    private static String g() {
        return (String) oq.i().qb().apply(com.bytedance.sdk.openadsdk.i.r.j().j(8).j(String.class).j(0, "com.byted.csj.ext").xt());
    }

    public static wq j() {
        return r;
    }

    private Function<SparseArray<Object>, Object> jy() {
        ClassLoader classLoader;
        try {
            if (this.tl == null && (classLoader = (ClassLoader) oq.i().qb().apply(com.bytedance.sdk.openadsdk.i.r.j().j(4).j(ClassLoader.class).j(0, "com.byted.csj.ext").xt())) != null) {
                this.tl = (Function) classLoader.loadClass("com.byted.csj.ext_impl.ServiceManager").getConstructor(new Class[0]).newInstance(new Object[0]);
            }
            return this.tl;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.r(g, "getServiceManager:" + th.getMessage());
            return null;
        }
    }

    private Integer m() {
        Function<SparseArray<Object>, Object> functionJy = jy();
        if (functionJy != null) {
            Object objApply = functionJy.apply(com.bytedance.sdk.openadsdk.i.r.j().j(1004).j(Integer.class).xt());
            if (objApply instanceof Integer) {
                return (Integer) objApply;
            }
        }
        return -1;
    }

    private static String oq() {
        try {
            Function<SparseArray<Object>, Object> functionQb = oq.i().qb();
            JSONObject jSONObjectOptJSONObject = oq.i().rn().optJSONObject("com.byted.csj.ext");
            Object objApply = functionQb.apply(com.bytedance.sdk.openadsdk.i.r.j().j(6).j(Boolean.class).j(0, "com.byted.csj.ext").xt());
            if (!(objApply != null ? ((Boolean) objApply).booleanValue() : false)) {
                return jSONObjectOptJSONObject == null ? "0.0.0.0" : (String) jSONObjectOptJSONObject.opt(PluginConstants.KEY_PLUGIN_VERSION);
            }
            if (j().r()) {
                return qv();
            }
            return null;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.r(g, "ignore:" + th.getMessage());
            com.bytedance.sdk.component.utils.vl.j(th);
            return "0.0.0.0";
        }
    }

    private static String qv() {
        try {
            Integer numM = j().m();
            if (numM.intValue() != -1) {
                return xt(numM.intValue());
            }
            return null;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
            return null;
        }
    }

    private static String tl() {
        int i = h.xt;
        return (i == 5001 || i == 5002) ? oq() : g();
    }

    private static String vl() {
        return h.xt >= 5003 ? xt(h.r) : j(v.getContext());
    }

    public static int xt() {
        if (ae == -1) {
            ae = j().m().intValue();
        }
        return ae;
    }

    public boolean r() {
        try {
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.r(g, "pit_ext_error:" + th.getMessage());
        }
        if (h.xt < 5001 || !v.xt().ch()) {
            return false;
        }
        if (this.up.get()) {
            return true;
        }
        if (this.m.compareAndSet(false, true)) {
            final Function<SparseArray<Object>, Object> functionQb = oq.i().qb();
            Object objApply = functionQb.apply(com.bytedance.sdk.openadsdk.i.r.j().j(6).j(Boolean.class).j(0, "com.byted.csj.ext").xt());
            if (objApply != null ? ((Boolean) objApply).booleanValue() : false) {
                Object objApply2 = functionQb.apply(com.bytedance.sdk.openadsdk.i.r.j().j(7).j(Boolean.class).j(0, "com.byted.csj.ext").xt());
                if (objApply2 != null ? ((Boolean) objApply2).booleanValue() : false) {
                    this.up.set(true);
                    this.m.set(false);
                } else {
                    com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wq.1
                        @Override // java.lang.Runnable
                        public void run() {
                            wq.this.j(functionQb, true);
                        }
                    });
                }
            } else {
                this.m.set(false);
            }
        }
        return false;
    }

    public ga5 up() {
        if (h.xt >= 5001 && com.bytedance.sdk.openadsdk.core.mi.xt.j(v.xt().la()) && r()) {
            return (ga5) AutoService.j(ga5.class);
        }
        return null;
    }

    public Function<SparseArray<Object>, Object> j(int i) {
        try {
            if (h.j() && i == 10003) {
                return ae();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
        return null;
    }

    public static String xt(int i) {
        char[] charArray = String.valueOf(i).toCharArray();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            sb.append(charArray[i2]);
            if (i2 < charArray.length - 1) {
                sb.append(".");
            }
        }
        String string = sb.toString();
        if (i < 100 || i >= 1000) {
            return string;
        }
        return "0." + string;
    }

    private static Bundle j(String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("app_id", str);
            String strTl = tl();
            if (TextUtils.isEmpty(strTl)) {
                return null;
            }
            bundle.putString(PluginConstants.KEY_PLUGIN_VERSION, strTl);
            bundle.putString("sdk_version", vl());
            return bundle;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.r(g, "error:" + th.getMessage());
            com.bytedance.sdk.component.utils.vl.j(th);
            return null;
        }
    }

    private static String j(Context context) {
        try {
            String string = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString("ZEUS_PLUGIN_com.byted.csj.ext");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return xt(new JSONObject(string).optInt("apiVersionCode"));
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
            return null;
        }
    }

    public boolean j(Function<SparseArray<Object>, Object> function, boolean z) {
        try {
            if (this.up.get()) {
                return true;
            }
            if (!z) {
                this.m.set(true);
            }
            Object objApply = function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(5).j(Boolean.class).j(0, "com.byted.csj.ext").xt());
            boolean zBooleanValue = objApply != null ? ((Boolean) objApply).booleanValue() : false;
            this.up.set(zBooleanValue);
            this.m.set(false);
            return zBooleanValue;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.r(g, Constants.COLON_SEPARATOR + th.getMessage());
            return false;
        }
    }
}
