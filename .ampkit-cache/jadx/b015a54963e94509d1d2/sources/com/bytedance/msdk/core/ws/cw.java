package com.bytedance.msdk.core.ws;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bytedance.msdk.api.r.av;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.core.oq.r;
import com.bytedance.msdk.core.tl.ws;
import com.bytedance.msdk.j.up.m;
import com.bytedance.msdk.m.xt.up;
import com.bytedance.msdk.tl.l;
import com.bytedance.msdk.tl.rn;
import com.bytedance.msdk.tl.x;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.netease.nimlib.sdk.SDKOptions;
import com.umeng.analytics.pro.bt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements j {
    private String ae;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8079c;
    private String cw;
    private com.bytedance.msdk.core.cw.xt e;
    private String g;
    private String gx;
    private long i;
    private int jy;
    private String m;
    private int n;
    private int nd;
    private int oq;
    private int p;
    private String qv;
    private long r;
    private com.bytedance.msdk.core.xt.xt rh;
    private boolean ry;
    private String tl;
    private long up;
    private String vl;
    private long w;
    private com.bytedance.msdk.core.m.xt zz;
    private int j = 259200000;
    private final List<Object> xt = new CopyOnWriteArrayList();
    private String ws = null;
    private int az = 0;
    private String av = "log-api.pangolin-sdk-toutiao.com/service/2/app_log/";
    private int mi = Integer.MAX_VALUE;
    private final List<av> kt = new CopyOnWriteArrayList();
    private Map<String, Boolean> tj = new HashMap();
    private final AtomicBoolean f = new AtomicBoolean(false);
    private final AtomicBoolean v = new AtomicBoolean(false);
    private int x = 0;
    private Map<String, String> ch = new ConcurrentHashMap();
    private Map<String, List<String>> s = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f8077a = 0.0d;
    private boolean l = false;
    private Map<String, com.bytedance.msdk.core.oq.cw> h = new ConcurrentHashMap();
    private int la = 0;
    private final Map<String, List<com.bytedance.msdk.core.oq.cw>> gq = new ConcurrentHashMap();
    private final Map<String, r> rn = new ConcurrentHashMap();
    private final Map<String, Integer> wq = new ConcurrentHashMap();
    private final Map<String, Integer> uf = new ConcurrentHashMap();
    private int ed = 0;
    private int ol = 0;
    private int hh = 0;
    private int z = 0;
    private int hl = 0;
    private int q = 0;
    private int qb = 0;
    private boolean ya = false;
    private boolean sm = false;
    private boolean xq = false;
    private boolean k = false;
    private int ff = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public void kc() {
        com.bytedance.msdk.core.qv.j.j().up();
        if (p()) {
            Iterator<av> it = this.kt.iterator();
            while (it.hasNext()) {
                it.next().j();
            }
            this.kt.clear();
        }
    }

    private boolean zz() {
        Boolean bool = this.tj.get("active_control");
        return bool == null || !bool.booleanValue();
    }

    public int b() {
        return this.j;
    }

    public boolean c() {
        return this.f8078b == 1;
    }

    public int e() {
        com.bytedance.msdk.core.xt.xt xtVar = this.rh;
        if (xtVar != null) {
            return xtVar.j();
        }
        return 0;
    }

    public boolean ed() {
        return this.nd == 1;
    }

    public boolean ff() {
        return this.z == 1 && this.hl == 2;
    }

    public com.bytedance.msdk.core.xt.xt gx() {
        return this.rh;
    }

    public boolean hh() {
        return this.f8079c == 1;
    }

    public boolean hl() {
        return this.la == 1;
    }

    public boolean k() {
        return this.z == 1 && this.hl == 1;
    }

    public com.bytedance.msdk.core.cw.xt n() {
        if (c()) {
            return this.e;
        }
        return null;
    }

    public boolean nd() {
        return this.p == 1;
    }

    public Map<String, com.bytedance.msdk.core.oq.cw> ol() {
        return this.h;
    }

    public Map<String, Integer> q() {
        return this.wq;
    }

    public Map<String, Integer> qb() {
        return this.uf;
    }

    public int rh() {
        return this.p;
    }

    public boolean ry() {
        com.bytedance.msdk.j.up.cw.xt("TMe", "enable_bid_result_return = " + this.z);
        com.bytedance.msdk.j.up.cw.xt("TMe", "enable_bid_result_return_for_ks = " + this.q);
        return this.z == 1 && this.q == 1;
    }

    public int sm() {
        return this.hh;
    }

    public boolean xq() {
        com.bytedance.msdk.j.up.cw.xt("TMe", "enable_bid_result_return = " + this.z);
        com.bytedance.msdk.j.up.cw.xt("TMe", "enable_bid_result_return_for_baidu = " + this.hl);
        return k() || ff();
    }

    public int ya() {
        return this.ol;
    }

    public String z() {
        return this.gx;
    }

    private void oq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.wq.clear();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.wq.put(next, Integer.valueOf(jSONObject.optInt(next)));
        }
    }

    private void qv(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.uf.clear();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.uf.put(next, Integer.valueOf(jSONObject.optInt(next)));
        }
    }

    public long a() {
        return com.bytedance.msdk.ae.j.j.j().cw();
    }

    public boolean ae() {
        return this.f.get();
    }

    public boolean av() {
        if (!zz()) {
            return false;
        }
        Boolean bool = this.tj.get("type_interaction_control");
        return bool == null || !bool.booleanValue();
    }

    public boolean az() {
        if (!zz()) {
            return false;
        }
        Boolean bool = this.tj.get("type_banner_control");
        return bool == null || !bool.booleanValue();
    }

    public boolean ch() {
        return Integer.valueOf(this.qv).intValue() > 1;
    }

    public boolean cw() {
        return this.sm;
    }

    public boolean f() {
        if (!zz()) {
            return false;
        }
        Boolean bool = this.tj.get("type_native_control");
        return bool == null || !bool.booleanValue();
    }

    public String g() {
        return this.g;
    }

    public Map<String, String> gq() {
        return this.ch;
    }

    public boolean h() {
        if (this.mi == Integer.MAX_VALUE) {
            this.mi = 1;
        }
        return this.mi == 1;
    }

    public boolean i() {
        if (!zz()) {
            return false;
        }
        Boolean bool = this.tj.get("type_interactionfull_control");
        return bool == null || !bool.booleanValue();
    }

    public int j() {
        return this.qb;
    }

    public String jy() {
        return this.ws;
    }

    public boolean kt() {
        if (!zz()) {
            return false;
        }
        Boolean bool = this.tj.get("type_reward_control");
        return bool == null || !bool.booleanValue();
    }

    public boolean l() {
        return (com.bytedance.msdk.ae.j.cw.j().cw() || com.bytedance.msdk.ae.j.xt.j().cw()) ? false : true;
    }

    public boolean la() {
        return this.x == 1;
    }

    public boolean m() {
        return this.ff == 1;
    }

    public boolean mi() {
        if (!zz()) {
            return false;
        }
        Boolean bool = this.tj.get("type_feed_control");
        return bool == null || !bool.booleanValue();
    }

    public boolean p() {
        if (TextUtils.isEmpty(com.bytedance.msdk.core.j.qv().vl())) {
            return false;
        }
        com.bytedance.msdk.j.up.cw.xt("TTMediationSDK_SDK_Init", "--==----- isConfigLoadAndAdnInit: " + ae());
        if (com.bytedance.msdk.ae.j.cw.j().cw() || !ae()) {
            com.bytedance.msdk.j.up.cw.xt("TTMediationSDK_SDK_Init", "--==----- isConfigLoadAndAdnInit 2");
            return false;
        }
        com.bytedance.msdk.j.up.cw.xt("TTMediationSDK_SDK_Init", "--==----- isConfigLoadAndAdnInit 1");
        return true;
    }

    public boolean r() {
        return this.xq;
    }

    public Map<String, List<String>> rn() {
        return this.s;
    }

    public int s() {
        return com.bytedance.msdk.ae.j.j.j().xt();
    }

    public boolean tj() {
        if (!zz()) {
            return false;
        }
        Boolean bool = this.tj.get("type_full_control");
        return bool == null || !bool.booleanValue();
    }

    public String tl() {
        return this.tl;
    }

    public boolean uf() {
        return this.n == 1;
    }

    public boolean up() {
        return this.k;
    }

    public boolean v() {
        return this.oq > 0;
    }

    public boolean vl() {
        return this.jy == 1;
    }

    public boolean w() {
        if (!zz()) {
            return false;
        }
        Boolean bool = this.tj.get("type_splash_control");
        return bool == null || !bool.booleanValue();
    }

    public double wq() {
        return this.f8077a;
    }

    public boolean ws() {
        if (!zz()) {
            return false;
        }
        Boolean bool = this.tj.get("ad_event_control");
        return bool == null || !bool.booleanValue();
    }

    public boolean x() {
        try {
            return Integer.valueOf(this.qv).intValue() > 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean xt() {
        return this.ya;
    }

    private void ae(String str) {
        try {
            com.bytedance.msdk.core.admanager.reward.rewardagain.cw.j(new JSONArray(str));
        } catch (JSONException e) {
            vl.j(e);
        }
    }

    private String g(JSONObject jSONObject) {
        this.tj.clear();
        if (jSONObject == null) {
            return null;
        }
        try {
            if (jSONObject.optBoolean("ad_event_control")) {
                this.tj.put("ad_event_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_banner_control")) {
                this.tj.put("type_banner_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_interaction_control")) {
                this.tj.put("type_interaction_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_interactionfull_control")) {
                this.tj.put("type_interactionfull_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_splash_control")) {
                this.tj.put("type_splash_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_feed_control")) {
                this.tj.put("type_feed_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_reward_control")) {
                this.tj.put("type_reward_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_full_control")) {
                this.tj.put("type_full_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_native_control")) {
                this.tj.put("type_native_control", Boolean.TRUE);
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    private String m(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        this.jy = jSONObject.optInt("fetch_ad_type", 0);
        return jSONObject.toString();
    }

    private String r(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return "";
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray(next);
                if (jSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        arrayList.add(com.bytedance.msdk.core.oq.cw.j(next, jSONArray.optJSONObject(i)));
                    }
                    this.gq.put(next, arrayList);
                }
            } catch (Exception e) {
                vl.j(e);
            }
        }
        return jSONObject.toString();
    }

    private void tl(String str) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(new JSONObject(str).optString("app_ab_params")).optJSONObject("mediation_settings");
            if (jSONObjectOptJSONObject != null) {
                this.ed = jSONObjectOptJSONObject.optInt("ad_request_optmize");
                boolean z = true;
                this.ya = jSONObjectOptJSONObject.optInt("applog_cypher") == 2;
                this.sm = jSONObjectOptJSONObject.optInt("reward_cypher") == 2;
                this.xq = jSONObjectOptJSONObject.optInt("config_cypher") == 2;
                if (jSONObjectOptJSONObject.optInt("exchange_cypher") != 2) {
                    z = false;
                }
                this.k = z;
            }
        } catch (Throwable unused) {
        }
    }

    private String up(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.h.put(next, com.bytedance.msdk.core.oq.cw.j(next, jSONObject.optJSONObject(next)));
        }
        return jSONObject.toString();
    }

    public boolean cw(String str) {
        return com.bytedance.msdk.ae.j.xt.j().xt(str);
    }

    public com.bytedance.msdk.core.oq.xt j(String str, int i, int i2) {
        return com.bytedance.msdk.ae.j.cw.j().j(str, i, i2);
    }

    public void xt(boolean z) {
        this.xq = z;
    }

    private String cw(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        this.e = new com.bytedance.msdk.core.cw.xt(jSONObject);
        return jSONObject.toString();
    }

    public long j(int i, String str) {
        com.bytedance.msdk.core.oq.xt xtVarJ = j(str, i, 101);
        return xtVarJ != null ? xtVarJ.gx() : SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL;
    }

    public com.bytedance.msdk.core.oq.j xt(String str) {
        return com.bytedance.msdk.ae.j.xt.j().j(str);
    }

    private String xt(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        this.rh = new com.bytedance.msdk.core.xt.xt(jSONObject);
        return jSONObject.toString();
    }

    public List<com.bytedance.msdk.core.oq.cw> m(String str) {
        return this.gq.get(str);
    }

    private void ae(JSONObject jSONObject) {
        this.ch.clear();
        this.x = 0;
        if (jSONObject == null) {
            return;
        }
        this.x = jSONObject.optInt("if_sample", 0);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("call_stack_path");
        if (jSONObjectOptJSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                if (itKeys != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String strOptString = jSONObjectOptJSONObject.optString(next);
                        if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(strOptString)) {
                            this.ch.put(next, strOptString);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    private String cw(JSONArray jSONArray) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        if (jSONArray != null) {
            ConcurrentHashMap<String, List<com.bytedance.msdk.core.tl.xt>> concurrentHashMap = new ConcurrentHashMap<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString(MediationConstant.EXTRA_ADN_NAME);
                    if (!TextUtils.isEmpty(strOptString) && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("break_request_error_code")) != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("rit_list")) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                            arrayList.add(jSONArrayOptJSONArray.optString(i2));
                        }
                        com.bytedance.msdk.core.tl.xt xtVar = new com.bytedance.msdk.core.tl.xt();
                        xtVar.j(jSONObjectOptJSONObject.optLong("break_request_duration"));
                        xtVar.j(arrayList);
                        ArrayList arrayList2 = new ArrayList();
                        for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                            arrayList2.add(jSONArrayOptJSONArray2.optString(i3));
                        }
                        xtVar.xt(arrayList2);
                        List<com.bytedance.msdk.core.tl.xt> arrayList3 = concurrentHashMap.get(strOptString);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                        }
                        arrayList3.add(xtVar);
                        concurrentHashMap.put(strOptString, arrayList3);
                    }
                }
            }
            ws.j().j(concurrentHashMap);
            return jSONArray.toString();
        }
        ws.j().j(null);
        return null;
    }

    public com.bytedance.msdk.core.oq.j j(String str) {
        return com.bytedance.msdk.ae.j.xt.j().j(str);
    }

    public boolean j(String str, String str2, int i) {
        List<oq> listOl;
        com.bytedance.msdk.core.oq.xt xtVarJ = com.bytedance.msdk.ae.j.cw.j().j(str, i, 101);
        if (xtVarJ == null || (listOl = xtVarJ.ol()) == null) {
            return false;
        }
        for (oq oqVar : listOl) {
            if (oqVar != null && TextUtils.equals(oqVar.w(), str2)) {
                return oqVar.c();
            }
        }
        return false;
    }

    public boolean xt(String str, int i) {
        return (com.bytedance.msdk.ae.j.xt.j().cw() || com.bytedance.msdk.ae.j.cw.j().cw() || com.bytedance.msdk.ae.j.cw.j().j(str, i, 101) == null) ? false : true;
    }

    public String oq() {
        if (this.cw == null) {
            this.cw = com.bytedance.msdk.ae.j.j().xt("etag");
        }
        return this.cw;
    }

    public String qv() {
        return this.av;
    }

    private String xt(JSONArray jSONArray) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONArray != null) {
            ConcurrentHashMap<String, com.bytedance.msdk.core.tl.xt> concurrentHashMap = new ConcurrentHashMap<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("break_request_error_code")) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        arrayList.add(jSONArrayOptJSONArray.optString(i2));
                    }
                    com.bytedance.msdk.core.tl.xt xtVar = new com.bytedance.msdk.core.tl.xt();
                    xtVar.j(jSONObjectOptJSONObject.optLong("break_request_duration"));
                    xtVar.j(arrayList);
                    concurrentHashMap.put(jSONObjectOptJSONObject.optString(MediationConstant.EXTRA_ADN_NAME), xtVar);
                }
            }
            com.bytedance.msdk.core.tl.cw.j().j(concurrentHashMap);
            return jSONArray.toString();
        }
        com.bytedance.msdk.core.tl.cw.j().j(null);
        return null;
    }

    public r up(String str) {
        return this.rn.get(str);
    }

    private void tl(JSONObject jSONObject) {
        this.s.clear();
        if (jSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                if (itKeys != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                        ArrayList arrayList = new ArrayList();
                        if (jSONArrayOptJSONArray != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                if (jSONArrayOptJSONArray.get(i) != null) {
                                    arrayList.add(jSONArrayOptJSONArray.get(i).toString());
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(next) && !arrayList.isEmpty()) {
                            this.s.put(next, arrayList);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public boolean j(String str, int i) {
        com.bytedance.msdk.core.oq.xt xtVarJ;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return com.bytedance.msdk.ae.j.cw.j().cw() || (xtVarJ = com.bytedance.msdk.ae.j.cw.j().j(str, i, 101)) == null || xtVarJ.wq() == i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.bytedance.msdk.core.m.xt, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r2v14 */
    @Override // com.bytedance.msdk.core.ws.j
    public void j(JSONObject jSONObject, final boolean z) {
        ?? r2;
        cw cwVar;
        boolean z2;
        if (jSONObject == null) {
            return;
        }
        try {
            String strOptString = jSONObject.optString("app_abtest");
            this.ws = strOptString;
            tl(strOptString);
            this.qb = jSONObject.optInt("is_trusteeship_monetize");
            this.ff = jSONObject.optInt("share_cache_enable");
            this.cw = jSONObject.optString("etag");
            this.r = jSONObject.optLong("max_age");
            this.up = System.currentTimeMillis() + this.r;
            this.m = jSONObject.optString("ab_version");
            this.ae = jSONObject.optString("ab_params");
            this.tl = jSONObject.optString(bt.O);
            this.g = jSONObject.optString("transparent_params");
            this.p = jSONObject.optInt("if_test");
            this.oq = jSONObject.optInt("if_get_detail_return");
            this.qv = jSONObject.optString("ecpm_precision_level");
            this.vl = jSONObject.optString("fetch_primerit_level");
            final String strOptString2 = jSONObject.optString("url");
            this.az = jSONObject.optInt("innerLog", 0);
            this.av = jSONObject.optString("app_log_url", "log-api.pangolin-sdk-toutiao.com/service/2/app_log/");
            this.i = jSONObject.optLong("break_request_times", 0L);
            this.w = jSONObject.optLong("break_request_hold_time", ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT);
            this.f8079c = jSONObject.optInt("ex_info", 0);
            this.gx = jSONObject.optString("ex_");
            this.la = jSONObject.optInt("if_enable_label", 0);
            this.j = jSONObject.optInt("ecpm_ttl", 259200000);
            int iOptInt = jSONObject.optInt("support_tnc", Integer.MAX_VALUE);
            this.mi = iOptInt;
            if (iOptInt != 0 && iOptInt != 1) {
                this.mi = 1;
            }
            this.f8077a = jSONObject.optDouble("custom_adn_sample_ratio", 0.0d);
            int iOptInt2 = jSONObject.optInt("enable_label_return", 0);
            this.n = iOptInt2;
            if (iOptInt2 != 0 && iOptInt2 != 1) {
                this.n = 0;
            }
            this.nd = jSONObject.optInt("dynamic_policy_enable", 0);
            com.bytedance.msdk.j.up.cw.xt("DynamicPolicy", "mDynamicPolicyEnable=" + this.nd);
            int i = this.nd;
            if (i != 0 && i != 1) {
                this.nd = 0;
            }
            int i2 = this.ol;
            int i3 = this.hh;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("p_c");
            if (jSONObjectOptJSONObject != null) {
                this.ol = jSONObjectOptJSONObject.optInt("l_p_a", 0);
                this.hh = jSONObjectOptJSONObject.optInt("l_p_r", 0);
            } else {
                this.ol = 0;
                this.hh = 0;
            }
            if (i2 != this.ol || i3 != this.hh) {
                up.j();
            }
            com.bytedance.msdk.core.ae.j.j().j(this.i, this.w);
            this.z = jSONObject.optInt("enable_bid_result_return", 0);
            this.hl = jSONObject.optInt("enable_bid_result_return_for_baidu", 0);
            this.q = jSONObject.optInt("enable_bid_result_return_for_ks", 0);
            final JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("supervisor_feature");
            if (jSONObjectOptJSONObject2 != null) {
                com.bytedance.msdk.tl.av.j(true);
                com.bytedance.msdk.tl.av.j(jSONObjectOptJSONObject2);
            } else {
                com.bytedance.msdk.tl.av.j(false);
            }
            final JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ra_info");
            if (jSONArrayOptJSONArray != null) {
                com.bytedance.msdk.core.admanager.reward.rewardagain.cw.j(jSONArrayOptJSONArray);
            }
            com.bytedance.msdk.ae.j.j.j().j(jSONObject.optJSONObject("app_common_config"));
            com.bytedance.msdk.ae.j.xt.j().j(jSONObject.optJSONObject("adn_init_conf"));
            final String strXt = xt(jSONObject.optJSONArray("adn_control_conf"));
            final String strCw = cw(jSONObject.optJSONArray("rit_adn_control_conf"));
            final String strM = m(jSONObject.optJSONObject("poor_network_config"));
            com.bytedance.msdk.ae.j.cw.j().j(jSONObject.optJSONArray("rit_conf"));
            final String strG = g(jSONObject.optJSONObject("module_disable_control"));
            final JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("call_stack_conf");
            ae(jSONObjectOptJSONObject3);
            final JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("custom_adn_feature");
            tl(jSONObjectOptJSONObject4);
            final JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("timeout_req");
            oq(jSONObjectOptJSONObject5);
            final JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("is_callback");
            qv(jSONObjectOptJSONObject6);
            final String strUp = up(jSONObject.optJSONObject("label_outputs"));
            final String strR = r(jSONObject.optJSONObject("label_group_infos"));
            final String strJ = j(jSONObject.optJSONArray("dynamic_rules"));
            final String strXt2 = xt(jSONObject.optJSONObject("dynamic_policy"));
            this.f8078b = jSONObject.optInt("behavior_policy_enable", 0);
            com.bytedance.msdk.j.up.cw.xt("BehaviorPolicy", "mBehaviorPolicyConfigEnable=" + this.f8078b);
            final String strCw2 = cw(jSONObject.optJSONObject("behavior_policy"));
            JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("inter_full_refresh_cfg");
            String string = jSONObjectOptJSONObject7 != null ? jSONObjectOptJSONObject7.toString() : null;
            com.bytedance.msdk.core.admanager.j.j(string);
            com.bytedance.msdk.cw.tl.r.j(jSONObject.optJSONObject("csj_code_mapping_conf"));
            final String str = string;
            try {
                m.r(new Runnable() { // from class: com.bytedance.msdk.core.ws.cw.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String strJ2;
                        String strJ3;
                        String strJ4;
                        String strJ5;
                        String strJ6;
                        String strJ7;
                        String strJ8;
                        String strJ9;
                        String strJ10;
                        l lVarJ = com.bytedance.msdk.ae.j.j();
                        lVarJ.j("is_trusteeship_monetize", cw.this.qb);
                        lVarJ.j("share_cache_enable", cw.this.ff);
                        lVarJ.j("etag", cw.this.cw);
                        lVarJ.j("max_age", cw.this.r);
                        lVarJ.j("max_expire_time", cw.this.up);
                        lVarJ.j("ab_version", cw.this.m);
                        lVarJ.j("ab_params", cw.this.ae);
                        lVarJ.j(bt.O, cw.this.tl);
                        lVarJ.j("transparent_params", cw.this.g);
                        lVarJ.j("if_test", cw.this.p);
                        lVarJ.j("network_permission", cw.this.oq);
                        lVarJ.j("ecpm_precision_level", cw.this.qv);
                        lVarJ.j("fetch_primerit_level", cw.this.vl);
                        lVarJ.j("app_abtest", cw.this.ws);
                        lVarJ.j("module_control", strG);
                        lVarJ.j("tt_app_log_url", cw.this.av);
                        lVarJ.j("break_request_times", cw.this.i);
                        lVarJ.j("break_request_hold_time", cw.this.w);
                        lVarJ.j("ex_info", cw.this.f8079c);
                        lVarJ.j("if_enable_label", cw.this.la);
                        lVarJ.j("cpm_expire_time", cw.this.j);
                        JSONObject jSONObject2 = jSONObjectOptJSONObject2;
                        lVarJ.j("key_supervisor_feature", jSONObject2 != null ? jSONObject2.toString() : "");
                        lVarJ.j("custom_adn_sample_ratio", (float) cw.this.f8077a);
                        lVarJ.j("enable_label_return", cw.this.n);
                        lVarJ.j("dynamic_policy_enable", cw.this.nd);
                        lVarJ.j("behavior_policy_enable", cw.this.f8078b);
                        lVarJ.j("limit_p_a", cw.this.ol);
                        lVarJ.j("limit_p_r", cw.this.hh);
                        lVarJ.j("enable_bid_result_return", cw.this.z);
                        lVarJ.j("enable_bid_result_return_for_baidu", cw.this.hl);
                        lVarJ.j("enable_bid_result_return_for_ks", cw.this.q);
                        JSONObject jSONObject3 = jSONObjectOptJSONObject3;
                        if (jSONObject3 != null) {
                            lVarJ.j("call_stack", jSONObject3.toString());
                        } else {
                            lVarJ.j("call_stack", "");
                        }
                        JSONObject jSONObject4 = jSONObjectOptJSONObject4;
                        if (jSONObject4 != null) {
                            lVarJ.j("custom_adn_feature", jSONObject4.toString());
                        } else {
                            lVarJ.j("custom_adn_feature", "");
                        }
                        JSONObject jSONObject5 = jSONObjectOptJSONObject5;
                        if (jSONObject5 != null) {
                            lVarJ.j("timeout_req", jSONObject5.toString());
                        } else {
                            lVarJ.j("timeout_req", "");
                        }
                        JSONObject jSONObject6 = jSONObjectOptJSONObject6;
                        if (jSONObject6 != null) {
                            lVarJ.j("is_callback", jSONObject6.toString());
                        } else {
                            lVarJ.j("is_callback", "");
                        }
                        String str2 = strOptString2;
                        if (str2 == null || TextUtils.isEmpty(str2)) {
                            lVarJ.m("server_dist_host");
                        } else {
                            String strJ11 = com.bytedance.msdk.tl.j.j(strOptString2, com.bytedance.msdk.tl.xt.j());
                            if (strJ11 != null) {
                                lVarJ.j("server_dist_host", strJ11);
                            }
                        }
                        String str3 = strXt;
                        if (str3 != null && (strJ10 = com.bytedance.msdk.tl.j.j(str3, com.bytedance.msdk.tl.xt.j())) != null) {
                            lVarJ.j("adn_control_conf", strJ10);
                        }
                        if (TextUtils.isEmpty(strCw)) {
                            lVarJ.m("rit_adn_control_conf");
                        } else {
                            lVarJ.j("rit_adn_control_conf", strCw);
                        }
                        String str4 = strM;
                        if (str4 != null) {
                            lVarJ.j("network_conf", str4);
                        }
                        if (!TextUtils.isEmpty(strUp) && (strJ9 = com.bytedance.msdk.tl.j.j(strUp, com.bytedance.msdk.tl.xt.j())) != null) {
                            lVarJ.j("label_outputs", strJ9);
                        }
                        if (!TextUtils.isEmpty(strR) && (strJ8 = com.bytedance.msdk.tl.j.j(strR, com.bytedance.msdk.tl.xt.j())) != null) {
                            lVarJ.j("label_group_infos", strJ8);
                        }
                        if (!TextUtils.isEmpty(strJ) && (strJ7 = com.bytedance.msdk.tl.j.j(strJ, com.bytedance.msdk.tl.xt.j())) != null) {
                            lVarJ.j("dynamic_rules", strJ7);
                        }
                        if (!TextUtils.isEmpty(cw.this.gx) && (strJ6 = com.bytedance.msdk.tl.j.j(cw.this.gx, com.bytedance.msdk.tl.xt.j())) != null) {
                            lVarJ.j("ex_", strJ6);
                        }
                        JSONArray jSONArray = jSONArrayOptJSONArray;
                        if (jSONArray != null) {
                            String string2 = jSONArray.toString();
                            if (!TextUtils.isEmpty(string2) && (strJ5 = com.bytedance.msdk.tl.j.j(string2, com.bytedance.msdk.tl.xt.j())) != null) {
                                lVarJ.j("reward_again_styles", strJ5);
                            }
                        }
                        if (!TextUtils.isEmpty(strXt2) && (strJ4 = com.bytedance.msdk.tl.j.j(strXt2, com.bytedance.msdk.tl.xt.j())) != null) {
                            lVarJ.j("dynamic_policy", strJ4);
                        }
                        if (!TextUtils.isEmpty(strCw2) && (strJ3 = com.bytedance.msdk.tl.j.j(strCw2, com.bytedance.msdk.tl.xt.j())) != null) {
                            lVarJ.j("behavior_policy", strJ3);
                        }
                        if (!TextUtils.isEmpty(str) && (strJ2 = com.bytedance.msdk.tl.j.j(str, com.bytedance.msdk.tl.xt.j())) != null) {
                            lVarJ.j("inter_full_refresh_cfg", strJ2);
                        }
                        lVarJ.j("is_config_from_assert", z);
                        lVarJ.j("has_config_in_sp", true);
                    }
                });
                j(false, (JSONObject) null, (com.bytedance.msdk.core.m.xt) null);
            } catch (Throwable th) {
                th = th;
                r2 = 0;
                z2 = false;
                cwVar = this;
                try {
                    vl.j(th);
                } finally {
                    cwVar.j(z2, (JSONObject) r2, (com.bytedance.msdk.core.m.xt) r2);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            r2 = 0;
            cwVar = this;
            z2 = false;
        }
    }

    public void r(String str) {
        try {
            l lVarJ = com.bytedance.msdk.ae.j.j();
            if ("2".equals(str)) {
                this.tj.put("active_control", Boolean.TRUE);
                lVarJ.j("all_active_control", true);
            } else {
                this.tj.put("active_control", Boolean.FALSE);
                lVarJ.j("all_active_control", false);
            }
        } catch (Exception e) {
            vl.j(e);
        }
    }

    public void xt(int i) {
        this.mi = i;
    }

    public void cw(int i) {
        this.p = i;
    }

    private String j(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                r.j(jSONArray.optJSONObject(i), this.rn);
            } catch (Exception e) {
                com.bytedance.msdk.j.up.cw.cw(MediationConstant.TAG, "maybe some rit parse dynamic rules fail .....");
                vl.j(e);
            }
        }
        return jSONArray.toString();
    }

    public void j(com.bytedance.msdk.core.m.xt xtVar) {
        this.zz = xtVar;
    }

    public void j(final boolean z, final JSONObject jSONObject, com.bytedance.msdk.core.m.xt xtVar) {
        if (xtVar != null) {
            this.zz = xtVar;
        }
        final boolean zL = l();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.msdk.m.xt.j.xt().j(com.bytedance.msdk.core.xt.getContext(), z, zL, new com.bytedance.msdk.core.m.xt() { // from class: com.bytedance.msdk.core.ws.cw.2
            @Override // com.bytedance.msdk.core.m.xt
            public void j() {
                com.bytedance.msdk.j.up.cw.r("TTMediationSDK_SDK_Init", "MSDK init finish.........hasConfig:" + zL);
                if (zL) {
                    cw.this.f.set(true);
                    cw.this.kc();
                    if (cw.this.zz != null) {
                        cw.this.zz.j();
                    }
                    m.r(new Runnable() { // from class: com.bytedance.msdk.core.ws.cw.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (!cw.this.v.get()) {
                                cw.this.v.set(true);
                                int iJ = com.bytedance.msdk.m.xt.j.j();
                                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - com.bytedance.msdk.m.cw.j();
                                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                long j = jElapsedRealtime3 - jElapsedRealtime;
                                try {
                                    JSONObject jSONObject2 = jSONObject;
                                    if (jSONObject2 != null) {
                                        jSONObject2.put("adn_time", j);
                                    }
                                } catch (Throwable unused) {
                                }
                                HashMap map = new HashMap();
                                map.put("csj_init_time", Long.valueOf(com.bytedance.sdk.gromore.init.up.r - com.bytedance.sdk.gromore.init.up.j));
                                if (cw.this.ry) {
                                    map.put("is_import_cfg", Boolean.valueOf(cw.this.ry));
                                }
                                if (com.bytedance.msdk.m.r.j()) {
                                    com.bytedance.msdk.j.up.cw.j("TMe", "-----==---- 正常上报sdk_init_end");
                                    AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                                    com.bytedance.msdk.m.r.j(jElapsedRealtime2, iJ, z ? 1 : 0, -1L, jSONObject, map);
                                } else {
                                    com.bytedance.msdk.j.up.cw.j("TMe", "-----==---- 延时上报sdk_init_end");
                                    AnonymousClass2 anonymousClass23 = AnonymousClass2.this;
                                    com.bytedance.msdk.m.r.j(jElapsedRealtime2, iJ, z ? 1 : 0, jSONObject, map);
                                }
                                com.bytedance.msdk.core.xt.j.j();
                                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "sdk init end, duration: " + jElapsedRealtime2 + ", initAdnCount: " + iJ + ", isFromLocalConfig: " + z);
                            }
                            xt.j(com.bytedance.msdk.core.xt.xt()).j(new com.bytedance.msdk.api.r.up() { // from class: com.bytedance.msdk.core.ws.cw.2.1.1
                                @Override // com.bytedance.msdk.api.r.up
                                public void j(List<String> list) {
                                    com.bytedance.msdk.j.up.cw.j("TMe", "初始化更新pangle配置成功");
                                }
                            });
                        }
                    });
                }
            }
        });
    }

    @Override // com.bytedance.msdk.core.ws.j
    public void j(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.optInt("state_code") != 30004) {
            return;
        }
        l lVarJ = com.bytedance.msdk.ae.j.j();
        this.r = jSONObject.optLong("max_age");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.r;
        this.up = jCurrentTimeMillis + j;
        lVarJ.j("max_age", j);
        lVarJ.j("max_expire_time", this.up);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0109 A[Catch: all -> 0x0476, TryCatch #1 {all -> 0x0476, blocks: (B:3:0x0007, B:5:0x0013, B:7:0x001d, B:10:0x002d, B:25:0x009b, B:27:0x00a9, B:29:0x00b3, B:31:0x00cc, B:40:0x0103, B:41:0x0109, B:15:0x0043, B:17:0x005b, B:22:0x0089, B:24:0x0091, B:42:0x0122, B:44:0x022c, B:45:0x0234, B:47:0x0240, B:48:0x024b, B:51:0x025b, B:53:0x0261, B:55:0x0267, B:56:0x026f, B:57:0x0277, B:59:0x0283, B:60:0x028b, B:62:0x0297, B:63:0x029f, B:65:0x02a7, B:66:0x02b2, B:68:0x02be, B:69:0x02c6, B:71:0x02d2, B:72:0x02da, B:74:0x02e6, B:75:0x02ee, B:77:0x02fa, B:78:0x0302, B:80:0x030e, B:82:0x031d, B:84:0x0329, B:86:0x032f, B:88:0x0335, B:89:0x033d, B:91:0x0343, B:92:0x034b, B:94:0x0357, B:96:0x035d, B:98:0x0363, B:99:0x036b, B:101:0x0371, B:102:0x0379, B:104:0x0385, B:106:0x038b, B:108:0x0391, B:109:0x0399, B:111:0x039f, B:112:0x03a7, B:114:0x03b3, B:116:0x03b9, B:118:0x03bf, B:119:0x03c7, B:121:0x03cd, B:122:0x03d5, B:124:0x03e1, B:126:0x03e7, B:128:0x03ed, B:129:0x03f5, B:131:0x03fb, B:132:0x0403, B:134:0x040f, B:136:0x041d, B:137:0x0420, B:139:0x042c, B:141:0x0432, B:143:0x0438, B:144:0x0442, B:146:0x044c, B:81:0x031a, B:12:0x003b, B:19:0x006d), top: B:166:0x0007, inners: #0, #2 }] */
    @Override // com.bytedance.msdk.core.ws.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(boolean z) {
        JSONObject jSONObjectEd;
        JSONObject jSONObject;
        int iOptInt;
        String strOptString;
        try {
            l lVarJ = com.bytedance.msdk.ae.j.j();
            if (!lVarJ.up("has_config_in_sp") && (jSONObjectEd = com.bytedance.msdk.core.j.qv().ed()) != null) {
                this.ry = true;
                int iOptInt2 = jSONObjectEd.optInt("cypher", -1);
                if (iOptInt2 == 2) {
                    String strJ = rn.j(jSONObjectEd.optString("message"));
                    if (!TextUtils.isEmpty(strJ)) {
                        try {
                            jSONObject = new JSONObject(strJ);
                            jSONObjectEd = jSONObject;
                        } catch (Throwable th) {
                            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, ">>>>> setting data error: " + th.toString());
                        }
                    }
                    iOptInt = jSONObjectEd.optInt("state_code");
                    strOptString = jSONObjectEd.optString("message");
                    if (iOptInt != 20000 && !TextUtils.isEmpty(jSONObjectEd.toString())) {
                        jSONObjectEd.optJSONObject("adn_init_conf");
                        if (jSONObjectEd.optString("app_id").equals(com.bytedance.msdk.core.j.qv().vl())) {
                            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "本地配置解析成功");
                            j(jSONObjectEd, true);
                            com.bytedance.msdk.core.qv.j.j().m();
                            com.bytedance.msdk.core.j.qv().j((JSONObject) null);
                            if (!z) {
                                j(true, (JSONObject) null, (com.bytedance.msdk.core.m.xt) null);
                            }
                            if (!com.bytedance.msdk.ae.j.cw.j().cw() || x.j(com.bytedance.msdk.core.xt.getContext())) {
                                return;
                            }
                            com.bytedance.msdk.core.qv.j.j().j(-2, "本地没有配置/当前网络不可用");
                            return;
                        }
                        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "本地配置appid或appkey非法");
                    } else {
                        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, " 解密错误或者解析错误：stateCode=" + iOptInt + "，msg=" + strOptString);
                    }
                } else {
                    if (iOptInt2 == 1) {
                        String strXt = com.bytedance.msdk.tl.j.xt(jSONObjectEd.optString("message"), com.bytedance.msdk.tl.xt.j());
                        if (!TextUtils.isEmpty(strXt)) {
                            try {
                                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "setting data : " + strXt.toString());
                                jSONObject = new JSONObject(strXt);
                                jSONObjectEd = jSONObject;
                            } catch (Throwable th2) {
                                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "setting data error: ", th2);
                            }
                        }
                    } else if (iOptInt2 == 0) {
                        jSONObjectEd = new JSONObject(jSONObjectEd.optString("message"));
                    }
                    iOptInt = jSONObjectEd.optInt("state_code");
                    strOptString = jSONObjectEd.optString("message");
                    if (iOptInt != 20000) {
                        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, " 解密错误或者解析错误：stateCode=" + iOptInt + "，msg=" + strOptString);
                    }
                }
            }
            com.bytedance.msdk.core.j.qv().j((JSONObject) null);
            this.qb = lVarJ.cw("is_trusteeship_monetize");
            this.ff = lVarJ.cw("share_cache_enable");
            this.cw = lVarJ.xt("etag");
            this.r = lVarJ.r("max_age");
            this.up = lVarJ.r("max_expire_time");
            this.m = lVarJ.xt("ab_version");
            this.ae = lVarJ.xt("ab_params");
            this.tl = lVarJ.xt(bt.O);
            this.g = lVarJ.xt("transparent_params");
            this.p = lVarJ.cw("if_test");
            this.oq = lVarJ.cw("network_permission");
            this.qv = lVarJ.xt("ecpm_precision_level");
            this.vl = lVarJ.xt("fetch_primerit_level");
            this.av = lVarJ.xt("tt_app_log_url", "log-api.pangolin-sdk-toutiao.com/service/2/app_log/");
            this.i = lVarJ.xt("break_request_times", 0L);
            this.w = lVarJ.xt("break_request_hold_time", ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT);
            this.f8079c = lVarJ.xt("ex_info", 0);
            this.la = lVarJ.xt("if_enable_label", 0);
            this.j = lVarJ.xt("cpm_expire_time", 259200000);
            this.f8077a = lVarJ.xt("custom_adn_sample_ratio", 0.0f);
            this.n = lVarJ.xt("enable_label_return", 0);
            this.nd = lVarJ.xt("dynamic_policy_enable", 0);
            this.f8078b = lVarJ.xt("behavior_policy_enable", 0);
            this.ol = lVarJ.xt("limit_p_a", 0);
            this.hh = lVarJ.xt("limit_p_r", 0);
            this.z = lVarJ.xt("enable_bid_result_return", 0);
            this.hl = lVarJ.xt("enable_bid_result_return_for_baidu", 0);
            this.q = lVarJ.xt("enable_bid_result_return_for_ks", 0);
            com.bytedance.msdk.core.ae.j.j().j(this.i, this.w);
            String strXt2 = lVarJ.xt("network_conf");
            if (!TextUtils.isEmpty(strXt2)) {
                m(new JSONObject(strXt2));
            }
            String strXt3 = lVarJ.xt("reward_again_styles");
            if (!TextUtils.isEmpty(strXt3)) {
                ae(com.bytedance.msdk.tl.j.xt(strXt3, com.bytedance.msdk.tl.xt.j()));
            }
            String strXt4 = lVarJ.xt("adn_control_conf");
            if (!TextUtils.isEmpty(strXt4)) {
                if (!strXt4.startsWith("[") && !strXt4.startsWith("{")) {
                    strXt4 = com.bytedance.msdk.tl.j.xt(strXt4, com.bytedance.msdk.tl.xt.j());
                }
                xt(new JSONArray(strXt4));
            }
            String strXt5 = lVarJ.xt("rit_adn_control_conf");
            if (!TextUtils.isEmpty(strXt5)) {
                cw(new JSONArray(strXt5));
            }
            String strXt6 = lVarJ.xt("module_control");
            if (!TextUtils.isEmpty(strXt6)) {
                g(new JSONObject(strXt6));
            }
            boolean zUp = lVarJ.up("all_active_control");
            if (zUp) {
                this.tj.put("active_control", Boolean.valueOf(zUp));
            }
            String strXt7 = lVarJ.xt("call_stack");
            if (!TextUtils.isEmpty(strXt7)) {
                ae(new JSONObject(strXt7));
            }
            String strXt8 = lVarJ.xt("custom_adn_feature");
            if (!TextUtils.isEmpty(strXt8)) {
                tl(new JSONObject(strXt8));
            }
            String strXt9 = lVarJ.xt("timeout_req");
            if (!TextUtils.isEmpty(strXt9)) {
                oq(new JSONObject(strXt9));
            }
            String strXt10 = lVarJ.xt("is_callback");
            if (!TextUtils.isEmpty(strXt10)) {
                qv(new JSONObject(strXt10));
            }
            String strXt11 = lVarJ.xt("key_supervisor_feature");
            if (!TextUtils.isEmpty(strXt11)) {
                com.bytedance.msdk.tl.av.j(true);
                com.bytedance.msdk.tl.av.j(new JSONObject(strXt11));
            } else {
                com.bytedance.msdk.tl.av.j(false);
            }
            String strXt12 = lVarJ.xt("label_outputs");
            if (!TextUtils.isEmpty(strXt12)) {
                if (!strXt12.startsWith("[") && !strXt12.startsWith("{")) {
                    strXt12 = com.bytedance.msdk.tl.j.xt(strXt12, com.bytedance.msdk.tl.xt.j());
                }
                if (!TextUtils.isEmpty(strXt12)) {
                    up(new JSONObject(strXt12));
                }
            }
            String strXt13 = lVarJ.xt("label_group_infos");
            if (!TextUtils.isEmpty(strXt13)) {
                if (!strXt13.startsWith("[") && !strXt13.startsWith("{")) {
                    strXt13 = com.bytedance.msdk.tl.j.xt(strXt13, com.bytedance.msdk.tl.xt.j());
                }
                if (!TextUtils.isEmpty(strXt13)) {
                    r(new JSONObject(strXt13));
                }
            }
            String strXt14 = lVarJ.xt("dynamic_rules");
            if (!TextUtils.isEmpty(strXt14)) {
                if (!strXt14.startsWith("[") && !strXt14.startsWith("{")) {
                    strXt14 = com.bytedance.msdk.tl.j.xt(strXt14, com.bytedance.msdk.tl.xt.j());
                }
                if (!TextUtils.isEmpty(strXt14)) {
                    j(new JSONArray(strXt14));
                }
            }
            String strXt15 = lVarJ.xt("dynamic_policy");
            if (!TextUtils.isEmpty(strXt15)) {
                if (!strXt15.startsWith("[") && !strXt15.startsWith("{")) {
                    strXt15 = com.bytedance.msdk.tl.j.xt(strXt15, com.bytedance.msdk.tl.xt.j());
                }
                if (!TextUtils.isEmpty(strXt15)) {
                    xt(new JSONObject(strXt15));
                }
            }
            String strXt16 = lVarJ.xt("behavior_policy");
            if (!TextUtils.isEmpty(strXt16)) {
                if (!strXt16.startsWith("[") && !strXt16.startsWith("{")) {
                    strXt16 = com.bytedance.msdk.tl.j.xt(strXt16, com.bytedance.msdk.tl.xt.j());
                }
                if (!TextUtils.isEmpty(strXt16)) {
                    cw(new JSONObject(strXt16));
                }
            }
            String strXt17 = lVarJ.xt("inter_full_refresh_cfg");
            if (!TextUtils.isEmpty(strXt17)) {
                String strXt18 = com.bytedance.msdk.tl.j.xt(strXt17, com.bytedance.msdk.tl.xt.j());
                if (!TextUtils.isEmpty(strXt18)) {
                    com.bytedance.msdk.core.admanager.j.j(strXt18);
                }
            }
            String strXt19 = lVarJ.xt("ex_");
            if (!TextUtils.isEmpty(strXt19) && !strXt19.startsWith("[") && !strXt19.startsWith("{")) {
                this.gx = com.bytedance.msdk.tl.j.xt(strXt19, com.bytedance.msdk.tl.xt.j());
            }
            if (!TextUtils.isEmpty(lVarJ.xt("app_abtest"))) {
                String strXt20 = lVarJ.xt("app_abtest");
                this.ws = strXt20;
                tl(strXt20);
            }
            if (!z) {
                j(true, (JSONObject) null, (com.bytedance.msdk.core.m.xt) null);
            }
            if (!com.bytedance.msdk.ae.j.cw.j().cw() || x.j(com.bytedance.msdk.core.xt.getContext())) {
                return;
            }
            com.bytedance.msdk.core.qv.j.j().j(-2, "本地没有配置/当前网络不可用");
        } catch (Throwable unused) {
            if (!z) {
                j(true, (JSONObject) null, (com.bytedance.msdk.core.m.xt) null);
            }
            if (!com.bytedance.msdk.ae.j.cw.j().cw() || x.j(com.bytedance.msdk.core.xt.getContext())) {
                return;
            }
            com.bytedance.msdk.core.qv.j.j().j(-2, "本地没有配置/当前网络不可用");
        }
    }

    public boolean j(int i) {
        if (!zz()) {
            return false;
        }
        if (i == 1) {
            return az();
        }
        if (i == 2) {
            return av();
        }
        if (i == 3) {
            return w();
        }
        if (i == 5) {
            return mi() && f();
        }
        if (i == 10) {
            return i();
        }
        if (i == 7) {
            return kt();
        }
        if (i != 8) {
            return true;
        }
        return tj();
    }

    public List<String> j(List<String> list) {
        if (list != null && list.size() > 0) {
            if (com.bytedance.msdk.ae.j.cw.j().cw()) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (com.bytedance.msdk.ae.j.cw.j().j(str, 0, 101) == null) {
                    arrayList.add(str);
                }
            }
            if (arrayList.size() > 0) {
                return arrayList;
            }
        }
        return null;
    }

    public void j(av avVar) {
        if (avVar == null) {
            return;
        }
        if (p()) {
            avVar.j();
            return;
        }
        synchronized (this.kt) {
            if (!this.kt.contains(avVar)) {
                this.kt.add(avVar);
            }
        }
    }

    public boolean j(long j) {
        return j < ((long) this.j);
    }
}
