package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import android.view.View;
import android.webkit.JavascriptInterface;
import androidx.core.app.NotificationCompat;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.location.LocationConst;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.av.j;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.x;
import com.bytedance.sdk.openadsdk.core.tj.xp;
import com.bytedance.sdk.openadsdk.core.widget.ae;
import com.bytedance.sdk.openadsdk.core.xt.r;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.sdk.team.model.MuteMemberAttachment;
import com.sun.jna.Callback;
import com.umeng.analytics.pro.ei;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes3.dex */
public class rn implements com.bytedance.sdk.component.adexpress.up.xt, l.j, com.bytedance.sdk.openadsdk.core.av.xt {
    private static final Map<String, Boolean> cw;
    private static volatile boolean e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<n> f8159a;
    private com.bytedance.sdk.openadsdk.core.av.cw ae;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WeakReference<com.bytedance.sdk.openadsdk.core.ugeno.component.interact.g> f8160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8161c;
    private WeakReference<com.bytedance.sdk.openadsdk.core.w.xt> ch;
    private boolean ed;
    private WeakReference<com.bytedance.sdk.openadsdk.core.w.r> f;
    private WeakReference<View> g;
    private com.bytedance.sdk.component.j.i gq;
    private JSONObject hh;
    private WeakReference<com.bytedance.sdk.openadsdk.core.ugeno.ae.xt> hl;
    private SoftReference<com.bytedance.sdk.component.adexpress.xt.qv> i;
    protected Map<String, Object> j;
    private n jy;
    private WeakReference<com.bytedance.sdk.openadsdk.core.av.r> kt;
    private HashMap<String, qv> l;
    private com.bytedance.sdk.openadsdk.m.j la;
    private final WeakReference<Context> m;
    private JSONObject mi;
    private com.bytedance.sdk.openadsdk.core.ugeno.xt ol;
    private String oq;
    private AtomicBoolean q;
    private WeakReference<com.bytedance.sdk.openadsdk.core.w.up> qb;
    private int qv;
    private WeakReference<SSWebView> r;
    private ae.j rh;
    private String rn;
    private WeakReference<com.bytedance.sdk.openadsdk.core.w.m> s;
    private WeakReference<com.bytedance.sdk.openadsdk.core.w.j> tj;
    private String tl;
    private WeakReference<com.bytedance.sdk.openadsdk.qv.j> v;
    private String vl;
    private com.bytedance.sdk.openadsdk.core.widget.j.j wq;
    private JSONObject x;
    private List<JSONObject> z;
    boolean xt = false;
    private boolean ws = false;
    private boolean az = true;
    private boolean av = true;
    private final com.bytedance.sdk.openadsdk.core.nativeexpress.vl w = new com.bytedance.sdk.openadsdk.core.nativeexpress.vl();
    private boolean p = false;
    private boolean h = false;
    private boolean uf = false;
    private boolean gx = false;
    private boolean n = false;
    private boolean nd = false;
    private com.bytedance.sdk.component.utils.l up = new com.bytedance.sdk.component.utils.l(Looper.getMainLooper(), this);

    public static class j {
        public String cw;
        public String j;
        public JSONObject r;
        public int up;
        public String xt;
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        cw = concurrentHashMap;
        Boolean bool = Boolean.TRUE;
        concurrentHashMap.put("log_event", bool);
        concurrentHashMap.put("private", bool);
        concurrentHashMap.put("dispatch_message", bool);
        concurrentHashMap.put("custom_event", bool);
        concurrentHashMap.put("log_event_v3", bool);
        e = false;
    }

    public rn(Context context) {
        this.m = new WeakReference<>(context);
    }

    private void av(JSONObject jSONObject) {
        WeakReference<com.bytedance.sdk.openadsdk.core.w.xt> weakReference = this.ch;
        if (weakReference == null || jSONObject == null || weakReference.get() == null) {
            return;
        }
        this.ch.get().j(jSONObject.optBoolean("isRenderSuc", false), jSONObject.optInt("code", -1), jSONObject.optString("msg", ""));
    }

    private boolean b() {
        return this.f8160b != null;
    }

    private JSONObject c() {
        View view;
        SSWebView sSWebView;
        try {
            view = this.g.get();
            sSWebView = this.r.get();
        } catch (Throwable unused) {
        }
        if (view == null || sSWebView == null) {
            com.bytedance.sdk.component.utils.vl.r("TTAndroidObject", "setCloseButtonInfo error closeButton is null");
            return null;
        }
        int[] iArrXt = com.bytedance.sdk.openadsdk.core.rn.ed.xt(view);
        int[] iArrXt2 = com.bytedance.sdk.openadsdk.core.rn.ed.xt(sSWebView);
        if (iArrXt != null && iArrXt2 != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("x", com.bytedance.sdk.openadsdk.core.rn.ed.r(v.getContext(), iArrXt[0] - iArrXt2[0]));
            jSONObject.put("y", com.bytedance.sdk.openadsdk.core.rn.ed.r(v.getContext(), iArrXt[1] - iArrXt2[1]));
            jSONObject.put("w", com.bytedance.sdk.openadsdk.core.rn.ed.r(v.getContext(), view.getWidth()));
            jSONObject.put("h", com.bytedance.sdk.openadsdk.core.rn.ed.r(v.getContext(), view.getHeight()));
            jSONObject.put("isExist", true);
            return jSONObject;
        }
        com.bytedance.sdk.component.utils.vl.r("TTAndroidObject", "setCloseButtonInfo error position or webViewPosition is null");
        return null;
    }

    private com.bytedance.sdk.component.jy.cw ed() {
        WeakReference<SSWebView> weakReference = this.r;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private JSONObject f(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVarRr;
        if (this.j != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                String strOptString = jSONObject.optString("ad_extra_data", null);
                if (strOptString != null) {
                    jSONObject2 = new JSONObject(strOptString);
                }
                if (h.m()) {
                    try {
                        n nVar = this.jy;
                        if (nVar != null && (xtVarRr = nVar.rr()) != null) {
                            String strJy = xtVarRr.jy();
                            if (!TextUtils.isEmpty(strJy)) {
                                jSONObject2.putOpt("media_extra", strJy);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                for (Map.Entry<String, Object> entry : this.j.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.vl.cw(e2.toString());
            }
        }
        return jSONObject;
    }

    private static List<String> gx() {
        return Arrays.asList("appInfo", "adInfo", "getTemplateInfo", "getTeMaiAds");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hh() {
        Context context;
        List<n> list = this.f8159a;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.l = new HashMap<>();
        WeakReference<SSWebView> weakReference = this.r;
        SSWebView sSWebView = weakReference != null ? weakReference.get() : null;
        WeakReference<Context> weakReference2 = this.m;
        if (weakReference2 == null || (context = weakReference2.get()) == null) {
            return;
        }
        for (n nVar : this.f8159a) {
            this.l.put(nVar.fs(), new qv(context, nVar, sSWebView, this.rn));
        }
    }

    private void hl() {
        if (this.ae == null) {
            this.ae = com.bytedance.sdk.openadsdk.core.av.j.j(this, this.jy, this.gx);
        }
    }

    private void mi(JSONObject jSONObject) {
        WeakReference<com.bytedance.sdk.openadsdk.core.av.r> weakReference;
        com.bytedance.sdk.openadsdk.core.av.r rVar;
        if (jSONObject == null || (weakReference = this.kt) == null || (rVar = weakReference.get()) == null) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("temaiProductIds");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                rVar.j(false, null);
            } else {
                rVar.j(true, jSONArrayOptJSONArray);
            }
        } catch (Exception unused) {
            rVar.j(false, null);
        }
    }

    private void n() {
        WeakReference<com.bytedance.sdk.openadsdk.core.w.m> weakReference = this.s;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.s.get().j();
    }

    private void nd() {
        WeakReference<com.bytedance.sdk.openadsdk.core.w.m> weakReference = this.s;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.s.get().xt();
    }

    private void ol() {
        xp xpVarAl;
        Context context;
        n nVar = this.jy;
        if (nVar != null && (xpVarAl = nVar.al()) != null && xpVarAl.xt() == 1 && xpVarAl.m() == 1) {
            hl();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("data", new JSONObject());
            } catch (Throwable unused) {
            }
            WeakReference<Context> weakReference = this.m;
            if (weakReference == null || (context = weakReference.get()) == null) {
                return;
            }
            this.ae.j(context, jSONObject, this.oq, this.qv, this.ws, true);
            j(jSONObject, false);
        }
    }

    private JSONObject rh() {
        return j(this.jy, this.q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tj(JSONObject jSONObject) {
        com.bytedance.sdk.component.jy.cw cwVarEd = ed();
        if (cwVarEd != null) {
            com.bytedance.sdk.component.utils.qv.j(cwVarEd, "javascript:ToutiaoJSBridge._handleMessageFromToutiao(" + jSONObject.toString() + ")");
        }
    }

    private void uf() {
        n nVar;
        WeakReference<SSWebView> weakReference = this.r;
        if (weakReference == null || weakReference.get() == null || (nVar = this.jy) == null) {
            return;
        }
        int iSi = nVar.si();
        int iHo = this.jy.ho();
        int iKm = this.jy.km();
        int iWo = this.jy.wo();
        int iQo = this.jy.qo();
        JSONObject jSONObjectMt = this.jy.mt();
        JSONObject jSONObjectXn = this.jy.xn();
        JSONObject jSONObjectLr = this.jy.lr();
        this.r.get().setShakeValue(iSi);
        this.r.get().setDeepShakeValue(iHo);
        this.r.get().setWriggleValue(iKm);
        this.r.get().setTwistConfig(jSONObjectMt);
        this.r.get().setShakeInteractConf(jSONObjectXn);
        this.r.get().setTwistInteractConf(jSONObjectLr);
        this.r.get().setCalculationMethod(iWo);
        this.r.get().setCalculationTwistMethod(iQo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean w(JSONObject jSONObject) {
        return jSONObject.has("borderRadiusTopLeft") && jSONObject.has("borderRadiusBottomLeft") && jSONObject.has("borderRadiusTopRight") && jSONObject.has("borderRadiusBottomRight");
    }

    private boolean wq() {
        return oq.i().z();
    }

    private boolean z() {
        n nVar = this.jy;
        if (nVar == null || nVar.ag() == null || com.bytedance.sdk.openadsdk.core.rn.tj.xt(this.jy) || this.p || this.jy.ag().optInt("parent_type") != 2) {
            return false;
        }
        int iTl = com.bytedance.sdk.openadsdk.core.rn.uf.tl(this.jy);
        if (iTl != 8 && iTl != 7) {
            return false;
        }
        this.p = true;
        return true;
    }

    public void a() {
        com.bytedance.sdk.openadsdk.core.av.cw cwVar = this.ae;
        if (cwVar != null) {
            cwVar.xt();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.up.xt
    @JavascriptInterface
    public void adAnalysisData(String str) {
    }

    @Override // com.bytedance.sdk.component.adexpress.up.xt
    @JavascriptInterface
    public String adInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            r(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    public boolean ae() {
        return this.n;
    }

    @Override // com.bytedance.sdk.component.adexpress.up.xt
    @JavascriptInterface
    public String appInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            cw(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    public void az() {
        this.w.r();
    }

    public String ch() {
        return com.bytedance.sdk.openadsdk.core.rn.uf.j(this.qv);
    }

    @Override // com.bytedance.sdk.component.adexpress.up.xt
    @JavascriptInterface
    public void changeVideoState(final String str) {
        com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    rn.this.tl(new JSONObject(str));
                } catch (Exception e2) {
                    com.bytedance.sdk.component.utils.vl.j(e2);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.up.xt
    @JavascriptInterface
    public void clickEvent(final String str) {
        com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    rn.this.qv(new JSONObject(str));
                } catch (Exception e2) {
                    com.bytedance.sdk.component.utils.vl.j(e2);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.up.xt
    @JavascriptInterface
    public void dynamicTrack(String str) {
        try {
            jy(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    public boolean g() {
        n nVar = this.jy;
        return nVar != null && nVar.b();
    }

    public Context getContext() {
        return this.m.get();
    }

    @Override // com.bytedance.sdk.component.adexpress.up.xt
    @JavascriptInterface
    public String getCurrentVideoState() {
        JSONObject jSONObject = new JSONObject();
        i(jSONObject);
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.up.xt
    @JavascriptInterface
    public String getData(String str) {
        if (TextUtils.isEmpty(str)) {
            return this.mi.toString();
        }
        try {
            JSONObject jSONObjectJ = com.bytedance.sdk.openadsdk.core.nativeexpress.xt.xt.j(this.mi, new JSONObject(str));
            return jSONObjectJ == null ? this.mi.toString() : jSONObjectJ.toString();
        } catch (Exception unused) {
            return this.mi.toString();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.up.xt
    @JavascriptInterface
    public String getTemplateInfo() {
        xt("getTemplateInfo", true);
        try {
            vl();
            xt("getTemplateInfo", false);
            return this.mi.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public void gq() {
        if (this.w.vl() != null) {
            this.w.vl().g();
        }
    }

    public int h() {
        if (this.w.vl() == null) {
            return 0;
        }
        return this.w.vl().cw();
    }

    public void i() {
        WeakReference<com.bytedance.sdk.openadsdk.qv.j> weakReference = this.v;
        if (weakReference == null || weakReference.get() == null) {
            this.w.qv();
        } else {
            this.v.get().j();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.up.xt
    @JavascriptInterface
    public void initRenderFinish() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.9
            @Override // java.lang.Runnable
            public void run() {
                if (rn.this.wq != null) {
                    com.bytedance.sdk.openadsdk.core.widget.j.j unused = rn.this.wq;
                }
            }
        });
    }

    public void jy() {
        com.bytedance.sdk.openadsdk.core.kt.ws.j().cw(this.jy, "stats_reward_full_deal_skip_video");
        this.w.ae();
    }

    public boolean kt() {
        return this.uf;
    }

    public void l() {
        up();
        com.bytedance.sdk.openadsdk.core.av.cw cwVar = this.ae;
        if (cwVar != null) {
            cwVar.cw();
        }
        WeakReference<SSWebView> weakReference = this.r;
        if (weakReference != null) {
            weakReference.clear();
        }
        WeakReference<View> weakReference2 = this.g;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        WeakReference<Context> weakReference3 = this.m;
        if (weakReference3 != null) {
            weakReference3.clear();
        }
        this.wq = null;
        this.ol = null;
    }

    public void la() {
        WeakReference<com.bytedance.sdk.openadsdk.core.w.up> weakReference = this.qb;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.qb.get().j();
    }

    public com.bytedance.sdk.component.j.i m() {
        return this.gq;
    }

    @Override // com.bytedance.sdk.component.adexpress.up.xt
    @JavascriptInterface
    public void muteVideo(final String str) {
        com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    rn.this.ae(new JSONObject(str));
                } catch (Exception e2) {
                    com.bytedance.sdk.component.utils.vl.j(e2);
                }
            }
        });
    }

    public boolean oq() {
        return this.xt;
    }

    public void p() {
        WeakReference<com.bytedance.sdk.openadsdk.core.w.r> weakReference = this.f;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f.get().xt();
    }

    public JSONObject qv() {
        return this.hh;
    }

    @Override // com.bytedance.sdk.component.adexpress.up.xt
    @JavascriptInterface
    public void renderDidFinish(String str) {
        try {
            vl(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.up.xt
    @JavascriptInterface
    public void requestPauseVideo(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.w.j(jSONObject.optInt("time"), jSONObject.optString(AgooConstants.MESSAGE_FLAG));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("state_type", 2);
            jSONObject2.put("jsb_name", "requestPauseVideo");
            com.bytedance.sdk.openadsdk.core.kt.ws.j().j(this.jy, jSONObject2);
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.vl.j(e2);
        }
    }

    public void rn() {
        this.w.m();
    }

    public void s() {
        com.bytedance.sdk.openadsdk.core.av.cw cwVar = this.ae;
        if (cwVar != null) {
            cwVar.j();
        }
        if (z()) {
            w();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.up.xt
    @JavascriptInterface
    public void skipVideo() {
        com.bytedance.sdk.openadsdk.core.kt.ws.j().cw(this.jy, "stats_reward_full_call_skip_video");
        com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.8
            @Override // java.lang.Runnable
            public void run() {
                rn.this.jy();
            }
        });
    }

    public void tl(boolean z) {
        this.nd = z;
    }

    public int up(boolean z) {
        if (com.bytedance.sdk.openadsdk.core.tj.gq.j(this.jy) != 0 && z) {
            return 2;
        }
        if (this.ed) {
            return 1;
        }
        return this.f8161c ? com.bytedance.sdk.openadsdk.core.tj.gq.j(this.jy) == 2 ? 2 : 1 : com.bytedance.sdk.openadsdk.core.tj.gq.j(this.jy) == 0 ? 1 : 2;
    }

    public void v() {
        n nVar = this.jy;
        if (nVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.rn.m.cw(nVar, this.m.get(), ch());
    }

    public JSONObject vl() {
        JSONObject jSONObject = this.mi;
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception unused) {
            }
        }
        if (this.jy != null) {
            jSONObject.put("setting", rh());
            jSONObject.put("extension", this.jy.hu());
        }
        this.mi = jSONObject;
        return jSONObject;
    }

    public void ws() {
        this.w.tl();
    }

    public JSONObject x() {
        JSONObject jSONObject = new JSONObject();
        n nVar = this.jy;
        if (nVar == null) {
            return jSONObject;
        }
        String strOv = nVar.ov();
        if (TextUtils.isEmpty(strOv)) {
            return jSONObject;
        }
        try {
            return new JSONObject(strOv);
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.vl.j(e2);
            return jSONObject;
        }
    }

    private void kt(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            tj(jSONObject);
        } else {
            tj.m().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.2
                @Override // java.lang.Runnable
                public void run() {
                    rn.this.tj(jSONObject);
                }
            });
        }
    }

    public void ae(boolean z) {
        this.n = z;
    }

    public void az(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.tl = jSONObject.optString("cid");
        this.oq = jSONObject.optString(MediationConstant.EXTRA_LOG_EXTRA);
    }

    public com.bytedance.sdk.openadsdk.core.ugeno.component.interact.g cw() {
        WeakReference<com.bytedance.sdk.openadsdk.core.ugeno.component.interact.g> weakReference = this.f8160b;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public void g(boolean z) {
        this.xt = z;
    }

    public rn m(boolean z) {
        this.h = z;
        return this;
    }

    public void oq(JSONObject jSONObject) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        double dOptDouble;
        String str;
        String str2;
        double d7;
        double d8;
        if (jSONObject == null) {
            return;
        }
        try {
            String strOptString = jSONObject.optString("adId");
            int iOptInt = jSONObject.optInt("areaType", 1);
            String strOptString2 = jSONObject.optString("subConvertLinkTag");
            int iOptInt2 = jSONObject.optInt("dpaPosition", -1);
            String strOptString3 = jSONObject.optString("clickAreaType");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clickInfo");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("is_compliant_download", jSONObject.optBoolean("is_compliant_download"));
            jSONObject2.put("convertActionType", jSONObject.optInt("convertActionType", Integer.MIN_VALUE));
            double d9 = -1.0d;
            if (jSONObjectOptJSONObject != null) {
                double dOptDouble2 = jSONObjectOptJSONObject.optDouble("down_x", -1.0d);
                double dOptDouble3 = jSONObjectOptJSONObject.optDouble("down_y", -1.0d);
                double dOptDouble4 = jSONObjectOptJSONObject.optDouble("up_x", -1.0d);
                double dOptDouble5 = jSONObjectOptJSONObject.optDouble("up_y", -1.0d);
                double dOptDouble6 = jSONObjectOptJSONObject.optDouble("down_time", -1.0d);
                double dOptDouble7 = jSONObjectOptJSONObject.optDouble("up_time", -1.0d);
                double dOptDouble8 = jSONObjectOptJSONObject.optDouble("button_x", -1.0d);
                double dOptDouble9 = jSONObjectOptJSONObject.optDouble("button_y", -1.0d);
                double dOptDouble10 = jSONObjectOptJSONObject.optDouble("button_width", -1.0d);
                dOptDouble = jSONObjectOptJSONObject.optDouble("button_height", -1.0d);
                str = strOptString;
                d9 = dOptDouble2;
                d = dOptDouble3;
                d7 = dOptDouble4;
                d2 = dOptDouble6;
                d3 = dOptDouble7;
                d4 = dOptDouble8;
                d5 = dOptDouble9;
                d6 = dOptDouble10;
                str2 = strOptString2;
                d8 = dOptDouble5;
            } else {
                d = -1.0d;
                d2 = -1.0d;
                d3 = -1.0d;
                d4 = -1.0d;
                d5 = -1.0d;
                d6 = -1.0d;
                dOptDouble = -1.0d;
                str = strOptString;
                str2 = strOptString2;
                d7 = -1.0d;
                d8 = -1.0d;
            }
            com.bytedance.sdk.openadsdk.core.tj.x xVarJ = new x.j().r((int) d9).cw((int) d).xt((int) d7).j((int) d8).xt((long) d2).j((long) d3).j((int) d4).xt((int) d5).cw((int) d6).r((int) dOptDouble).j(strOptString3).j(true).j(jSONObject2).j((SparseArray<r.j>) null).up(str2).up(iOptInt2).j();
            SoftReference<com.bytedance.sdk.component.adexpress.xt.qv> softReference = this.i;
            if (softReference != null && softReference.get() != null) {
                this.i.get().j(null, iOptInt, xVarJ, g(jSONObject));
            }
            j(str, iOptInt, xVarJ);
        } catch (Exception unused) {
            SoftReference<com.bytedance.sdk.component.adexpress.xt.qv> softReference2 = this.i;
            if (softReference2 == null || softReference2.get() == null) {
                return;
            }
            this.i.get().j(null, -1, null, 0);
        }
    }

    public void qv(JSONObject jSONObject) {
        rn rnVar;
        SoftReference<com.bytedance.sdk.component.adexpress.xt.qv> softReference;
        double dOptDouble;
        double d;
        double d2;
        double d3;
        double d4;
        String str;
        String str2;
        String str3;
        double d5;
        double d6;
        int i;
        int i2;
        JSONObject jSONObject2;
        double d7;
        double d8;
        SoftReference<com.bytedance.sdk.component.adexpress.xt.qv> softReference2;
        if (jSONObject == null) {
            return;
        }
        try {
            String strOptString = jSONObject.optString("adId");
            int iOptInt = jSONObject.optInt("areaType", 1);
            String strOptString2 = jSONObject.optString("clickAreaType");
            String strOptString3 = jSONObject.optString("clickAreaId");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clickInfo");
            String strOptString4 = jSONObject.optString("subConvertLinkTag");
            int iOptInt2 = jSONObject.optInt("dpaPosition", -1);
            JSONObject jSONObject3 = new JSONObject();
            com.bytedance.sdk.openadsdk.core.tj.i.j(jSONObject.optString("clickScene"));
            jSONObject3.put("convertActionType", jSONObject.optInt("convertActionType", Integer.MIN_VALUE));
            jSONObject3.put("live_saas_param_interaction_type", jSONObject.optInt("live_saas_param_interaction_type", -1));
            jSONObject3.put("is_compliant_download", jSONObject.optBoolean("is_compliant_download"));
            double d9 = -1.0d;
            if (jSONObjectOptJSONObject != null) {
                try {
                    double dOptDouble2 = jSONObjectOptJSONObject.optDouble("down_x", -1.0d);
                    double dOptDouble3 = jSONObjectOptJSONObject.optDouble("down_y", -1.0d);
                    double dOptDouble4 = jSONObjectOptJSONObject.optDouble("up_x", -1.0d);
                    double dOptDouble5 = jSONObjectOptJSONObject.optDouble("up_y", -1.0d);
                    double dOptDouble6 = jSONObjectOptJSONObject.optDouble("down_time", -1.0d);
                    double dOptDouble7 = jSONObjectOptJSONObject.optDouble("up_time", -1.0d);
                    double dOptDouble8 = jSONObjectOptJSONObject.optDouble("button_x", -1.0d);
                    double dOptDouble9 = jSONObjectOptJSONObject.optDouble("button_y", -1.0d);
                    double dOptDouble10 = jSONObjectOptJSONObject.optDouble("button_width", -1.0d);
                    dOptDouble = jSONObjectOptJSONObject.optDouble("button_height", -1.0d);
                    d9 = dOptDouble2;
                    d = dOptDouble3;
                    d2 = dOptDouble4;
                    d3 = dOptDouble9;
                    d4 = dOptDouble10;
                    str = strOptString;
                    str2 = strOptString2;
                    str3 = strOptString4;
                    d5 = dOptDouble5;
                    d6 = dOptDouble6;
                    i = iOptInt;
                    i2 = iOptInt2;
                    jSONObject2 = jSONObject3;
                    d7 = dOptDouble7;
                    d8 = dOptDouble8;
                } catch (Exception unused) {
                    rnVar = this;
                    softReference = rnVar.i;
                    if (softReference != null || softReference.get() == null) {
                        ol();
                    } else {
                        rnVar.i.get().j(null, -1, null);
                        return;
                    }
                }
            } else {
                d = -1.0d;
                d2 = -1.0d;
                d3 = -1.0d;
                d4 = -1.0d;
                dOptDouble = -1.0d;
                str = strOptString;
                i = iOptInt;
                str2 = strOptString2;
                str3 = strOptString4;
                i2 = iOptInt2;
                jSONObject2 = jSONObject3;
                d7 = -1.0d;
                d6 = -1.0d;
                d5 = -1.0d;
                d8 = -1.0d;
            }
            try {
                com.bytedance.sdk.openadsdk.core.tj.x xVarJ = new x.j().r((float) d9).cw((float) d).xt((float) d2).j((float) d5).xt((long) d6).j((long) d7).j((int) d8).xt((int) d3).cw((int) d4).r((int) dOptDouble).j(str2).xt(strOptString3).j(true).j((SparseArray<r.j>) null).j(jSONObject2).up(str3).up(i2).j();
                rnVar = this;
                int i3 = i;
                try {
                    if (rnVar.j(str, i3, xVarJ) || (softReference2 = rnVar.i) == null || softReference2.get() == null) {
                        ol();
                    } else {
                        rnVar.i.get().j(null, i3, xVarJ);
                    }
                } catch (Exception unused2) {
                    softReference = rnVar.i;
                    if (softReference != null) {
                    }
                    ol();
                }
            } catch (Exception unused3) {
                rnVar = this;
            }
        } catch (Exception unused4) {
            rnVar = this;
        }
    }

    public boolean r() {
        WeakReference<SSWebView> weakReference = this.r;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        return this.r.get().H_();
    }

    public n tl() {
        return this.jy;
    }

    public boolean ws(JSONObject jSONObject) {
        try {
            jSONObject.put("creatives", j(this.f8159a));
        } catch (Exception unused) {
        }
        return true;
    }

    public void ae(JSONObject jSONObject) {
        if (this.w.vl() == null || jSONObject == null) {
            return;
        }
        try {
            this.w.vl().j(jSONObject.optBoolean(MuteMemberAttachment.TAG_MUTE, false));
        } catch (Exception unused) {
        }
    }

    public int g(JSONObject jSONObject) {
        if (jSONObject.optBoolean("interactShowDownloadDialog", false)) {
            this.jy.cw(true);
            return 2;
        }
        if (jSONObject.optInt("downloadDialogStatus") != 1) {
            return 0;
        }
        if (this.jy.fx().j() == 2) {
            this.jy.cw(true);
        }
        return 1;
    }

    public void jy(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            Uri uri = Uri.parse(jSONObject.optString("trackData"));
            if ("bytedance".equals(uri.getScheme().toLowerCase())) {
                com.bytedance.sdk.openadsdk.core.rn.kt.j(uri, this);
            }
        } catch (Exception unused) {
        }
    }

    public rn m(JSONObject jSONObject) {
        this.mi = jSONObject;
        return this;
    }

    public void tl(JSONObject jSONObject) {
        if (this.w.vl() == null || jSONObject == null) {
            return;
        }
        try {
            int iOptInt = jSONObject.optInt("stateType", -1);
            this.w.vl().j(iOptInt);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("jsb_name", "changeVideoState");
            jSONObject2.put("state_type", iOptInt);
            com.bytedance.sdk.openadsdk.core.kt.ws.j().j(this.jy, jSONObject2);
        } catch (Exception unused) {
        }
    }

    public JSONObject xt() {
        WeakReference<com.bytedance.sdk.openadsdk.core.ugeno.component.interact.g> weakReference = this.f8160b;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.f8160b.get().getCreativeVideoViewInfo();
    }

    private boolean i(JSONObject jSONObject) {
        if (this.w.vl() != null && jSONObject != null) {
            double dJ = this.w.vl().j();
            int iXt = this.w.vl().xt();
            try {
                jSONObject.put("currentTime", dJ / 1000.0d);
                jSONObject.put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, iXt);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private boolean m(String str) {
        return TextUtils.isEmpty(str) || !"click_other".equals(str) || tj();
    }

    public void cw(boolean z) {
        this.ed = z;
    }

    public void r(boolean z) {
        this.f8161c = z;
    }

    boolean tj() {
        n nVar = this.jy;
        return nVar != null && com.bytedance.sdk.openadsdk.core.tj.tj.qv(nVar) == 1;
    }

    public static void xt(boolean z) {
        e = z;
    }

    public rn cw(String str) {
        this.oq = str;
        return this;
    }

    public rn r(String str) {
        this.vl = str;
        return this;
    }

    public void w() {
        j((JSONObject) null, new com.bytedance.sdk.openadsdk.core.w.cw() { // from class: com.bytedance.sdk.openadsdk.core.rn.12
            @Override // com.bytedance.sdk.openadsdk.core.w.cw
            public void j(boolean z, List<n> list, boolean z2) {
                rn.this.f8159a = list;
                rn.this.hh();
                rn.this.mi();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ae(String str) {
        int iIndexOf;
        if (str != null && str.startsWith("bytedance://")) {
            try {
                if (str.equals("bytedance://dispatch_message/")) {
                    com.bytedance.sdk.component.jy.cw cwVarEd = ed();
                    if (cwVarEd != null) {
                        com.bytedance.sdk.component.utils.qv.j(cwVarEd, "javascript:ToutiaoJSBridge._fetchQueue()");
                        return;
                    }
                    return;
                }
                if (!str.startsWith("bytedance://private/setresult/") || (iIndexOf = str.indexOf(38, 30)) <= 0) {
                    return;
                }
                String strSubstring = str.substring(30, iIndexOf);
                String strSubstring2 = str.substring(iIndexOf + 1);
                if (!strSubstring.equals("SCENE_FETCHQUEUE") || strSubstring2.length() <= 0) {
                    return;
                }
                up(strSubstring2);
            } catch (Exception unused) {
            }
        }
    }

    public static JSONArray j(List<n> list) {
        JSONArray jSONArray = new JSONArray();
        if (list == null) {
            return jSONArray;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            jSONArray.put(list.get(i).tv());
        }
        return jSONArray;
    }

    public rn cw(int i) {
        this.qv = i;
        return this;
    }

    public void r(JSONObject jSONObject) throws Exception {
        if (!TextUtils.isEmpty(this.tl)) {
            jSONObject.put("cid", this.tl);
        }
        if (!TextUtils.isEmpty(this.oq)) {
            jSONObject.put(MediationConstant.EXTRA_LOG_EXTRA, this.oq);
        }
        if (!TextUtils.isEmpty(this.vl)) {
            jSONObject.put("download_url", this.vl);
        }
        n nVar = this.jy;
        if (nVar != null) {
            jSONObject.put("isDirectDownload", nVar.i());
            jSONObject.put("dynamic_configs", this.jy.sz());
        }
        if (com.bytedance.sdk.openadsdk.core.tj.kt.qv(this.jy)) {
            jSONObject.put("voice_btn_position", com.bytedance.sdk.openadsdk.core.tj.kt.az(this.jy));
        }
    }

    public void up() {
        com.bytedance.sdk.component.j.i iVar = this.gq;
        if (iVar == null) {
            return;
        }
        iVar.j();
        this.gq = null;
    }

    public rn xt(SSWebView sSWebView) {
        this.r = new WeakReference<>(sSWebView);
        return this;
    }

    public rn cw(List<n> list) {
        this.f8159a = list;
        return this;
    }

    public rn xt(String str) {
        this.tl = str;
        return this;
    }

    public static void cw(JSONObject jSONObject) throws Exception {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = gx().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("appName", com.bytedance.sdk.openadsdk.core.tl.j.j());
        jSONObject.put("innerAppName", com.bytedance.sdk.openadsdk.core.tl.j.up());
        jSONObject.put("aid", com.bytedance.sdk.openadsdk.core.tl.j.xt());
        jSONObject.put("sdkEdition", com.bytedance.sdk.openadsdk.core.tl.j.cw());
        jSONObject.put("appVersion", com.bytedance.sdk.openadsdk.core.tl.j.r());
        jSONObject.put(DispatchConstants.NET_TYPE, com.bytedance.sdk.openadsdk.core.tl.j.m());
        jSONObject.put("supportList", jSONArray);
        jSONObject.put("deviceId", com.bytedance.sdk.openadsdk.core.tl.j.ae());
        jSONObject.put("themeStatus", oq.i().q());
    }

    public void av() {
        this.w.up();
    }

    public void mi() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("material", j(this.f8159a));
            j("materialMeta", jSONObject);
        } catch (Exception unused) {
        }
    }

    public void vl(final JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.m.j jVar = this.la;
        if (jVar != null) {
            jVar.cw(jSONObject);
        }
        com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("renderDidFinish") { // from class: com.bytedance.sdk.openadsdk.core.rn.10
            @Override // java.lang.Runnable
            public void run() {
                double dOptDouble;
                double dOptDouble2;
                boolean z;
                double d;
                double d2;
                double d3;
                double d4;
                double d5;
                if (rn.this.i == null || rn.this.i.get() == null || jSONObject == null || rn.this.m == null) {
                    return;
                }
                com.bytedance.sdk.component.adexpress.xt.ws wsVar = new com.bytedance.sdk.component.adexpress.xt.ws();
                wsVar.j(1);
                try {
                    boolean zOptBoolean = jSONObject.optBoolean("isRenderSuc");
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("AdSize");
                    if (jSONObjectOptJSONObject != null) {
                        dOptDouble = jSONObjectOptJSONObject.optDouble(MediaFormat.KEY_WIDTH);
                        dOptDouble2 = jSONObjectOptJSONObject.optDouble(MediaFormat.KEY_HEIGHT);
                    } else {
                        dOptDouble = 0.0d;
                        dOptDouble2 = 0.0d;
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("videoInfo");
                    if (jSONObjectOptJSONObject2 != null) {
                        float f = ((Context) rn.this.m.get()).getResources().getDisplayMetrics().density;
                        float f2 = Resources.getSystem().getDisplayMetrics().density;
                        double dOptDouble3 = jSONObjectOptJSONObject2.optDouble("x");
                        z = zOptBoolean;
                        double dOptDouble4 = jSONObjectOptJSONObject2.optDouble("y");
                        d2 = dOptDouble2;
                        double dOptDouble5 = jSONObjectOptJSONObject2.optDouble(MediaFormat.KEY_WIDTH);
                        double dOptDouble6 = jSONObjectOptJSONObject2.optDouble(MediaFormat.KEY_HEIGHT);
                        if (rn.this.w(jSONObjectOptJSONObject2)) {
                            d = dOptDouble;
                            double dOptDouble7 = jSONObjectOptJSONObject2.optDouble("borderRadiusTopLeft");
                            d4 = dOptDouble6;
                            double dOptDouble8 = jSONObjectOptJSONObject2.optDouble("borderRadiusTopRight");
                            d5 = dOptDouble5;
                            double dOptDouble9 = jSONObjectOptJSONObject2.optDouble("borderRadiusBottomLeft");
                            d3 = dOptDouble4;
                            double dOptDouble10 = jSONObjectOptJSONObject2.optDouble("borderRadiusBottomRight");
                            if (v.xt().gs()) {
                                wsVar.j(com.bytedance.sdk.openadsdk.core.rn.ed.xt(f, com.bytedance.sdk.openadsdk.core.rn.ed.j(f2, (float) dOptDouble7)));
                                wsVar.xt(com.bytedance.sdk.openadsdk.core.rn.ed.xt(f, com.bytedance.sdk.openadsdk.core.rn.ed.j(f2, (float) dOptDouble8)));
                                wsVar.cw(com.bytedance.sdk.openadsdk.core.rn.ed.xt(f, com.bytedance.sdk.openadsdk.core.rn.ed.j(f2, (float) dOptDouble9)));
                                wsVar.r(com.bytedance.sdk.openadsdk.core.rn.ed.xt(f, com.bytedance.sdk.openadsdk.core.rn.ed.j(f2, (float) dOptDouble10)));
                            } else {
                                wsVar.j((float) dOptDouble7);
                                wsVar.xt((float) dOptDouble8);
                                wsVar.cw((float) dOptDouble9);
                                wsVar.r((float) dOptDouble10);
                            }
                        } else {
                            d3 = dOptDouble4;
                            d4 = dOptDouble6;
                            d = dOptDouble;
                            d5 = dOptDouble5;
                        }
                        if (v.xt().gs()) {
                            wsVar.cw(com.bytedance.sdk.openadsdk.core.rn.ed.xt(f, com.bytedance.sdk.openadsdk.core.rn.ed.j(f2, (float) dOptDouble3)));
                            wsVar.r(com.bytedance.sdk.openadsdk.core.rn.ed.xt(f, com.bytedance.sdk.openadsdk.core.rn.ed.j(f2, (float) d3)));
                            wsVar.up(com.bytedance.sdk.openadsdk.core.rn.ed.xt(f, com.bytedance.sdk.openadsdk.core.rn.ed.j(f2, (float) d5)));
                            wsVar.m(com.bytedance.sdk.openadsdk.core.rn.ed.xt(f, com.bytedance.sdk.openadsdk.core.rn.ed.j(f2, (float) d4)));
                        } else {
                            wsVar.cw(dOptDouble3);
                            wsVar.r(d3);
                            wsVar.up(d5);
                            wsVar.m(d4);
                        }
                    } else {
                        z = zOptBoolean;
                        d = dOptDouble;
                        d2 = dOptDouble2;
                    }
                    String strOptString = jSONObject.optString("msg", g.j(101));
                    int iOptInt = jSONObject.optInt("code", 101);
                    wsVar.j(z);
                    wsVar.j(d);
                    wsVar.xt(d2);
                    wsVar.j(strOptString);
                    wsVar.xt(iOptInt);
                    ((com.bytedance.sdk.component.adexpress.xt.qv) rn.this.i.get()).j(wsVar);
                } catch (Exception unused) {
                    wsVar.xt(101);
                    wsVar.j(g.j(101));
                    ((com.bytedance.sdk.component.adexpress.xt.qv) rn.this.i.get()).j(wsVar);
                }
            }
        });
    }

    public rn xt(List<JSONObject> list) {
        this.z = list;
        return this;
    }

    public void up(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.m.j jVar;
        if (jSONObject == null || (jVar = this.la) == null) {
            return;
        }
        jVar.r(jSONObject);
    }

    public rn xt(int i) {
        this.ws = true;
        return this;
    }

    public rn j(String str) {
        this.rn = str;
        return this;
    }

    public void xt(JSONObject jSONObject) {
        this.hh = jSONObject;
    }

    private void up(String str) {
        try {
            JSONArray jSONArray = new JSONArray(new String(Base64.decode(str, 2)));
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                j jVar = new j();
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        jVar.j = jSONObjectOptJSONObject.optString("__msg_type", null);
                        jVar.xt = jSONObjectOptJSONObject.optString("__callback_id", null);
                        jVar.cw = jSONObjectOptJSONObject.optString("func");
                        jVar.r = jSONObjectOptJSONObject.optJSONObject("params");
                        jVar.up = jSONObjectOptJSONObject.optInt("JSSDK");
                    }
                } catch (Throwable unused) {
                }
                if (!TextUtils.isEmpty(jVar.j) && !TextUtils.isEmpty(jVar.cw)) {
                    Message messageObtainMessage = this.up.obtainMessage(11);
                    messageObtainMessage.obj = jVar;
                    this.up.sendMessage(messageObtainMessage);
                }
            }
        } catch (Exception unused2) {
            if (com.bytedance.sdk.component.utils.vl.j()) {
                com.bytedance.sdk.component.utils.vl.xt("TTAndroidObject", "failed to parse jsbridge msg queue " + str);
                return;
            }
            com.bytedance.sdk.component.utils.vl.xt("TTAndroidObject", "failed to parse jsbridge msg queue");
        }
    }

    private void xt(String str, boolean z) {
        if (this.la == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (z) {
            this.la.m(str);
        } else {
            this.la.ae(str);
        }
    }

    public rn j(boolean z) {
        this.gx = z;
        return this;
    }

    public void vl(boolean z) {
        this.q = new AtomicBoolean(z);
    }

    public rn j(SSWebView sSWebView) {
        com.bytedance.sdk.component.utils.vl.r("webviewpool", "===useJsb2 webView hashCode:" + sSWebView.hashCode());
        com.bytedance.sdk.component.j.i iVarXt = com.bytedance.sdk.component.j.i.j(sSWebView).j(new com.bytedance.sdk.openadsdk.oq.j()).j("ToutiaoJSBridge").j(new com.bytedance.sdk.component.j.vl() { // from class: com.bytedance.sdk.openadsdk.core.rn.1
            @Override // com.bytedance.sdk.component.j.vl
            public <T> T j(String str, Type type) {
                return null;
            }

            @Override // com.bytedance.sdk.component.j.vl
            public <T> String j(T t) {
                return null;
            }
        }).j(wq()).xt(true).j().xt();
        this.gq = iVarXt;
        com.bytedance.sdk.openadsdk.core.i.j.kt.j(iVarXt, this);
        com.bytedance.sdk.openadsdk.core.i.j.up.j(this.gq, this);
        com.bytedance.sdk.openadsdk.core.i.j.m.j(this.gq, this, this.jy);
        com.bytedance.sdk.openadsdk.core.i.j.ws.j(this.gq);
        com.bytedance.sdk.openadsdk.core.i.j.v.j(this.gq, sSWebView);
        com.bytedance.sdk.openadsdk.core.i.j.ae.j(this.gq, this);
        com.bytedance.sdk.openadsdk.core.i.j.qv.j(this.gq, this);
        com.bytedance.sdk.openadsdk.core.i.j.gq.j(this.gq, this);
        com.bytedance.sdk.openadsdk.oq.j.r.j(this.gq, this);
        com.bytedance.sdk.openadsdk.core.i.j.w.j(this.gq, this);
        com.bytedance.sdk.openadsdk.core.i.j.i.j(this.gq, this);
        com.bytedance.sdk.openadsdk.oq.j.cw.j(this.gq, this);
        com.bytedance.sdk.openadsdk.oq.j.j.j(this.gq, this);
        com.bytedance.sdk.openadsdk.oq.j.up.j(this.gq, this);
        com.bytedance.sdk.openadsdk.oq.j.m.j(this.gq, this);
        com.bytedance.sdk.openadsdk.oq.j.xt.j(this.gq, this);
        uf();
        com.bytedance.sdk.openadsdk.core.i.j.cw.j(this.gq, this.r.get(), this.tl);
        com.bytedance.sdk.openadsdk.core.i.j.ch.j(this.gq, this.r.get(), this.tl);
        com.bytedance.sdk.openadsdk.core.i.j.xt.j(this.gq, this.r.get(), this.tl);
        com.bytedance.sdk.openadsdk.core.i.j.x.j(this.gq, this.r.get(), this.tl);
        com.bytedance.sdk.openadsdk.core.i.j.p.j(this.gq, this);
        com.bytedance.sdk.openadsdk.core.i.j.mi.j(this.gq, this);
        com.bytedance.sdk.openadsdk.core.i.j.la.j(this.gq, this);
        com.bytedance.sdk.openadsdk.core.i.j.av.j(this.gq, this);
        com.bytedance.sdk.openadsdk.core.i.j.az.j(this.gq, this.jy);
        com.bytedance.sdk.openadsdk.core.i.j.tj.j(this.gq, this.m.get(), this.jy);
        com.bytedance.sdk.openadsdk.core.i.j.oq.j(this.gq, this.jy, this.z);
        com.bytedance.sdk.openadsdk.core.i.j.f.j(this.gq, this, this.hl);
        com.bytedance.sdk.openadsdk.core.i.j.l.j(this.gq, this, this.hl);
        com.bytedance.sdk.openadsdk.core.i.j.uf.j(this.gq, sSWebView, this);
        com.bytedance.sdk.openadsdk.core.i.j.g.j(this.gq, this.jy, this);
        com.bytedance.sdk.openadsdk.core.i.j.jy.j(this.gq, this.jy, this);
        com.bytedance.sdk.openadsdk.core.i.j.wq.j(this.gq, this.rh);
        com.bytedance.sdk.openadsdk.core.i.j.rn.j(this.gq, this);
        com.bytedance.sdk.openadsdk.core.i.j.s.j(this.gq, this.ol);
        com.bytedance.sdk.openadsdk.core.i.j.a.j(this.gq, this, this.jy);
        com.bytedance.sdk.openadsdk.core.i.j.vl.j(this.gq, this.mi);
        com.bytedance.sdk.openadsdk.core.i.j.tl.j(this.gq, this.jy, this);
        com.bytedance.sdk.openadsdk.core.i.j.j.j(this.gq, this.m.get());
        com.bytedance.sdk.openadsdk.core.i.j.h.j(this.gq, this.jy);
        com.bytedance.sdk.openadsdk.core.i.j.r.j(this.gq, this);
        return this;
    }

    public void xt(final Uri uri) {
        long j2;
        JSONObject jSONObjectF;
        try {
            String host = uri.getHost();
            if (!"log_event".equals(host) && !"custom_event".equals(host) && !"log_event_v3".equals(host)) {
                if (!"private".equals(host) && !"dispatch_message".equals(host)) {
                    com.bytedance.sdk.component.utils.vl.xt("TTAndroidObject", "handlrUir: not match schema host");
                    return;
                }
                com.bytedance.sdk.component.utils.tl.xt().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.3
                    @Override // java.lang.Runnable
                    public void run() {
                        rn.this.ae(uri.toString());
                    }
                });
                return;
            }
            String queryParameter = uri.getQueryParameter("category");
            String queryParameter2 = uri.getQueryParameter(RemoteMessageConst.Notification.TAG);
            String queryParameter3 = uri.getQueryParameter("label");
            if (m(queryParameter3)) {
                if (com.bytedance.sdk.openadsdk.core.tj.rn.xt(this.jy) && TextUtils.equals(queryParameter3, "track")) {
                    return;
                }
                long j3 = 0;
                try {
                    j2 = Long.parseLong(uri.getQueryParameter("value"));
                } catch (Exception unused) {
                    j2 = 0;
                }
                try {
                    j3 = Long.parseLong(uri.getQueryParameter("ext_value"));
                } catch (Exception unused2) {
                }
                long j4 = j3;
                JSONObject jSONObject = new JSONObject();
                String queryParameter4 = uri.getQueryParameter("extra");
                if (!TextUtils.isEmpty(queryParameter4)) {
                    try {
                        jSONObject = new JSONObject(queryParameter4);
                    } catch (Exception unused3) {
                    }
                }
                up(queryParameter3, jSONObject);
                if (AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_CLICK.equals(queryParameter3)) {
                    jSONObjectF = f(jSONObject);
                    WeakReference<com.bytedance.sdk.openadsdk.core.w.r> weakReference = this.f;
                    if (weakReference != null && weakReference.get() != null) {
                        this.f.get().cw();
                    }
                } else {
                    jSONObjectF = jSONObject;
                }
                com.bytedance.sdk.openadsdk.core.jy.cw.j(queryParameter, j(queryParameter2, queryParameter3), queryParameter3, j2, j4, jSONObjectF);
            }
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.vl.xt("TTAndroidObject", "handleUri exception: ", e2);
        }
    }

    public void r(int i) {
        this.w.xt(i);
    }

    private void r(String str, JSONObject jSONObject) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", NotificationCompat.CATEGORY_EVENT);
            jSONObject2.put("__event_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            kt(jSONObject2);
        } catch (Exception unused) {
        }
    }

    public void f() {
        n nVar = this.jy;
        if (nVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.rn.m.xt(nVar, this.m.get(), ch());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", Callback.METHOD_NAME);
            jSONObject2.put("__callback_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            kt(jSONObject2);
        } catch (Exception unused) {
        }
    }

    private void up(String str, JSONObject jSONObject) {
        JSONArray jSONArray;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        JSONObject jSONObject2;
        String str2 = AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_CLICK;
        String strXt = "";
        try {
            if (AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_SHOW.equals(str)) {
                jSONArray = jSONObject.optJSONArray("show_url");
                str2 = AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_SHOW;
            } else if (AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_CLICK.equals(str)) {
                jSONArray = jSONObject.getJSONArray("click_url");
            } else {
                str2 = null;
                jSONArray = null;
            }
            if (jSONArray != null && jSONArray.length() != 0) {
                String strCw = kt.cw();
                if (TextUtils.isEmpty(strCw)) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.getString(i));
                }
                String strOptString5 = jSONObject.optString(MediationConstant.EXTRA_LOG_EXTRA);
                try {
                    jSONObject2 = new JSONObject(strOptString5);
                    strOptString = jSONObject2.optString(MediationConstant.EXTRA_ADID);
                    try {
                        strOptString2 = jSONObject2.optString("creative_id");
                    } catch (Throwable unused) {
                        strOptString2 = "";
                        strOptString3 = strOptString2;
                        strOptString4 = strOptString3;
                        HashMap map = new HashMap();
                        map.put("aid", strOptString);
                        map.put("cid", strOptString2);
                        map.put("req_id", strOptString3);
                        map.put("customer_id", strOptString4);
                        com.bytedance.sdk.openadsdk.core.kt.xt.j(strCw, arrayList, true, map, com.bytedance.sdk.openadsdk.core.jy.cw.j(strOptString5, strOptString, strOptString3, strXt, str2));
                    }
                } catch (Throwable unused2) {
                    strOptString = "";
                    strOptString2 = strOptString;
                }
                try {
                    strOptString3 = jSONObject2.optString("req_id");
                    try {
                        strOptString4 = jSONObject2.optString("customer_id");
                        try {
                            strXt = com.bytedance.sdk.openadsdk.core.rn.uf.xt(jSONObject2.optInt("ad_slot_type"));
                        } catch (Throwable unused3) {
                        }
                    } catch (Throwable unused4) {
                        strOptString4 = "";
                    }
                } catch (Throwable unused5) {
                    strOptString3 = "";
                    strOptString4 = strOptString3;
                }
                HashMap map2 = new HashMap();
                map2.put("aid", strOptString);
                map2.put("cid", strOptString2);
                map2.put("req_id", strOptString3);
                map2.put("customer_id", strOptString4);
                com.bytedance.sdk.openadsdk.core.kt.xt.j(strCw, arrayList, true, map2, com.bytedance.sdk.openadsdk.core.jy.cw.j(strOptString5, strOptString, strOptString3, strXt, str2));
            }
        } catch (Throwable unused6) {
        }
    }

    public void xt(String str, JSONObject jSONObject) {
        try {
            com.bytedance.sdk.component.j.i iVar = this.gq;
            if (iVar != null) {
                iVar.j(str, jSONObject);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.cw("TTAndroidObject", "sendJsMsg2020 error", th);
        }
    }

    public void oq(boolean z) {
        this.uf = z;
    }

    public void qv(boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("visibleState", z ? 0 : 1);
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.vl.r("TTAndroidObject", e2.getMessage());
        }
        r("visibleStateChange", jSONObject);
    }

    public JSONObject j() {
        WeakReference<com.bytedance.sdk.openadsdk.core.ugeno.component.interact.g> weakReference = this.f8160b;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.f8160b.get().getContainerInfo();
    }

    public void j(SSWebView.xt xtVar) {
        WeakReference<SSWebView> weakReference = this.r;
        if (weakReference == null || weakReference.get() == null || xtVar == null) {
            return;
        }
        this.r.get().setOnShakeListener(xtVar);
    }

    public rn j(com.bytedance.sdk.openadsdk.core.ugeno.ae.xt xtVar) {
        this.hl = new WeakReference<>(xtVar);
        return this;
    }

    public rn j(com.bytedance.sdk.openadsdk.core.ugeno.component.interact.g gVar) {
        this.f8160b = new WeakReference<>(gVar);
        return this;
    }

    public void j(int i) {
        if (e) {
            com.bytedance.sdk.component.utils.vl.xt("TTAndroidObject", "blocked Twist");
            return;
        }
        if (i != 1) {
            if (i == 2) {
                j("twist_callback", (JSONObject) null);
            }
        } else {
            if (this.jy != null && r()) {
                com.bytedance.sdk.openadsdk.core.qv.cw.cw.m.r = true;
            }
            j("wobble_callback", (JSONObject) null);
        }
    }

    public rn j(com.bytedance.sdk.openadsdk.m.j jVar) {
        this.la = jVar;
        return this;
    }

    public rn j(View view) {
        this.g = new WeakReference<>(view);
        return this;
    }

    public rn j(com.bytedance.sdk.openadsdk.core.w.xt xtVar) {
        this.ch = new WeakReference<>(xtVar);
        return this;
    }

    public rn j(com.bytedance.sdk.openadsdk.core.w.m mVar) {
        this.s = new WeakReference<>(mVar);
        return this;
    }

    public rn j(n nVar) {
        this.jy = nVar;
        return this;
    }

    public rn j(com.bytedance.sdk.component.adexpress.xt.qv qvVar) {
        this.i = new SoftReference<>(qvVar);
        return this;
    }

    public rn j(com.bytedance.sdk.openadsdk.core.nativeexpress.qv qvVar) {
        this.w.j(qvVar);
        return this;
    }

    public rn j(com.bytedance.sdk.openadsdk.core.av.r rVar) {
        this.kt = new WeakReference<>(rVar);
        return this;
    }

    public rn j(JSONObject jSONObject) {
        this.x = jSONObject;
        return this;
    }

    public rn j(Map<String, Object> map) {
        this.j = map;
        return this;
    }

    public rn j(com.bytedance.sdk.openadsdk.core.w.j jVar) {
        this.tj = new WeakReference<>(jVar);
        return this;
    }

    public rn j(com.bytedance.sdk.openadsdk.core.w.r rVar) {
        this.f = new WeakReference<>(rVar);
        return this;
    }

    public rn j(com.bytedance.sdk.openadsdk.qv.j jVar) {
        this.v = new WeakReference<>(jVar);
        return this;
    }

    public void j(ae.j jVar) {
        this.rh = jVar;
    }

    public void j(com.bytedance.sdk.openadsdk.core.ugeno.xt xtVar) {
        this.ol = xtVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:163:0x025e A[PHI: r3
      0x025e: PHI (r3v21 org.json.JSONObject) = (r3v17 org.json.JSONObject), (r3v22 org.json.JSONObject) binds: [B:162:0x025c, B:151:0x0230] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject j(j jVar, int i) throws Exception {
        byte b2;
        Context context;
        JSONObject jSONObjectC;
        if (!NotificationCompat.CATEGORY_CALL.equals(jVar.j)) {
            return null;
        }
        wq();
        JSONObject jSONObject = new JSONObject();
        String str = jVar.cw;
        str.hashCode();
        switch (str.hashCode()) {
            case -2036781162:
                b2 = !str.equals("subscribe_app_ad") ? (byte) -1 : (byte) 0;
                break;
            case -1752549500:
                if (str.equals("adInfoStash")) {
                    b2 = 1;
                    break;
                }
                break;
            case -1423303823:
                if (str.equals("adInfo")) {
                    b2 = 2;
                    break;
                }
                break;
            case -1330994877:
                if (str.equals("pauseWebView")) {
                    b2 = 3;
                    break;
                }
                break;
            case -1169135450:
                if (str.equals("changeVideoState")) {
                    b2 = 4;
                    break;
                }
                break;
            case -844321441:
                if (str.equals("webview_time_track")) {
                    b2 = 5;
                    break;
                }
                break;
            case -800853518:
                if (str.equals("clickEvent")) {
                    b2 = 6;
                    break;
                }
                break;
            case -794273169:
                if (str.equals("appInfo")) {
                    b2 = 7;
                    break;
                }
                break;
            case -715147645:
                if (str.equals("getScreenSize")) {
                    b2 = 8;
                    break;
                }
                break;
            case -489318846:
                if (str.equals("getMaterialMeta")) {
                    b2 = 9;
                    break;
                }
                break;
            case -278382602:
                if (str.equals("send_temai_product_ids")) {
                    b2 = 10;
                    break;
                }
                break;
            case -173752734:
                if (str.equals("getTeMaiAds")) {
                    b2 = 11;
                    break;
                }
                break;
            case 27837080:
                if (str.equals("download_app_ad")) {
                    b2 = 12;
                    break;
                }
                break;
            case 105049135:
                if (str.equals("unsubscribe_app_ad")) {
                    b2 = ei.k;
                    break;
                }
                break;
            case 352242576:
                if (str.equals("getDownloadStatus")) {
                    b2 = ei.l;
                    break;
                }
                break;
            case 399543522:
                if (str.equals("getCloseButtonInfo")) {
                    b2 = ei.m;
                    break;
                }
                break;
            case 402955465:
                if (str.equals("isViewable")) {
                    b2 = 16;
                    break;
                }
                break;
            case 442647767:
                if (str.equals("sendReward")) {
                    b2 = 17;
                    break;
                }
                break;
            case 571273292:
                if (str.equals("dynamicTrack")) {
                    b2 = 18;
                    break;
                }
                break;
            case 650209982:
                if (str.equals("getTemplateInfo")) {
                    b2 = 19;
                    break;
                }
                break;
            case 672928467:
                if (str.equals("cancel_download_app_ad")) {
                    b2 = 20;
                    break;
                }
                break;
            case 711635577:
                if (str.equals("getCurrentVideoState")) {
                    b2 = 21;
                    break;
                }
                break;
            case 885131792:
                if (str.equals("getVolume")) {
                    b2 = 22;
                    break;
                }
                break;
            case 1107374321:
                if (str.equals("pauseWebViewTimers")) {
                    b2 = 23;
                    break;
                }
                break;
            case 1151744482:
                if (str.equals("muteVideo")) {
                    b2 = 24;
                    break;
                }
                break;
            case 1237100796:
                if (str.equals("renderDidFinish")) {
                    b2 = 25;
                    break;
                }
                break;
            case 1634511418:
                if (str.equals("endcard_load")) {
                    b2 = 26;
                    break;
                }
                break;
            case 1713585602:
                if (str.equals("getNetworkData")) {
                    b2 = 27;
                    break;
                }
                break;
            case 2086000188:
                if (str.equals("skipVideo")) {
                    b2 = 28;
                    break;
                }
                break;
        }
        switch (b2) {
            case 0:
                hl();
                WeakReference<Context> weakReference = this.m;
                if (weakReference != null && (context = weakReference.get()) != null) {
                    this.ae.j(context, jVar.r, this.oq, this.qv, this.ws, this.nd);
                }
                break;
            case 1:
                az(jVar.r);
                break;
            case 2:
                r(jSONObject);
                break;
            case 3:
                n();
                break;
            case 4:
                tl(jVar.r);
                break;
            case 5:
                up(jVar.r);
                break;
            case 6:
                qv(jVar.r);
                break;
            case 7:
                cw(jSONObject);
                break;
            case 8:
                WeakReference<com.bytedance.sdk.openadsdk.core.w.j> weakReference2 = this.tj;
                com.bytedance.sdk.openadsdk.core.w.j jVar2 = weakReference2 != null ? weakReference2.get() : null;
                if (jVar2 != null) {
                    int iXt = jVar2.xt();
                    int iJ = jVar2.j();
                    jSONObject.put(MediaFormat.KEY_WIDTH, iXt);
                    jSONObject.put(MediaFormat.KEY_HEIGHT, iJ);
                }
                break;
            case 9:
                ws(jSONObject);
                break;
            case 10:
                mi(jVar.r);
                break;
            case 11:
                jSONObjectC = this.x;
                if (jSONObjectC != null) {
                    jSONObject = jSONObjectC;
                }
                break;
            case 12:
                oq(true);
                JSONObject jSONObject2 = jVar.r;
                j(jVar.r, jSONObject2 != null ? jSONObject2.optBoolean("is_compliant_download") : false);
                break;
            case 13:
                com.bytedance.sdk.openadsdk.core.av.cw cwVar = this.ae;
                if (cwVar != null) {
                    cwVar.j(jVar.r);
                }
                break;
            case 14:
                jSONObject = com.bytedance.sdk.openadsdk.core.i.j.ws.j(jVar.r);
                break;
            case 15:
                jSONObjectC = c();
                if (jSONObjectC != null) {
                }
                break;
            case 16:
                jSONObject.put("viewStatus", this.h ? 1 : 0);
                break;
            case 17:
                this.xt = true;
                WeakReference<com.bytedance.sdk.openadsdk.core.w.r> weakReference3 = this.f;
                if (weakReference3 != null && weakReference3.get() != null) {
                    this.f.get().j();
                }
                break;
            case 18:
                jy(jVar.r);
                break;
            case 19:
                vl();
                jSONObject = this.mi;
                break;
            case 20:
                com.bytedance.sdk.openadsdk.core.av.cw cwVar2 = this.ae;
                if (cwVar2 != null) {
                    cwVar2.xt(jVar.r);
                }
                break;
            case 21:
                i(jSONObject);
                break;
            case 22:
                AudioManager audioManager = (AudioManager) v.getContext().getSystemService(MediaFormat.KEY_AUDIO);
                jSONObject.put("endcard_mute", (audioManager != null ? audioManager.getStreamVolume(3) : -1) <= 0);
                break;
            case 23:
                nd();
                break;
            case 24:
                ae(jVar.r);
                break;
            case 25:
                vl(jVar.r);
                break;
            case 26:
                av(jVar.r);
                break;
            case 27:
                j(jVar, jSONObject);
                break;
            case 28:
                jy();
                break;
        }
        if (i == 1 && !TextUtils.isEmpty(jVar.xt)) {
            cw(jVar.xt, jSONObject);
            wq();
        }
        return jSONObject;
    }

    public void j(float f) {
        if (this.w.vl() == null) {
            return;
        }
        try {
            this.w.vl().j(f);
        } catch (Exception unused) {
        }
    }

    public void j(float f, float f2, float f3, float f4, int i) {
        this.w.j(f, f2, f3, f4, i);
    }

    public static JSONObject j(n nVar, AtomicBoolean atomicBoolean) {
        boolean zJ;
        JSONObject jSONObject = new JSONObject();
        if (v.xt() == null) {
            return jSONObject;
        }
        try {
            int iG = com.bytedance.sdk.openadsdk.core.rn.uf.g(nVar);
            int iTl = com.bytedance.sdk.openadsdk.core.rn.uf.tl(nVar);
            boolean z = true;
            int iUp = com.bytedance.sdk.openadsdk.core.tj.la.xt(true, nVar, true) ? 0 : v.xt().up(iG);
            int iM = (j(iTl, nVar) || com.bytedance.sdk.openadsdk.core.tj.la.xt(false, nVar, true)) ? 0 : v.xt().m(iG);
            boolean zUp = v.xt().up(String.valueOf(iG));
            if (atomicBoolean != null) {
                zJ = atomicBoolean.get();
            } else if (iTl != 7 && iTl != 8) {
                zJ = v.xt().r(iG);
            } else {
                zJ = v.xt().j(nVar, iG);
            }
            jSONObject.put("ad_slot_type", iTl);
            jSONObject.put("voice_control", zJ);
            jSONObject.put("rv_skip_time", iUp);
            jSONObject.put("fv_skip_show", zUp);
            jSONObject.put("iv_skip_time", iM);
            if (nVar == null || !nVar.xa()) {
                z = false;
            }
            jSONObject.put("show_dislike", z);
            jSONObject.put("video_adaptation", nVar != null ? nVar.ry() : 0);
            jSONObject.put("h5_cache_resources_enable", com.bytedance.sdk.openadsdk.core.tj.p.j);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static boolean j(int i, n nVar) {
        com.bytedance.sdk.openadsdk.core.tj.l lVarNg;
        if (i == 8 && com.bytedance.sdk.openadsdk.core.tj.l.j(nVar) && (lVarNg = nVar.ng()) != null) {
            return lVarNg.r();
        }
        return false;
    }

    private void j(final j jVar, final JSONObject jSONObject) {
        if (jVar == null) {
            return;
        }
        try {
            j(jVar.r, new com.bytedance.sdk.openadsdk.core.w.cw() { // from class: com.bytedance.sdk.openadsdk.core.rn.11
                @Override // com.bytedance.sdk.openadsdk.core.w.cw
                public void j(boolean z, List<n> list, boolean z2) {
                    if (!z) {
                        rn.this.cw(jVar.xt, jSONObject);
                        return;
                    }
                    try {
                        jSONObject.put("creatives", rn.j(list));
                        rn.this.cw(jVar.xt, jSONObject);
                    } catch (Exception unused) {
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    private boolean j(String str, int i, com.bytedance.sdk.openadsdk.core.tj.x xVar) {
        HashMap<String, qv> map;
        qv qvVar;
        if (TextUtils.isEmpty(str) || (map = this.l) == null || (qvVar = map.get(str)) == null) {
            return false;
        }
        qvVar.j(i, xVar);
        return true;
    }

    public void j(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.w.cw cwVar) {
        com.bytedance.sdk.openadsdk.core.v.xt.j(this.jy, jSONObject, cwVar, (com.bytedance.sdk.openadsdk.i.cw.cw.xt) null);
    }

    public boolean j(Uri uri) {
        if (uri == null) {
            return false;
        }
        try {
            if (!"bytedance".equals(uri.getScheme())) {
                return false;
            }
            if (cw.containsKey(uri.getHost())) {
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j(n nVar, int i) {
        WeakReference<Context> weakReference = this.m;
        if (weakReference == null || nVar == null || weakReference.get() == null) {
            return;
        }
        Context context = this.m.get();
        com.bytedance.sdk.openadsdk.core.xt.j jVar = new com.bytedance.sdk.openadsdk.core.xt.j(context, nVar, this.rn, this.qv);
        ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).xt(true);
        com.bytedance.sdk.component.qv.up.j.j().j(nVar.hashCode() + nVar.ej()).put("live_saas_interaction_type", Integer.valueOf(i));
        final String strFs = nVar.fs();
        com.bytedance.sdk.openadsdk.core.qv.xt.r rVarXt = com.bytedance.sdk.openadsdk.core.qv.tl.xt(context, nVar, this.rn, false);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j((com.bytedance.sdk.openadsdk.core.qv.xt.cw) rVarXt);
        jVar.j(null, new com.bytedance.sdk.openadsdk.core.tj.qv());
        if (rVarXt != null) {
            rVarXt.j(new com.bytedance.sdk.openadsdk.core.qv.xt.j() { // from class: com.bytedance.sdk.openadsdk.core.rn.4
                @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                public void cw(long j2, long j3, String str, String str2) {
                    if (j2 > 0) {
                        j.C0308j.j(strFs, 4, (int) ((j3 * 100) / j2));
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                public void j() {
                    j.C0308j.j(strFs, 1, 0);
                }

                @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                public void xt(long j2, long j3, String str, String str2) {
                    if (j2 > 0) {
                        j.C0308j.j(strFs, 2, (int) ((j3 * 100) / j2));
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                public void j(long j2, long j3, String str, String str2) {
                    if (j2 > 0) {
                        j.C0308j.j(strFs, 3, (int) ((j3 * 100) / j2));
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                public void j(long j2, String str, String str2) {
                    j.C0308j.j(strFs, 5, 100);
                }

                @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
                public void j(String str, String str2) {
                    j.C0308j.j(strFs, 6, 100);
                }
            });
        }
        if (b()) {
            WeakReference<com.bytedance.sdk.openadsdk.core.ugeno.component.interact.g> weakReference2 = this.f8160b;
            if (weakReference2 == null || weakReference2.get() == null) {
                return;
            }
            this.f8160b.get().r();
            return;
        }
        if (context instanceof com.bytedance.sdk.openadsdk.core.tl.xt) {
            ((com.bytedance.sdk.openadsdk.core.tl.xt) context).j(1);
        }
    }

    private String j(String str, String str2) {
        return ((("landing_perf_stats".equals(str2) || "landing_perf_exception".equals(str2)) && "landingpage".equals(str)) || this.i != null || b()) ? str : com.bytedance.sdk.openadsdk.core.rn.uf.j(this.qv);
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
        if (message != null && message.what == 11) {
            Object obj = message.obj;
            if (obj instanceof j) {
                try {
                    j((j) obj, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    public void j(String str, boolean z) {
        com.bytedance.sdk.openadsdk.core.av.cw cwVar = this.ae;
        if (cwVar != null) {
            cwVar.j(str, z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.av.xt
    public void j(String str, JSONObject jSONObject) {
        wq();
        r(str, jSONObject);
    }

    public void j(JSONObject jSONObject, boolean z) {
        WeakReference<Context> weakReference;
        if (this.ae == null || (weakReference = this.m) == null || weakReference.get() == null) {
            return;
        }
        this.ae.j(this.av && this.az);
        this.ae.xt(z);
        this.ae.j(this.m.get(), jSONObject, this.rn, this.oq);
    }

    public void j(com.bytedance.sdk.openadsdk.core.w.up upVar) {
        this.qb = new WeakReference<>(upVar);
    }

    public void j(int i, int i2) {
        int iCw = com.bytedance.sdk.openadsdk.core.rn.ed.cw(v.getContext(), i);
        int iCw2 = com.bytedance.sdk.openadsdk.core.rn.ed.cw(v.getContext(), i2);
        WeakReference<com.bytedance.sdk.openadsdk.core.ugeno.component.interact.g> weakReference = this.f8160b;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f8160b.get().j(Integer.MIN_VALUE, Integer.MIN_VALUE, iCw, iCw2);
    }

    public void j(int i, int i2, int i3, int i4) {
        int iCw;
        int iCw2;
        int iCw3;
        int iCw4 = Integer.MIN_VALUE;
        if (i == Integer.MAX_VALUE || i2 == Integer.MAX_VALUE) {
            iCw = Integer.MIN_VALUE;
            iCw2 = Integer.MIN_VALUE;
        } else {
            iCw = com.bytedance.sdk.openadsdk.core.rn.ed.cw(v.getContext(), i);
            iCw2 = com.bytedance.sdk.openadsdk.core.rn.ed.cw(v.getContext(), i2);
        }
        if (i3 == Integer.MAX_VALUE || i4 == Integer.MAX_VALUE) {
            iCw3 = Integer.MIN_VALUE;
        } else {
            iCw4 = com.bytedance.sdk.openadsdk.core.rn.ed.cw(v.getContext(), i3);
            iCw3 = com.bytedance.sdk.openadsdk.core.rn.ed.cw(v.getContext(), i4);
        }
        WeakReference<com.bytedance.sdk.openadsdk.core.ugeno.component.interact.g> weakReference = this.f8160b;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f8160b.get().j(iCw, iCw2, iCw4, iCw3);
    }
}
