package com.bytedance.sdk.openadsdk.core.live.j;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import anetwork.channel.util.RequestConstant;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.tl;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.jy.j;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.live.j.m;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.f;
import com.bytedance.sdk.openadsdk.core.tj.c;
import com.bytedance.sdk.openadsdk.core.tj.gx;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.qb;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.x;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.sun.jna.Callback;
import com.taobao.accs.utl.BaseMonitor;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ae extends m {
    protected String ae;
    private volatile Set<String> qv;
    private final AtomicBoolean g = new AtomicBoolean(false);
    public volatile com.bytedance.sdk.openadsdk.av.r tl = null;
    private volatile int oq = -5;
    private volatile boolean vl = false;
    private final long jy = System.currentTimeMillis();
    private volatile boolean ws = false;
    private long az = -1;

    public ae() {
        if (com.bytedance.sdk.openadsdk.l.ae.j()) {
            com.bytedance.sdk.openadsdk.l.ae.cw(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.live.j.ae.1
                @Override // java.lang.Runnable
                public void run() {
                    ae.this.g();
                }
            });
        } else {
            g();
        }
    }

    private Map av() {
        JSONObject jSONObjectCw;
        String strXt;
        Map map = new HashMap();
        map.put(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, v.getContext().getPackageName());
        gx gxVarXp = v.xt().xp();
        if (gxVarXp != null) {
            map.put("partner", gxVarXp.cw());
            map.put("p_secret", gxVarXp.r());
            map.put("g_appid", String.valueOf(gxVarXp.xt()));
        }
        map.put("channel", "csj_channel");
        map.put("debug", Boolean.valueOf(vl.cw()));
        map.put("ec_host_appid", "1371");
        HashMap map2 = new HashMap();
        if (!oq.i().tl()) {
            map2.put("enable_init_oaid", RequestConstant.FALSE);
        }
        if (!oq.i().up()) {
            map2.put("can_use_sensor", RequestConstant.FALSE);
        }
        if (oq.i().oq()) {
            String strJ = f.j(false);
            if (!oq.i().ae() || TextUtils.isEmpty(strJ)) {
                strXt = f.xt(this.tl);
            } else {
                map2.remove("enable_init_oaid");
                strXt = f.xt(strJ);
            }
            if (!TextUtils.isEmpty(strXt)) {
                map2.put("oaid_object", strXt);
            }
        }
        com.bytedance.sdk.openadsdk.core.p.xt xtVarAy = v.xt().ay();
        if (xtVarAy != null) {
            boolean zJ = xtVarAy.j();
            vl.j("TTLiveSDkBridge", "INIT_SUB_PROCESS=", Boolean.valueOf(zJ));
            map.put("sub_process", Boolean.valueOf(zJ));
        }
        map.put("c_control", oq.i().w());
        com.bytedance.sdk.openadsdk.core.p.xt xtVarAy2 = v.xt().ay();
        if (xtVarAy2 == null || (jSONObjectCw = xtVarAy2.cw()) == null) {
            j(map, map2);
        } else {
            Iterator<String> itKeys = jSONObjectCw.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map2.put(next, String.valueOf(jSONObjectCw.opt(next)));
            }
            map.put("live_tob_init_extra", map2);
        }
        return map;
    }

    private boolean az() {
        com.bytedance.sdk.openadsdk.core.p.oq oqVarXt = v.xt();
        gx gxVarXp = oqVarXt.xp();
        int iXt = oq.i().s().xt();
        return (gxVarXp == null || !gxVarXp.up() || !oqVarXt.id() || iXt == 4 || iXt == 5) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        ws();
        this.ae = j(v.getContext());
        oq.i().j("com.byted.live.lite", this.ae, this.up, null);
        if (v.xt().id()) {
            oq();
            this.az = com.bytedance.sdk.openadsdk.core.xt.j().xt("live_last_init_time", 0L);
        } else {
            this.oq = -4;
            vl.xt("TTLiveSDkBridge", "forbiddom init live");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        Object objXt = xt("getLiveSdkConfig");
        if (objXt == null || !(objXt instanceof JSONObject)) {
            return;
        }
        this.cw = (JSONObject) objXt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jy() {
        Object objApply;
        vl.j("TTLiveSDkBridge", "doInitLive");
        if (this.j == null) {
            this.j = oq.i().m(2);
        }
        boolean zBooleanValue = false;
        if (this.j != null) {
            this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(9).j(Void.class).j(0, new com.bytedance.sdk.openadsdk.core.live.xt.j(this)).xt());
        } else {
            vl.xt("TTLiveSDkBridge", "No bridge for live");
        }
        Function<SparseArray<Object>, Object> functionQb = oq.i().qb();
        if (functionQb != null && (objApply = functionQb.apply(com.bytedance.sdk.openadsdk.i.r.j().j(6).j(Boolean.class).j(0, "com.byted.live.lite").xt())) != null) {
            zBooleanValue = ((Boolean) objApply).booleanValue();
        }
        if (zBooleanValue && this.oq != 2) {
            this.oq = 1;
        }
        com.bytedance.sdk.openadsdk.tools.xt.cw(21, xt() > 0 ? "1" : "0");
        com.bytedance.sdk.openadsdk.tools.xt.cw(20, xt() != 2 ? "0" : "1");
    }

    private void oq() {
        if (this.ws) {
            vl.j("TTLiveSDkBridge", "tryLoad saas hasLoaded");
            return;
        }
        if (vl()) {
            this.ws = true;
            tl.cw().postDelayed(new g("live_init_delay") { // from class: com.bytedance.sdk.openadsdk.core.live.j.ae.2
                @Override // java.lang.Runnable
                public void run() {
                    ae.this.jy();
                }
            }, qv());
        } else {
            vl.j("TTLiveSDkBridge", "tryLoad saas failed mHasSaasMetaClicked = " + this.vl);
        }
    }

    private long qv() {
        com.bytedance.sdk.openadsdk.core.p.xt xtVarAy = v.xt().ay();
        long jXt = com.bytedance.sdk.openadsdk.core.p.r.j;
        if (xtVarAy != null) {
            jXt = xtVarAy.xt();
        }
        if (System.currentTimeMillis() - this.jy > jXt) {
            return 0L;
        }
        return jXt;
    }

    private boolean vl() {
        if (oq.i().oq() && this.tl == null) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.p.xt xtVarAy = v.xt().ay();
        if (xtVarAy != null) {
            if (xtVarAy.up()) {
                return this.vl;
            }
            return true;
        }
        if (com.bytedance.sdk.openadsdk.core.p.r.xt) {
            return this.vl;
        }
        return true;
    }

    private void ws() {
        Function<SparseArray<Object>, Object> functionQb = oq.i().qb();
        if (functionQb == null) {
            return;
        }
        a_((String) j(functionQb, 8, String.class));
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public boolean m() {
        return this.oq == 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public void r() {
        if (this.j == null || !m()) {
            return;
        }
        xt("warmingUpBeforeEnter");
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public JSONObject tl() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public int up() {
        Object objXt;
        return (this.j == null || !m() || (objXt = xt("hasAuthenticated")) == null || !(objXt instanceof Boolean)) ? false : ((Boolean) objXt).booleanValue() ? 2 : 1;
    }

    private String cw(int i) {
        char[] charArray = String.valueOf(i).toCharArray();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            sb.append(charArray[i2]);
            if (i2 < charArray.length - 1) {
                sb.append(".");
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public int xt() {
        return this.oq;
    }

    private String j(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null) {
                return null;
            }
            String string = applicationInfo.metaData.getString("ZEUS_PLUGIN_LIVE");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return cw(new JSONObject(string).optInt("apiVersionCode"));
        } catch (Throwable th) {
            vl.j(th);
            return null;
        }
    }

    private Object xt(String str) {
        if (this.oq != 2) {
            vl.xt("TTLiveSDkBridge", "callSimpleExpandMethod " + str + " failed for plugin state = " + this.oq);
            return null;
        }
        HashMap map = new HashMap();
        map.put("expand_method_name", str);
        if (this.j != null) {
            return this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(7).j(Void.class).j(0, map).xt());
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.j, com.bytedance.sdk.openadsdk.core.live.j.r
    public void r(n nVar) {
        if (nVar == null || this.vl || !up(nVar)) {
            return;
        }
        this.vl = true;
        g();
    }

    private boolean up(n nVar) {
        JSONObject jSONObjectOt = nVar.ot();
        if (jSONObjectOt == null) {
            return false;
        }
        if (jSONObjectOt.optInt("landing_type", 0) != 4 && TextUtils.isEmpty(nVar.re())) {
            return com.bytedance.sdk.openadsdk.core.live.up.j.j(nVar);
        }
        return true;
    }

    private boolean cw(String str) {
        if (str.startsWith("csj_saas")) {
            return true;
        }
        if (this.qv == null) {
            this.qv = new HashSet(11);
            this.qv.add("saas_easyplayable");
            this.qv.add("real_auth_status");
            this.qv.add("live_panel");
            this.qv.add("live_exit");
            this.qv.add("mnpl_user_close");
            this.qv.add("clickarea");
            this.qv.add("enterSection");
            this.qv.add("mini_playable_real_show");
            this.qv.add("mnpl_user_close");
            this.qv.add("mnpl_sdk_lifecycle_status");
        }
        return this.qv.contains(str);
    }

    private <T> T j(Function<SparseArray<Object>, Object> function, int i, Class<T> cls) {
        T t = (T) function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(i).j((Class<?>) cls).j(0, "com.byted.live.lite").xt());
        if (t != null) {
            return t;
        }
        return null;
    }

    private JSONObject xt(int i, String str) {
        c cVarYx;
        JSONArray jSONArrayTl;
        if (this.m != null && this.m.get() != null) {
            n nVar = this.m.get();
            if (TextUtils.equals(nVar.uv(), str) && (cVarYx = nVar.yx()) != null && (jSONArrayTl = cVarYx.tl()) != null && jSONArrayTl.length() != 0) {
                int length = jSONArrayTl.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayTl.optJSONObject(i2);
                    if (jSONObjectOptJSONObject.optInt("type") == i) {
                        return jSONObjectOptJSONObject;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.j, com.bytedance.sdk.openadsdk.core.live.j.r
    public void j() {
        if (this.g.get()) {
            vl.xt("TTLiveSDkBridge", "already init!");
            return;
        }
        if (this.oq != 5) {
            vl.xt("TTLiveSDkBridge", "plugin not Load! " + this.oq);
            return;
        }
        if (this.oq == 2) {
            vl.xt("TTLiveSDkBridge", "init started or successed:" + this.oq);
        } else {
            if (!az()) {
                vl.xt("TTLiveSDkBridge", "init live failed！ not valid env！");
                return;
            }
            if (!com.bytedance.sdk.openadsdk.core.live.up.xt.cw(this.up)) {
                com.bytedance.sdk.openadsdk.core.live.up.xt.r(this.up);
                return;
            }
            this.g.set(true);
            com.bytedance.sdk.openadsdk.core.live.up.xt.j(this.up);
            this.oq = 4;
            if (this.j != null) {
                vl.j("TTLiveSDkBridge", "liveSDkBridge init invoke 5500");
                this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(5).j(Void.class).j(0, av()).xt());
            }
            com.bytedance.sdk.openadsdk.core.live.up.xt.xt(this.up);
        }
    }

    public void xt(Map<String, String> map) {
        com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar;
        if (map == null || map.size() == 0) {
            return;
        }
        String str = map.get("type");
        String str2 = map.get("status");
        String str3 = map.get("open_uid");
        String str4 = map.get("task_key");
        if ("1".equals(str2) && !TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObjectOptJSONObject = xt(Integer.parseInt(str), str4).optJSONObject("extra");
                if (jSONObjectOptJSONObject == null) {
                    return;
                }
                String strOptString = jSONObjectOptJSONObject.optString(Callback.METHOD_NAME);
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(strOptString);
                if (TextUtils.isEmpty(jSONObject.optString("name")) || (xtVar = (com.bytedance.sdk.openadsdk.i.cw.j.xt) x.j(this.r, com.bytedance.sdk.openadsdk.i.cw.j.xt.class)) == null) {
                    return;
                }
                HashMap map2 = new HashMap();
                map2.put("open_uid", str3);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map2.put(next, jSONObject.opt(next));
                }
                xtVar.j(3, map2);
                return;
            } catch (Exception e) {
                vl.xt("TTLiveSDkBridge", "onTaskFinish parse extra error", e);
                return;
            }
        }
        vl.xt("TTLiveSDkBridge", "onTaskFinish status is :" + str2);
    }

    public void cw(Map<String, String> map) {
        com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar = (com.bytedance.sdk.openadsdk.i.cw.j.xt) x.j(this.r, com.bytedance.sdk.openadsdk.i.cw.j.xt.class);
        if (xtVar == null) {
            return;
        }
        xtVar.j(4, map);
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.j, com.bytedance.sdk.openadsdk.core.live.j.r
    public long cw() {
        return this.az;
    }

    private void j(Map map, Map<String, Object> map2) {
        map2.put("allow_apm_init", com.bytedance.sdk.openadsdk.core.p.r.cw);
        map2.put("allow_npth_init", com.bytedance.sdk.openadsdk.core.p.r.r);
        map2.put("allow_vlog_init", com.bytedance.sdk.openadsdk.core.p.r.up);
        map2.put("sec_init_use_thread", com.bytedance.sdk.openadsdk.core.p.r.m);
        map.put("live_tob_init_extra", map2);
    }

    public void j(int i, String str, boolean z) {
        this.oq = i;
        if (i == -3) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("msg", str);
                jSONObject.putOpt("pkg", "com.byted.live.lite");
            } catch (JSONException unused) {
            }
            ws.j().j(TTAdConstant.KEY_INIT_FOR_LIVE, jSONObject, (Throwable) null);
            return;
        }
        if (i == 1) {
            com.bytedance.sdk.openadsdk.tools.xt.cw(21, "1");
            return;
        }
        if (i != 2) {
            return;
        }
        if (!z) {
            ws.j().j(true);
        }
        com.bytedance.sdk.openadsdk.tools.xt.cw(21, "1");
        com.bytedance.sdk.openadsdk.tools.xt.cw(20, "1");
        ws();
        i();
        this.az = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.core.xt.j().j("live_last_init_time", this.az);
    }

    public void j(boolean z, String str) {
        String str2;
        com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar;
        com.bytedance.sdk.openadsdk.l.ae.j(new g("getLiveSdk") { // from class: com.bytedance.sdk.openadsdk.core.live.j.ae.3
            @Override // java.lang.Runnable
            public void run() {
                ae.this.i();
            }
        });
        if (this.m != null && this.m.get() != null) {
            com.bytedance.sdk.openadsdk.core.jy.cw.j(z ? 2 : 1, this.xt != null ? this.xt : "", this.m.get());
        }
        if (!z || (str2 = this.r) == null || (xtVar = (com.bytedance.sdk.openadsdk.i.cw.j.xt) x.j(str2, com.bytedance.sdk.openadsdk.i.cw.j.xt.class)) == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("open_uid", str);
        xtVar.j(1, map);
        j(10002, this.r);
    }

    private JSONObject j(int i, String str) {
        JSONObject jSONObjectXt = xt(i, str);
        if (jSONObjectXt != null) {
            try {
                jSONObjectXt.putOpt("status", 1);
            } catch (JSONException unused) {
            }
            n nVar = this.m.get();
            if (nVar != null) {
                com.bytedance.sdk.openadsdk.core.live.r.j.j(str, nVar.fs() + HXBridgeUtil.UNDERLINE_STR + i);
            }
        }
        return jSONObjectXt;
    }

    public void j(Map<String, String> map) {
        String str = map.get("label");
        final String str2 = map.get("req_id");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!cw(str)) {
            vl.xt("TTLiveSDkBridge", "not valid label " + str);
            return;
        }
        n nVar = this.m != null ? this.m.get() : null;
        final String str3 = map.get("ad_extra_data");
        com.bytedance.sdk.openadsdk.m.j.j jVar = new com.bytedance.sdk.openadsdk.m.j.j() { // from class: com.bytedance.sdk.openadsdk.core.live.j.ae.4
            @Override // com.bytedance.sdk.openadsdk.m.j.j
            public void j(JSONObject jSONObject) throws JSONException {
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                JSONObject jSONObject2 = new JSONObject(str3);
                jSONObject2.put("req_id", str2);
                jSONObject.put("ad_extra_data", jSONObject2);
            }
        };
        if (nVar != null) {
            com.bytedance.sdk.openadsdk.core.jy.cw.j(nVar, this.xt, str, jVar);
            String strEj = nVar.ej();
            if (TextUtils.equals(strEj, str2)) {
                return;
            }
            j(str2, str, "mate req is " + strEj);
            return;
        }
        new j.C0338j().j(this.xt).xt(str).j(jVar);
        j(str2, str, TTAdConstant.MATE_IS_NULL_MSG);
    }

    private void j(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("req_id", str);
            jSONObject.putOpt("label", str2);
            jSONObject.putOpt("mesage", str3);
        } catch (JSONException unused) {
        }
        ws.j().j("reportPangleEvent", jSONObject, (Throwable) null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.m, com.bytedance.sdk.openadsdk.core.live.j.r
    public int j(final n nVar, final cw cwVar, final String str) {
        if (nVar == null) {
            return 0;
        }
        final String strQb = nVar.qb();
        if (TextUtils.isEmpty(strQb)) {
            return 0;
        }
        if (this.oq != 2) {
            return -1;
        }
        this.xt = str;
        this.m = new SoftReference<>(nVar);
        qb qbVarUw = nVar.uw();
        if (2 != up() && qbVarUw != null) {
            boolean z = qbVarUw.r() == 1;
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final boolean z2 = z;
            if (j(nVar, new m.j() { // from class: com.bytedance.sdk.openadsdk.core.live.j.ae.5
                @Override // com.bytedance.sdk.openadsdk.core.live.j.m.j
                public void j(boolean z3) {
                    boolean z4;
                    if (atomicBoolean.compareAndSet(false, true)) {
                        ae.this.j(nVar, cwVar, strQb, z3, z2, str, 1);
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    ws.j().j(nVar, System.currentTimeMillis() - jCurrentTimeMillis, z3, z4);
                }
            }, true)) {
                long jUp = qbVarUw.up();
                if (jUp <= 0) {
                    return 2;
                }
                final boolean z3 = z;
                tl.xt().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.live.j.ae.6
                    @Override // java.lang.Runnable
                    public void run() {
                        if (atomicBoolean.compareAndSet(false, true)) {
                            ae.this.j(nVar, cwVar, strQb, false, z3, str, 2);
                        }
                    }
                }, jUp);
                return 2;
            }
        }
        int iJ = j(strQb);
        j(iJ, nVar, false, 0);
        return iJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(n nVar, cw cwVar, String str, boolean z, boolean z2, String str2, int i) {
        int iJ = j(str);
        vl.j("TTLiveSDkBridge", "auth result:" + z + ", schema handle:" + iJ);
        j(iJ, nVar, z, i);
        if (iJ != 1) {
            if (cwVar != null) {
                cwVar.j(iJ);
            }
        } else {
            if (z || !z2) {
                return;
            }
            new com.bytedance.sdk.openadsdk.core.live.cw.j().j(str2).j(v.getContext(), nVar);
        }
    }

    private void j(int i, n nVar, boolean z, int i2) {
        if (nVar == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("handle_result", Integer.valueOf(i));
            jSONObject.put("req_id", nVar.ej());
            jSONObject.put(BaseMonitor.ALARM_POINT_AUTH, z);
            qb qbVarUw = nVar.uw();
            if (qbVarUw != null) {
                jSONObject.put("saas_info", qbVarUw.j());
            }
            jSONObject.put("status", i2);
            jSONObject.put("ext", nVar.os());
        } catch (Exception unused) {
        }
        ws.j().xt(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.live.j.r
    public void j(com.bytedance.sdk.openadsdk.av.r rVar) {
        this.tl = rVar;
        g();
    }
}
