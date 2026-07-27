package com.bytedance.msdk.cw.r;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.msdk.tl.mi;
import com.bytedance.msdk.tl.ws;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes2.dex */
public class m extends xt implements com.bytedance.msdk.j.xt.j {
    private boolean av;
    private com.bytedance.msdk.api.r.j.j.r i;
    private com.bytedance.msdk.api.r.j.j.j j;
    private com.bytedance.msdk.api.r.j.j.xt xt;

    public m(Context context) {
        super(context);
        this.av = false;
    }

    @Override // com.bytedance.msdk.cw.r.xt, com.bytedance.msdk.cw.xt.j.j
    public void ae() {
        com.bytedance.msdk.api.r.j.j.xt xtVar = this.xt;
        if (xtVar != null) {
            xtVar.j();
        }
    }

    @Override // com.bytedance.msdk.cw.r.xt
    public com.bytedance.msdk.api.cw az() {
        if (this.av) {
            return super.az();
        }
        return null;
    }

    public boolean cw() {
        List<com.bytedance.msdk.core.oq.oq> listXt;
        try {
            listXt = xt();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
            listXt = null;
        }
        return ws.j(this.cw.ae(), this.cw.oq(), this.cw.tl(), this.m, this.vl, this.up, this.m.up(), listXt);
    }

    @Override // com.bytedance.msdk.api.r.j.j.j
    public void f_() {
        com.bytedance.msdk.api.r.j.j.j jVar = this.j;
        if (jVar != null) {
            jVar.f_();
        }
    }

    public void m() {
        com.bytedance.msdk.xt.cw cwVar = this.r;
        if (cwVar != null) {
            cwVar.av();
        }
    }

    public int r() {
        com.bytedance.msdk.xt.cw cwVar = this.r;
        if (cwVar != null) {
            return cwVar.st();
        }
        return 0;
    }

    public com.bytedance.sdk.openadsdk.i.cw.xt.r tj() {
        com.bytedance.msdk.xt.cw cwVar = this.r;
        if (cwVar != null) {
            return cwVar.kk();
        }
        return null;
    }

    public void up() {
        com.bytedance.msdk.xt.cw cwVar = this.r;
        if (cwVar != null) {
            cwVar.i();
        }
    }

    @Override // com.bytedance.msdk.cw.r.xt, com.bytedance.msdk.cw.xt.j.j
    public void xt(@NonNull com.bytedance.msdk.api.j jVar) {
        com.bytedance.msdk.api.r.j.j.xt xtVar = this.xt;
        if (xtVar != null) {
            xtVar.j(jVar);
        }
    }

    public void j(com.bytedance.msdk.api.j.xt xtVar, com.bytedance.msdk.api.r.j.j.xt xtVar2) {
        j(xtVar);
        this.g = this;
        this.xt = xtVar2;
        g();
    }

    public void r(String str) {
        com.bytedance.msdk.xt.cw cwVar = this.r;
        if (cwVar != null) {
            cwVar.uf(str);
        }
    }

    @Override // com.bytedance.msdk.api.r.j.j.j
    public void xt(View view) {
        String strXt;
        long jCurrentTimeMillis;
        this.av = true;
        if (this.j != null) {
            com.bytedance.msdk.core.tl.jy.j().ae(this.up);
            com.bytedance.msdk.core.tl.jy.j().xt(this.up);
            this.j.xt(view);
        }
        if (this.r != null) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.up, "show_listen") + "adSlotId：" + this.r.qa() + "，广告类型：" + com.bytedance.msdk.xt.j.j(this.r.pz()));
            com.bytedance.msdk.core.tl.qv.j().xt(this.up, this.r.qa());
            com.bytedance.msdk.core.tl.vl.j().xt(this.up, this.r.qa());
        }
        com.bytedance.msdk.xt.cw cwVar = this.r;
        if (cwVar != null) {
            com.bytedance.msdk.core.cw.cw.j(cwVar.zz(), this.up, this.r.qa());
        }
        j(true);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (mi.j(this.r)) {
            strXt = mi.xt();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strXt = null;
            jCurrentTimeMillis = -1;
        }
        com.bytedance.msdk.up.m.j(this.r, this.m, 0, strXt, jCurrentTimeMillis, false);
        com.bytedance.msdk.core.xt.j.ae(this.m.v());
        com.bytedance.msdk.core.xt.j.cw(this.m.v());
        com.bytedance.msdk.core.g.r.j(1, this.m.v(), this.r.om(), this.r.t());
        com.bytedance.msdk.core.ae.cw.j(this.up, this.r);
    }

    private void cw(final com.bytedance.msdk.api.j jVar) {
        com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.cw.r.m.2
            @Override // java.lang.Runnable
            public void run() {
                if (m.this.j != null) {
                    m.this.j.j(jVar);
                }
            }
        });
    }

    public void j(com.bytedance.msdk.api.r.j.j.r rVar) {
        this.i = rVar;
    }

    private com.bytedance.msdk.api.r.j.j.cw cw(final com.bytedance.msdk.xt.cw cwVar) {
        return new com.bytedance.msdk.api.r.j.j.cw() { // from class: com.bytedance.msdk.cw.r.m.3
            @Override // com.bytedance.msdk.api.r.j.j.cw
            @Nullable
            public String ae() {
                return cwVar.jl();
            }

            @Override // com.bytedance.msdk.api.r.j.j.cw
            @Nullable
            public String cw() {
                return cwVar.na();
            }

            @Override // com.bytedance.msdk.api.r.j.j.cw
            public int g() {
                return cwVar.rr();
            }

            @Override // com.bytedance.msdk.api.r.j.j.cw
            @Nullable
            public String j() {
                return cwVar.zs();
            }

            @Override // com.bytedance.msdk.api.r.j.j.cw
            @Nullable
            public List<String> m() {
                return cwVar.tk();
            }

            @Override // com.bytedance.msdk.api.r.j.j.cw
            public com.bytedance.msdk.api.r.j.ae.j oq() {
                if (!cwVar.wf()) {
                    return null;
                }
                com.bytedance.msdk.api.r.j.ae.j jVar = new com.bytedance.msdk.api.r.j.ae.j();
                jVar.r(cwVar.ln());
                jVar.up(cwVar.xp());
                jVar.j(cwVar.im());
                jVar.m(cwVar.y());
                jVar.ae(cwVar.nt());
                jVar.tl(cwVar.uc());
                jVar.j(cwVar.ri());
                jVar.xt(cwVar.ki());
                jVar.cw(cwVar.hl());
                jVar.j(cwVar.hh());
                jVar.xt(cwVar.z());
                return jVar;
            }

            @Override // com.bytedance.msdk.api.r.j.j.cw
            public boolean qv() {
                return cwVar.kt();
            }

            @Override // com.bytedance.msdk.api.r.j.j.cw
            @Nullable
            public String r() {
                return cwVar.ov();
            }

            @Override // com.bytedance.msdk.api.r.j.j.cw
            public int tl() {
                return cwVar.st();
            }

            @Override // com.bytedance.msdk.api.r.j.j.cw
            public double up() {
                return cwVar.rs();
            }

            @Override // com.bytedance.msdk.api.r.j.j.cw
            public com.bytedance.sdk.openadsdk.i.cw.xt.r vl() {
                com.bytedance.msdk.xt.cw cwVar2 = cwVar;
                if (cwVar2 != null) {
                    return cwVar2.kk();
                }
                return null;
            }

            @Override // com.bytedance.msdk.api.r.j.j.cw
            @Nullable
            public String xt() {
                return cwVar.fx();
            }

            @Override // com.bytedance.msdk.api.r.j.j.cw
            public void j(@NonNull Activity activity, @NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable List<View> list3, com.bytedance.msdk.api.r.j.ae.oq oqVar) {
                cwVar.j(activity, viewGroup, list, list2, list3, oqVar, null);
            }

            @Override // com.bytedance.msdk.api.r.j.j.cw
            public com.bytedance.sdk.openadsdk.i.cw.xt.ae xt(Activity activity) {
                com.bytedance.msdk.xt.cw cwVar2 = cwVar;
                if (cwVar2 != null) {
                    return cwVar2.j(activity);
                }
                return null;
            }

            @Override // com.bytedance.msdk.api.r.j.j.cw
            @Nullable
            public com.bytedance.msdk.api.r.xt j(Activity activity) {
                return j(activity, (Map<String, Object>) null);
            }

            @Override // com.bytedance.msdk.api.r.j.j.cw
            @Nullable
            public com.bytedance.msdk.api.r.xt j(Activity activity, Map<String, Object> map) {
                final com.bytedance.sdk.openadsdk.i.cw.xt.ae aeVarJ = cwVar.j(activity);
                return new com.bytedance.msdk.api.r.xt() { // from class: com.bytedance.msdk.cw.r.m.3.1
                    @Override // com.bytedance.msdk.api.r.xt
                    public void j() {
                        com.bytedance.sdk.openadsdk.i.cw.xt.ae aeVar = aeVarJ;
                        if (aeVar != null) {
                            aeVar.j();
                        }
                    }

                    @Override // com.bytedance.msdk.api.r.xt
                    public void j(final com.bytedance.msdk.api.r.ae aeVar) {
                        com.bytedance.sdk.openadsdk.i.cw.xt.ae aeVar2 = aeVarJ;
                        if (aeVar2 != null) {
                            aeVar2.j(new com.bytedance.sdk.openadsdk.kt.j.xt.j.j(null) { // from class: com.bytedance.msdk.cw.r.m.3.1.1
                                @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                                public void j() {
                                    com.bytedance.msdk.api.r.ae aeVar3 = aeVar;
                                    if (aeVar3 != null) {
                                        aeVar3.xt();
                                    }
                                }

                                @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                                public void xt() {
                                    com.bytedance.msdk.api.r.ae aeVar3 = aeVar;
                                    if (aeVar3 != null) {
                                        aeVar3.j();
                                    }
                                }

                                @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                                public void j(int i, String str, boolean z) {
                                    com.bytedance.msdk.api.r.ae aeVar3 = aeVar;
                                    if (aeVar3 != null) {
                                        aeVar3.j(i, str);
                                    }
                                }
                            });
                        }
                    }
                };
            }

            @Override // com.bytedance.msdk.api.r.j.j.cw
            public com.bytedance.sdk.openadsdk.i.cw.xt.ae xt(Dialog dialog, Integer[] numArr) {
                com.bytedance.msdk.xt.cw cwVar2 = cwVar;
                if (cwVar2 != null) {
                    return cwVar2.xt(dialog, numArr);
                }
                return null;
            }

            @Override // com.bytedance.msdk.api.r.j.j.cw
            public void j(Activity activity, com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar) {
                com.bytedance.msdk.xt.cw cwVar2 = cwVar;
                if (cwVar2 != null) {
                    cwVar2.j(activity, jVar);
                }
            }

            @Override // com.bytedance.msdk.api.r.j.j.cw
            public void j(Dialog dialog, Integer[] numArr) {
                com.bytedance.msdk.xt.cw cwVar2 = cwVar;
                if (cwVar2 != null) {
                    cwVar2.j(dialog, numArr);
                }
            }
        };
    }

    public void j(com.bytedance.msdk.api.r.j.j.j jVar) {
        this.j = jVar;
    }

    private View j(Context context, com.bytedance.msdk.xt.cw cwVar) {
        this.r = cwVar;
        this.cw.j(cwVar);
        this.r.up(true);
        this.r.j(this.g);
        if (this.r.ll() && com.bytedance.msdk.core.up.j.j.j().r(this.up, this.r.qa(), this.m.up())) {
            com.bytedance.msdk.xt.cw cwVar2 = this.r;
            com.bytedance.msdk.cw.tl.up.j(cwVar2, this.up, cwVar2.qa());
        }
        j(false);
        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.up, AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_SHOW) + "展示的广告类型：" + com.bytedance.msdk.xt.j.j(this.r.pz()) + ",slotId：" + this.r.qa() + ",slotType:" + this.r.xw());
        final View viewG = this.r.g();
        if (!this.r.dj() && this.r.rh() == 4 && this.r.ol() == 2 && !this.r.aq()) {
            com.bytedance.msdk.api.r.j.j.r rVar = this.i;
            if (rVar != null) {
                try {
                    viewG = rVar.j(cw(this.r));
                    if (viewG == null) {
                        com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- banner混出自渲染信息流，getGMBannerViewFromNativeAd()返回null，将无法展示该广告");
                    }
                } catch (Throwable th) {
                    com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- banner混出自渲染信息流，getGMBannerViewFromNativeAd()发生异常，将无法展示该广告，信息如下：");
                    com.bytedance.sdk.component.utils.vl.j(th);
                }
            } else {
                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==-- banner混出自渲染信息流，但未提供GMNativeToBannerListener，将无法展示该广告");
            }
        }
        if (this.r.kt() && context != null) {
            this.r.j((Activity) context, new com.bytedance.sdk.openadsdk.kt.j.xt.j.j(null) { // from class: com.bytedance.msdk.cw.r.m.1
                @Override // com.bytedance.sdk.openadsdk.kt.j.xt.j.j
                public void j(int i, String str, boolean z) {
                    View view = viewG;
                    if (view != null) {
                        View view2 = (View) view.getParent();
                        if (view2 instanceof ViewGroup) {
                            ((ViewGroup) view2).removeViewInLayout(viewG);
                        }
                    }
                }
            });
        }
        return viewG;
    }

    public void xt(com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar) {
        com.bytedance.msdk.xt.cw cwVar = this.r;
        if (cwVar != null) {
            cwVar.j(xtVar);
        }
    }

    public synchronized View j(Context context) {
        List<com.bytedance.msdk.core.oq.oq> listXt;
        View viewJ;
        com.bytedance.msdk.xt.cw cwVar;
        com.bytedance.msdk.xt.cw next;
        com.bytedance.msdk.xt.cw cwVar2;
        com.bytedance.msdk.up.m.j(this.m);
        if (this.vl) {
            com.bytedance.msdk.up.m.j((List<com.bytedance.msdk.xt.cw>) null, this.m, 0);
            cw(new com.bytedance.msdk.api.j(40052, com.bytedance.msdk.api.j.j(40052)));
            return null;
        }
        int iXt = xt.xt(this.up);
        if (iXt != 0) {
            com.bytedance.msdk.up.m.j((List<com.bytedance.msdk.xt.cw>) null, this.m, iXt);
            cw(new com.bytedance.msdk.api.j(iXt, com.bytedance.msdk.api.j.j(iXt)));
            return null;
        }
        List<com.bytedance.msdk.xt.cw> listKt = this.cw.kt();
        try {
            listXt = xt();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
            listXt = null;
        }
        if (listXt != null && listXt.size() > 0) {
            HashMap<String, com.bytedance.msdk.xt.cw> mapXt = xt(listKt);
            viewJ = null;
            for (com.bytedance.msdk.core.oq.oq oqVar : listXt) {
                if (oqVar != null) {
                    String strW = oqVar.w();
                    com.bytedance.msdk.xt.cw cwVar3 = mapXt.get(strW);
                    if (cwVar3 != null && cwVar3.wq(this.up) && !cwVar3.qb() && (viewJ = j(context, cwVar3)) != null) {
                        break;
                    }
                    if (oqVar.kt() && com.bytedance.msdk.core.up.j.j.j().r(this.up, strW, this.m.up()) && com.bytedance.msdk.core.up.j.j.j().j(strW, this.m, false) == 3) {
                        com.bytedance.msdk.core.up.j.j jVarJ = com.bytedance.msdk.core.up.j.j.j();
                        com.bytedance.msdk.api.j.xt xtVar = this.m;
                        List<com.bytedance.msdk.core.up.xt.ae> listJ = jVarJ.j(strW, xtVar, xtVar.up());
                        if (listJ != null && listJ.size() > 0 && (cwVar2 = listJ.get(0).j) != null && cwVar2.wq(this.up) && !cwVar2.qb()) {
                            xt(cwVar2);
                            viewJ = j(context, cwVar2);
                            if (viewJ != null) {
                                break;
                            }
                        }
                    }
                }
            }
        } else {
            viewJ = null;
        }
        if (viewJ == null && listKt != null && listKt.size() > 0) {
            Iterator<com.bytedance.msdk.xt.cw> it = listKt.iterator();
            while (it.hasNext() && ((next = it.next()) == null || !next.wq(this.up) || next.qb() || (viewJ = j(context, next)) == null)) {
            }
        }
        if (viewJ != null) {
            this.vl = true;
            List<com.bytedance.msdk.xt.cw> listKt2 = this.cw.kt();
            com.bytedance.msdk.core.up.j.j jVarJ2 = com.bytedance.msdk.core.up.j.j.j();
            String str = this.up;
            com.bytedance.msdk.api.j.xt xtVar2 = this.m;
            jVarJ2.j(listKt2, str, xtVar2, xtVar2.up(), this.r);
            if (this.r != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.r);
                com.bytedance.msdk.cw.up.j jVarJ3 = com.bytedance.msdk.cw.up.j.j();
                com.bytedance.msdk.api.j.xt xtVar3 = this.m;
                jVarJ3.j(xtVar3, com.bytedance.msdk.cw.up.j.j(xtVar3, arrayList, listKt2));
                j(arrayList);
            }
            com.bytedance.msdk.up.m.j(this.r, this.m, false, 0);
            if (this.j != null && (cwVar = this.r) != null && cwVar.pz() == 2) {
                com.bytedance.msdk.j.up.cw.j("ADMOB_EVENT", com.bytedance.msdk.j.up.up.xt(this.up, this.r.qa()) + "mTTAdBannerListener-->Admob--->onAdShow......");
                com.bytedance.msdk.core.tl.jy.j().ae(this.up);
                com.bytedance.msdk.core.tl.jy.j().xt(this.up);
                this.j.xt(null);
                if (this.r != null) {
                    com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.up, "show_listen") + "adSlotId：" + this.r.qa() + "，广告类型：" + com.bytedance.msdk.xt.j.j(this.r.pz()));
                    com.bytedance.msdk.core.tl.qv.j().xt(this.up, this.r.qa());
                    com.bytedance.msdk.core.tl.vl.j().xt(this.up, this.r.qa());
                }
                com.bytedance.msdk.xt.cw cwVar4 = this.r;
                if (cwVar4 != null) {
                    com.bytedance.msdk.core.cw.cw.j(cwVar4.zz(), this.up, this.r.qa());
                }
                j(true);
                com.bytedance.msdk.up.m.j(this.r, this.m, 0, (String) null, 0L, false);
                com.bytedance.msdk.core.ae.cw.j(this.up, this.r);
            }
            return viewJ;
        }
        com.bytedance.msdk.up.m.j(listKt, this.m, 0);
        cw(new com.bytedance.msdk.api.j(40052, com.bytedance.msdk.api.j.j(40052)));
        return null;
    }

    private void j(boolean z) {
        com.bytedance.msdk.xt.cw cwVar = this.r;
        if (cwVar != null && cwVar.ll() && com.bytedance.msdk.core.up.j.j.j().r(this.up, this.r.qa(), this.m.up())) {
            com.bytedance.msdk.core.up.j.j.j().j(this.r.qa(), this.m, this.cw.p(), z, this.cw.h(), this.cw.wq(), this.tl.get());
        }
    }

    @Override // com.bytedance.msdk.cw.r.xt
    public void j() {
        if (!this.vl) {
            com.bytedance.msdk.core.up.j.j jVarJ = com.bytedance.msdk.core.up.j.j.j();
            List<com.bytedance.msdk.xt.cw> listKt = this.cw.kt();
            String str = this.up;
            com.bytedance.msdk.api.j.xt xtVar = this.m;
            jVarJ.j(listKt, str, xtVar, xtVar.up(), this.r);
        }
        super.j();
        this.j = null;
        this.xt = null;
    }

    @Override // com.bytedance.msdk.api.r.j.j.j
    public void j(View view) {
        String strXt;
        long jCurrentTimeMillis;
        com.bytedance.msdk.api.r.j.j.j jVar = this.j;
        if (jVar != null) {
            jVar.j(view);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (mi.j(this.r)) {
            strXt = mi.xt();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strXt = null;
            jCurrentTimeMillis = -1;
        }
        com.bytedance.msdk.core.xt.j.up(this.m.v());
        com.bytedance.msdk.xt.cw cwVar = this.r;
        com.bytedance.msdk.up.m.xt(cwVar, this.m, 0, strXt, jCurrentTimeMillis, cwVar.gq());
    }

    @Override // com.bytedance.msdk.api.r.j.j.j
    public void j(@NonNull com.bytedance.msdk.api.j jVar) {
        String strXt;
        long jCurrentTimeMillis;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (mi.j(this.r)) {
            strXt = mi.xt();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strXt = null;
            jCurrentTimeMillis = -1;
        }
        com.bytedance.msdk.up.m.j(this.r, this.m, jVar, 1, 0, strXt, jCurrentTimeMillis);
        cw(jVar);
    }

    public void j(Activity activity, com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar) {
        com.bytedance.msdk.xt.cw cwVar = this.r;
        if (cwVar != null) {
            cwVar.j(activity, jVar);
        }
    }

    public void j(Dialog dialog, Integer[] numArr) {
        com.bytedance.msdk.xt.cw cwVar = this.r;
        if (cwVar != null) {
            cwVar.j(dialog, numArr);
        }
    }

    public com.bytedance.sdk.openadsdk.i.cw.xt.ae j(Activity activity) {
        com.bytedance.msdk.xt.cw cwVar = this.r;
        if (cwVar != null) {
            return cwVar.j(activity);
        }
        return null;
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar) {
        com.bytedance.msdk.xt.cw cwVar2 = this.r;
        if (cwVar2 != null) {
            cwVar2.j(cwVar);
        }
    }

    public void j(com.bytedance.sdk.openadsdk.s.j.xt.j.cw cwVar) {
        com.bytedance.msdk.xt.cw cwVar2 = this.r;
        if (cwVar2 != null) {
            cwVar2.j(cwVar);
        }
    }
}
