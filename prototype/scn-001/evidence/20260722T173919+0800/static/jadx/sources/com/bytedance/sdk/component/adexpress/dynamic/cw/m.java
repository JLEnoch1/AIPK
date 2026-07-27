package com.bytedance.sdk.component.adexpress.dynamic.cw;

import com.beizi.fusion.widget.ScrollClickView;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.component.utils.vl;
import com.facebook.stetho.dumpapp.Framer;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.ei;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8087a;
    private float ae;
    private int aq;
    private String av;
    private String az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8089c;
    private boolean ch;
    private float cw;
    private int d;
    private String e;
    private int ed;
    private String el;
    private int et;
    private String f;
    private int ff;
    private String fp;
    private int fx;
    private float g;
    private String gq;
    private String gr;
    private int gx;
    private String h;
    private boolean hh;
    private boolean hl;
    private List<String> hu;
    private String i;
    private String ig;
    private boolean ik;
    private int im;
    private float j;
    private String jl;
    private String jy;
    private JSONObject k;
    private boolean ka;
    private int kc;
    private int ki;
    private String kt;
    private double l;
    private String la;
    private JSONObject ll;
    private boolean ln;
    private boolean lx;
    private float m;
    private String mi;
    private int n;
    private int na;
    private int nd;
    private List<j> nt;
    private String nu;
    private String o;
    private int ol;
    private boolean om;
    private float oq;
    private boolean ov;
    private JSONObject oy;
    private double p;
    private boolean px;
    private int pz;
    private boolean q;
    private String qa;
    private boolean qb;
    private String qe;
    private int qg;
    private double qo;
    private double qv;
    private float r;
    private double rh;
    private int ri;
    private String rn;
    private int rr;
    private int rs;
    private boolean ry;
    private int s;
    private boolean sm;
    private int st;
    private int t;
    private String tj;
    private int tk;
    private float tl;
    private int u;
    private int uc;
    private boolean uf;
    private boolean up;
    private boolean uq;
    private String v;
    private double vl;
    private String w;
    private String wf;
    private int wi;
    private boolean wo;
    private String wq;
    private String ws;
    private String x;
    private int xp;
    private String xq;
    private float xt;
    private JSONObject xw;
    private int y;
    private boolean ya;
    private long yb = -1;
    private int yl;
    private int z;
    private int zs;
    private int zz;

    public static m j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        m mVar = new m();
        mVar.xt(jSONObject.optString("adType", "embeded"));
        mVar.az(jSONObject.optString("clickArea", "creative"));
        mVar.av(jSONObject.optString("clickTigger", AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_CLICK));
        mVar.cw(jSONObject.optString("fontFamily", "PingFangSC"));
        mVar.r(jSONObject.optString("textAlign", ScrollClickView.DIR_LEFT));
        mVar.up(jSONObject.optString(RemoteMessageConst.Notification.COLOR, "#999999"));
        mVar.m(jSONObject.optString("bgColor", "transparent"));
        mVar.ae(jSONObject.optString("bgImgUrl", ""));
        mVar.l(jSONObject.optString("bgImgData", ""));
        mVar.tl(jSONObject.optString("borderColor", "#000000"));
        mVar.g(jSONObject.optString("borderStyle", "solid"));
        mVar.oq(jSONObject.optString("heightMode", "auto"));
        mVar.qv(jSONObject.optString("widthMode", "fixed"));
        mVar.vl(jSONObject.optString("interactText", ""));
        mVar.cw(jSONObject.optBoolean("isShowBgControl", false));
        mVar.jy(jSONObject.optString("interactBgColor", ""));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("interactPosition");
        if (jSONObjectOptJSONObject != null) {
            mVar.ae(jSONObjectOptJSONObject.optInt("translateY", 0));
            mVar.tl(jSONObjectOptJSONObject.optInt("translateX", 0));
            mVar.r(jSONObjectOptJSONObject.optDouble("scaleX", 0.0d));
            mVar.up(jSONObjectOptJSONObject.optDouble("scaleY", 0.0d));
        }
        mVar.ws(jSONObject.optString("interactType", ""));
        mVar.up(jSONObject.optInt("interactSlideDirection", -1));
        mVar.i(jSONObject.optString("justifyHorizontal", "space-around"));
        mVar.w(jSONObject.optString("justifyVertical", "flex-start"));
        mVar.xt(jSONObject.optDouble("timingStart"));
        mVar.cw(jSONObject.optDouble("timingEnd"));
        mVar.r((float) jSONObject.optDouble(MediaFormat.KEY_WIDTH, 0.0d));
        mVar.cw((float) jSONObject.optDouble(MediaFormat.KEY_HEIGHT, 0.0d));
        mVar.j((float) jSONObject.optDouble("borderRadius", 0.0d));
        mVar.xt((float) jSONObject.optDouble("borderSize", 0.0d));
        mVar.xt(jSONObject.optBoolean("interactValidate", false));
        mVar.g((float) jSONObject.optDouble("fontSize", 0.0d));
        mVar.up((float) jSONObject.optDouble("paddingBottom", 0.0d));
        mVar.m((float) jSONObject.optDouble("paddingLeft", 0.0d));
        mVar.ae((float) jSONObject.optDouble("paddingRight", 0.0d));
        mVar.tl((float) jSONObject.optDouble("paddingTop", 0.0d));
        mVar.r(jSONObject.optBoolean("lineFeed", false));
        mVar.g(jSONObject.optInt("lineCount", 0));
        mVar.m(jSONObject.optDouble("lineHeight", 1.2d));
        mVar.ws(jSONObject.optInt("letterSpacing", 0));
        mVar.up(jSONObject.optBoolean("isDataFixed", false));
        mVar.az(jSONObject.optInt("fontWeight"));
        mVar.m(jSONObject.optBoolean("lineLimit"));
        mVar.av(jSONObject.optInt("position"));
        mVar.mi(jSONObject.optString("align"));
        mVar.ae(jSONObject.optBoolean("useLeft"));
        mVar.tl(jSONObject.optBoolean("useRight"));
        mVar.g(jSONObject.optBoolean("useTop"));
        mVar.oq(jSONObject.optBoolean("useBottom"));
        mVar.kt(jSONObject.optString("data"));
        mVar.xt(jSONObject.optJSONObject("i18n"));
        mVar.vl(jSONObject.optInt("marginLeft"));
        mVar.jy(jSONObject.optInt("marginRight"));
        mVar.oq(jSONObject.optInt("marginTop"));
        mVar.qv(jSONObject.optInt("marginBottom"));
        mVar.i(jSONObject.optInt("tagMaxCount"));
        mVar.qv(jSONObject.optBoolean("allowTextFlow"));
        mVar.w(jSONObject.optInt("textFlowType"));
        mVar.mi(jSONObject.optInt("textFlowDuration"));
        mVar.kt(jSONObject.optInt(ScrollClickView.DIR_LEFT));
        mVar.tj(jSONObject.optInt(ScrollClickView.DIR_RIGHT));
        mVar.f(jSONObject.optInt("top"));
        mVar.v(jSONObject.optInt("bottom"));
        mVar.tj(jSONObject.optString("alignItems", "flex-start"));
        mVar.f(jSONObject.optString(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, ""));
        mVar.j(jSONObject.optBoolean("loop", false));
        mVar.x(jSONObject.optInt("zIndex"));
        mVar.p(jSONObject.optInt("interactVisibleTime"));
        mVar.ch(jSONObject.optInt("interactHiddenTime"));
        mVar.jy(jSONObject.optBoolean("interactEnableMask"));
        mVar.ws(jSONObject.optBoolean("interactWontHide"));
        mVar.j(jSONObject.optString("bgGradient"));
        mVar.la(jSONObject.optInt("areaType"));
        mVar.gq(jSONObject.optInt("interactSlideThreshold", 0));
        mVar.uf(jSONObject.optInt("interactBottomDistance", com.bytedance.sdk.component.adexpress.r.j() ? 0 : 120));
        mVar.w(jSONObject.optBoolean("openPlayableLandingPage", false));
        mVar.cw(jSONObject.optJSONObject("video"));
        mVar.r(jSONObject.optJSONObject("image"));
        mVar.rn(jSONObject.optInt("borderShadowExtent"));
        mVar.az(jSONObject.optBoolean("bgGauseBlur"));
        mVar.wq(jSONObject.optInt("bgGauseBlurRadius"));
        mVar.av(jSONObject.optBoolean("showTimeProgress", false));
        mVar.i(jSONObject.optBoolean("showPlayButton", false));
        mVar.j(jSONObject.optDouble("bgColorCg", 0.0d));
        mVar.m(jSONObject.optInt("bgMaterialCenterCalcColor", 0));
        mVar.xt(jSONObject.optInt("borderTopLeftRadius", 0));
        mVar.j(jSONObject.optInt("borderTopRightRadius", 0));
        mVar.r(jSONObject.optInt("borderBottomLeftRadius", 0));
        mVar.cw(jSONObject.optInt("borderBottomRightRadius", 0));
        mVar.up(jSONObject.optJSONObject("interactI18n"));
        mVar.x(jSONObject.optString("imageObjectFit"));
        mVar.ch(jSONObject.optString("interactTitle"));
        mVar.h(jSONObject.optInt("interactTextPositionTop"));
        mVar.v(jSONObject.optString("imageLottieTosPath"));
        mVar.vl(jSONObject.optBoolean("animationsLoop"));
        mVar.s(jSONObject.optInt("lottieAppNameMaxLength"));
        mVar.l(jSONObject.optInt("lottieAdDescMaxLength"));
        mVar.a(jSONObject.optInt("lottieAdTitleMaxLength"));
        mVar.a(jSONObject.optString("imageFlipSlideType"));
        mVar.mi(jSONObject.optBoolean("isClickEventIntercept"));
        if (jSONObject.has("filterColor")) {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("filterColor");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i));
                }
                mVar.xt(arrayList);
            }
        }
        try {
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("animations");
            if (jSONArrayOptJSONArray2 != null) {
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i2);
                    j jVar = new j();
                    jVar.cw(jSONObject2.optString("animationType"));
                    jVar.j(jSONObject2.optDouble("animationDuration"));
                    jVar.xt(jSONObject2.optDouble("animationScaleX"));
                    jVar.cw(jSONObject2.optDouble("animationScaleY"));
                    jVar.r(jSONObject2.optString("animationTimeFunction"));
                    jVar.r(jSONObject2.optDouble("animationDelay"));
                    jVar.m(jSONObject2.optInt("animationIterationCount"));
                    jVar.up(jSONObject2.optString("animationDirection"));
                    jVar.up(jSONObject2.optDouble("animationInterval"));
                    jVar.j(jSONObject2.optInt("animationBorderWidth"));
                    jVar.j(jSONObject2.optLong("key"));
                    jVar.xt(jSONObject2.optInt("animationEffectWidth"));
                    jVar.cw(jSONObject2.optInt("animationSwing", 1));
                    jVar.r(jSONObject2.optInt("animationTranslateX"));
                    jVar.up(jSONObject2.optInt("animationTranslateY"));
                    jVar.xt(jSONObject2.optString("animationRippleBackgroundColor"));
                    jVar.j(jSONObject2.optString("animationScaleDirection"));
                    jVar.ae(jSONObject2.optInt("animationFadeStart"));
                    jVar.tl(jSONObject2.optInt("animationFadeEnd"));
                    jVar.m(jSONObject2.optString("animationFillMode"));
                    jVar.g(jSONObject2.optInt("animationBounceHeight"));
                    if (mVar.mi() > 0.0d) {
                        jVar.r(jVar.ws() + mVar.mi());
                    }
                    arrayList2.add(jVar);
                }
                mVar.j(arrayList2);
            }
            if (jSONObject.has("triggerSlideMinDistance")) {
                mVar.s(jSONObject.optString("triggerSlideDirection", "0"));
                mVar.j(jSONObject.optLong("triggerSlideMinDistance", 0L));
            }
        } catch (Exception e) {
            vl.j(e);
        }
        return mVar;
    }

    private void l(String str) {
        this.o = str;
    }

    public String a() {
        return this.tj;
    }

    public int ae() {
        return this.yl;
    }

    public String aq() {
        return this.xq;
    }

    public float av() {
        return this.tl;
    }

    public float az() {
        return this.ae;
    }

    public int b() {
        return this.nd;
    }

    public String c() {
        return this.la;
    }

    public String ch() {
        return this.o;
    }

    public int cw() {
        return this.tk;
    }

    public int d() {
        return this.ri;
    }

    public double e() {
        return this.rh;
    }

    public String ed() {
        return this.h;
    }

    public boolean el() {
        return this.lx;
    }

    public int et() {
        return this.u;
    }

    public String f() {
        return this.av;
    }

    public boolean ff() {
        return this.q;
    }

    public int fx() {
        return this.t;
    }

    public int g() {
        return this.d;
    }

    public int gq() {
        return this.s;
    }

    public boolean gr() {
        return this.ka;
    }

    public String gx() {
        return this.gq;
    }

    public String h() {
        return this.x;
    }

    public int hh() {
        return this.f8089c;
    }

    public int hl() {
        return this.n;
    }

    public float i() {
        return this.g;
    }

    public long ig() {
        return this.yb;
    }

    public int ik() {
        return this.zs;
    }

    public int im() {
        return this.st;
    }

    public String jl() {
        return this.ig;
    }

    public boolean jy() {
        return this.up;
    }

    public String k() {
        return this.e;
    }

    public int ka() {
        return this.qg;
    }

    public boolean kc() {
        return this.sm;
    }

    public int ki() {
        return this.im;
    }

    public double kt() {
        return this.vl;
    }

    public boolean la() {
        return this.ch;
    }

    public boolean ll() {
        return this.px;
    }

    public int ln() {
        return this.aq;
    }

    public JSONObject m() {
        return this.xw;
    }

    public double mi() {
        return this.qv;
    }

    public String n() {
        return this.rn;
    }

    public boolean na() {
        return this.ik;
    }

    public String nd() {
        return this.wq;
    }

    public String nt() {
        return this.qa;
    }

    public boolean nu() {
        return this.wo;
    }

    public List<String> o() {
        return this.hu;
    }

    public int ol() {
        return this.ed;
    }

    public JSONObject om() {
        return this.oy;
    }

    public String oq() {
        return this.fp;
    }

    public String ov() {
        return this.qe;
    }

    public String oy() {
        return this.gr;
    }

    public String p() {
        return this.v;
    }

    public int px() {
        List<j> list = this.nt;
        if (list == null) {
            return 0;
        }
        for (j jVar : list) {
            if ("translate".equals(jVar.g()) && jVar.ae() < 0) {
                return -jVar.ae();
            }
        }
        return 0;
    }

    public boolean pz() {
        return this.ry;
    }

    public int q() {
        return this.ol;
    }

    public int qa() {
        return this.zz;
    }

    public boolean qb() {
        return this.hh;
    }

    public List<j> qe() {
        return this.nt;
    }

    public void qg() {
        j(this, this.ll);
    }

    public int qo() {
        return this.y;
    }

    public float qv() {
        return this.j;
    }

    public int r() {
        return this.fx;
    }

    public boolean rh() {
        return this.uf;
    }

    public int ri() {
        return this.xp;
    }

    public int rn() {
        return this.f8087a;
    }

    public JSONObject rr() {
        return this.k;
    }

    public void rs() {
        j(this, this.oy);
    }

    public boolean ry() {
        return this.qb;
    }

    public String s() {
        return this.mi;
    }

    public boolean sm() {
        return this.hl;
    }

    public int st() {
        return this.ff;
    }

    public String t() {
        return this.nu;
    }

    public String tj() {
        return this.az;
    }

    public boolean tk() {
        return this.uq;
    }

    public double tl() {
        return this.qo;
    }

    public int u() {
        return this.rs;
    }

    public String uc() {
        return this.wf;
    }

    public double uf() {
        return this.p;
    }

    public int up() {
        return this.na;
    }

    public boolean uq() {
        return this.om;
    }

    public String v() {
        return this.i;
    }

    public float vl() {
        return this.xt;
    }

    public float w() {
        return this.oq;
    }

    public int wf() {
        return this.kc;
    }

    public int wi() {
        return this.ki;
    }

    public boolean wo() {
        return this.ov;
    }

    public double wq() {
        return this.l;
    }

    public float ws() {
        return this.m;
    }

    public String x() {
        return this.w;
    }

    public int xp() {
        return this.rr;
    }

    public int xq() {
        return this.f8088b;
    }

    public int xt() {
        return this.wi;
    }

    public int xw() {
        return this.uc;
    }

    public int y() {
        return this.pz;
    }

    public int ya() {
        return this.z;
    }

    public String yb() {
        return ("flip".equals(this.el) || "slide".equals(this.el)) ? this.el : "slide";
    }

    public int yl() {
        return this.et;
    }

    public int z() {
        return this.gx;
    }

    public String zs() {
        return this.jl;
    }

    public boolean zz() {
        return this.ya;
    }

    public void a(int i) {
        this.qg = i;
    }

    public void ae(float f) {
        this.tl = f;
    }

    public void av(String str) {
        this.gq = str;
    }

    public void az(String str) {
        this.la = str;
    }

    public void ch(int i) {
        this.im = i;
    }

    public void cw(int i) {
        this.fx = i;
    }

    public void f(int i) {
        this.st = i;
    }

    public void g(float f) {
        this.oq = f;
    }

    public void gq(int i) {
        this.ri = i;
    }

    public void h(int i) {
        this.et = i;
    }

    public void i(String str) {
        this.rn = str;
    }

    public void jy(String str) {
        this.x = str;
    }

    public void kt(String str) {
        this.xq = str;
    }

    public String l() {
        return this.f;
    }

    public void la(int i) {
        this.uc = i;
    }

    public void m(int i) {
        this.d = i;
    }

    public void mi(String str) {
        this.e = str;
    }

    public void oq(String str) {
        this.tj = str;
    }

    public void p(int i) {
        this.y = i;
    }

    public void qv(String str) {
        this.f = str;
    }

    public void r(int i) {
        this.na = i;
    }

    public void rn(int i) {
        this.ki = i;
    }

    public void s(int i) {
        this.zs = i;
    }

    public void tj(int i) {
        this.rr = i;
    }

    public void tl(float f) {
        this.g = f;
    }

    public void uf(int i) {
        this.u = i;
    }

    public void up(int i) {
        this.yl = i;
    }

    public void v(int i) {
        this.pz = i;
    }

    public void vl(String str) {
        this.v = str;
    }

    public void w(String str) {
        this.wq = str;
    }

    public void wq(int i) {
        this.t = i;
    }

    public void ws(String str) {
        this.h = str;
    }

    public void x(int i) {
        this.xp = i;
    }

    public void xt(int i) {
        this.tk = i;
    }

    public void a(String str) {
        this.el = str;
    }

    public void ae(String str) {
        this.w = str;
    }

    public void av(int i) {
        this.f8088b = i;
    }

    public void az(int i) {
        this.z = i;
    }

    public void ch(String str) {
        this.jl = str;
    }

    public void cw(float f) {
        this.cw = f;
    }

    public void f(String str) {
        this.wf = str;
    }

    public void g(String str) {
        this.kt = str;
    }

    public void i(int i) {
        this.ff = i;
    }

    public void jy(int i) {
        this.nd = i;
    }

    public void kt(int i) {
        this.aq = i;
    }

    public void l(int i) {
        this.rs = i;
    }

    public void m(float f) {
        this.ae = f;
    }

    public void mi(int i) {
        this.kc = i;
    }

    public void oq(int i) {
        this.f8089c = i;
    }

    public void qv(int i) {
        this.gx = i;
    }

    public void r(float f) {
        this.r = f;
    }

    public void s(String str) {
        this.ig = str;
    }

    public void tj(String str) {
        this.qa = str;
    }

    public void tl(String str) {
        this.mi = str;
    }

    public void up(float f) {
        this.m = f;
    }

    public void v(String str) {
        this.nu = str;
    }

    public void vl(int i) {
        this.n = i;
    }

    public void w(int i) {
        this.zz = i;
    }

    public void ws(int i) {
        this.ol = i;
    }

    public void x(String str) {
        this.gr = str;
    }

    public void xt(float f) {
        this.xt = f;
    }

    public void ae(int i) {
        this.s = i;
    }

    public void av(boolean z) {
        this.ik = z;
    }

    public void az(boolean z) {
        this.uq = z;
    }

    public void cw(double d) {
        this.vl = d;
    }

    public void g(int i) {
        this.ed = i;
    }

    public void i(boolean z) {
        this.ka = z;
    }

    public void jy(boolean z) {
        this.ov = z;
    }

    public void m(String str) {
        this.i = str;
    }

    public void mi(boolean z) {
        this.lx = z;
    }

    public void oq(boolean z) {
        this.sm = z;
    }

    public void qv(boolean z) {
        this.ry = z;
    }

    public void r(String str) {
        this.az = str;
    }

    public void tl(int i) {
        this.f8087a = i;
    }

    public void up(String str) {
        this.av = str;
    }

    public void vl(boolean z) {
        this.om = z;
    }

    public void w(boolean z) {
        this.wo = z;
    }

    public void ws(boolean z) {
        this.px = z;
    }

    public void xt(boolean z) {
        this.up = z;
    }

    public void ae(boolean z) {
        this.q = z;
    }

    public void cw(String str) {
        this.ws = str;
    }

    public void g(boolean z) {
        this.ya = z;
    }

    public void m(double d) {
        this.rh = d;
    }

    public void r(double d) {
        this.l = d;
    }

    public void tl(boolean z) {
        this.qb = z;
    }

    public void up(double d) {
        this.p = d;
    }

    public void xt(double d) {
        this.qv = d;
    }

    public void cw(boolean z) {
        this.ch = z;
    }

    public void m(boolean z) {
        this.hl = z;
    }

    public void r(boolean z) {
        this.uf = z;
    }

    public void up(boolean z) {
        this.hh = z;
    }

    public void xt(String str) {
        this.jy = str;
    }

    public void cw(JSONObject jSONObject) {
        this.ll = jSONObject;
    }

    public void r(JSONObject jSONObject) {
        this.oy = jSONObject;
    }

    public void up(JSONObject jSONObject) {
        this.xw = jSONObject;
    }

    public void xt(JSONObject jSONObject) {
        this.k = jSONObject;
    }

    public void xt(List<String> list) {
        this.hu = list;
    }

    public boolean j() {
        return this.ln;
    }

    public void j(boolean z) {
        this.ln = z;
    }

    public void j(int i) {
        this.wi = i;
    }

    public void j(double d) {
        this.qo = d;
    }

    public void j(String str) {
        this.fp = str;
    }

    public void j(float f) {
        this.j = f;
    }

    public void j(List<j> list) {
        this.nt = list;
    }

    public void j(long j) {
        this.yb = j;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void j(m mVar, JSONObject jSONObject) {
        if (mVar == null || jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            next.hashCode();
            byte b2 = -1;
            switch (next.hashCode()) {
                case -2067713583:
                    if (next.equals("isShowBgControl")) {
                        b2 = 0;
                    }
                    break;
                case -1965619659:
                    if (next.equals("clickArea")) {
                        b2 = 1;
                    }
                    break;
                case -1912831834:
                    if (next.equals("triggerSlideDirection")) {
                        b2 = 2;
                    }
                    break;
                case -1885934767:
                    if (next.equals("bgImgUrl")) {
                        b2 = 3;
                    }
                    break;
                case -1822062213:
                    if (next.equals("lineCount")) {
                        b2 = 4;
                    }
                    break;
                case -1821293778:
                    if (next.equals("openPlayableLandingPage")) {
                        b2 = 5;
                    }
                    break;
                case -1813937113:
                    if (next.equals("lineLimit")) {
                        b2 = 6;
                    }
                    break;
                case -1578250488:
                    if (next.equals("interactBgColor")) {
                        b2 = 7;
                    }
                    break;
                case -1501175880:
                    if (next.equals("paddingLeft")) {
                        b2 = 8;
                    }
                    break;
                case -1422965251:
                    if (next.equals("adType")) {
                        b2 = 9;
                    }
                    break;
                case -1383228885:
                    if (next.equals("bottom")) {
                        b2 = 10;
                    }
                    break;
                case -1224696685:
                    if (next.equals("fontFamily")) {
                        b2 = 11;
                    }
                    break;
                case -1221029593:
                    if (next.equals(MediaFormat.KEY_HEIGHT)) {
                        b2 = 12;
                    }
                    break;
                case -1065511464:
                    if (next.equals("textAlign")) {
                        b2 = ei.k;
                    }
                    break;
                case -1063257157:
                    if (next.equals("alignItems")) {
                        b2 = ei.l;
                    }
                    break;
                case -1046708884:
                    if (next.equals("interactValidate")) {
                        b2 = ei.m;
                    }
                    break;
                case -1044792121:
                    if (next.equals("marginTop")) {
                        b2 = 16;
                    }
                    break;
                case -1019884910:
                    if (next.equals("useBottom")) {
                        b2 = 17;
                    }
                    break;
                case -1005195314:
                    if (next.equals("triggerSlideMinDistance")) {
                        b2 = 18;
                    }
                    break;
                case -962590849:
                    if (next.equals(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION)) {
                        b2 = 19;
                    }
                    break;
                case -912366651:
                    if (next.equals("tagMaxCount")) {
                        b2 = 20;
                    }
                    break;
                case -848877971:
                    if (next.equals("interactHiddenTime")) {
                        b2 = 21;
                    }
                    break;
                case -836058546:
                    if (next.equals("useTop")) {
                        b2 = 22;
                    }
                    break;
                case -734428249:
                    if (next.equals("fontWeight")) {
                        b2 = 23;
                    }
                    break;
                case -731417480:
                    if (next.equals("zIndex")) {
                        b2 = 24;
                    }
                    break;
                case -709393864:
                    if (next.equals("timingStart")) {
                        b2 = 25;
                    }
                    break;
                case -515807685:
                    if (next.equals("lineHeight")) {
                        b2 = 26;
                    }
                    break;
                case -321658193:
                    if (next.equals("textFlowDuration")) {
                        b2 = 27;
                    }
                    break;
                case -295409451:
                    if (next.equals("useRight")) {
                        b2 = 28;
                    }
                    break;
                case -289173127:
                    if (next.equals("marginBottom")) {
                        b2 = 29;
                    }
                    break;
                case -204859874:
                    if (next.equals("bgColor")) {
                        b2 = 30;
                    }
                    break;
                case -191748762:
                    if (next.equals("isClickEventIntercept")) {
                        b2 = 31;
                    }
                    break;
                case -148259282:
                    if (next.equals("useLeft")) {
                        b2 = 32;
                    }
                    break;
                case -51738487:
                    if (next.equals("widthMode")) {
                        b2 = Framer.ENTER_FRAME_PREFIX;
                    }
                    break;
                case 115029:
                    if (next.equals("top")) {
                        b2 = 34;
                    }
                    break;
                case 3076010:
                    if (next.equals("data")) {
                        b2 = 35;
                    }
                    break;
                case 3317767:
                    if (next.equals(ScrollClickView.DIR_LEFT)) {
                        b2 = 36;
                    }
                    break;
                case 3327652:
                    if (next.equals("loop")) {
                        b2 = 37;
                    }
                    break;
                case 90130308:
                    if (next.equals("paddingTop")) {
                        b2 = 38;
                    }
                    break;
                case 92903173:
                    if (next.equals("align")) {
                        b2 = 39;
                    }
                    break;
                case 94842723:
                    if (next.equals(RemoteMessageConst.Notification.COLOR)) {
                        b2 = 40;
                    }
                    break;
                case 108511772:
                    if (next.equals(ScrollClickView.DIR_RIGHT)) {
                        b2 = 41;
                    }
                    break;
                case 113126854:
                    if (next.equals(MediaFormat.KEY_WIDTH)) {
                        b2 = 42;
                    }
                    break;
                case 164611121:
                    if (next.equals("timingEnd")) {
                        b2 = 43;
                    }
                    break;
                case 202355100:
                    if (next.equals("paddingBottom")) {
                        b2 = 44;
                    }
                    break;
                case 247204452:
                    if (next.equals("allowTextFlow")) {
                        b2 = Framer.STDIN_FRAME_PREFIX;
                    }
                    break;
                case 302841174:
                    if (next.equals("interactWontHide")) {
                        b2 = 46;
                    }
                    break;
                case 365601008:
                    if (next.equals("fontSize")) {
                        b2 = 47;
                    }
                    break;
                case 428975654:
                    if (next.equals("justifyVertical")) {
                        b2 = 48;
                    }
                    break;
                case 439444041:
                    if (next.equals("interactVisibleTime")) {
                        b2 = Framer.STDOUT_FRAME_PREFIX;
                    }
                    break;
                case 713848971:
                    if (next.equals("paddingRight")) {
                        b2 = Framer.STDERR_FRAME_PREFIX;
                    }
                    break;
                case 722830999:
                    if (next.equals("borderColor")) {
                        b2 = 51;
                    }
                    break;
                case 737768677:
                    if (next.equals("borderStyle")) {
                        b2 = 52;
                    }
                    break;
                case 747804969:
                    if (next.equals("position")) {
                        b2 = 53;
                    }
                    break;
                case 791643104:
                    if (next.equals("isDataFixed")) {
                        b2 = 54;
                    }
                    break;
                case 975087886:
                    if (next.equals("marginRight")) {
                        b2 = 55;
                    }
                    break;
                case 1110826708:
                    if (next.equals("justifyHorizontal")) {
                        b2 = 56;
                    }
                    break;
                case 1122368895:
                    if (next.equals("interactPosition")) {
                        b2 = 57;
                    }
                    break;
                case 1188229042:
                    if (next.equals("lineFeed")) {
                        b2 = 58;
                    }
                    break;
                case 1332036739:
                    if (next.equals("interactText")) {
                        b2 = 59;
                    }
                    break;
                case 1332055696:
                    if (next.equals("interactType")) {
                        b2 = 60;
                    }
                    break;
                case 1349188574:
                    if (next.equals("borderRadius")) {
                        b2 = 61;
                    }
                    break;
                case 1360828714:
                    if (next.equals("clickTigger")) {
                        b2 = 62;
                    }
                    break;
                case 1490178922:
                    if (next.equals("heightMode")) {
                        b2 = 63;
                    }
                    break;
                case 1761274325:
                    if (next.equals("textFlowType")) {
                        b2 = 64;
                    }
                    break;
                case 1824903757:
                    if (next.equals("borderSize")) {
                        b2 = 65;
                    }
                    break;
                case 1970934485:
                    if (next.equals("marginLeft")) {
                        b2 = 66;
                    }
                    break;
                case 2111078717:
                    if (next.equals("letterSpacing")) {
                        b2 = 67;
                    }
                    break;
            }
            switch (b2) {
                case 0:
                    mVar.cw(jSONObject.optBoolean(next, false));
                    break;
                case 1:
                    mVar.az(jSONObject.optString(next));
                    break;
                case 2:
                    mVar.s(jSONObject.optString(next));
                    break;
                case 3:
                    mVar.ae(jSONObject.optString(next));
                    break;
                case 4:
                    mVar.g(jSONObject.optInt(next));
                    break;
                case 5:
                    mVar.w(jSONObject.optBoolean(next));
                    break;
                case 6:
                    mVar.m(jSONObject.optBoolean(next));
                    break;
                case 7:
                    mVar.jy(jSONObject.optString(next));
                    break;
                case 8:
                    mVar.m((float) jSONObject.optDouble(next));
                    break;
                case 9:
                    mVar.xt(jSONObject.optString(next));
                    break;
                case 10:
                    mVar.v(jSONObject.optInt(next));
                    break;
                case 11:
                    mVar.cw(jSONObject.optString(next));
                    break;
                case 12:
                    mVar.cw((float) jSONObject.optDouble(next));
                    break;
                case 13:
                    mVar.r(jSONObject.optString(next));
                    break;
                case 14:
                    mVar.tj(jSONObject.optString(next));
                    break;
                case 15:
                    mVar.xt(jSONObject.optBoolean(next));
                    break;
                case 16:
                    mVar.oq(jSONObject.optInt(next));
                    break;
                case 17:
                    mVar.oq(jSONObject.optBoolean(next));
                    break;
                case 18:
                    mVar.j(jSONObject.optLong(next));
                    break;
                case 19:
                    mVar.f(jSONObject.optString(next));
                    break;
                case 20:
                    mVar.i(jSONObject.optInt(next));
                    break;
                case 21:
                    mVar.ch(jSONObject.optInt(next));
                    break;
                case 22:
                    mVar.g(jSONObject.optBoolean(next));
                    break;
                case 23:
                    mVar.az(jSONObject.optInt(next));
                    break;
                case 24:
                    mVar.x(jSONObject.optInt(next));
                    break;
                case 25:
                    mVar.xt(jSONObject.optDouble(next));
                    break;
                case 26:
                    mVar.m(jSONObject.optDouble(next));
                    break;
                case 27:
                    mVar.mi(jSONObject.optInt(next));
                    break;
                case 28:
                    mVar.tl(jSONObject.optBoolean(next));
                    break;
                case 29:
                    mVar.qv(jSONObject.optInt(next));
                    break;
                case 30:
                    mVar.m(jSONObject.optString(next));
                    break;
                case 31:
                    mVar.ws(jSONObject.optBoolean(next));
                    break;
                case 32:
                    mVar.ae(jSONObject.optBoolean(next));
                    break;
                case 33:
                    mVar.qv(jSONObject.optString(next));
                    break;
                case 34:
                    mVar.f(jSONObject.optInt(next));
                    break;
                case 35:
                    mVar.kt(jSONObject.optString(next));
                    break;
                case 36:
                    mVar.kt(jSONObject.optInt(next));
                    break;
                case 37:
                    mVar.j(jSONObject.optBoolean(next));
                    break;
                case 38:
                    mVar.tl((float) jSONObject.optDouble(next));
                    break;
                case 39:
                    mVar.mi(jSONObject.optString(next));
                    break;
                case 40:
                    mVar.up(jSONObject.optString(next));
                    break;
                case 41:
                    mVar.tj(jSONObject.optInt(next));
                    break;
                case 42:
                    mVar.r((float) jSONObject.optDouble(next));
                    break;
                case 43:
                    mVar.cw(jSONObject.optDouble(next));
                    break;
                case 44:
                    mVar.up((float) jSONObject.optDouble(next));
                    break;
                case 45:
                    mVar.qv(jSONObject.optBoolean(next));
                    break;
                case 46:
                    mVar.ws(jSONObject.optBoolean(next));
                    break;
                case 47:
                    mVar.g((float) jSONObject.optDouble(next));
                    break;
                case 48:
                    mVar.w(jSONObject.optString(next));
                    break;
                case 49:
                    mVar.p(jSONObject.optInt(next));
                    break;
                case 50:
                    mVar.ae((float) jSONObject.optDouble(next));
                    break;
                case 51:
                    mVar.tl(jSONObject.optString(next));
                    break;
                case 52:
                    mVar.g(jSONObject.optString(next));
                    break;
                case 53:
                    mVar.av(jSONObject.optInt(next));
                    break;
                case 54:
                    mVar.up(jSONObject.optBoolean(next));
                    break;
                case 55:
                    mVar.jy(jSONObject.optInt(next));
                    break;
                case 56:
                    mVar.i(jSONObject.optString(next));
                    break;
                case 57:
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                    if (jSONObjectOptJSONObject != null) {
                        mVar.ae(jSONObjectOptJSONObject.optInt("translateY", 0));
                        mVar.tl(jSONObjectOptJSONObject.optInt("translateX", 0));
                        mVar.r(jSONObjectOptJSONObject.optDouble("scaleX", 0.0d));
                        mVar.up(jSONObjectOptJSONObject.optDouble("scaleY", 0.0d));
                    }
                    break;
                case 58:
                    mVar.r(jSONObject.optBoolean(next));
                    break;
                case 59:
                    mVar.vl(jSONObject.optString(next));
                    break;
                case 60:
                    mVar.ws(jSONObject.optString(next));
                    break;
                case 61:
                    mVar.j((float) jSONObject.optDouble(next));
                    break;
                case 62:
                    mVar.av(jSONObject.optString(next));
                    break;
                case 63:
                    mVar.oq(jSONObject.optString(next));
                    break;
                case 64:
                    mVar.w(jSONObject.optInt(next));
                    break;
                case 65:
                    mVar.xt((float) jSONObject.optDouble(next));
                    break;
                case 66:
                    mVar.vl(jSONObject.optInt(next));
                    break;
                case 67:
                    mVar.ws(jSONObject.optInt(next));
                    break;
            }
        }
    }
}
