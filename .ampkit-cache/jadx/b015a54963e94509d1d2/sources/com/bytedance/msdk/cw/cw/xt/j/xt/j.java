package com.bytedance.msdk.cw.cw.xt.j.xt;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.core.gq;
import com.bytedance.sdk.openadsdk.i.cw.cw.xt;
import com.bytedance.sdk.openadsdk.i.cw.xt.jy;
import com.bytedance.sdk.openadsdk.i.cw.xt.ws;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class j extends com.bytedance.msdk.cw.cw.xt.j.xt.xt {
    private com.bytedance.msdk.cw.m.xt.xt cw;
    private com.bytedance.msdk.api.j.xt xt;

    class cw extends com.bytedance.msdk.xt.cw {
        ws g;
        private boolean jy;
        SoftReference<FrameLayout> oq;
        private boolean ws;
        final Object qv = new Object();
        private volatile boolean az = false;
        private final com.bytedance.sdk.openadsdk.s.j.xt.j.xt av = new com.bytedance.sdk.openadsdk.s.j.xt.j.xt(null) { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.j.cw.4
            @Override // com.bytedance.sdk.openadsdk.s.j.xt.j.xt
            public void j(View view, int i) {
                if (((com.bytedance.msdk.xt.cw) cw.this).ae instanceof com.bytedance.msdk.j.xt.j) {
                    cw.this.m114if().j(view);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.s.j.xt.j.xt
            public void xt(View view, int i) {
                if (((com.bytedance.msdk.xt.cw) cw.this).ae instanceof com.bytedance.msdk.j.xt.j) {
                    cw.this.m114if().xt(view);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.s.j.xt.j.xt
            public void j(View view, String str, int i) {
                cw.this.ws = false;
                com.bytedance.msdk.j.up.cw.r("TTMediationSDK_banner", com.bytedance.msdk.j.up.up.xt(j.this.cw.xt(), j.this.cw.vl()) + "TTBannerView onRenderFail -> code=" + i + ",msg=" + str);
            }

            @Override // com.bytedance.sdk.openadsdk.s.j.xt.j.xt
            public void j(View view, float f, float f2) {
                com.bytedance.msdk.j.up.cw.r("TTMediationSDK_banner", com.bytedance.msdk.j.up.up.xt(j.this.cw.xt(), j.this.cw.vl()) + "TTBannerView onRenderSuccess 渲染成功！！mBannerViewRef = " + cw.this.oq);
                SoftReference<FrameLayout> softReference = cw.this.oq;
                if (softReference != null) {
                    FrameLayout frameLayout = softReference.get();
                    if (frameLayout != null) {
                        com.bytedance.msdk.api.up.j(view);
                        frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
                    }
                    cw.this.ws = true;
                }
            }
        };

        cw() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: if, reason: not valid java name */
        public com.bytedance.msdk.j.xt.j m114if() {
            return (com.bytedance.msdk.j.xt.j) this.ae;
        }

        @Override // com.bytedance.msdk.xt.cw
        public synchronized View g() {
            SoftReference<FrameLayout> softReference = this.oq;
            if (softReference == null) {
                return null;
            }
            FrameLayout frameLayout = softReference.get();
            synchronized (this.qv) {
                if (frameLayout == null) {
                    try {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        long j = 2000 + jUptimeMillis;
                        while (!this.ws && jUptimeMillis < j) {
                            this.qv.wait(j - jUptimeMillis);
                            jUptimeMillis = SystemClock.uptimeMillis();
                        }
                    } catch (InterruptedException e) {
                        com.bytedance.sdk.component.utils.vl.j(e);
                    }
                }
            }
            return frameLayout;
        }

        @Override // com.bytedance.msdk.xt.cw
        public long ig() {
            ws wsVar = this.g;
            if (wsVar != null) {
                return com.bytedance.msdk.j.cw.xt.j(wsVar.tl());
            }
            return 0L;
        }

        @Override // com.bytedance.msdk.xt.cw
        public com.bytedance.sdk.openadsdk.i.cw.xt.r kk() {
            if (this.g == null) {
                return null;
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner : getDislikeInfo");
            return this.g.m();
        }

        @Override // com.bytedance.msdk.xt.cw
        public String o() {
            ws wsVar = this.g;
            return wsVar != null ? com.bytedance.msdk.j.cw.xt.cw(wsVar.tl()) : "";
        }

        @Override // com.bytedance.msdk.xt.cw
        public Map<String, Object> p() {
            Map<String, Object> mapTl;
            ws wsVar = this.g;
            if (wsVar == null || (mapTl = wsVar.tl()) == null) {
                return null;
            }
            HashMap map = new HashMap();
            map.put("coupon", mapTl.get("coupon"));
            map.put("live_room", mapTl.get("live_room"));
            map.put("product", mapTl.get("product"));
            cw(map);
            return super.p();
        }

        @Override // com.bytedance.msdk.xt.cw
        public void uf(String str) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner : uploadDislikeEvent event = ".concat(String.valueOf(str)));
            ws wsVar = this.g;
            if (wsVar != null) {
                wsVar.j(str);
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public void v(int i) {
            if (this.g != null) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner : setSlideIntervalTime  intervalTime = ".concat(String.valueOf(i)));
                this.g.j(i);
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public void w() {
            this.az = true;
            com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.j.cw.2
                @Override // java.lang.Runnable
                public void run() {
                    ws wsVar = cw.this.g;
                    if (wsVar != null) {
                        wsVar.j((com.bytedance.sdk.openadsdk.s.j.xt.j.j) null);
                        cw.this.g.up();
                    }
                }
            });
        }

        @Override // com.bytedance.msdk.xt.cw
        public long yb() {
            ws wsVar = this.g;
            if (wsVar != null) {
                return com.bytedance.msdk.j.cw.xt.xt(wsVar.tl());
            }
            return 0L;
        }

        @Override // com.bytedance.msdk.xt.cw
        public boolean up() {
            return this.az;
        }

        public void j(final Context context) {
            gq gqVarJ = j.this.j(context);
            if (gqVarJ == null) {
                return;
            }
            xt.j jVarJ = com.bytedance.msdk.j.cw.xt.j(j.this.xt, j.this.cw.vl(), j.this.cw.av(), j.this.cw.i(), j.this.cw.ch(), false);
            float fWs = j.this.xt.ws();
            jVarJ.j(fWs).xt(j.this.xt.az());
            gqVarJ.cw(jVarJ.j(), new com.bytedance.sdk.openadsdk.tj.j.xt.j.m(null) { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.j.cw.1
                @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.m
                public void j(int i, String str) {
                    j.this.j(new com.bytedance.msdk.api.j(i, str));
                }

                @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.m
                public void j(List<ws> list) {
                    Map<String, Object> mapTl;
                    if (list == null || list.size() == 0 || context == null) {
                        j.this.j(new com.bytedance.msdk.api.j(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "load list is null or empty"));
                        return;
                    }
                    cw.this.g = list.get(0);
                    Context context2 = context;
                    if (context2 instanceof Activity) {
                        cw.this.g.j((Activity) context2, new com.bytedance.sdk.openadsdk.kt.j.xt.j.j(null) { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.j.cw.1.1
                            @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                            public void j() {
                            }

                            @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                            public void j(int i, String str, boolean z) {
                                if (cw.this.jy) {
                                    return;
                                }
                                cw.this.jy = true;
                                if (((com.bytedance.msdk.xt.cw) cw.this).ae instanceof com.bytedance.msdk.j.xt.j) {
                                    com.bytedance.msdk.core.xt.j.j(j.this.cw.xt());
                                    cw.this.m114if().f_();
                                }
                            }

                            @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                            public void xt() {
                            }
                        });
                    }
                    cw.this.ae(true);
                    cw cwVar = cw.this;
                    cwVar.vl(cwVar.g.cw());
                    cw cwVar2 = cw.this;
                    cwVar2.qv(cwVar2.g.xt());
                    if (j.this.cw.j() && (mapTl = cw.this.g.tl()) != null) {
                        double dJ = com.bytedance.msdk.j.cw.xt.j(mapTl.get("price"));
                        com.bytedance.msdk.j.up.cw.j("TTMediationSDK_ECMP", com.bytedance.msdk.j.up.up.xt(j.this.cw.xt(), j.this.cw.vl()) + "pangle banner 返回的 cpm价格：" + dJ);
                        cw cwVar3 = cw.this;
                        if (dJ <= 0.0d) {
                            dJ = 0.0d;
                        }
                        cwVar3.j(dJ);
                    }
                    cw cwVar4 = cw.this;
                    cwVar4.g.j(cwVar4.av);
                    cw.this.oq = new SoftReference<>(new FrameLayout(context));
                    cw.this.g.r();
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(cw.this);
                    j.this.j(arrayList);
                }
            });
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(Activity activity, final com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar) {
            if (this.g != null) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner : activity = " + activity + " pluginDislikeInteractionCallback:" + jVar);
                this.g.j(activity, new com.bytedance.sdk.openadsdk.kt.j.xt.j.j(null) { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.j.cw.3
                    @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                    public void j() {
                        com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar2 = jVar;
                        if (jVar2 != null) {
                            jVar2.j();
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                    public void xt() {
                        com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar2 = jVar;
                        if (jVar2 != null) {
                            jVar2.xt();
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                    public void j(int i, String str, boolean z) {
                        if (cw.this.jy) {
                            return;
                        }
                        cw.this.jy = true;
                        com.bytedance.msdk.core.xt.j.j(j.this.cw.xt());
                        com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar2 = jVar;
                        if (jVar2 != null) {
                            jVar2.j(i, str, z);
                        }
                    }
                });
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(Dialog dialog, Integer[] numArr) {
            if (this.g != null) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner :  ttDislikeDialogAbstract = ".concat(String.valueOf(dialog)));
                this.g.j(dialog, numArr);
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public com.bytedance.sdk.openadsdk.i.cw.xt.ae j(Activity activity) {
            if (this.g == null) {
                return null;
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner : getDislikeDialog = ".concat(String.valueOf(activity)));
            return this.g.j(activity);
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner : setAdInteractionListener pluginTTAdInteractionListener = ".concat(String.valueOf(xtVar)));
            ws wsVar = this.g;
            if (wsVar != null) {
                wsVar.j(xtVar);
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.msdk.cw.cw.xt.j.xt.j$j, reason: collision with other inner class name */
    class C0249j extends com.bytedance.msdk.xt.cw {
        private boolean jy;
        private com.bytedance.sdk.openadsdk.i.cw.xt.oq qv;
        private Context vl;
        private volatile boolean ws = false;
        com.bytedance.sdk.openadsdk.ch.j.xt.j.j g = new com.bytedance.sdk.openadsdk.ch.j.xt.j.j(0 == true ? 1 : 0) { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.j.j.3
            @Override // com.bytedance.sdk.openadsdk.ch.j.xt.j.j
            public void j(View view, jy jyVar) {
                if (((com.bytedance.msdk.xt.cw) C0249j.this).ae instanceof com.bytedance.msdk.j.xt.j) {
                    C0249j.this.m115if().j(view);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ch.j.xt.j.j
            public void xt(View view, jy jyVar) {
                if (((com.bytedance.msdk.xt.cw) C0249j.this).ae instanceof com.bytedance.msdk.j.xt.j) {
                    C0249j.this.m115if().j(view);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ch.j.xt.j.j
            public void j(jy jyVar) {
                if (((com.bytedance.msdk.xt.cw) C0249j.this).ae instanceof com.bytedance.msdk.j.xt.j) {
                    C0249j.this.m115if().xt(null);
                }
            }
        };

        /* JADX WARN: Multi-variable type inference failed */
        C0249j(Context context, com.bytedance.sdk.openadsdk.i.cw.xt.oq oqVar) {
            Map<String, Object> mapF;
            this.qv = oqVar;
            this.vl = context;
            com.bytedance.sdk.openadsdk.i.cw.xt.cw cwVarMi = oqVar.mi();
            if (cwVarMi != null) {
                f(cwVarMi.j());
                v(cwVarMi.cw());
                ch(cwVarMi.r());
                s(cwVarMi.xt());
                HashMap map = new HashMap();
                Map<String, String> mapUp = cwVarMi.up();
                if (mapUp != null && mapUp.size() > 0) {
                    map.putAll(mapUp);
                }
                up(map);
                if (com.bytedance.msdk.j.cw.xt.j("5.4.0.3")) {
                    vl(cwVarMi.ae());
                }
                if (com.bytedance.msdk.j.cw.xt.j("6.8.1.6")) {
                    oq(cwVarMi.tl());
                }
                qv(cwVarMi.g());
            }
            la(oqVar.ae());
            gq(oqVar.tl());
            p(oqVar.g());
            a(oqVar.ws() != null ? oqVar.ws().cw() : null);
            qv(oqVar.i());
            vl(oqVar.av());
            rn(oqVar.jy());
            r(oqVar.oq());
            tl(oqVar.av() == 4);
            ae(false);
            if (oqVar.i() == 16 || oqVar.i() == 3 || oqVar.i() == 2 || oqVar.i() == 131) {
                if (oqVar.az() != null && !oqVar.az().isEmpty() && oqVar.az().get(0) != null) {
                    com.bytedance.sdk.openadsdk.i.cw.xt.vl vlVar = oqVar.az().get(0);
                    l(vlVar.cw());
                    mi(vlVar.j());
                    w(vlVar.xt());
                }
            } else if (oqVar.i() == 4 && oqVar.az() != null && oqVar.az().size() > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator<com.bytedance.sdk.openadsdk.i.cw.xt.vl> it = oqVar.az().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().cw());
                }
                j((List<String>) arrayList);
            }
            qv(oqVar.i());
            if (!j.this.cw.j() || (mapF = oqVar.f()) == null) {
                return;
            }
            double dJ = com.bytedance.msdk.j.cw.xt.j(mapF.get("price"));
            com.bytedance.msdk.j.up.cw.j("TTMediationSDK_ECMP", "pangle native 返回的 cpm价格：".concat(String.valueOf(dJ)));
            j(dJ <= 0.0d ? 0.0d : dJ);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: if, reason: not valid java name */
        public com.bytedance.msdk.j.xt.j m115if() {
            return (com.bytedance.msdk.j.xt.j) this.ae;
        }

        @Override // com.bytedance.msdk.xt.cw
        public int el() {
            com.bytedance.sdk.openadsdk.i.cw.xt.oq oqVar = this.qv;
            if (oqVar != null) {
                return oqVar.cw();
            }
            return 0;
        }

        @Override // com.bytedance.msdk.xt.cw
        public int hu() {
            com.bytedance.sdk.openadsdk.i.cw.xt.oq oqVar = this.qv;
            if (oqVar != null) {
                return oqVar.r();
            }
            return 0;
        }

        @Override // com.bytedance.msdk.xt.cw
        public long ig() {
            com.bytedance.sdk.openadsdk.i.cw.xt.oq oqVar = this.qv;
            if (oqVar != null) {
                return com.bytedance.msdk.j.cw.xt.j(oqVar.f());
            }
            return 0L;
        }

        @Override // com.bytedance.msdk.xt.cw
        public com.bytedance.sdk.openadsdk.i.cw.xt.r kk() {
            if (this.qv == null) {
                return null;
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner native : getDislikeInfo");
            return this.qv.w();
        }

        @Override // com.bytedance.msdk.xt.cw
        public boolean kt() {
            return true;
        }

        @Override // com.bytedance.msdk.xt.cw
        public String o() {
            com.bytedance.sdk.openadsdk.i.cw.xt.oq oqVar = this.qv;
            return oqVar != null ? com.bytedance.msdk.j.cw.xt.cw(oqVar.f()) : "";
        }

        @Override // com.bytedance.msdk.xt.cw
        public Map<String, Object> p() {
            Map<String, Object> mapF;
            com.bytedance.sdk.openadsdk.i.cw.xt.oq oqVar = this.qv;
            if (oqVar == null || (mapF = oqVar.f()) == null) {
                return null;
            }
            HashMap map = new HashMap();
            map.put("coupon", mapF.get("coupon"));
            map.put("live_room", mapF.get("live_room"));
            map.put("product", mapF.get("product"));
            cw(map);
            return super.p();
        }

        @Override // com.bytedance.msdk.xt.cw
        public void uf(String str) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner native: uploadDislikeEvent event = ".concat(String.valueOf(str)));
            com.bytedance.sdk.openadsdk.i.cw.xt.oq oqVar = this.qv;
            if (oqVar != null) {
                oqVar.j(str);
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public void w() {
            this.ws = true;
            com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.j.j.2
                @Override // java.lang.Runnable
                public void run() {
                    if (C0249j.this.qv != null) {
                        C0249j.this.qv.j((com.bytedance.sdk.openadsdk.v.j.xt.j.j) null);
                        C0249j.this.qv.j((com.bytedance.sdk.openadsdk.i.cw.j.xt) null);
                        C0249j.this.qv.x();
                    }
                }
            });
        }

        @Override // com.bytedance.msdk.xt.cw
        public long yb() {
            com.bytedance.sdk.openadsdk.i.cw.xt.oq oqVar = this.qv;
            if (oqVar != null) {
                return com.bytedance.msdk.j.cw.xt.xt(oqVar.f());
            }
            return 0L;
        }

        @Override // com.bytedance.msdk.xt.cw
        public boolean up() {
            return this.ws;
        }

        @Override // com.bytedance.msdk.xt.cw
        public com.bytedance.sdk.openadsdk.i.cw.xt.ae xt(Dialog dialog, Integer[] numArr) {
            if (this.qv == null) {
                return null;
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner native : getDislikeDialog = ".concat(String.valueOf(dialog)));
            return this.qv.j(dialog, numArr);
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(Activity activity, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.bytedance.msdk.api.r.j.ae.oq oqVar, List<View> list4) {
            FrameLayout frameLayout;
            com.bytedance.sdk.openadsdk.i.cw.xt.oq oqVar2;
            View viewTj;
            View viewFindViewById;
            super.j(activity, viewGroup, list, list2, list3, oqVar, list4);
            com.bytedance.sdk.openadsdk.i.cw.xt.oq oqVar3 = this.qv;
            if (oqVar3 != null) {
                oqVar3.j(viewGroup, (List<View>) null, list, list2, list3, (View) null, this.g);
                this.qv.j(activity, new com.bytedance.sdk.openadsdk.kt.j.xt.j.j(null) { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.j.j.1
                    @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                    public void j() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                    public void j(int i, String str, boolean z) {
                        if (C0249j.this.jy) {
                            return;
                        }
                        C0249j.this.jy = true;
                        if (((com.bytedance.msdk.xt.cw) C0249j.this).ae instanceof com.bytedance.msdk.j.xt.j) {
                            com.bytedance.msdk.core.xt.j.j(j.this.cw.xt());
                            C0249j.this.m115if().f_();
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                    public void xt() {
                    }
                });
            }
            com.bytedance.sdk.openadsdk.i.cw.xt.oq oqVar4 = this.qv;
            if (oqVar4 != null && oqVar4.m() != null && oqVar != null && (viewFindViewById = viewGroup.findViewById(oqVar.vl)) != null) {
                viewFindViewById.setVisibility(0);
                if (viewFindViewById instanceof ViewGroup) {
                    ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
                    viewGroup2.removeAllViews();
                    ImageView imageView = new ImageView(this.vl);
                    imageView.setImageBitmap(this.qv.m());
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                    layoutParams.width = com.bytedance.msdk.api.up.cw(this.vl, 38.0f);
                    layoutParams.height = com.bytedance.msdk.api.up.cw(this.vl, 38.0f);
                    viewFindViewById.setLayoutParams(layoutParams);
                    viewGroup2.addView(imageView, -1, -1);
                } else if (viewFindViewById instanceof ImageView) {
                    ((ImageView) viewFindViewById).setImageBitmap(this.qv.m());
                }
            }
            if (oqVar == null || (frameLayout = (FrameLayout) viewGroup.findViewById(oqVar.ae)) == null || (oqVar2 = this.qv) == null || (viewTj = oqVar2.tj()) == null) {
                return;
            }
            xt(viewTj);
            frameLayout.removeAllViews();
            frameLayout.addView(viewTj, -1, -1);
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(Activity activity, final com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar) {
            if (this.qv != null) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner native:  activity = " + activity + " pluginDislikeInteractionCallback:" + jVar);
                this.qv.j(activity, new com.bytedance.sdk.openadsdk.kt.j.xt.j.j(null) { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.j.j.4
                    @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                    public void j() {
                        com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar2 = jVar;
                        if (jVar2 != null) {
                            jVar2.j();
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                    public void xt() {
                        com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar2 = jVar;
                        if (jVar2 != null) {
                            jVar2.xt();
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                    public void j(int i, String str, boolean z) {
                        if (C0249j.this.jy) {
                            return;
                        }
                        C0249j.this.jy = true;
                        com.bytedance.msdk.core.xt.j.j(j.this.cw.xt());
                        com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar2 = jVar;
                        if (jVar2 != null) {
                            jVar2.j(i, str, z);
                        }
                    }
                });
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(Dialog dialog, Integer[] numArr) {
            if (this.qv != null) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner native:  ttDislikeDialogAbstract = ".concat(String.valueOf(dialog)));
                if (dialog instanceof TTDislikeDialogAbstract) {
                    this.qv.xt(dialog, numArr);
                }
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public com.bytedance.sdk.openadsdk.i.cw.xt.ae j(Activity activity) {
            if (this.qv == null) {
                return null;
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner native: getDislikeDialog = ".concat(String.valueOf(activity)));
            return this.qv.j(activity);
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner native: setAdInteractionListener pluginTTAdInteractionListener = ".concat(String.valueOf(xtVar)));
            com.bytedance.sdk.openadsdk.i.cw.xt.oq oqVar = this.qv;
            if (oqVar != null) {
                oqVar.j(xtVar);
            }
        }
    }

    class xt extends com.bytedance.msdk.xt.cw {
        ws g;
        private final com.bytedance.sdk.openadsdk.s.j.xt.j.xt jy;
        private boolean qv;
        private volatile boolean vl = false;

        xt(Context context, ws wsVar) {
            Map<String, Object> mapTl;
            Function function = null;
            com.bytedance.sdk.openadsdk.s.j.xt.j.xt xtVar = new com.bytedance.sdk.openadsdk.s.j.xt.j.xt(function) { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.j.xt.3
                @Override // com.bytedance.sdk.openadsdk.s.j.xt.j.xt
                public void j(View view, int i) {
                    if (((com.bytedance.msdk.xt.cw) xt.this).ae instanceof com.bytedance.msdk.j.xt.j) {
                        xt.this.m116if().j(view);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.s.j.xt.j.xt
                public void xt(View view, int i) {
                    if (((com.bytedance.msdk.xt.cw) xt.this).ae instanceof com.bytedance.msdk.j.xt.j) {
                        xt.this.m116if().xt(view);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.s.j.xt.j.xt
                public void j(View view, String str, int i) {
                    j.this.j(new com.bytedance.msdk.api.j(i, str));
                }

                @Override // com.bytedance.sdk.openadsdk.s.j.xt.j.xt
                public void j(View view, float f, float f2) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(xt.this);
                    j.this.j(arrayList);
                }
            };
            this.jy = xtVar;
            this.g = wsVar;
            qv(wsVar.xt());
            vl(this.g.cw());
            ae(true);
            this.g.j(xtVar);
            if (context instanceof Activity) {
                this.g.j((Activity) context, new com.bytedance.sdk.openadsdk.kt.j.xt.j.j(function) { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.j.xt.1
                    @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                    public void j() {
                    }

                    @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                    public void j(int i, String str, boolean z) {
                        if (xt.this.qv) {
                            return;
                        }
                        xt.this.qv = true;
                        if (((com.bytedance.msdk.xt.cw) xt.this).ae instanceof com.bytedance.msdk.j.xt.j) {
                            com.bytedance.msdk.core.xt.j.j(j.this.cw.xt());
                            xt.this.m116if().f_();
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                    public void xt() {
                    }
                });
            }
            if (!j.this.cw.j() || (mapTl = this.g.tl()) == null) {
                return;
            }
            double dJ = com.bytedance.msdk.j.cw.xt.j(mapTl.get("price"));
            com.bytedance.msdk.j.up.cw.j("TTMediationSDK_ECMP", "banner混存 pangle 模板native 返回的 cpm价格：".concat(String.valueOf(dJ)));
            j(dJ <= 0.0d ? 0.0d : dJ);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: if, reason: not valid java name */
        public com.bytedance.msdk.j.xt.j m116if() {
            return (com.bytedance.msdk.j.xt.j) this.ae;
        }

        @Override // com.bytedance.msdk.xt.cw
        public View g() {
            ws wsVar = this.g;
            if (wsVar != null) {
                return wsVar.j();
            }
            return null;
        }

        @Override // com.bytedance.msdk.xt.cw
        public long ig() {
            ws wsVar = this.g;
            if (wsVar != null) {
                return com.bytedance.msdk.j.cw.xt.j(wsVar.tl());
            }
            return 0L;
        }

        @Override // com.bytedance.msdk.xt.cw
        public com.bytedance.sdk.openadsdk.i.cw.xt.r kk() {
            ws wsVar = this.g;
            return wsVar != null ? wsVar.m() : super.kk();
        }

        @Override // com.bytedance.msdk.xt.cw
        public String o() {
            ws wsVar = this.g;
            return wsVar != null ? com.bytedance.msdk.j.cw.xt.cw(wsVar.tl()) : "";
        }

        @Override // com.bytedance.msdk.xt.cw
        public Map<String, Object> p() {
            Map<String, Object> mapTl;
            ws wsVar = this.g;
            if (wsVar == null || (mapTl = wsVar.tl()) == null) {
                return null;
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "getMediaExtraInfo ".concat(String.valueOf(mapTl)));
            cw(mapTl);
            return super.p();
        }

        @Override // com.bytedance.msdk.xt.cw
        public void qv() {
            ws wsVar = this.g;
            if (wsVar != null) {
                wsVar.r();
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public void uf(String str) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner express: uploadDislikeEvent event = ".concat(String.valueOf(str)));
            ws wsVar = this.g;
            if (wsVar != null) {
                wsVar.j(str);
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public void w() {
            this.vl = true;
            com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.j.xt.2
                @Override // java.lang.Runnable
                public void run() {
                    ws wsVar = xt.this.g;
                    if (wsVar != null) {
                        wsVar.up();
                    }
                }
            });
        }

        @Override // com.bytedance.msdk.xt.cw
        public long yb() {
            ws wsVar = this.g;
            if (wsVar != null) {
                return com.bytedance.msdk.j.cw.xt.xt(wsVar.tl());
            }
            return 0L;
        }

        @Override // com.bytedance.msdk.xt.cw
        public boolean up() {
            return this.vl;
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(Activity activity, final com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar) {
            if (this.g != null) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner-native express:  activity = " + activity + " pluginDislikeInteractionCallback:" + jVar);
                this.g.j(activity, new com.bytedance.sdk.openadsdk.kt.j.xt.j.j(null) { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.j.xt.4
                    @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                    public void j() {
                        com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar2 = jVar;
                        if (jVar2 != null) {
                            jVar2.j();
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                    public void xt() {
                        com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar2 = jVar;
                        if (jVar2 != null) {
                            jVar2.xt();
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                    public void j(int i, String str, boolean z) {
                        if (xt.this.qv) {
                            return;
                        }
                        xt.this.qv = true;
                        com.bytedance.msdk.core.xt.j.j(j.this.cw.xt());
                        com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar2 = jVar;
                        if (jVar2 != null) {
                            jVar2.j(i, str, z);
                        }
                    }
                });
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(Dialog dialog, Integer[] numArr) {
            if (this.g != null) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner-native express:  ttDislikeDialogAbstract = ".concat(String.valueOf(dialog)));
                this.g.j(dialog, numArr);
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public com.bytedance.sdk.openadsdk.i.cw.xt.ae j(Activity activity) {
            ws wsVar = this.g;
            if (wsVar != null) {
                return wsVar.j(activity);
            }
            return super.j(activity);
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner express: setDownloadListener pluginTTAppDownloadListener = ".concat(String.valueOf(cwVar)));
            ws wsVar = this.g;
            if (wsVar != null) {
                wsVar.j(cwVar);
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(com.bytedance.sdk.openadsdk.s.j.xt.j.cw cwVar) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner express: setVideoAdListener pluginExpressVideoAdListener = ".concat(String.valueOf(cwVar)));
            ws wsVar = this.g;
            if (wsVar != null) {
                wsVar.j(cwVar);
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner express: setAdInteractionListener pluginTTAdInteractionListener = ".concat(String.valueOf(xtVar)));
            ws wsVar = this.g;
            if (wsVar != null) {
                wsVar.j(xtVar);
            }
        }
    }

    public j(com.bytedance.msdk.cw.j.xt xtVar) {
        super(xtVar);
    }

    private void cw(final Context context) {
        gq gqVarJ = j(context);
        if (gqVarJ == null) {
            return;
        }
        xt.j jVarJ = com.bytedance.msdk.j.cw.xt.j(this.xt, this.cw.vl(), this.cw.av(), this.cw.i(), this.cw.ch(), false);
        jVarJ.j(this.xt.ch()).xt(this.xt.s());
        gqVarJ.j(jVarJ.j(), new com.bytedance.sdk.openadsdk.tj.j.xt.j.cw(null) { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.j.2
            @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.cw
            public void j(int i, String str) {
                j.this.j(new com.bytedance.msdk.api.j(i, str));
            }

            @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.cw
            public void j(List<com.bytedance.sdk.openadsdk.i.cw.xt.oq> list) {
                if (list == null || list.isEmpty()) {
                    j.this.j(new com.bytedance.msdk.api.j(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "load list is null or empty"));
                    return;
                }
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(j.this.new C0249j(context, list.get(0)));
                j.this.j(arrayList);
            }
        });
    }

    @Override // com.bytedance.msdk.cw.cw.xt.j.xt
    public void xt(Context context, com.bytedance.msdk.cw.m.xt.xt xtVar, com.bytedance.msdk.api.j.xt xtVar2, Map<String, Object> map) {
        this.xt = xtVar2;
        this.cw = xtVar;
        if (xtVar2 == null) {
            j(new com.bytedance.msdk.api.j("load ad fail adSlot is null"));
            return;
        }
        if (map != null) {
            Object obj = map.get("tt_ad_sub_type");
            if (obj == null || ((Integer) obj).intValue() != 4) {
                new cw().j(context.getApplicationContext());
                return;
            }
            Object obj2 = map.get("tt_ad_origin_type");
            if (obj2 != null) {
                int iIntValue = ((Integer) obj2).intValue();
                if (iIntValue == 1) {
                    xt(context.getApplicationContext());
                } else if (iIntValue == 2) {
                    cw(context.getApplicationContext());
                } else {
                    j(new com.bytedance.msdk.api.j(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "originType is mismatch"));
                }
            }
        }
    }

    private void xt(final Context context) {
        gq gqVarJ = j(context);
        if (gqVarJ == null) {
            return;
        }
        xt.j jVarXt = com.bytedance.msdk.j.cw.xt.j(this.xt, this.cw.vl(), this.cw.av(), this.cw.i(), this.cw.ch(), false).j(this.xt.ch()).xt(this.xt.s());
        float fWs = this.xt.ws();
        float fAz = this.xt.az();
        boolean zJ = com.bytedance.msdk.j.cw.xt.j(this.xt);
        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "pangle banner native express autoHeight:" + zJ + " width:" + fWs + "  height:" + fAz);
        if (fAz > 0.0f && !zJ) {
            jVarXt.j(fWs).xt(fAz);
        } else {
            jVarXt.j(fWs).xt(0.0f);
        }
        gqVarJ.j(jVarXt.j(), new com.bytedance.sdk.openadsdk.tj.j.xt.j.m(null) { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.j.1
            @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.m
            public void j(int i, String str) {
                j.this.j(new com.bytedance.msdk.api.j(i, str));
            }

            @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.m
            public void j(List<ws> list) {
                if (list == null || list.size() == 0) {
                    j.this.j(new com.bytedance.msdk.api.j(MediationConstant.ErrorCode.ADN_AD_LOAD_FAIL, "load list is null or empty"));
                    return;
                }
                for (ws wsVar : list) {
                    if (wsVar != null) {
                        j.this.new xt(context, wsVar).qv();
                        return;
                    }
                }
            }
        });
    }
}
