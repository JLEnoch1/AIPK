package com.bytedance.msdk.core;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.api.r.m;
import com.bytedance.msdk.api.r.ws;
import com.bytedance.msdk.core.g.up;
import com.bytedance.msdk.tl.ch;
import com.bytedance.msdk.tl.l;
import com.bytedance.msdk.tl.rn;
import com.bytedance.msdk.tl.tj;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.i.r;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import defpackage.o95;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static final j rh = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f8072a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f8073c;
    private boolean ch;
    private String cw;
    private com.bytedance.msdk.j.cw.cw ed;
    private boolean g;
    private com.bytedance.msdk.api.r.j.g.j gq;
    private long gx;
    private boolean h;
    private ws hh;
    private String jy;
    private String l;
    private String la;
    private m mi;
    private final Map<String, Integer> n;
    private final Map<String, Float> nd;
    private int[] ol;
    private String oq;
    private boolean p;
    private Map<String, String> qv;
    private String r;
    private boolean rn;
    private JSONObject s;
    private String tl;
    private List<String> v;
    private String vl;
    private PluginValueSet wq;
    private boolean x;
    private String[] xt;
    private int j = 0;
    private boolean up = true;
    private boolean m = false;
    private boolean ae = false;
    private Set<String> ws = new HashSet();
    private Map<String, Map<String, String>> az = new HashMap();
    private Map<String, Map<String, String>> av = new HashMap();
    private boolean i = false;
    private final Map<String, Object> w = new tj();
    private long kt = -1;
    private Map<String, Object> tj = new ConcurrentHashMap();
    private Map<String, Object> f = new ConcurrentHashMap();
    private int uf = -1;

    private j() {
        HashMap map = new HashMap();
        this.n = map;
        this.nd = new ConcurrentHashMap();
        if (xt.xt().ed()) {
            map.put(MediationConstant.KEY_USE_POLICY_AD_GAP, 1);
            map.put(MediationConstant.KEY_USE_POLICY_AD_LOAD, 1);
            map.put(MediationConstant.KEY_USE_POLICY_SECTION_ID, 1);
            map.put(MediationConstant.KEY_USE_POLICY_PAGE_ID, 1);
            map.put("custom", 1);
        }
    }

    public static j qv() {
        return rh;
    }

    public String a() {
        return this.vl;
    }

    public boolean ae() {
        return this.g;
    }

    public String av() {
        return this.oq;
    }

    public boolean az() {
        return this.ae;
    }

    public boolean c() {
        return this.f8072a;
    }

    public boolean ch() {
        try {
            if ("com.union_test.toutiao".equals(xt.getContext().getPackageName()) && "5001121".equals(this.cw)) {
                return true;
            }
            if ("com.pangolin_demo.toutiao".equals(xt.getContext().getPackageName()) && "5001121".equals(this.cw)) {
                return true;
            }
            if ("com.bytedance.mediation_demo".equals(xt.getContext().getPackageName()) && "5001121".equals(this.cw)) {
                return true;
            }
            if ("com.msdk.qa.monkey".equals(xt.getContext().getPackageName()) && "5001121".equals(this.cw)) {
                return true;
            }
            if (xt.getContext().getPackageName().contains("com.bytedance.mediation_demo_csj")) {
                return "5001121".equals(this.cw);
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public long cw() {
        long j = this.kt;
        if (j != -1) {
            return j;
        }
        long jXt = com.bytedance.msdk.ae.xt.j.j().xt();
        this.kt = jXt;
        return jXt;
    }

    public JSONObject ed() {
        return this.s;
    }

    public int f() {
        return this.j;
    }

    public boolean g() {
        return "com.bytedance.mediation_demo_csj".equals(xt.getContext().getPackageName()) && oq();
    }

    public Map<String, Object> gq() {
        return this.f;
    }

    public String gx() {
        return this.l;
    }

    public void h() {
        this.hh = ws.j(qv().xt());
    }

    public com.bytedance.msdk.api.r.j.g.j hh() {
        return this.gq;
    }

    public Map<String, String> i() {
        return this.qv;
    }

    public void j(boolean z) {
        this.i = z;
    }

    public boolean jy() {
        return this.rn;
    }

    public boolean kt() {
        return this.m;
    }

    public m l() {
        return this.mi;
    }

    public Map<String, Object> la() {
        return this.tj;
    }

    public String m() {
        return this.la;
    }

    public int[] mi() {
        return this.ol;
    }

    public boolean n() {
        return this.p;
    }

    public boolean nd() {
        return this.h;
    }

    public PluginValueSet ol() {
        PluginValueSet pluginValueSet = this.wq;
        return pluginValueSet != null ? pluginValueSet : o95.a().k();
    }

    public boolean oq() {
        String path = com.bytedance.sdk.openadsdk.api.plugin.xt.cw(xt.getContext()).getPath();
        if (this.uf < 0) {
            if (new File(path + "/e2e.text").exists()) {
                this.uf = 1;
            } else {
                this.uf = 0;
            }
        }
        return this.uf > 0;
    }

    public ws p() {
        if (this.hh == null) {
            this.hh = ws.j(qv().xt());
        }
        return this.hh;
    }

    public Map<String, Integer> r() {
        return this.n;
    }

    public Map<String, Object> rh() {
        this.w.put(MediationConstant.KEY_GM_USB, up.up());
        return this.w;
    }

    public List<String> rn() {
        return this.v;
    }

    public boolean s() {
        String strJ = rn.j();
        return "com.union_test.toutiao".equals(strJ) || "com.bytedance.mediation_demo".equals(strJ) || "com.msdk.qa.monkey".equals(strJ);
    }

    public String tj() {
        return this.r;
    }

    public String tl() {
        if (("com.union_test.toutiao".equals(xt.getContext().getPackageName()) && "5001121".equals(this.cw)) || ("com.bytedance.mediation_demo".equals(xt.getContext().getPackageName()) && "5001121".equals(this.cw))) {
            try {
                return l.j("tt_mediation_ppe_info", xt.getContext()).xt("tt_ppe_content");
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public boolean uf() {
        return this.ch;
    }

    public long up() {
        return this.gx;
    }

    public String[] v() {
        return this.xt;
    }

    public String vl() {
        return this.cw;
    }

    public String w() {
        return this.tl;
    }

    public boolean wq() {
        return this.x;
    }

    public boolean ws() {
        return this.up;
    }

    public String x() {
        if (!TextUtils.isEmpty(this.jy)) {
            return this.jy;
        }
        String strJ = l.j((String) null, xt.getContext()).j();
        this.jy = strJ;
        if (!TextUtils.isEmpty(strJ)) {
            return this.jy;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        l.j((String) null, xt.getContext()).j(strValueOf);
        this.jy = strValueOf;
        return strValueOf;
    }

    public com.bytedance.msdk.j.cw.cw xt() {
        if (this.ed == null) {
            r rVarJ = r.j();
            com.bytedance.msdk.m.xt.up.j(rVarJ);
            this.ed = com.bytedance.msdk.j.cw.cw.j(rVarJ.xt());
        }
        return this.ed;
    }

    public Object z() {
        return this.f8073c;
    }

    private static void g(String str) {
        ch.j(str, "appid不能为空");
    }

    public void ae(String str) {
        this.vl = str;
    }

    public boolean j() {
        return this.i;
    }

    public void m(boolean z) {
        this.m = z;
    }

    public void qv(boolean z) {
        this.h = z;
    }

    public void r(boolean z) {
        this.ae = z;
    }

    public void up(String str) {
        this.oq = str;
    }

    public void ae(boolean z) {
        this.x = z;
    }

    public void cw(String str) {
        g(str);
        this.cw = str;
    }

    public void g(boolean z) {
        this.f8072a = z;
    }

    public void j(String str, float f) {
        this.nd.put(str, Float.valueOf(f));
    }

    public void m(String str) {
        if (TextUtils.isEmpty(str)) {
            str = j(xt.getContext());
        }
        this.r = str;
    }

    public void r(String str) {
        this.tl = str;
    }

    public void up(boolean z) {
        this.up = z;
    }

    public float j(String str) {
        return this.nd.get(str).floatValue();
    }

    public void tl(boolean z) {
        this.ch = z;
        if (z) {
            try {
                Class.forName("com.bykv.vk.openvk.TTVfSdk");
            } catch (ClassNotFoundException e) {
                this.ch = false;
                vl.j(e);
            }
        }
    }

    public void cw(boolean z) {
        this.rn = z;
    }

    public void j(long j) {
        com.bytedance.msdk.ae.xt.j.j().j(j);
    }

    public void cw(Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        this.f.putAll(map);
    }

    public void j(Map<String, String> map) {
        this.qv = map;
    }

    public void xt(long j) {
        this.gx = j;
    }

    public void j(int... iArr) {
        this.ol = iArr;
    }

    public void xt(String str) {
        this.la = str;
    }

    public static String j(Context context) {
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getApplicationInfo().packageName, 0);
            return (String) (applicationInfo != null ? packageManager.getApplicationLabel(applicationInfo) : "");
        } catch (Throwable th) {
            vl.j(th);
            return "";
        }
    }

    public void oq(boolean z) {
        this.p = z;
    }

    public void tl(String str) {
        this.l = str;
    }

    public void xt(boolean z) {
        this.g = z;
    }

    public void xt(Map<String, Object> map) {
        if (map == null || map.size() == 0) {
            return;
        }
        this.tj.putAll(map);
    }

    public void j(int i) {
        this.j = i;
    }

    public void j(String[] strArr) {
        this.xt = strArr;
    }

    public void j(m mVar, boolean z) {
        boolean zEquals;
        if (!z) {
            m mVar2 = this.mi;
            if (mVar2 == null && mVar == null) {
                zEquals = true;
            } else {
                zEquals = (mVar2 == null || mVar == null) ? false : mVar2.equals(mVar);
            }
            this.mi = mVar;
            if (zEquals) {
                return;
            }
            com.bytedance.msdk.core.ws.xt.j(xt.xt()).j().j(3);
            return;
        }
        this.mi = mVar;
    }

    public void j(List<String> list) {
        this.v = list;
    }

    public void j(JSONObject jSONObject) {
        this.s = jSONObject;
    }

    public void j(PluginValueSet pluginValueSet) {
        this.wq = pluginValueSet;
    }

    public void j(com.bytedance.msdk.api.r.j.g.j jVar) {
        this.gq = jVar;
    }

    public void j(Object obj) {
        this.f8073c = obj;
    }
}
