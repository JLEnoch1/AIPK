package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;
import com.bytedance.sdk.openadsdk.core.rn.j;
import com.bytedance.sdk.openadsdk.i.cw.cw.cw;
import com.bytedance.sdk.openadsdk.i.cw.cw.r;
import com.qq.e.comm.managers.status.SDKStatus;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes3.dex */
public class oq {
    public static final com.bytedance.sdk.openadsdk.i.cw.cw.r j = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Function<SparseArray<Object>, Object> f8154a;
    private volatile String ae;
    private String av;
    private volatile com.bytedance.sdk.openadsdk.i.cw.cw.r az;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f8155c;
    private boolean ch;
    private volatile String cw;
    private String ed;
    private volatile int f;
    private volatile int g;
    private up gq;
    private r gx;
    private int h;
    private String i;
    private Bitmap jy;
    private Function<SparseArray<Object>, Object> kt;
    private int l;
    private long la;
    private volatile String m;
    private volatile boolean mi;
    private volatile boolean n;
    private com.bytedance.sdk.openadsdk.core.playable.r nd;
    private volatile boolean oq;
    private int p;
    private final Set<Integer> qv;
    private volatile boolean r;
    private String rh;
    private boolean rn;
    private boolean s;
    private volatile boolean tj;
    private volatile com.bytedance.sdk.openadsdk.core.s.j tl;
    private String uf;
    private volatile String up;
    private volatile JSONObject v;
    private volatile boolean vl;
    private volatile boolean w;
    private volatile String wq;
    private volatile com.bytedance.sdk.openadsdk.core.rn.j ws;
    private HashMap<String, Object> x;
    private volatile String xt;

    public static class cw {
        public static final com.bytedance.sdk.component.r.j.xt j = com.bytedance.sdk.openadsdk.core.rn.h.j("sp_global_info");
    }

    public static final class j extends com.bytedance.sdk.openadsdk.i.cw.cw.r {
        public j() {
            super(null);
        }

        @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
        public boolean ae() {
            return false;
        }

        @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
        public boolean cw() {
            return "1".equals(com.bytedance.sdk.openadsdk.tools.xt.j(9, "1"));
        }

        @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
        public com.bytedance.sdk.openadsdk.i.cw.cw.cw g() {
            String[] strArrSplit;
            String strJ = com.bytedance.sdk.openadsdk.tools.xt.j(8, "");
            if (TextUtils.isEmpty(strJ) || (strArrSplit = strJ.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) == null) {
                return null;
            }
            String str = strArrSplit.length > 0 ? strArrSplit[0] : "";
            String str2 = strArrSplit.length > 1 ? strArrSplit[1] : "";
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                return null;
            }
            return new cw.j().j(Double.valueOf(str).doubleValue()).xt(Double.valueOf(str2).doubleValue()).j();
        }

        @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
        public boolean j() {
            return "1".equals(com.bytedance.sdk.openadsdk.tools.xt.j(7, "1"));
        }

        @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
        public boolean jy() {
            return true;
        }

        @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
        public boolean m() {
            return "1".equals(com.bytedance.sdk.openadsdk.tools.xt.j(22, "1"));
        }

        @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
        public String oq() {
            return com.bytedance.sdk.openadsdk.tools.xt.j(10, "");
        }

        @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
        public String qv() {
            return com.bytedance.sdk.openadsdk.tools.xt.j(18, "");
        }

        @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
        public boolean r() {
            return "1".equals(com.bytedance.sdk.openadsdk.tools.xt.j(11, "1"));
        }

        @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
        public boolean tl() {
            return "1".equals(com.bytedance.sdk.openadsdk.tools.xt.j(24, "1"));
        }

        @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
        public boolean up() {
            return "1".equals(com.bytedance.sdk.openadsdk.tools.xt.j(12, "1"));
        }

        @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
        public String vl() {
            return com.bytedance.sdk.openadsdk.tools.xt.j(13, "");
        }

        @Override // com.bytedance.sdk.openadsdk.i.cw.cw.r
        public boolean xt() {
            return "1".equals(com.bytedance.sdk.openadsdk.tools.xt.j(17, "1"));
        }
    }

    public static class r {
        private Map<String, Object> j;
        private String xt;

        public r(Map<String, Object> map, String str) {
            this.j = map;
            this.xt = str;
        }

        public void j(JSONObject jSONObject) throws JSONException {
            Map<String, Object> map;
            if (jSONObject == null || (map = this.j) == null || map.size() == 0 || TextUtils.isEmpty(this.xt)) {
                return;
            }
            for (Map.Entry<String, Object> entry : this.j.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            jSONObject.put("preview_ads", new JSONObject(this.xt));
        }
    }

    private static class xt {
        private static oq j = new oq();
    }

    public static oq i() {
        return xt.j;
    }

    public static Object pz() {
        Map map;
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            map = (Map) declaredField.get(objInvoke);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        if (map != null && !map.isEmpty()) {
            for (Object obj : map.values()) {
                Class<?> cls2 = obj.getClass();
                Field declaredField2 = cls2.getDeclaredField("isTopResumedActivity");
                declaredField2.setAccessible(true);
                if (declaredField2.getBoolean(obj)) {
                    Field declaredField3 = cls2.getDeclaredField("activity");
                    declaredField3.setAccessible(true);
                    return declaredField3.get(obj);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    private static com.bytedance.sdk.openadsdk.i.cw.cw.r qa() {
        return new r.j().xt(true).j(true).j((com.bytedance.sdk.openadsdk.i.cw.cw.cw) null).cw(true).j((String) null).r(true).xt((String) null).up(true).cw((String) null).m(true).r((String) null).ae(false).j();
    }

    public String a() {
        return !TextUtils.isEmpty(this.m) ? this.m : com.bytedance.sdk.openadsdk.core.cw.r.j().tl("");
    }

    public boolean ae() {
        return this.n;
    }

    public String aq() {
        return cw.j.xt("toolsAdPreviewUrl", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/test-tool/0.0.2/html/ad_preview.html");
    }

    public void av() {
        this.n = com.bytedance.sdk.openadsdk.core.r.j.xt();
    }

    public void az() {
        av();
        Context context = v.getContext();
        if (context != null) {
            com.bykv.vk.openvk.component.video.api.m.j.j(context);
        }
        this.qv.add(4);
        cw(context);
    }

    public String b() {
        if (!TextUtils.isEmpty(this.i)) {
            return this.i;
        }
        com.bytedance.sdk.component.r.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.xt.j();
        String strXt = xtVarJ.xt("any_door_id", (String) null);
        this.i = strXt;
        if (!TextUtils.isEmpty(strXt)) {
            return this.i;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        xtVarJ.j("any_door_id", strValueOf);
        this.i = strValueOf;
        return strValueOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c() {
        /*
            r7 = this;
            java.lang.String r0 = "gdt_version"
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r2 = r7.uf()
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto L27
            java.lang.String r3 = r7.wq()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L25
            java.lang.String r3 = r7.ed()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L27
        L25:
            java.lang.String r2 = "1.0.0"
        L27:
            r1.put(r0, r2)     // Catch: org.json.JSONException -> L2b
            goto L2c
        L2b:
        L2c:
            java.lang.String r2 = "com.byted.mixed"
            int r3 = com.bytedance.sdk.openadsdk.l.qv.cw(r2)
            if (r3 == 0) goto L72
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r5 = 0
        L46:
            int r6 = r3.length()
            if (r5 >= r6) goto L63
            char r6 = r3.charAt(r5)
            r4.append(r6)
            int r6 = r3.length()
            int r6 = r6 + (-1)
            if (r5 == r6) goto L60
            java.lang.String r6 = "."
            r4.append(r6)
        L60:
            int r5 = r5 + 1
            goto L46
        L63:
            java.lang.String r3 = r4.toString()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L72
            java.lang.String r3 = r4.toString()
            goto L74
        L72:
            java.lang.String r3 = "1.0.0.0"
        L74:
            boolean r0 = r1.has(r0)
            if (r0 == 0) goto L97
            java.lang.String r0 = "app_id"
            java.lang.String r4 = r7.xt     // Catch: org.json.JSONException -> L97
            r1.put(r0, r4)     // Catch: org.json.JSONException -> L97
            java.lang.String r0 = "plugin_version"
            r1.put(r0, r3)     // Catch: org.json.JSONException -> L97
            java.lang.String r0 = "sdk_version"
            r1.put(r0, r3)     // Catch: org.json.JSONException -> L97
            java.lang.String r0 = "plugin_update_network"
            java.lang.String r3 = "2"
            r1.put(r0, r3)     // Catch: org.json.JSONException -> L97
            org.json.JSONObject r0 = r7.v     // Catch: org.json.JSONException -> L97
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L97
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.oq.c():void");
    }

    public String ch() {
        return !TextUtils.isEmpty(this.up) ? this.up : com.bytedance.sdk.openadsdk.core.cw.r.j().m("");
    }

    public boolean cw() {
        if (!this.s && Build.VERSION.SDK_INT >= 26) {
            this.s = true;
            try {
                ShortcutManager shortcutManager = (ShortcutManager) v.getContext().getSystemService(ShortcutManager.class);
                if (shortcutManager != null) {
                    this.ch = shortcutManager.isRequestPinShortcutSupported();
                }
            } catch (Throwable unused) {
            }
        }
        return this.ch;
    }

    public boolean e() {
        return this.mi;
    }

    public String ed() {
        if (!TextUtils.isEmpty(this.f8155c)) {
            return this.f8155c;
        }
        try {
            Object obj = Class.forName("com.miui.zeus.mimo.sdk.BuildConfig").getField("VERSION_NAME").get(null);
            if (obj instanceof String) {
                String str = (String) obj;
                this.f8155c = str;
                return str;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public String f() {
        return !TextUtils.isEmpty(this.xt) ? this.xt : com.bytedance.sdk.openadsdk.core.cw.r.j().r();
    }

    public String ff() {
        try {
            if ((v.xt().ll() & 1) == 1) {
                return com.bytedance.sdk.openadsdk.core.cw.up.j().up();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean g() {
        return oq() && ae();
    }

    public void gq() {
        com.bytedance.sdk.openadsdk.core.cw.r.j().xt(this.f);
        com.bytedance.sdk.openadsdk.core.cw.r.j().j(this.xt);
        com.bytedance.sdk.openadsdk.core.cw.r.j().xt(this.cw);
        com.bytedance.sdk.openadsdk.core.cw.r.j().xt(this.r);
        com.bytedance.sdk.openadsdk.core.cw.r.j().up(this.up);
        com.bytedance.sdk.openadsdk.core.cw.r.j().ae(this.m);
        com.bytedance.sdk.openadsdk.core.cw.r.j().g(j(this.x));
        com.bytedance.sdk.component.r.j.xt xtVar = cw.j;
        xtVar.j("title_bar_theme", this.g);
        xtVar.j("allow_show_notify", this.oq);
        com.bytedance.sdk.openadsdk.core.cw.r.j().r(this.vl);
        Set<Integer> set = this.qv;
        if (set == null || set.isEmpty()) {
            xtVar.j("network_state");
            return;
        }
        Iterator<Integer> it = this.qv.iterator();
        StringBuilder sb = new StringBuilder();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        cw.j.j("network_state", sb.toString());
    }

    public Function<SparseArray<Object>, Object> gx() {
        Function<SparseArray<Object>, Object> function = this.kt;
        if (function != null) {
            return function;
        }
        if (com.bytedance.sdk.openadsdk.i.cw.r.xt(h.xt)) {
            this.kt = com.bytedance.sdk.openadsdk.core.qv.r.av.j(v.getContext());
        } else {
            this.kt = m(3);
        }
        return this.kt;
    }

    public boolean h() {
        return com.bytedance.sdk.openadsdk.core.multipro.xt.cw() ? cw.j.xt("allow_show_notify", true) : this.oq;
    }

    public String hh() {
        if (!com.bytedance.sdk.openadsdk.core.cw.cw.j().xt()) {
            return TextUtils.isEmpty(this.av) ? "" : this.av;
        }
        String strXt = cw.j.xt("tob_ab_sdk_version", "");
        return TextUtils.isEmpty(strXt) ? "" : strXt;
    }

    public boolean hl() {
        return "5001121".equals(this.xt);
    }

    public boolean jy() {
        return com.bytedance.sdk.openadsdk.av.cw.j().g();
    }

    public long k() {
        return this.la;
    }

    public String kc() {
        return cw.j.xt("toolsQueryHost", "api-access.pangolin-sdk-toutiao.com");
    }

    public com.bytedance.sdk.openadsdk.i.cw.cw.r kt() {
        if (this.az == null || this.az.jy()) {
            this.az = z() ? j : qa();
        }
        return this.az;
    }

    public Map<String, Object> l() {
        if (!this.x.isEmpty()) {
            return this.x;
        }
        String strOq = com.bytedance.sdk.openadsdk.core.cw.r.j().oq("");
        this.x.putAll(TextUtils.isEmpty(strOq) ? ws(strOq) : new HashMap<>());
        return this.x;
    }

    public boolean la() {
        return this.w;
    }

    public String m() {
        return com.bytedance.sdk.openadsdk.av.cw.j().xt();
    }

    public String mi() {
        return this.rh;
    }

    public com.bytedance.sdk.openadsdk.core.playable.r n() {
        if (this.nd == null) {
            this.nd = new com.bytedance.sdk.openadsdk.core.playable.r(10, 8);
        }
        return this.nd;
    }

    public boolean nd() {
        return com.bytedance.sdk.openadsdk.core.cw.cw.j().xt() ? com.bytedance.sdk.openadsdk.core.cw.r.j().cw(false) : this.vl;
    }

    public int ol() {
        if (!com.bytedance.sdk.openadsdk.core.cw.cw.j().xt()) {
            return this.f;
        }
        int iM = com.bytedance.sdk.openadsdk.core.cw.r.j().m();
        return iM == Integer.MIN_VALUE ? this.f : iM;
    }

    public boolean oq() {
        return !qv() && tl();
    }

    public int p() {
        return com.bytedance.sdk.openadsdk.core.multipro.xt.cw() ? cw.j.xt("title_bar_theme", 0) : this.g;
    }

    public int q() {
        return com.bytedance.sdk.openadsdk.core.cw.r.j().r(0);
    }

    public Function<SparseArray<Object>, Object> qb() {
        return this.f8154a;
    }

    public boolean qv() {
        return com.bytedance.sdk.openadsdk.av.cw.j().ae();
    }

    public com.bytedance.sdk.openadsdk.core.rn.j r() {
        if (this.ws == null) {
            cw(v.getContext());
        }
        return this.ws;
    }

    public Bitmap rh() {
        return com.bytedance.sdk.openadsdk.core.multipro.xt.cw() ? com.bytedance.sdk.component.utils.r.j(cw.j.xt("pause_icon", "")) : this.jy;
    }

    public JSONObject rn() {
        if (h.xt()) {
            i().c();
        }
        return this.v;
    }

    public String rr() {
        return cw.j.xt("toolsBasicInfUrl", "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/test-tool/0.0.2/html/basic_info.html");
    }

    public Object ry() {
        WeakReference<Activity> weakReferenceJ = this.ws.j();
        if (weakReferenceJ != null) {
            return weakReferenceJ.get();
        }
        Object objApply = this.f8154a != null ? this.f8154a.apply(com.bytedance.sdk.openadsdk.i.r.j().j(14).j(Activity.class).xt()) : null;
        return objApply == null ? pz() : objApply;
    }

    public com.bytedance.sdk.openadsdk.core.s.j s() {
        return this.tl;
    }

    public String sm() {
        return this.ae;
    }

    public r st() {
        return this.gx;
    }

    public boolean tj() {
        return cw.j.xt("sdk_activate_init", true);
    }

    public boolean tl() {
        return com.bytedance.sdk.openadsdk.av.cw.j().m();
    }

    public String uf() {
        if (!TextUtils.isEmpty(this.uf)) {
            return this.uf;
        }
        try {
            Object objInvoke = SDKStatus.class.getMethod("getIntegrationSDKVersion", new Class[0]).invoke(null, new Object[0]);
            if (objInvoke instanceof String) {
                String str = (String) objInvoke;
                this.uf = str;
                return str;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public boolean up() {
        return com.bytedance.sdk.openadsdk.av.cw.j().up();
    }

    public String v() {
        return !TextUtils.isEmpty(this.cw) ? this.cw : com.bytedance.sdk.openadsdk.core.cw.r.j().up();
    }

    public boolean vl() {
        return com.bytedance.sdk.openadsdk.av.cw.j().tl();
    }

    public com.bytedance.sdk.openadsdk.i.cw.cw.r w() {
        return new l(kt());
    }

    public String wq() {
        if (!TextUtils.isEmpty(this.ed)) {
            return this.ed;
        }
        try {
            Object objInvoke = Class.forName(AMPSConstants.CHANNEL_SDK_KS_CLASSNAME).getMethod("getSDKVersion", new Class[0]).invoke(null, new Object[0]);
            if (objInvoke instanceof String) {
                String str = (String) objInvoke;
                this.ed = str;
                return str;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public void ws() {
        com.bytedance.sdk.openadsdk.av.cw.j().r();
    }

    public boolean x() {
        return com.bytedance.sdk.openadsdk.core.cw.cw.j().xt() ? com.bytedance.sdk.openadsdk.core.cw.r.j().j(this.r) : this.r;
    }

    public int xq() {
        return this.h;
    }

    public String xt() {
        if (TextUtils.isEmpty(this.wq)) {
            this.wq = com.bytedance.sdk.openadsdk.core.qv.g.j();
        }
        return this.wq;
    }

    public boolean ya() {
        return this.rn;
    }

    public boolean z() {
        return "5001121".equals(this.xt) && "com.union_test.toutiao".equals(com.bytedance.sdk.openadsdk.core.rn.uf.g());
    }

    public boolean zz() {
        com.bytedance.sdk.component.r.j.xt xtVar = cw.j;
        if (xtVar.xt("update_advance_preview_mode", false)) {
            long jXt = xtVar.xt("update_advance_preview_mode_time", -1L);
            if (jXt != -1) {
                if (System.currentTimeMillis() - jXt <= 3600000) {
                    return true;
                }
                oq(false);
            }
        }
        return false;
    }

    private oq() {
        this.tl = new com.bytedance.sdk.openadsdk.core.s.j(2);
        this.g = 0;
        this.oq = true;
        this.qv = Collections.synchronizedSet(new HashSet());
        this.vl = false;
        this.jy = null;
        this.w = false;
        this.mi = true;
        this.tj = true;
        this.f = 0;
        this.v = new JSONObject();
        this.x = new HashMap<>();
        this.ch = false;
        this.s = false;
        this.f8154a = null;
        this.l = -1;
        this.p = -1;
        this.h = -1;
        this.la = -1L;
        this.rh = null;
    }

    private static void av(String str) {
        com.bytedance.sdk.component.utils.av.j(str, "name不能为空");
    }

    private static void i(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.component.utils.av.j(str.length() <= 1000, "keyword超长, 最长为1000");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jy(String str) {
        JSONArray jSONArray;
        try {
            jSONArray = TextUtils.isEmpty(str) ? new JSONArray() : new JSONArray(str);
        } catch (Exception unused) {
            jSONArray = new JSONArray();
        }
        HashMap map = new HashMap();
        JSONArray jSONArray2 = new JSONArray();
        boolean z = false;
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                if (!jSONObjectOptJSONObject.isNull("__name__")) {
                    String strOptString = jSONObjectOptJSONObject.optString("__name__");
                    String strOptString2 = jSONObjectOptJSONObject.optString("value");
                    if (!TextUtils.isEmpty(strOptString)) {
                        map.put(strOptString, strOptString2);
                    }
                } else if ("csj_rit_list".equals(jSONObjectOptJSONObject.optString("name"))) {
                    g(jSONObjectOptJSONObject.optString("value"));
                    jSONArray.remove(i);
                    z = true;
                } else {
                    jSONArray2.put(jSONObjectOptJSONObject);
                }
            }
        }
        if (z) {
            this.m = jSONArray.toString();
        } else {
            this.m = str;
        }
        if ((jSONArray2.length() == 0 && map.isEmpty()) || jSONArray2.length() != 0) {
            this.m = jSONArray2.toString();
        }
        if (map.isEmpty()) {
            return;
        }
        this.x.putAll(map);
    }

    private static void w(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.component.utils.av.j(str.length() <= 20000, "data超长, 最长为20000");
    }

    private static final HashMap<String, Object> ws(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap<>();
        }
        HashMap<String, Object> map = new HashMap<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!TextUtils.isEmpty(next)) {
                    map.put(next, jSONObject.opt(next));
                }
            }
            return map;
        } catch (Exception unused) {
            return new HashMap<>();
        }
    }

    public void ae(String str) {
        m(str);
        if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
            com.bytedance.sdk.openadsdk.core.cw.r.j().ae(str);
            com.bytedance.sdk.openadsdk.core.cw.r.j().g(j(this.x));
        }
    }

    public void g(boolean z) {
        this.rn = z;
    }

    public boolean j() {
        return this.ws != null && this.ws.xt();
    }

    public void m(final String str) {
        w(str);
        com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("setUserData") { // from class: com.bytedance.sdk.openadsdk.core.oq.1
            @Override // java.lang.Runnable
            public void run() {
                oq.this.jy(str);
            }
        });
    }

    public void qv(String str) {
        cw.j.j("toolsAdPreviewUrl", str);
    }

    public void tl(String str) {
        up(str);
        com.bytedance.sdk.openadsdk.core.cw.r.j().up(str);
    }

    public void up(String str) {
        i(str);
        this.up = str;
    }

    public void vl(String str) {
        cw.j.j("toolsBasicInfUrl", str);
    }

    public void g(String str) {
        this.ae = str;
        com.bytedance.sdk.openadsdk.core.p.tl.j((com.bytedance.sdk.openadsdk.core.p.up) null).j(true);
    }

    public boolean j(boolean z) {
        return this.ws != null && this.ws.j(z);
    }

    public void oq(boolean z) {
        com.bytedance.sdk.component.r.j.xt xtVar = cw.j;
        xtVar.j("update_advance_preview_mode", z);
        xtVar.j("update_advance_preview_mode_time", System.currentTimeMillis());
    }

    public void j(String str) {
        this.wq = str;
    }

    public void m(boolean z) {
        com.bytedance.sdk.component.utils.vl.r("bstsdk", "bst(true) stat-quit, run new pl");
        this.w = z;
        com.bytedance.sdk.openadsdk.core.r.j.j(true);
        com.bytedance.sdk.openadsdk.core.r.cw.j();
    }

    public void r(String str) {
        av(str);
        this.cw = str;
    }

    public void tl(boolean z) {
        this.mi = z;
    }

    public void up(boolean z) {
        cw(z);
        com.bytedance.sdk.openadsdk.core.cw.r.j().xt(z);
    }

    public void xt(String str) {
        this.rh = str;
    }

    public boolean j(Activity activity) {
        return this.ws != null && this.ws.j(activity);
    }

    public void oq(String str) {
        cw.j.j("toolsQueryHost", str);
    }

    public void xt(boolean z) {
        cw.j.j("sdk_activate_init", z);
    }

    private static void az(String str) {
        com.bytedance.sdk.component.utils.av.j(str, "appid不能为空");
    }

    private void cw(Context context) {
        this.ws = new com.bytedance.sdk.openadsdk.core.rn.j();
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this.ws);
        } else {
            if (context == null || context.getApplicationContext() == null) {
                return;
            }
            ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(this.ws);
        }
    }

    public void ae(boolean z) {
        h.ae = z;
        this.vl = z;
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.cw.r rVar) {
        this.az = rVar;
    }

    public void r(boolean z) {
        this.oq = z;
    }

    public void up(int i) {
        com.bytedance.sdk.openadsdk.core.cw.r.j().cw(i);
    }

    public void xt(int i) {
        this.g = i;
    }

    public void j(int i) {
        this.tl = new com.bytedance.sdk.openadsdk.core.s.j(i, true);
    }

    public void r(int i) {
        if (i < 0 || i > 2) {
            i = 0;
        }
        try {
            this.f = i;
        } catch (Throwable unused) {
        }
    }

    public boolean xt(Context context) {
        if (com.bytedance.sdk.openadsdk.core.a.j.j().up()) {
            this.p = 2;
        } else {
            this.p = 1;
        }
        return this.p == 1;
    }

    public void ae(int i) {
        this.h = i;
    }

    public void j(String str, String str2) {
        try {
            JSONObject jSONObjectOptJSONObject = this.v.optJSONObject(str);
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.putOpt(PluginConstants.KEY_PLUGIN_VERSION, str2);
            }
        } catch (JSONException unused) {
            com.bytedance.sdk.component.utils.vl.r("GlobalInfo", "JSONObject not found for name " + str + " when update plugin config.");
        }
    }

    public Function<SparseArray<Object>, Object> m(int i) {
        if (this.f8154a == null) {
            return null;
        }
        return (Function) this.f8154a.apply(com.bytedance.sdk.openadsdk.i.r.j().j(10).j(Object.class).j(0, Integer.valueOf(i)).xt());
    }

    public void j(String str, String str2, String str3, String str4) {
        try {
            JSONObject jSONObjectOptJSONObject = this.v.optJSONObject(str);
            if (TextUtils.isEmpty(str4)) {
                str4 = this.xt;
            }
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObjectOptJSONObject.put("app_id", str4);
            jSONObjectOptJSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, str3);
            jSONObjectOptJSONObject.put("sdk_version", str2);
            this.v.put(str, jSONObjectOptJSONObject);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.xt("GlobalInfo", "addPluginConfig for " + str + " failed: " + e.getMessage());
        }
    }

    public void cw(String str) {
        az(str);
        this.xt = str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_id", str);
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.0.1.2");
            jSONObject.put("sdk_version", h.cw);
            this.v.put("com.byted.pangle", jSONObject);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    public void cw(boolean z) {
        this.r = z;
    }

    public void j(Bundle bundle) {
        if (bundle == null || bundle.keySet().size() <= 0) {
            return;
        }
        for (String str : bundle.keySet()) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    Bundle bundle2 = bundle.getBundle(str);
                    if (bundle2 == null) {
                        return;
                    }
                    String string = bundle2.getString("app_id", this.xt);
                    j(str, bundle2.getString("sdk_version"), bundle2.getString(PluginConstants.KEY_PLUGIN_VERSION), string);
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.vl.j(e);
                }
            }
        }
    }

    public boolean cw(int i) {
        if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
            String strXt = cw.j.xt("network_state", "");
            if (!TextUtils.isEmpty(strXt)) {
                String[] strArrSplit = strXt.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                if (strArrSplit.length > 0) {
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str) && String.valueOf(i).equals(str)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        Set<Integer> set = this.qv;
        return set != null && set.contains(Integer.valueOf(i));
    }

    public void j(int... iArr) {
        if (iArr == null) {
            return;
        }
        try {
            this.qv.clear();
            for (int i : iArr) {
                this.qv.add(Integer.valueOf(i));
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    private static final String j(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey())) {
                try {
                    jSONObject.putOpt(entry.getKey(), entry.getValue());
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.vl.j(e);
                }
            }
        }
        return jSONObject.toString();
    }

    public void j(Bitmap bitmap) {
        if (com.bytedance.sdk.openadsdk.core.multipro.xt.cw()) {
            String strJ = com.bytedance.sdk.component.utils.r.j(bitmap);
            if (!TextUtils.isEmpty(strJ)) {
                cw.j.j("pause_icon", strJ);
            }
        }
        this.jy = bitmap;
    }

    public void j(Function<SparseArray<Object>, Object> function) {
        if (this.f8154a != null) {
            return;
        }
        this.f8154a = function;
    }

    public boolean j(Context context) {
        if (com.bytedance.sdk.openadsdk.core.a.j.j().up()) {
            this.l = 2;
        } else {
            this.l = 1;
        }
        return this.l == 1;
    }

    public void j(long j2) {
        this.la = j2;
    }

    public void j(j.xt xtVar) {
        if (this.f8154a != null) {
            if (this.gq == null) {
                up upVar = new up();
                this.gq = upVar;
                upVar.j(this.f8154a);
            }
            this.gq.j(xtVar);
        }
    }

    public void j(r rVar) {
        this.gx = rVar;
    }
}
