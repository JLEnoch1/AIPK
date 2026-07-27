package com.bytedance.msdk.core.oq;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.bytedance.msdk.tl.qv;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.netease.nimlib.sdk.SDKOptions;
import com.umeng.analytics.pro.by;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.common.v2.tool.str.StringUtil;

/* JADX INFO: loaded from: classes2.dex */
public class xt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f8074a;
    private long ae;
    private int av;
    private int az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bytedance.msdk.core.tl.g f8076c;
    private int ch;
    private int cw;
    private int ed;
    private int f;
    private int gq;
    private com.bytedance.msdk.core.tl.ae gx;
    private double h;
    private double hh;
    private long hl;
    private long i;
    private String j;
    private String kt;
    private boolean l;
    private int la;
    private long m;
    private String mi;
    private int n;
    private JSONObject nd;
    private int p;
    private long r;
    private int rh;
    private int rn;
    private long s;
    private int tj;
    private String tl;
    private int uf;
    private long up;
    private int v;
    private int w;
    private int wq;
    private String x;
    private int xt;
    private double z;
    private List<oq> g = new CopyOnWriteArrayList();
    private Map<Integer, List<oq>> oq = new HashMap();
    private Map<Integer, List<oq>> qv = new HashMap();
    private List<Integer> vl = new ArrayList();
    private double jy = -1.0d;
    private double ws = -1.0d;
    private int ol = 1000;
    private int e = 0;
    private int q = 2;
    private int qb = 0;
    private Map<String, Object> ya = new HashMap();

    public int a() {
        return this.w;
    }

    public int ae() {
        int iMin = Math.min(this.ol, 1000);
        if (iMin <= 0) {
            return 1000;
        }
        return iMin;
    }

    /* JADX INFO: renamed from: av, reason: merged with bridge method [inline-methods] */
    public xt clone() {
        xt xtVar = new xt();
        xtVar.j = this.j;
        xtVar.xt = this.xt;
        xtVar.cw = this.cw;
        xtVar.r = this.r;
        xtVar.up = this.up;
        xtVar.m = this.m;
        xtVar.ae = this.ae;
        xtVar.tl = this.tl;
        xtVar.i = this.i;
        xtVar.v = this.v;
        xtVar.kt = this.kt;
        xtVar.w = this.w;
        xtVar.mi = this.mi;
        xtVar.tj = this.tj;
        xtVar.f = this.f;
        xtVar.x = this.x;
        xtVar.ch = this.ch;
        xtVar.s = this.s;
        xtVar.p = this.p;
        xtVar.h = this.h;
        xtVar.rn = this.rn;
        xtVar.wq = this.wq;
        xtVar.uf = this.uf;
        xtVar.la = this.la;
        xtVar.gq = this.gq;
        xtVar.n = this.n;
        xtVar.gx = this.gx;
        xtVar.f8076c = this.f8076c;
        xtVar.ed = this.ed;
        xtVar.f8074a = this.f8074a;
        xtVar.l = this.l;
        xtVar.nd = this.nd;
        xtVar.jy = this.jy;
        xtVar.av = this.av;
        xtVar.g = new CopyOnWriteArrayList(this.g);
        xtVar.oq = new HashMap(this.oq);
        xtVar.az = this.az;
        xtVar.vl = new ArrayList(this.vl);
        xtVar.ya = new HashMap(this.ya);
        xtVar.qv = new HashMap(this.qv);
        xtVar.rh = this.rh;
        xtVar.ol = this.ol;
        xtVar.ws = this.ws;
        xtVar.hl = this.hl;
        xtVar.hh = this.hh;
        xtVar.z = this.z;
        xtVar.e = this.e;
        xtVar.q = this.q;
        xtVar.qb = this.qb;
        return xtVar;
    }

    public xt az() {
        List<String> listJ = qv.j();
        xt xtVar = new xt();
        xtVar.j = this.j;
        qv.j(listJ, "mRitId");
        xtVar.xt = this.xt;
        qv.j(listJ, "mRitType");
        xtVar.cw = this.cw;
        qv.j(listJ, "mLookType");
        xtVar.r = this.r;
        qv.j(listJ, "mMinWaitTime");
        xtVar.up = this.up;
        qv.j(listJ, "mLayerTimeOut");
        xtVar.m = this.m;
        qv.j(listJ, "mTotalTimeOut");
        xtVar.ae = this.ae;
        qv.j(listJ, "mCacheTimeOut");
        xtVar.tl = this.tl;
        qv.j(listJ, "mVersion");
        xtVar.i = this.i;
        qv.j(listJ, "mWaterFallId");
        xtVar.v = this.v;
        qv.j(listJ, "reqType");
        xtVar.kt = this.kt;
        qv.j(listJ, "mWaterfallAbTestParam");
        xtVar.w = this.w;
        qv.j(listJ, "segmentId");
        xtVar.mi = this.mi;
        qv.j(listJ, "segmentVersion");
        xtVar.tj = this.tj;
        qv.j(listJ, "preLoadSortControl");
        xtVar.f = this.f;
        qv.j(listJ, "preShowSortControl");
        xtVar.x = this.x;
        qv.j(listJ, "waterfallExtra");
        xtVar.ch = this.ch;
        qv.j(listJ, "mMultilevelAfterP");
        xtVar.s = this.s;
        qv.j(listJ, "mMultilevelTimeOut");
        xtVar.p = this.p;
        qv.j(listJ, "mRefreshTime");
        xtVar.h = this.h;
        qv.j(listJ, "mBidFloor");
        xtVar.rn = this.rn;
        qv.j(listJ, "mParallelType");
        xtVar.wq = this.wq;
        qv.j(listJ, "mReqParallelNum");
        xtVar.uf = this.uf;
        qv.j(listJ, "mAdCount");
        xtVar.la = this.la;
        qv.j(listJ, "serverSideVerifyPreRequestTime");
        xtVar.gq = this.gq;
        qv.j(listJ, "serverSideRewardType");
        xtVar.n = this.n;
        qv.j(listJ, "mAdPrime");
        xtVar.q = this.q;
        qv.j(listJ, "mRefreshNum");
        xtVar.e = this.e;
        qv.j(listJ, "mIsRefresh");
        xtVar.gx = this.gx;
        qv.j(listJ, "mIntervalFreqctlBean");
        xtVar.f8076c = this.f8076c;
        qv.j(listJ, "mIntervalPacingBean");
        xtVar.ed = this.ed;
        qv.j(listJ, "mWaterFallTimingMode");
        xtVar.hl = this.hl;
        qv.j(listJ, "mReqInterval");
        xtVar.hh = this.hh;
        qv.j(listJ, "mTotalTimeoutRate");
        xtVar.z = this.z;
        qv.j(listJ, "mLayerTimeoutRate");
        xtVar.ya = new HashMap(this.ya);
        xtVar.rh = this.rh;
        xtVar.ol = this.ol;
        xtVar.ws = this.ws;
        xtVar.qv = new HashMap(this.qv);
        qv.xt(listJ, "AdsenseRitConfig");
        xtVar.qb = this.qb;
        qv.j(listJ, "mBehaviorTTL");
        return xtVar;
    }

    public int b() {
        return this.qb;
    }

    public long c() {
        return this.m;
    }

    public Map<Integer, List<oq>> ch() {
        HashMap map = new HashMap();
        Map<Integer, List<oq>> map2 = this.oq;
        if (map2 != null) {
            for (Map.Entry<Integer, List<oq>> entry : map2.entrySet()) {
                map.put(Integer.valueOf(entry.getKey().intValue()), new ArrayList(entry.getValue()));
            }
        }
        return map;
    }

    public double cw() {
        return this.hh;
    }

    public long ed() {
        return this.up;
    }

    public int f() {
        return this.av;
    }

    public com.bytedance.msdk.core.tl.g g() {
        return this.f8076c;
    }

    public List<Integer> gq() {
        return this.vl;
    }

    public long gx() {
        return this.ae;
    }

    public boolean h() {
        return this.l;
    }

    public String hh() {
        return this.kt;
    }

    public int hl() {
        return this.wq;
    }

    public int i() {
        return this.uf;
    }

    public int j() {
        return this.f8075b;
    }

    public int jy() {
        return this.e;
    }

    public long kt() {
        return this.s;
    }

    public String l() {
        return this.mi;
    }

    public String la() {
        return this.tl;
    }

    public int m() {
        return this.rh;
    }

    public String mi() {
        return this.x;
    }

    public int n() {
        return this.la;
    }

    public int nd() {
        return this.gq;
    }

    public List<oq> ol() {
        return this.g;
    }

    public boolean oq() {
        return this.ed == 1;
    }

    public boolean p() {
        return this.f8074a;
    }

    public boolean qv() {
        return this.rn == 3;
    }

    public long r() {
        return this.hl;
    }

    public Map<Integer, List<oq>> rh() {
        return this.qv;
    }

    public String rn() {
        return this.j;
    }

    public long s() {
        return this.i;
    }

    public int tj() {
        return this.v;
    }

    public com.bytedance.msdk.core.tl.ae tl() {
        return this.gx;
    }

    public String toString() {
        return "AdsenseRitConfig{mRitId='" + this.j + "', mIsSpeed=" + qv() + ", mHasServerbidding=" + this.f8074a + ", mHasClientOrMultiLevel=" + this.l + ", mRitType=" + this.xt + ", mLookType=" + this.cw + ", mMinWaitTime=" + this.r + ", mLayerTimeOut=" + this.up + ", mTotalTimeOut=" + this.m + ", mWaterFallConfigList=" + this.g + ", mWaterFallConfMap=" + this.oq + ", mLoadSortLevelList=" + this.vl + ", mCurrentCommonAdMaxCpm=" + this.jy + ", mTotalLoadLevelCount=" + this.az + ", mTotalWaterFallCount=" + this.av + ", mWaterfallAbTestParam=" + this.kt + ", mServerSideVerifyPreRequestTime=" + this.la + ", mServerSideVerifyRewardType=" + this.gq + '}';
    }

    public long uf() {
        return this.r;
    }

    public Map<String, Object> up() {
        return this.ya;
    }

    public double v() {
        return this.jy;
    }

    public boolean vl() {
        return this.n == 1;
    }

    public double w() {
        return this.h;
    }

    public int wq() {
        return this.xt;
    }

    public int ws() {
        int i = this.q;
        if (i < 2) {
            return 2;
        }
        return i;
    }

    public double x() {
        return this.ws;
    }

    public double xt() {
        return this.z;
    }

    public int z() {
        return this.rn;
    }

    private static Long f(int i) {
        if (i != 1 && i != 2) {
            if (i == 3) {
                return Long.valueOf(PushUIConfig.dismissTime);
            }
            if (i != 5) {
                return (i == 7 || i == 8) ? Long.valueOf(TTAdConstant.AD_MAX_EVENT_TIME) : Long.valueOf(ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT);
            }
        }
        return Long.valueOf(ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT);
    }

    private static Long tj(int i) {
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 5) {
                    if (i != 7 && i != 8) {
                        return 0L;
                    }
                }
            }
            return 0L;
        }
        return 1000L;
    }

    public void ae(int i) {
        this.q = i;
    }

    public void cw(int i) {
        this.ol = i;
    }

    public int g(int i) {
        if (m() == 2) {
            int iJ = com.bytedance.msdk.core.g.r.j(this.j, i, up());
            if (this.p != 0 && iJ != 0) {
                return iJ;
            }
        }
        return this.p;
    }

    public void i(int i) {
        this.gq = i;
    }

    public void j(int i) {
        this.f8075b = i;
    }

    public void jy(int i) {
        this.w = i;
    }

    public void kt(int i) {
        this.qb = i;
    }

    public void m(int i) {
        this.e = i;
    }

    public void mi(int i) {
        this.wq = i;
    }

    public void oq(int i) {
        this.p = i;
    }

    public void qv(int i) {
        this.ch = i;
    }

    public void r(int i) {
        this.n = i;
    }

    public void tl(int i) {
        this.uf = i;
    }

    public void up(int i) {
        this.ed = i;
    }

    public void vl(int i) {
        this.v = i;
    }

    public void w(int i) {
        this.rn = i;
    }

    public void ws(int i) {
        this.xt = i;
    }

    public void xt(double d) {
        if (d < 0.01d || d > 1.0d) {
            d = 0.01d;
        }
        this.hh = d;
    }

    public void ae(long j) {
        this.ae = j;
    }

    public void cw(double d) {
        this.h = d;
    }

    public void j(double d) {
        if (d < 0.1d || d > 1.0d) {
            d = 0.1d;
        }
        this.z = d;
    }

    public void m(long j) {
        this.m = j;
    }

    public void r(double d) {
        this.jy = d;
    }

    public void up(double d) {
        this.ws = d;
    }

    public void xt(int i) {
        this.rh = i;
    }

    public static xt ae(String str) {
        if (TextUtils.isEmpty(str)) {
            com.bytedance.msdk.j.up.cw.j("AdsenseRitConfig", "TMe jsonStr is null or empty");
            return null;
        }
        try {
            return j(new JSONObject(str), true);
        } catch (JSONException e) {
            vl.j(e);
            return null;
        }
    }

    public void cw(long j) {
        this.i = j;
    }

    public void j(long j) {
        if (j < 1000) {
            j = 1000;
        }
        this.hl = j;
    }

    public oq m(String str) {
        List<oq> list;
        if (!TextUtils.isEmpty(str) && (list = this.g) != null && list.size() != 0) {
            for (oq oqVar : this.g) {
                if (str.equals(oqVar.w())) {
                    return oqVar;
                }
            }
        }
        return null;
    }

    public void r(String str) {
        this.j = str;
    }

    public void up(long j) {
        this.up = j;
    }

    public void xt(long j) {
        this.s = j;
    }

    public void cw(String str) {
        this.tl = str;
    }

    public void j(com.bytedance.msdk.core.tl.ae aeVar) {
        this.gx = aeVar;
    }

    public void r(long j) {
        this.r = j;
    }

    public void up(String str) {
        this.kt = str;
    }

    public void xt(String str) {
        this.mi = str;
    }

    private void cw(List<oq> list) {
        int iX;
        List<oq> arrayList;
        if (list == null) {
            return;
        }
        this.qv.clear();
        int i = -1000;
        for (int i2 = 0; i2 < list.size(); i2++) {
            oq oqVar = list.get(i2);
            if (oqVar != null) {
                if (oqVar.mi() == 0) {
                    arrayList = new ArrayList<>();
                    iX = oqVar.ch();
                } else if (oqVar.x() != i) {
                    arrayList = new ArrayList<>();
                    iX = oqVar.x();
                } else {
                    iX = i;
                    arrayList = this.qv.get(Integer.valueOf(i));
                }
                if (arrayList != null) {
                    arrayList.add(oqVar);
                    this.qv.put(Integer.valueOf(iX), arrayList);
                }
                i = iX;
            }
        }
    }

    private void r(List<oq> list) {
        int iX;
        List<oq> arrayList;
        if (list == null) {
            return;
        }
        this.qv.clear();
        int i = -1000;
        for (int i2 = 0; i2 < list.size(); i2++) {
            oq oqVar = list.get(i2);
            if (oqVar != null) {
                if (oqVar.x() != i) {
                    arrayList = new ArrayList<>();
                    iX = oqVar.x();
                } else {
                    iX = i;
                    arrayList = this.qv.get(Integer.valueOf(i));
                }
                if (arrayList != null) {
                    arrayList.add(oqVar);
                    this.qv.put(Integer.valueOf(iX), arrayList);
                }
                i = iX;
            }
        }
    }

    public void j(com.bytedance.msdk.core.tl.g gVar) {
        this.f8076c = gVar;
    }

    public void xt(boolean z) {
        this.l = z;
    }

    public void j(String str) {
        this.x = str;
    }

    public void xt(List<oq> list) {
        int iX;
        List<oq> arrayList;
        cw(list);
        this.g = list;
        if (list == null) {
            return;
        }
        this.az = 0;
        this.oq.clear();
        this.vl.clear();
        this.av = this.g.size();
        int i = -1000;
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            oq oqVar = list.get(i2);
            if (oqVar != null) {
                if (oqVar.mi() == 0) {
                    this.az++;
                    arrayList = new ArrayList<>();
                    iX = oqVar.ch();
                } else if (oqVar.x() != i) {
                    this.az++;
                    arrayList = new ArrayList<>();
                    iX = oqVar.x();
                } else {
                    iX = i;
                    arrayList = this.oq.get(Integer.valueOf(i));
                }
                if (arrayList != null) {
                    arrayList.add(oqVar);
                    this.oq.put(Integer.valueOf(iX), arrayList);
                }
                i = iX;
            }
        }
        this.vl.addAll(this.oq.keySet());
    }

    public void j(boolean z) {
        this.f8074a = z;
    }

    public void j(List<oq> list) {
        int iX;
        List<oq> arrayList;
        r(list);
        this.g = list;
        if (list == null) {
            return;
        }
        this.az = 0;
        this.oq.clear();
        this.vl.clear();
        this.av = this.g.size();
        int i = -1000;
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            oq oqVar = list.get(i2);
            if (oqVar != null) {
                if (oqVar.x() != i) {
                    this.az++;
                    arrayList = new ArrayList<>();
                    iX = oqVar.x();
                } else {
                    iX = i;
                    arrayList = this.oq.get(Integer.valueOf(i));
                }
                if (arrayList != null) {
                    arrayList.add(oqVar);
                    this.oq.put(Integer.valueOf(iX), arrayList);
                }
                i = iX;
            }
        }
        this.vl.addAll(this.oq.keySet());
    }

    public void j(JSONObject jSONObject) {
        this.nd = jSONObject;
    }

    public static xt j(JSONObject jSONObject, boolean z) {
        JSONObject jSONObject2;
        oq oqVar;
        String str;
        if (jSONObject == null) {
            return null;
        }
        xt xtVar = new xt();
        xtVar.j(jSONObject);
        xtVar.cw(jSONObject.optDouble("bid_floor", 0.0d));
        xtVar.r(jSONObject.optString("rit_id"));
        xtVar.cw(jSONObject.optString("version"));
        xtVar.cw(jSONObject.optLong("waterfall_id", -1L));
        xtVar.ws(jSONObject.optInt("rit_type"));
        xtVar.az(jSONObject.optInt("look_type", 1));
        xtVar.r(jSONObject.optLong("time_min", tj(xtVar.wq()).longValue()));
        xtVar.up(jSONObject.optLong("layer_time_out", 2000L));
        xtVar.m(jSONObject.optLong("total_time_out", f(xtVar.wq()).longValue()));
        xtVar.xt(jSONObject.optLong("multilevel_time_out", 2000L));
        xtVar.ae(jSONObject.optLong("cache_time_out", SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL));
        xtVar.vl(jSONObject.optInt("req_type", 0));
        com.bytedance.msdk.core.up.xt.r.j().j(xtVar.rn(), xtVar.tj());
        xtVar.jy(jSONObject.optInt("segment_id"));
        xtVar.xt(jSONObject.optString("segment_version"));
        xtVar.j(jSONObject.optString("waterfall_extra"));
        xtVar.qv(jSONObject.optInt("multilevel_after_p", 1));
        xtVar.oq(jSONObject.optInt("refresh_time", 0));
        xtVar.m(jSONObject.optInt("is_refresh", 0));
        xtVar.ae(jSONObject.optInt("refresh_num", 2));
        xtVar.w(jSONObject.optInt("parallel_type", 1));
        xtVar.r(jSONObject.optInt("is_adprime", 0));
        xtVar.mi(jSONObject.optInt("req_parallel_num", 2));
        xtVar.av(jSONObject.optInt("reward_start_time", by.f18323b));
        xtVar.i(jSONObject.optInt("reward_callback_type"));
        xtVar.j(jSONObject.optLong("req_interval", 1000L));
        xtVar.xt(jSONObject.optDouble("total_time_rate", 0.01d));
        xtVar.j(jSONObject.optDouble("layer_time_rate", 0.1d));
        xtVar.j(jSONObject.optInt("support_render_control", 0));
        xtVar.kt(jSONObject.optInt("behavior_ttl"));
        int iOptInt = jSONObject.optInt("ad_count", 0);
        if (iOptInt < 0) {
            iOptInt = 0;
        } else if (iOptInt > 3) {
            iOptInt = 3;
        }
        xtVar.tl(iOptInt);
        xtVar.xt(jSONObject.optInt("group_type"));
        xtVar.cw(jSONObject.optInt("bidding_time_out", 1000));
        String strOptString = jSONObject.optString("waterfall_abtest");
        if (strOptString != null) {
            xtVar.up(strOptString);
        }
        int iOptInt2 = jSONObject.optInt("waterfall_timing_mode");
        xtVar.up(iOptInt2);
        if (xtVar.oq()) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("waterfall_show_pacing_rule");
            if (jSONObjectOptJSONObject != null) {
                str = "waterfall_show_rules_version";
                xtVar.j(new com.bytedance.msdk.core.tl.g(xtVar.rn(), "", jSONObject.optString("waterfall_show_rules_version"), "", iOptInt2, jSONObjectOptJSONObject.optString("waterfall_show_pacing"), jSONObjectOptJSONObject.optString("waterfall_show_pacing_rule_id")));
            } else {
                str = "waterfall_show_rules_version";
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("waterfall_show_freqctl_rules");
            xtVar.j(new com.bytedance.msdk.core.tl.ae(xtVar.rn(), "", jSONObject.optString(str), "", iOptInt2, jSONArrayOptJSONArray == null ? StringUtil.EMPTY_LIST_STRING : jSONArrayOptJSONArray.toString()));
        }
        if (jSONObject.optInt("is_ra") == 1) {
            com.bytedance.msdk.core.admanager.reward.rewardagain.j jVar = new com.bytedance.msdk.core.admanager.reward.rewardagain.j();
            jVar.j(jSONObject.optString("ra_id"));
            jVar.xt(jSONObject.optInt("ra_max", 0));
            jVar.xt(jSONObject.optDouble("ra_ecpm"));
            jVar.j(jSONObject.optLong("ra_in", 0L));
            jVar.j(jSONObject.optInt("ra_h_max", 0));
            jVar.j(jSONObject.optDouble("ra_ra"));
            com.bytedance.msdk.core.admanager.reward.rewardagain.cw.j(xtVar.rn(), jVar);
        } else {
            com.bytedance.msdk.core.admanager.reward.rewardagain.cw.oq(xtVar.rn());
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("adn_rit_conf");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                try {
                    jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i);
                    oqVar = new oq();
                    oqVar.cw(jSONObject2.optString(MediationConstant.EXTRA_ADN_NAME));
                    if (com.bytedance.msdk.core.xt.xt().cw(jSONObject2.optString(MediationConstant.EXTRA_ADN_NAME))) {
                        oqVar.r(jSONObject2.optString("custom_adn_name"));
                    } else {
                        oqVar.r((String) null);
                    }
                    oqVar.ae(xtVar.hh());
                    String strOptString2 = jSONObject2.optString("adn_slot_id");
                    oqVar.up(strOptString2);
                    if (!z && !TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(xtVar.rn())) {
                        com.bytedance.msdk.cw.tl.r.xt.put(strOptString2, xtVar.rn());
                    }
                    oqVar.j(jSONObject2.optInt("is_refresh", 0));
                    int iOptInt3 = jSONObject2.optInt("freqctl_timing_mode");
                    oqVar.xt(iOptInt3);
                    if (oqVar.r()) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("show_pacing_rule");
                        if (jSONObjectOptJSONObject2 != null) {
                            oqVar.j(new com.bytedance.msdk.core.tl.g(xtVar.rn(), strOptString2, "", "", iOptInt3, jSONObjectOptJSONObject2.optString("pacing"), jSONObjectOptJSONObject2.optString("rule_id")));
                        }
                        JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray("show_freqctl_rules");
                        oqVar.j(new com.bytedance.msdk.core.tl.ae(xtVar.rn(), strOptString2, "", jSONObject2.optString("show_freqctl_rules_version"), iOptInt3, jSONArrayOptJSONArray3 == null ? StringUtil.EMPTY_LIST_STRING : jSONArrayOptJSONArray3.toString()));
                    }
                    oqVar.oq(jSONObject2.optInt("req_bidding_type"));
                    oqVar.m(jSONObject2.optString("slot_cpm", "0"));
                    oqVar.xt(jSONObject2.optString("exchange_rate"));
                    oqVar.qv(jSONObject2.optInt("load_sort"));
                    oqVar.vl(jSONObject2.optInt("show_sort"));
                    oqVar.r(jSONObject2.optInt("ad_expired_time", 1800000));
                    com.bytedance.msdk.core.up.xt.r.j().j(xtVar.rn(), oqVar.w(), oqVar.tl());
                    com.bytedance.msdk.core.up.j.j.j().j(xtVar.rn(), oqVar.w(), oqVar.tl());
                    oqVar.tl(jSONObject2.optInt("if_is_ready", 1));
                    com.bytedance.msdk.core.up.xt.r.j().xt(xtVar.rn(), oqVar.w(), oqVar.vl());
                    com.bytedance.msdk.core.up.j.j.j().xt(xtVar.rn(), oqVar.w(), oqVar.vl());
                    oqVar.up(jSONObject2.optInt("if_reuse_ads", 0));
                    com.bytedance.msdk.core.up.j.j.j().cw(xtVar.rn(), oqVar.w(), oqVar.g());
                    oqVar.ae(jSONObject2.optInt("if_pre_request", 0));
                    com.bytedance.msdk.core.up.j.j.j().m(xtVar.rn(), oqVar.w(), oqVar.qv());
                    oqVar.g(xtVar.wq());
                    oqVar.j("%1$s%2$sAdapter");
                    oqVar.m(jSONObject2.optInt("origin_type"));
                    oqVar.cw(jSONObject2.optInt("sub_adtype"));
                    oqVar.j(xt(jSONObject2.optJSONObject("multilevel_slot_cpm")));
                } catch (JSONException e) {
                    e = e;
                }
                if (oqVar.mi() == 1) {
                    xtVar.xt(true);
                } else if (oqVar.mi() == 2) {
                    try {
                        xtVar.j(true);
                    } catch (JSONException e2) {
                        e = e2;
                        vl.j(e);
                    }
                } else {
                    if (oqVar.mi() == 3) {
                        try {
                            xtVar.xt(true);
                        } catch (JSONException e3) {
                            e = e3;
                            vl.j(e);
                        }
                    } else if (oqVar.mi() != 100) {
                        if (xtVar.v() == -1.0d || xtVar.v() < oqVar.v()) {
                            xtVar.r(oqVar.v());
                        }
                        if (xtVar.x() == -1.0d || xtVar.x() > oqVar.v()) {
                            xtVar.up(oqVar.v());
                        }
                    }
                    oqVar.g(jSONObject2.optString("customer_adapter_json"));
                    arrayList.add(oqVar);
                }
                oqVar.g(jSONObject2.optString("customer_adapter_json"));
                arrayList.add(oqVar);
            }
        }
        Collections.sort(arrayList);
        if (xtVar.qv()) {
            xtVar.xt(arrayList);
        } else {
            xtVar.j(arrayList);
        }
        return xtVar;
    }

    private static Map<String, String> xt(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            if (itKeys == null) {
                return null;
            }
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next);
                if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(strOptString)) {
                    map.put(next, strOptString);
                }
            }
            if (map.size() == 0) {
                return null;
            }
            return map;
        } catch (Exception unused) {
            return null;
        }
    }

    public void av(int i) {
        this.la = i;
    }

    public void az(int i) {
        this.cw = i;
    }
}
