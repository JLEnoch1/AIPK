package com.bytedance.msdk.core.oq;

import android.text.TextUtils;
import com.bytedance.msdk.tl.qv;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class oq implements Comparable<oq> {
    private int ae;
    private int av;
    private int az;
    private int ch;
    private String cw;
    private int f;
    private int g;
    private int i;
    private String j;
    private int jy;
    private int kt;
    private int m;
    private Map<String, String> mi;
    private String oq;
    private String qv;
    private String tj;
    private int tl;
    private com.bytedance.msdk.core.tl.g v;
    private String vl;
    private tl w;
    private int ws;
    private com.bytedance.msdk.core.tl.ae x;
    private String xt;
    private String r = "1";
    private String up = "0";

    public String a() {
        return this.vl;
    }

    public String ae() {
        return this.oq;
    }

    public String av() {
        return this.xt;
    }

    public String az() {
        return this.j;
    }

    public boolean c() {
        return com.bytedance.msdk.core.xt.xt().cw(this.j);
    }

    public int ch() {
        return this.tl;
    }

    public com.bytedance.msdk.core.tl.g cw() {
        return this.v;
    }

    public String ed() {
        return this.tj;
    }

    public double f() {
        tl tlVar = this.w;
        if (tlVar != null && !TextUtils.isEmpty(tlVar.m())) {
            try {
                return Double.valueOf(this.w.m()).doubleValue();
            } catch (Exception e) {
                com.bytedance.msdk.j.up.cw.r("WaterFallConfig", "getServerBiddingLoadEcpm error " + e.toString());
            }
        }
        return -1.0d;
    }

    public int g() {
        return this.ws;
    }

    public boolean gq() {
        return this.m == 100;
    }

    public boolean h() {
        return this.m == 2;
    }

    public String i() {
        return TextUtils.isEmpty(this.j) ? this.xt : this.j;
    }

    public void j(int i) {
        this.ch = i;
    }

    public int jy() {
        return this.g;
    }

    public boolean kt() {
        int i = this.m;
        return i == 0 || i == 100;
    }

    public tl l() {
        return this.w;
    }

    public boolean la() {
        return this.m == 1;
    }

    public int m() {
        return this.kt;
    }

    public int mi() {
        return this.m;
    }

    public int oq() {
        return this.az;
    }

    public Map<String, String> p() {
        return this.mi;
    }

    public int qv() {
        return this.av;
    }

    public boolean r() {
        return this.f == 1;
    }

    public boolean rn() {
        return this.m == 3;
    }

    public String s() {
        return this.qv;
    }

    public double tj() {
        tl tlVar = this.w;
        if (tlVar != null && !TextUtils.isEmpty(tlVar.up())) {
            try {
                return Double.valueOf(this.w.up()).doubleValue();
            } catch (Exception e) {
                com.bytedance.msdk.j.up.cw.r("WaterFallConfig", "getServerBiddingShowEcpm error " + e.toString());
            }
        }
        return -1.0d;
    }

    public int tl() {
        return this.jy;
    }

    public String toString() {
        return "WaterFallConfig{mAdnetworkName='" + this.j + "', mCustomAdnetworkName='" + this.xt + "', mAdnetwokrSlotId='" + this.cw + "', mExchangeRate=" + this.r + ", mSlotEcpm=" + this.up + ", mAdnetworkSlotType=" + this.m + ", mLoadSort=" + this.ae + ", mShowSort=" + this.tl + '}';
    }

    public boolean uf() {
        return this.m == 0;
    }

    public oq up() {
        ConcurrentHashMap concurrentHashMap;
        List<String> listXt = qv.xt();
        oq oqVar = new oq();
        oqVar.j = this.j;
        qv.j(listXt, "mAdnetworkName");
        oqVar.cw = this.cw;
        qv.j(listXt, "mAdnetwokrSlotId");
        oqVar.r = this.r;
        qv.j(listXt, "mExchangeRate");
        oqVar.up = this.up;
        qv.j(listXt, "mEcpm");
        oqVar.m = this.m;
        qv.j(listXt, "mAdnetworkSlotType");
        oqVar.ae = this.ae;
        qv.j(listXt, "mLoadSort");
        oqVar.tl = this.tl;
        qv.j(listXt, "mShowSort");
        oqVar.g = this.g;
        qv.j(listXt, "mRitType");
        oqVar.az = this.az;
        qv.j(listXt, "originType");
        oqVar.kt = this.kt;
        qv.j(listXt, "mSubAdType");
        oqVar.oq = this.oq;
        qv.j(listXt, "mLoaderAdapterName");
        oqVar.qv = this.qv;
        qv.j(listXt, "mWaterfallAbTestParam");
        oqVar.vl = this.vl;
        qv.j(listXt, "mServerBiddingExtra");
        oqVar.jy = this.jy;
        qv.j(listXt, "adExpiredTime");
        oqVar.ws = this.ws;
        qv.j(listXt, "ifReuseAds");
        oqVar.av = this.av;
        qv.j(listXt, "ifPreRequest");
        oqVar.i = this.i;
        qv.j(listXt, "ifIsReady");
        oqVar.ch = this.ch;
        qv.j(listXt, "isRefresh");
        oqVar.xt = this.xt;
        qv.j(listXt, "mCustomAdnetworkName");
        Map<String, String> map = this.mi;
        if (map == null || map.size() <= 0) {
            concurrentHashMap = null;
        } else {
            concurrentHashMap = new ConcurrentHashMap();
            concurrentHashMap.putAll(this.mi);
        }
        oqVar.mi = concurrentHashMap;
        qv.j(listXt, "mMultilevelSlotCpm");
        oqVar.tj = this.tj;
        qv.j(listXt, "mCustomAdapterJson");
        oqVar.f = this.f;
        qv.j(listXt, "mAdnRitTimingMode");
        oqVar.x = this.x;
        qv.j(listXt, "mIntervalFreqctlBean");
        oqVar.v = this.v;
        qv.j(listXt, "mIntervalPacingBean");
        qv.xt(listXt, "WaterFallConfig");
        return oqVar;
    }

    public double v() {
        try {
            return Double.valueOf(this.up).doubleValue() * Double.valueOf(this.r).doubleValue();
        } catch (Exception e) {
            com.bytedance.msdk.j.up.cw.r("WaterFallConfig", "getEcpm error " + e.toString());
            return 0.0d;
        }
    }

    public int vl() {
        return this.i;
    }

    public String w() {
        return this.cw;
    }

    public boolean wq() {
        return h() || la() || rn();
    }

    public String ws() {
        return this.r;
    }

    public int x() {
        return this.ae;
    }

    public com.bytedance.msdk.core.tl.ae xt() {
        return this.x;
    }

    public void ae(int i) {
        this.av = i;
    }

    public void cw(int i) {
        this.kt = i;
    }

    public void g(int i) {
        this.g = i;
    }

    public int j() {
        return this.ch;
    }

    public void m(int i) {
        this.az = i;
    }

    public void oq(int i) {
        this.m = i;
    }

    public void qv(int i) {
        this.ae = i;
    }

    public void r(int i) {
        this.jy = i;
    }

    public void tl(int i) {
        this.i = i;
    }

    public void vl(int i) {
        this.tl = i;
    }

    public void xt(int i) {
        this.f = i;
    }

    public void ae(String str) {
        this.qv = str;
    }

    public void cw(String str) {
        this.j = str;
    }

    public void g(String str) {
        this.tj = str;
    }

    public void j(com.bytedance.msdk.core.tl.ae aeVar) {
        this.x = aeVar;
    }

    public void m(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "0";
        }
        this.up = str;
    }

    public void r(String str) {
        this.xt = str;
    }

    public void tl(String str) {
        this.vl = str;
    }

    public void xt(String str) {
        this.r = str;
    }

    public void j(com.bytedance.msdk.core.tl.g gVar) {
        this.v = gVar;
    }

    public void j(String str) {
        this.oq = str;
    }

    public void j(tl tlVar) {
        this.w = tlVar;
    }

    public void j(Map<String, String> map) {
        this.mi = map;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(oq oqVar) {
        if (oqVar == null || this.ae > oqVar.x()) {
            return 1;
        }
        if (this.ae < oqVar.x()) {
            return -1;
        }
        if (this.tl > oqVar.ch()) {
            return 1;
        }
        return this.tl < oqVar.ch() ? -1 : 0;
    }

    public void up(int i) {
        this.ws = i;
    }

    public void up(String str) {
        this.cw = str;
    }
}
