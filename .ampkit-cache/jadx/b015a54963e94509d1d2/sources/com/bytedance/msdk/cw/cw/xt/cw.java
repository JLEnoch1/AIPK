package com.bytedance.msdk.cw.cw.xt;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.msdk.core.oq.g;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.core.tl.ws;
import com.bytedance.msdk.cw.cw.xt.j;
import com.bytedance.msdk.tl.h;
import com.bytedance.msdk.tl.mi;
import com.bytedance.msdk.tl.p;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements j, com.bytedance.msdk.cw.j.xt {
    private long ae;
    private com.bytedance.msdk.api.j.xt cw;
    private com.bytedance.msdk.cw.m.xt.xt j;
    private long m;
    private com.bytedance.msdk.cw.j.j r = null;
    private volatile long up = -1;
    private com.bytedance.msdk.cw.m.j.xt xt;

    private void cw(List<com.bytedance.msdk.xt.cw> list) {
        com.bytedance.msdk.cw.m.xt.xt xtVar = this.j;
        if (xtVar != null) {
            xtVar.j(list, xtVar.tl());
        }
        j(new Runnable() { // from class: com.bytedance.msdk.cw.cw.xt.cw.2
            @Override // java.lang.Runnable
            public void run() {
                if (cw.this.j != null) {
                    com.bytedance.msdk.core.cw.cw.cw(cw.this.j.jy(), cw.this.j.xt(), cw.this.j.vl());
                }
            }
        });
    }

    private List<com.bytedance.msdk.xt.cw> xt(List<com.bytedance.msdk.xt.cw> list) {
        String strXt;
        long jCurrentTimeMillis;
        ArrayList arrayList = new ArrayList();
        if (!p.j(list)) {
            arrayList.addAll(list);
        }
        if (this.j != null && !p.xt(list) && (this.j.j() || this.j.x())) {
            for (com.bytedance.msdk.xt.cw cwVar : list) {
                h.j(cwVar, this.j.tl(), this.cw, true);
                double dZ = this.cw.z();
                if (dZ > 0.0d && dZ > cwVar.t()) {
                    arrayList.remove(cwVar);
                    String strValueOf = String.valueOf(cwVar.t());
                    String strQ = cwVar.q();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (mi.j(this.j.tl())) {
                        strXt = mi.xt();
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                    } else {
                        strXt = null;
                        jCurrentTimeMillis = -1;
                    }
                    com.bytedance.msdk.up.m.j(new com.bytedance.msdk.api.j(50100, com.bytedance.msdk.api.j.j(50100)), this.cw, this.j.tl(), this.j.cw(), this.j.ae(), this.j.m(), j(this.j.jy()), this.m, strValueOf, strQ, strXt, jCurrentTimeMillis);
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.msdk.cw.j.xt
    public void j(List<com.bytedance.msdk.xt.cw> list) {
        long jCurrentTimeMillis;
        String strXt;
        if (list == null) {
            return;
        }
        if (this.up == -1) {
            this.up = SystemClock.elapsedRealtime();
        }
        this.m = System.currentTimeMillis() - this.ae;
        Iterator<com.bytedance.msdk.xt.cw> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.bytedance.msdk.xt.cw next = it.next();
            com.bytedance.msdk.api.j.xt xtVar = this.cw;
            com.bytedance.msdk.cw.m.xt.xt xtVar2 = this.j;
            com.bytedance.msdk.cw.m.j.xt xtVar3 = this.xt;
            g gVarWq = xtVar3 != null ? xtVar3.wq() : null;
            com.bytedance.msdk.cw.m.xt.xt xtVar4 = this.j;
            com.bytedance.msdk.cw.tl.cw.j(next, xtVar, xtVar2, gVarWq, xtVar4 != null ? j(xtVar4.jy()) : "");
        }
        List<com.bytedance.msdk.xt.cw> listXt = xt(list);
        if (listXt.size() == 0) {
            j(new com.bytedance.msdk.api.j(50100, com.bytedance.msdk.api.j.j(50100)), false);
            return;
        }
        if (this.j != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (mi.j(this.j.tl())) {
                strXt = mi.xt();
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            } else {
                jCurrentTimeMillis = -1;
                strXt = null;
            }
            int i = list.size() > 0 ? AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH : 820001;
            if (this.j.j() || this.j.x()) {
                for (com.bytedance.msdk.xt.cw cwVar : list) {
                    if (cwVar != null) {
                        j(i, cwVar, 1, strXt, jCurrentTimeMillis);
                    }
                }
            } else {
                j(i, listXt.get(0), listXt.size(), strXt, jCurrentTimeMillis);
            }
            if (this.j.v() && !p.xt(list)) {
                com.bytedance.msdk.up.m.j(list.get(0), this.cw, this.j.tl(), this.m);
            }
        }
        cw(listXt);
        if (this.j.tl() != null && this.j.tl().jy() == 10 && this.j.tl().m() == 1) {
            j(listXt, (com.bytedance.msdk.api.j) null);
        }
    }

    private void xt(com.bytedance.msdk.api.j jVar) {
        com.bytedance.msdk.cw.m.xt.xt xtVar = this.j;
        if (xtVar != null) {
            xtVar.j(jVar, xtVar.tl());
        }
    }

    private void xt() {
        com.bytedance.msdk.cw.m.xt.xt xtVar;
        com.bytedance.msdk.cw.m.xt.xt xtVar2 = this.j;
        xtVar2.j(com.bytedance.msdk.cw.tl.cw.j(this.cw, xtVar2));
        this.j.xt(this.xt.vl().rn());
        if (!this.j.oq()) {
            if (this.j.qv()) {
                this.r = com.bytedance.msdk.cw.cw.xt.j.r.j(this.j, this);
            } else if (com.bytedance.msdk.core.ae.cw.j(this.j.tl())) {
                this.r = new com.bytedance.msdk.cw.cw.xt.j.cw(this);
            }
        } else {
            Context context = com.bytedance.msdk.core.xt.getContext();
            com.bytedance.msdk.cw.m.xt.xt xtVar3 = this.j;
            com.bytedance.msdk.m.xt.j(context, xtVar3 != null ? xtVar3.jy() : "");
            if (com.bytedance.msdk.m.xt.j.j(this.j.jy()) == null) {
                com.bytedance.msdk.up.m.j("", this.xt.qv(), this.cw, this.j.tl(), new com.bytedance.msdk.api.j(49014, "创建自定义广告对象 configuration is null"));
            } else {
                com.bytedance.msdk.core.oq.j jVarJ = com.bytedance.msdk.ae.j.xt.j().j(this.j.jy());
                if (jVarJ == null) {
                    com.bytedance.msdk.up.m.j("", (com.bytedance.msdk.xt.cw) null, (com.bytedance.msdk.api.j.xt) null, (oq) null, new com.bytedance.msdk.api.j(49013, "创建自定义广告对象 adNetworkConfValue is null"));
                } else if (jVarJ.cw() == null) {
                    com.bytedance.msdk.up.m.j("", (com.bytedance.msdk.xt.cw) null, (com.bytedance.msdk.api.j.xt) null, (oq) null, new com.bytedance.msdk.api.j(49013, "创建自定义广告对象 getGMCustomConfig is null"));
                } else {
                    com.bytedance.msdk.api.r.j.xt.cw.j jVarJ2 = jVarJ.cw().j(this.j.s(), this.j.az());
                    if (jVarJ2 == null) {
                        com.bytedance.msdk.up.m.j("", (com.bytedance.msdk.xt.cw) null, (com.bytedance.msdk.api.j.xt) null, (oq) null, new com.bytedance.msdk.api.j(49013, "创建自定义广告对象 adConfig is null"));
                    } else if (com.bytedance.msdk.cw.tl.cw.j(jVarJ2)) {
                        this.r = com.bytedance.msdk.cw.cw.xt.j.r.j(jVarJ2.j(), this.j, this);
                    } else {
                        com.bytedance.msdk.up.m.j("", (com.bytedance.msdk.xt.cw) null, (com.bytedance.msdk.api.j.xt) null, (oq) null, new com.bytedance.msdk.api.j(49013, "创建自定义广告对象 check className false className is " + jVarJ2.j()));
                    }
                }
            }
        }
        com.bytedance.msdk.cw.j.j jVar = this.r;
        if (jVar != null) {
            String strJ = jVar.j(this.j.jy());
            if (!TextUtils.isEmpty(strJ) && (xtVar = this.j) != null && !TextUtils.isEmpty(xtVar.vl()) && !this.j.oq()) {
                com.bytedance.msdk.core.up.j.j.j().r(this.j.vl(), strJ);
            }
            j(this.j, this.xt, null, strJ);
            com.bytedance.msdk.cw.j.j jVar2 = this.r;
            Context context2 = this.xt.getContext();
            com.bytedance.msdk.cw.m.xt.xt xtVar4 = this.j;
            com.bytedance.msdk.api.j.xt xtVar5 = this.cw;
            jVar2.j(context2, xtVar4, xtVar5, com.bytedance.msdk.cw.tl.cw.j(xtVar4, xtVar5, this.xt.p()));
            if (this.j.oq()) {
                return;
            }
            com.bytedance.msdk.core.up.j.j.j().j(this.j.xt(), this.j.vl(), this.j.tl(), this.j.cw());
            return;
        }
        com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "**********【重要】" + this.j.jy() + "创建失败，请检查adapter是否接入 **********");
        com.bytedance.msdk.up.m.j(this.j.tl(), this.cw, this.j.ae(), this.j.m());
        j(this.j, this.xt, new com.bytedance.msdk.api.j("create adn loader fail"), "");
        j(new com.bytedance.msdk.api.j("create adn loader fail"));
    }

    @Override // com.bytedance.msdk.cw.j.xt
    public void j(com.bytedance.msdk.api.j jVar) {
        j(jVar, true);
    }

    private void j(com.bytedance.msdk.api.j jVar, boolean z) {
        long jCurrentTimeMillis;
        String strXt;
        this.m = System.currentTimeMillis() - this.ae;
        com.bytedance.msdk.cw.m.xt.xt xtVar = this.j;
        if (xtVar != null && xtVar.tl() != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (mi.j(this.j.tl())) {
                strXt = mi.xt();
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            } else {
                jCurrentTimeMillis = -1;
                strXt = null;
            }
            if (!this.j.v() && z) {
                com.bytedance.msdk.up.m.j(jVar, this.cw, this.j.tl(), this.j.cw(), this.j.ae(), this.j.m(), j(this.j.jy()), this.m, (String) null, (String) null, strXt, jCurrentTimeMillis);
            } else {
                com.bytedance.msdk.up.m.j(jVar, this.cw, this.j.tl(), this.j.cw(), this.j.ae(), this.j.m(), j(this.j.jy()), this.m);
            }
            oq oqVarTl = this.j.tl();
            if (jVar != null) {
                if (this.cw != null) {
                    if (com.bytedance.msdk.xt.xt.xt) {
                        StringBuilder sb = new StringBuilder();
                        com.bytedance.msdk.api.j.xt xtVar2 = this.cw;
                        sb.append(com.bytedance.msdk.j.up.up.j(xtVar2 != null ? xtVar2.v() : "", "fill_fail"));
                        sb.append("AdNetWorkName[");
                        sb.append(oqVarTl.az());
                        sb.append("] AdUnitId[");
                        sb.append(oqVarTl.w());
                        sb.append("] AdType[");
                        sb.append(com.bytedance.msdk.xt.j.j(this.cw.f(), oqVarTl.m(), oqVarTl));
                        sb.append("] 请求失败 (loadSort=");
                        sb.append(oqVarTl.x());
                        sb.append(",showSort=");
                        sb.append(oqVarTl.ch());
                        sb.append("),error=");
                        sb.append(jVar.cw);
                        sb.append(",msg=");
                        sb.append(jVar.r);
                        com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, sb.toString());
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        com.bytedance.msdk.api.j.xt xtVar3 = this.cw;
                        sb2.append(com.bytedance.msdk.j.up.up.j(xtVar3 != null ? xtVar3.v() : "", "fill_fail"));
                        sb2.append("AdNetWorkName[");
                        sb2.append(oqVarTl.az());
                        sb2.append("] AdType[");
                        sb2.append(com.bytedance.msdk.xt.j.j(this.cw.f(), oqVarTl.m(), oqVarTl));
                        sb2.append("] 请求失败 error=");
                        sb2.append(jVar.cw);
                        sb2.append(",msg=");
                        sb2.append(jVar.r);
                        com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, sb2.toString());
                    }
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append(jVar.cw);
                String string = sb3.toString();
                String strJ = com.bytedance.msdk.j.j.j(this.j.tl().az(), jVar.r);
                ws wsVarJ = ws.j();
                com.bytedance.msdk.api.j.xt xtVar4 = this.cw;
                if (wsVarJ.j(xtVar4 == null ? null : xtVar4.v(), this.j.tl().i())) {
                    ws wsVarJ2 = ws.j();
                    com.bytedance.msdk.api.j.xt xtVar5 = this.cw;
                    wsVarJ2.j(xtVar5 != null ? xtVar5.v() : null, this.j.tl().az(), this.j.tl().w(), com.bytedance.msdk.j.j.j(this.j.tl().az(), string, strJ));
                } else {
                    com.bytedance.msdk.core.tl.cw.j().j(this.j.tl().az(), this.j.tl().w(), com.bytedance.msdk.j.j.j(this.j.tl().az(), string, strJ));
                }
            }
        }
        xt(jVar);
    }

    @Override // com.bytedance.msdk.cw.j.xt
    public void j(final List<com.bytedance.msdk.xt.cw> list, com.bytedance.msdk.api.j jVar) {
        if (list != null) {
            for (com.bytedance.msdk.xt.cw cwVar : list) {
                if (cwVar != null) {
                    cwVar.g(true);
                    com.bytedance.msdk.api.j.xt xtVar = this.cw;
                    com.bytedance.msdk.cw.m.xt.xt xtVar2 = this.j;
                    com.bytedance.msdk.cw.m.j.xt xtVar3 = this.xt;
                    g gVarWq = xtVar3 == null ? null : xtVar3.wq();
                    com.bytedance.msdk.cw.m.xt.xt xtVar4 = this.j;
                    com.bytedance.msdk.cw.tl.cw.j(cwVar, xtVar, xtVar2, gVarWq, xtVar4 != null ? j(xtVar4.jy()) : "");
                    j(cwVar);
                }
            }
        }
        if (jVar != null && jVar.j == 30010 && com.bytedance.msdk.j.j.j()) {
            com.bytedance.msdk.j.up.m.j(new Runnable() { // from class: com.bytedance.msdk.cw.cw.xt.cw.1
                @Override // java.lang.Runnable
                public void run() {
                    if (cw.this.j != null && cw.this.j.v()) {
                        com.bytedance.msdk.up.m.j(!p.xt(list) ? (com.bytedance.msdk.xt.cw) list.get(0) : null, cw.this.cw, cw.this.j.tl());
                    }
                    cw.this.j();
                }
            }, 1000L);
            return;
        }
        com.bytedance.msdk.cw.m.xt.xt xtVar5 = this.j;
        if (xtVar5 != null && xtVar5.v()) {
            com.bytedance.msdk.up.m.j(p.xt(list) ? null : list.get(0), this.cw, this.j.tl());
        }
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        com.bytedance.msdk.cw.m.xt.xt xtVar = this.j;
        if (xtVar != null) {
            xtVar.g();
        }
    }

    private void j(Runnable runnable) {
        com.bytedance.msdk.j.up.m.j(runnable);
    }

    @Override // com.bytedance.msdk.cw.j.xt
    public void j(com.bytedance.msdk.xt.cw cwVar, String str) {
        if (cwVar == null || cwVar.om() != 5) {
            return;
        }
        com.bytedance.msdk.up.m.j(cwVar, this.cw, str);
    }

    @Override // com.bytedance.msdk.cw.cw.xt.j
    public void j(j.InterfaceC0243j interfaceC0243j) {
        if (interfaceC0243j == null) {
            return;
        }
        this.ae = System.currentTimeMillis();
        this.j = interfaceC0243j.j();
        com.bytedance.msdk.cw.m.j.xt xtVarXt = interfaceC0243j.xt();
        this.xt = xtVarXt;
        this.cw = xtVarXt.mi();
        if (this.xt.getContext() == null) {
            com.bytedance.msdk.api.j jVar = new com.bytedance.msdk.api.j("request adn context is null");
            j(this.j, this.xt, jVar, "");
            j(jVar);
        } else {
            if (this.j != null) {
                xt();
                return;
            }
            com.bytedance.msdk.api.j jVar2 = new com.bytedance.msdk.api.j("request adn waterfall request is null");
            j(this.j, this.xt, jVar2, "");
            j(jVar2);
        }
    }

    private void j(com.bytedance.msdk.cw.m.xt.xt xtVar, com.bytedance.msdk.cw.m.j.xt xtVar2, com.bytedance.msdk.api.j jVar, String str) {
        if (xtVar == null || xtVar2 == null || xtVar.tl() == null) {
            return;
        }
        oq oqVarTl = xtVar.tl();
        String strJ = TextUtils.isEmpty(str) ? com.bytedance.msdk.core.up.j.j.j().j(oqVarTl.w()) : str;
        if (!oqVarTl.h()) {
            com.bytedance.msdk.up.m.j(oqVarTl, this.cw, strJ, xtVar.up(), xtVar.ae() == 4 ? 3 : 0, xtVar.cw(), xtVar.ae(), xtVar.m(), jVar, xtVar.r(), xtVar2.wq().up, false);
        } else if (oqVarTl.l() != null) {
            com.bytedance.msdk.up.m.j(oqVarTl, this.cw, strJ);
        }
    }

    private void j(com.bytedance.msdk.xt.cw cwVar) {
        com.bytedance.msdk.cw.m.xt.xt xtVar;
        if (this.xt == null || this.cw == null || (xtVar = this.j) == null || xtVar.tl() == null) {
            return;
        }
        oq oqVarTl = this.j.tl();
        if (!this.j.v() && cwVar != null) {
            com.bytedance.msdk.up.m.j(this.cw, cwVar, this.j.tl());
        }
        if (com.bytedance.msdk.xt.xt.xt) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.cw.v(), "fill") + "AdNetWorkName[" + oqVarTl.az() + "] AdUnitId[" + oqVarTl.w() + "] AdType[" + com.bytedance.msdk.xt.j.j(this.cw.f(), oqVarTl.m(), oqVarTl) + "] 视频缓存成功 (loadSort=" + oqVarTl.x() + ",showSort=" + oqVarTl.ch() + ")");
            return;
        }
        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.cw.v(), "fill") + "AdNetWorkName[" + oqVarTl.az() + "] AdType[" + com.bytedance.msdk.xt.j.j(this.cw.f(), oqVarTl.m(), oqVarTl) + "] 视频缓存成功 ");
    }

    private void j(int i, com.bytedance.msdk.xt.cw cwVar, int i2, String str, long j) {
        com.bytedance.msdk.cw.m.xt.xt xtVar;
        if (this.xt == null || this.cw == null || (xtVar = this.j) == null || xtVar.tl() == null) {
            return;
        }
        oq oqVarTl = this.j.tl();
        String str2 = i == 20000 ? "load success" : "请求成功，但无广告可用";
        boolean z = this.xt.wq().m;
        if (!this.j.v() && cwVar != null) {
            com.bytedance.msdk.up.m.j(cwVar, i, str2, this.m, this.cw, this.j.cw(), i2, z ? 1 : 0, str, j, this.up != -1 ? SystemClock.elapsedRealtime() - this.up : -1L);
        }
        if (com.bytedance.msdk.xt.xt.xt) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.cw.v(), "fill") + "AdNetWorkName[" + oqVarTl.az() + "] AdUnitId[" + oqVarTl.w() + "] AdType[" + com.bytedance.msdk.xt.j.j(this.cw.f(), oqVarTl.m(), oqVarTl) + "] 请求成功 (loadSort=" + oqVarTl.x() + ",showSort=" + oqVarTl.ch() + ")");
            return;
        }
        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.cw.v(), "fill") + "AdNetWorkName[" + oqVarTl.az() + "] AdType[" + com.bytedance.msdk.xt.j.j(this.cw.f(), oqVarTl.m(), oqVarTl) + "] 请求成功");
    }

    private String j(String str) {
        com.bytedance.msdk.j.j.r rVarJ = com.bytedance.msdk.m.xt.xt.j().j(str);
        if (rVarJ != null) {
            return rVarJ.xt();
        }
        return null;
    }
}
