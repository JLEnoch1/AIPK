package com.beizi.ad.v2.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.beizi.ad.internal.e;
import com.beizi.ad.internal.f.c;
import com.beizi.ad.internal.h.o;
import com.beizi.ad.internal.k;
import com.beizi.ad.model.f;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.events.EventCar;
import com.beizi.fusion.model.AdSpacesBean;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    protected boolean A;
    protected boolean B;
    protected boolean C;
    protected boolean D;
    protected boolean E;
    private String G;
    private String H;
    private Map<String, Object> I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f7079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected e f7080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected c f7081c;
    protected boolean d;
    protected String e;
    protected String f;
    protected String k;
    protected String l;
    protected k m;
    protected int n;
    protected int o;
    protected int p;
    protected int q;
    protected com.beizi.ad.internal.a.b r;
    protected boolean s;
    protected boolean t;
    protected boolean u;
    protected boolean v;
    protected EventBean w;
    protected boolean x;
    protected String y;
    protected AdSpacesBean.BuyerBean z;
    protected boolean g = false;
    protected boolean h = false;
    protected boolean i = false;
    protected boolean j = false;
    private boolean J = false;
    protected Handler F = new Handler(Looper.getMainLooper()) { // from class: com.beizi.ad.v2.a.b.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 16) {
                return;
            }
            b.this.n();
        }
    };

    public b(Context context, k kVar) {
        this.f7080b = null;
        this.f7079a = context.getApplicationContext();
        String strA = o.a();
        this.l = strA;
        this.k = strA;
        this.m = kVar;
        e eVar = new e(context, this.l);
        this.f7080b = eVar;
        eVar.a(kVar);
    }

    private void u() {
        if (this.q <= 0) {
            return;
        }
        v();
        int i = this.p;
        if (i <= 0) {
            n();
            return;
        }
        Handler handler = this.F;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(16, i);
        }
    }

    private void v() {
        Object obj;
        com.beizi.ad.model.b bVar = new com.beizi.ad.model.b();
        bVar.a(this.y);
        Map<String, Object> map = this.I;
        if (map != null && map.containsKey("orderList") && (obj = this.I.get("orderList")) != null && (obj instanceof List)) {
            List<String> list = (List) obj;
            if (list.size() > 0) {
                bVar.a(list);
            }
        }
        com.beizi.ad.internal.a.a.a().a(this.w, this.q, bVar, this.m);
    }

    private void w() {
        if (this.v || !this.t || this.u) {
            return;
        }
        this.v = true;
        com.beizi.ad.internal.a.a.a().a(this.r, 1, this.q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.beizi.ad.model.b x() {
        Object obj;
        com.beizi.ad.model.b bVar = new com.beizi.ad.model.b();
        bVar.a(this.y);
        bVar.b(this.l);
        bVar.a(false);
        Map<String, Object> map = this.I;
        if (map != null && map.containsKey("orderList") && (obj = this.I.get("orderList")) != null && (obj instanceof List)) {
            List<String> list = (List) obj;
            if (list.size() > 0) {
                bVar.a(list);
            }
        }
        return bVar;
    }

    private void y() {
        com.beizi.ad.lance.a.c.b().d().execute(new Runnable() { // from class: com.beizi.ad.v2.a.b.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    EventBean eventBeanM100clone = b.this.w.m100clone();
                    eventBeanM100clone.setEventCode("280.000");
                    if (b.this.t) {
                        eventBeanM100clone.setIsCacheAd("1");
                    }
                    EventCar.getInstance(b.this.f7079a).goRoad(eventBeanM100clone);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    public void a(c cVar) {
    }

    public void b() {
        if (this.h) {
            return;
        }
        this.h = true;
        if (TextUtils.isEmpty(this.G)) {
            if (AMPSConstants.BiddingType.BIDDING_TYPE_S2S.equalsIgnoreCase(this.H)) {
                b(3);
                return;
            } else {
                u();
                com.beizi.ad.lance.a.c.b().c().execute(new Runnable() { // from class: com.beizi.ad.v2.a.b.2
                    @Override // java.lang.Runnable
                    public void run() {
                        new com.beizi.ad.v2.e.b().a(b.this.x(), new com.beizi.ad.v2.e.a() { // from class: com.beizi.ad.v2.a.b.2.1
                            @Override // com.beizi.ad.v2.e.a
                            public void a(String str) {
                                try {
                                    c cVar = new c(str, null, b.this.f7080b.i());
                                    b bVar = b.this;
                                    if (bVar.t) {
                                        bVar.a(cVar, str);
                                        return;
                                    }
                                    bVar.r();
                                    if (cVar.h()) {
                                        b.this.a(true, cVar.W(), null, cVar);
                                    } else {
                                        if (b.this.n()) {
                                            return;
                                        }
                                        b.this.b(3);
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }

                            @Override // com.beizi.ad.v2.e.a
                            public void a(int i) {
                                b bVar = b.this;
                                bVar.h = false;
                                if (bVar.t) {
                                    return;
                                }
                                bVar.r();
                                if (b.this.n()) {
                                    return;
                                }
                                b.this.b(i);
                            }
                        });
                    }
                });
                return;
            }
        }
        c cVar = new c(this.G, null, this.f7080b.i());
        if (!cVar.h()) {
            b(3);
        } else if (!a(cVar.x())) {
            b(12);
        } else {
            this.l = cVar.aa();
            a(true, cVar.W(), null, cVar);
        }
    }

    public void b(int i) {
    }

    public void c() {
    }

    public void c(String str) {
        this.f = str;
    }

    public String d() {
        return this.y;
    }

    public String e() {
        return this.l;
    }

    public boolean f() {
        return this.x;
    }

    public String g() {
        return this.e;
    }

    public String h() {
        return this.f;
    }

    public boolean i() {
        return this.g;
    }

    public boolean j() {
        return this.d;
    }

    public Map k() {
        c cVar = this.f7081c;
        if (cVar == null) {
            return null;
        }
        return cVar.Q();
    }

    public String l() {
        c cVar = this.f7081c;
        if (cVar == null) {
            return null;
        }
        return cVar.R();
    }

    public c m() {
        return this.f7081c;
    }

    protected boolean n() {
        c cVarA;
        if (this.J) {
            return false;
        }
        this.J = true;
        if (this.q <= 0 || this.s) {
            return false;
        }
        try {
            com.beizi.ad.internal.a.b bVarB = com.beizi.ad.internal.a.a.a().b(d());
            if (bVarB == null || (cVarA = com.beizi.ad.internal.a.a.a().a(bVarB, this.m)) == null) {
                return false;
            }
            if (this.s) {
                com.beizi.ad.internal.a.a.a().a(bVarB, 1, this.q);
                return false;
            }
            if (!a(cVarA, bVarB)) {
                return false;
            }
            a(false, null, bVarB, cVarA);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public boolean o() {
        return this.t;
    }

    public long p() {
        com.beizi.ad.internal.a.b bVar;
        try {
            if (this.t && (bVar = this.r) != null) {
                return bVar.b();
            }
            return 0L;
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public void q() {
        c cVar = this.f7081c;
        if (cVar != null) {
            cVar.d(false);
        }
        w();
        r();
    }

    public void r() {
        Handler handler = this.F;
        if (handler != null) {
            handler.removeMessages(16);
        }
    }

    public int s() {
        int i = this.n;
        if (i <= 0) {
            return 5;
        }
        return i;
    }

    public JSONObject t() {
        int iIntValue;
        try {
            Map<String, Object> map = this.I;
            if (map == null || !map.containsKey("materialInfo")) {
                return null;
            }
            Object obj = this.I.get("materialInfo");
            if (!(obj instanceof Integer) || (iIntValue = ((Integer) obj).intValue()) == 0) {
                return null;
            }
            if (iIntValue != 1 && iIntValue != 101 && iIntValue != 1001) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            if (this.f7081c != null) {
                JSONObject jSONObject2 = new JSONObject();
                if (iIntValue == 1 || iIntValue == 101 || iIntValue == 1001) {
                    k kVar = this.m;
                    String strS = (kVar == k.NEW_SPLASH || kVar == k.NATIVE) ? this.f7081c.S() : (kVar == k.INTERSTITIAL || kVar == k.REWARDEDVIDEO) ? this.f7081c.L() : kVar == k.SPLASHUNIFIED ? this.f7081c.U() : null;
                    if (!TextUtils.isEmpty(strS) && strS.startsWith("http")) {
                        jSONObject2.put("imageUrl", strS);
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(strS);
                        jSONObject2.put("imageUrls", jSONArray);
                    }
                    String strM = this.f7081c.M();
                    if (!TextUtils.isEmpty(strM)) {
                        jSONObject2.put("videoUrl", strM);
                    }
                    String strAh = this.f7081c.ah();
                    if (!TextUtils.isEmpty(strAh)) {
                        jSONObject2.put("crid", strAh);
                    }
                }
                if (iIntValue == 101 || iIntValue == 1001) {
                    String strAb = this.f7081c.ab();
                    if (!TextUtils.isEmpty(strAb)) {
                        jSONObject2.put("deeplinkUrl", strAb);
                    }
                    String strAc = this.f7081c.ac();
                    if (!TextUtils.isEmpty(strAc)) {
                        jSONObject2.put("landingPageUrl", strAc);
                    }
                    String strAd = this.f7081c.ad();
                    if (!TextUtils.isEmpty(strAd)) {
                        jSONObject2.put("downloadUrl", strAd);
                    }
                    String strAe = this.f7081c.ae();
                    if (!TextUtils.isEmpty(strAe)) {
                        jSONObject2.put("miniProgramId", strAe);
                    }
                    String strAf = this.f7081c.af();
                    if (!TextUtils.isEmpty(strAf)) {
                        jSONObject2.put("miniProgramPath", strAf);
                    }
                }
                if (iIntValue == 1001) {
                    String strAg = this.f7081c.ag();
                    if (!TextUtils.isEmpty(strAg)) {
                        jSONObject2.put("orderId", strAg);
                    }
                }
                jSONObject.put("materialInfo", jSONObject2);
            }
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void c(Map<String, Object> map) {
        this.I = map;
    }

    public void d(String str) {
        this.G = str;
    }

    public void e(String str) {
        this.H = str;
    }

    public void a(int i) {
        this.o = i;
    }

    public void a(AdSpacesBean.BuyerBean buyerBean) {
        if (buyerBean == null) {
            return;
        }
        this.z = buyerBean;
        int cacheNum = buyerBean.getCacheNum();
        this.q = cacheNum;
        if (cacheNum > 0) {
            int waitTime = buyerBean.getWaitTime();
            int lastTime = buyerBean.getLastTime();
            if (lastTime <= 0) {
                lastTime = 100;
            }
            if (waitTime >= 0) {
                this.p = Math.min(waitTime, this.o - lastTime);
            } else {
                this.p = this.o - lastTime;
            }
            if (this.p <= 0) {
                this.p = 100;
            }
        }
        this.B = buyerBean.getIsImageSpeed() == 1;
        this.C = buyerBean.getIsHideInteraction() == 1;
        this.D = buyerBean.getIsPlaceHolder() == 1;
        this.E = buyerBean.getIsAnimation() == 1;
    }

    public b(Context context, String str, k kVar) {
        this.f7080b = null;
        this.f7079a = context.getApplicationContext();
        String strA = o.a();
        this.l = strA;
        this.k = strA;
        this.y = str;
        this.m = kVar;
        e eVar = new e(context, this.l);
        this.f7080b = eVar;
        eVar.b(str);
        this.f7080b.a(kVar);
    }

    public AdSpacesBean.BuyerBean a() {
        return this.z;
    }

    public void a(EventBean eventBean) {
        this.w = eventBean;
    }

    public void b(String str) {
        this.e = str;
    }

    public void a(String str) {
        this.y = str;
        e eVar = this.f7080b;
        if (eVar != null) {
            eVar.b(str);
        }
    }

    public void b(Map map) {
        if (this.f7081c == null || map == null) {
            return;
        }
        w();
        this.f7081c.b(map);
    }

    public void a(boolean z) {
        this.d = z;
    }

    public void a(Map map) {
        c cVar = this.f7081c;
        if (cVar == null || map == null) {
            return;
        }
        cVar.a(map);
    }

    private boolean a(c cVar, com.beizi.ad.internal.a.b bVar) {
        Object obj;
        try {
            Map<String, Object> map = this.I;
            if (map == null || !map.containsKey("orderList") || (obj = this.I.get("orderList")) == null || !(obj instanceof List)) {
                return true;
            }
            List list = (List) obj;
            if (list.isEmpty()) {
                return true;
            }
            String strAg = cVar.ag();
            if (TextUtils.isEmpty(strAg) || list.contains(strAg)) {
                return true;
            }
            com.beizi.ad.internal.a.a.a().a(bVar);
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(boolean z, String str, com.beizi.ad.internal.a.b bVar, c cVar) {
        if (this.A) {
            if (z) {
                a(cVar, str);
            } else if (this.s) {
                com.beizi.ad.internal.a.a.a().a(bVar, 1, this.q);
            }
            return;
        }
        this.A = true;
        this.f7081c = cVar;
        if (z) {
            this.s = true;
        } else {
            this.t = true;
            if (bVar != null) {
                String strD = bVar.d();
                this.l = strD;
                e eVar = this.f7080b;
                if (eVar != null) {
                    eVar.a(strD);
                }
            }
            this.r = bVar;
            c cVar2 = this.f7081c;
            if (cVar2 != null) {
                cVar2.c(true);
            }
        }
        y();
        a(cVar);
    }

    public void a(c cVar, String str) {
        if (cVar == null || !cVar.h() || TextUtils.isEmpty(str)) {
            return;
        }
        com.beizi.ad.internal.a.a.a().a(cVar, str, this.k, this.y, this.m);
    }

    public boolean a(f.a aVar) {
        k kVar = this.m;
        return (kVar == k.NEW_SPLASH || kVar == k.SPLASHUNIFIED || kVar == k.SPLASH) ? aVar == f.a.ADP_LOADING : kVar == k.NATIVE ? aVar == f.a.ADP_NATIVE : kVar == k.INTERSTITIAL ? aVar == f.a.ADP_TABLE : kVar == k.REWARDEDVIDEO && aVar == f.a.ADP_IVIDEO;
    }
}
