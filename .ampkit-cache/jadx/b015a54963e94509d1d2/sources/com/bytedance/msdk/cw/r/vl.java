package com.bytedance.msdk.cw.r;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.msdk.core.admanager.reward.j;
import com.bytedance.msdk.cw.r.oq;
import com.bytedance.msdk.tl.av;
import com.bytedance.msdk.tl.mi;
import com.bytedance.msdk.tl.ws;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class vl extends oq implements com.bytedance.msdk.j.xt.r {
    private com.bytedance.msdk.api.r.j.tl.j av;
    private final com.bytedance.msdk.j.xt.xt ch;
    private com.bytedance.msdk.core.admanager.reward.j f;
    com.bytedance.msdk.api.r.j.tl.j j;
    private com.bytedance.msdk.api.r.j.tl.j kt;
    private com.bytedance.msdk.core.admanager.reward.j tj;
    private com.bytedance.msdk.core.admanager.reward.rewardagain.cw v;
    private boolean x;
    private com.bytedance.msdk.api.r.j.tl.xt xt;

    /* JADX INFO: renamed from: com.bytedance.msdk.cw.r.vl$6, reason: invalid class name */
    class AnonymousClass6 implements com.bytedance.msdk.j.xt.xt {
        private volatile boolean xt = false;
        private volatile boolean cw = false;
        private final Handler r = new Handler(Looper.getMainLooper());

        AnonymousClass6() {
        }

        private void tl() {
            this.r.postDelayed(new Runnable() { // from class: com.bytedance.msdk.cw.r.vl.6.2
                @Override // java.lang.Runnable
                public void run() {
                    if (AnonymousClass6.this.cw || AnonymousClass6.this.xt) {
                        AnonymousClass6.this.ae();
                        return;
                    }
                    vl.this.j(new com.bytedance.msdk.api.cw.j() { // from class: com.bytedance.msdk.cw.r.vl.6.2.1
                        @Override // com.bytedance.msdk.api.cw.j
                        @Nullable
                        public String cw() {
                            com.bytedance.msdk.api.j.xt xtVar = vl.this.m;
                            return xtVar != null ? xtVar.p() : "";
                        }

                        @Override // com.bytedance.msdk.api.cw.j
                        public boolean j() {
                            return true;
                        }

                        @Override // com.bytedance.msdk.api.cw.j
                        @Nullable
                        public Map<String, Object> r() {
                            return new HashMap();
                        }

                        @Override // com.bytedance.msdk.api.cw.j
                        public float xt() {
                            if (vl.this.m != null) {
                                return r0.h();
                            }
                            return 0.0f;
                        }
                    });
                    AnonymousClass6.this.ae();
                }
            }, com.bytedance.msdk.ae.j.j.j().m());
        }

        public void ae() {
            this.r.removeCallbacksAndMessages(null);
        }

        @Override // com.bytedance.msdk.api.r.j.r.j
        public void cw() {
            ae();
            this.cw = true;
            if (!av.j()) {
                vl.this.s();
                if (vl.this.f() || vl.this.av == null) {
                    return;
                }
                vl.this.av.cw();
                return;
            }
            com.bytedance.msdk.xt.cw cwVar = vl.this.r;
            if (cwVar != null && MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                if (!av.cw()) {
                    String strJ = mi.j();
                    vl vlVar = vl.this;
                    com.bytedance.msdk.up.m.j(vlVar.r, vlVar.m, 2, 1, 0, strJ);
                    return;
                }
                vl vlVar2 = vl.this;
                com.bytedance.msdk.up.m.j(vlVar2.r, vlVar2.m, 2, 0, 0, (String) null);
            }
            if (vl.this.ch()) {
                return;
            }
            vl.this.s();
            if (vl.this.f() || vl.this.av == null) {
                return;
            }
            vl.this.av.cw();
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0059  */
        @Override // com.bytedance.msdk.api.r.j.r.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void g_() {
            String strJ;
            String str;
            long jCurrentTimeMillis;
            com.bytedance.msdk.xt.cw cwVar;
            tl();
            if (!av.j() || (cwVar = vl.this.r) == null || !MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                strJ = null;
            } else {
                if (!av.cw()) {
                    vl.this.j(true);
                    com.bytedance.msdk.api.j jVar = new com.bytedance.msdk.api.j(40063, com.bytedance.msdk.api.j.j(40063));
                    String strJ2 = mi.j();
                    vl vlVar = vl.this;
                    com.bytedance.msdk.up.m.j(vlVar.r, vlVar.m, jVar, 1, 0, (String) null, 0L, strJ2);
                    vl.this.r(jVar);
                    return;
                }
                if (av.ae()) {
                    strJ = mi.j();
                }
            }
            if (vl.this.av != null) {
                vl.this.av.i_();
            }
            if (vl.this.tj.j()) {
                vl.this.tj.j(new j.xt() { // from class: com.bytedance.msdk.cw.r.vl.6.1
                    @Override // com.bytedance.msdk.core.admanager.reward.j.xt
                    public void j(final com.bytedance.msdk.api.cw.j jVar2) {
                        com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.cw.r.vl.6.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (vl.this.av != null) {
                                    vl.this.av.j(jVar2);
                                    vl.this.j(jVar2, 0);
                                }
                            }
                        });
                    }
                });
                com.bytedance.msdk.core.admanager.reward.j jVar2 = vl.this.tj;
                vl vlVar2 = vl.this;
                jVar2.j(vlVar2.m, vlVar2.r);
            }
            com.bytedance.msdk.core.tl.jy.j().ae(vl.this.up);
            if (vl.this.r != null) {
                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(vl.this.up, "show_listen") + "adSlotId：" + vl.this.r.qa() + "，广告类型：" + com.bytedance.msdk.xt.j.j(vl.this.r.pz()));
                com.bytedance.msdk.core.tl.qv qvVarJ = com.bytedance.msdk.core.tl.qv.j();
                vl vlVar3 = vl.this;
                qvVarJ.xt(vlVar3.up, vlVar3.r.qa());
            }
            vl vlVar4 = vl.this;
            vlVar4.j(vlVar4.cw);
            vl vlVar5 = vl.this;
            vlVar5.cw(vlVar5.r);
            com.bytedance.msdk.xt.cw cwVar2 = vl.this.r;
            if (cwVar2 != null) {
                String strZz = cwVar2.zz();
                vl vlVar6 = vl.this;
                com.bytedance.msdk.core.cw.cw.j(strZz, vlVar6.up, vlVar6.r.qa());
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (mi.j(vl.this.r)) {
                String strXt = mi.xt();
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                str = strXt;
            } else {
                str = null;
                jCurrentTimeMillis = -1;
            }
            vl vlVar7 = vl.this;
            com.bytedance.msdk.up.m.j(vlVar7.r, vlVar7.m, 0, str, jCurrentTimeMillis, strJ, false);
            com.bytedance.msdk.core.xt.j.ae(vl.this.up);
            com.bytedance.msdk.core.xt.j.cw(vl.this.up);
            com.bytedance.msdk.core.g.r.j(1, vl.this.m.v(), vl.this.r.om(), vl.this.r.t());
            vl vlVar8 = vl.this;
            com.bytedance.msdk.core.ae.cw.j(vlVar8.up, vlVar8.r);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
        @Override // com.bytedance.msdk.api.r.j.r.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void h_() {
            String str;
            String str2;
            long jCurrentTimeMillis;
            String strJ;
            if (av.j()) {
                com.bytedance.msdk.xt.cw cwVar = vl.this.r;
                if (cwVar == null || !MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                    strJ = null;
                    if (!vl.this.ch() && vl.this.av != null) {
                        vl.this.av.j_();
                    }
                    str = strJ;
                } else if (!av.cw()) {
                    String strJ2 = mi.j();
                    vl vlVar = vl.this;
                    com.bytedance.msdk.up.m.j(vlVar.r, vlVar.m, 5, 1, 0, strJ2);
                    return;
                } else {
                    if (av.tl()) {
                        strJ = mi.j();
                    }
                    if (!vl.this.ch()) {
                        vl.this.av.j_();
                    }
                    str = strJ;
                }
            } else {
                if (vl.this.av != null) {
                    vl.this.av.j_();
                }
                str = null;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (mi.j(vl.this.r)) {
                String strXt = mi.xt();
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                str2 = strXt;
            } else {
                str2 = null;
                jCurrentTimeMillis = -1;
            }
            com.bytedance.msdk.core.xt.j.up(vl.this.up);
            vl vlVar2 = vl.this;
            com.bytedance.msdk.xt.cw cwVar2 = vlVar2.r;
            com.bytedance.msdk.up.m.xt(cwVar2, vlVar2.m, 0, str2, jCurrentTimeMillis, str, cwVar2.gq());
        }

        @Override // com.bytedance.msdk.api.r.j.r.j
        public void j(@NonNull com.bytedance.msdk.api.cw.j jVar) {
        }

        @Override // com.bytedance.msdk.api.r.j.r.j
        public void m() {
            ae();
            this.xt = true;
            if (!av.j()) {
                vl.this.s();
                if (vl.this.tj.j()) {
                    vl.this.tj.xt();
                }
                if (vl.this.av != null) {
                    vl.this.av.m();
                    return;
                }
                return;
            }
            com.bytedance.msdk.xt.cw cwVar = vl.this.r;
            if (cwVar != null && MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                if (!av.cw()) {
                    String strJ = mi.j();
                    vl vlVar = vl.this;
                    com.bytedance.msdk.up.m.j(vlVar.r, vlVar.m, 3, 1, 0, strJ);
                    return;
                }
                vl vlVar2 = vl.this;
                com.bytedance.msdk.up.m.j(vlVar2.r, vlVar2.m, 3, 0, 0, (String) null);
            }
            if (vl.this.ch()) {
                return;
            }
            vl.this.s();
            if (vl.this.tj.j()) {
                vl.this.tj.xt();
            }
            if (vl.this.av != null) {
                vl.this.av.m();
            }
        }

        @Override // com.bytedance.msdk.api.r.j.r.j
        public void r() {
            if (!av.j()) {
                vl.this.s();
                if (vl.this.tj.j()) {
                    vl.this.tj.up();
                }
                if (vl.this.av != null) {
                    vl.this.av.r();
                    return;
                }
                return;
            }
            com.bytedance.msdk.xt.cw cwVar = vl.this.r;
            if (cwVar != null && MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                if (!av.cw()) {
                    String strJ = mi.j();
                    vl vlVar = vl.this;
                    com.bytedance.msdk.up.m.j(vlVar.r, vlVar.m, 1, 1, 0, strJ);
                    return;
                }
                vl vlVar2 = vl.this;
                com.bytedance.msdk.up.m.j(vlVar2.r, vlVar2.m, 1, 0, 0, (String) null);
            }
            if (vl.this.ch()) {
                return;
            }
            vl.this.s();
            if (vl.this.tj.j()) {
                vl.this.tj.up();
            }
            if (vl.this.av != null) {
                vl.this.av.r();
            }
        }

        @Override // com.bytedance.msdk.api.r.j.r.j
        public void up() {
            vl.this.up();
        }

        @Override // com.bytedance.msdk.api.r.j.r.j
        public void j(@NonNull com.bytedance.msdk.api.j jVar) {
            String strXt;
            long jCurrentTimeMillis;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (mi.j(vl.this.r)) {
                strXt = mi.xt();
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            } else {
                strXt = null;
                jCurrentTimeMillis = -1;
            }
            vl vlVar = vl.this;
            com.bytedance.msdk.up.m.j(vlVar.r, vlVar.m, jVar, 1, 0, strXt, jCurrentTimeMillis);
            vl.this.r(jVar);
        }
    }

    public vl(Context context) {
        super(context);
        this.j = new AnonymousClass2();
        this.ch = new AnonymousClass6();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        com.bytedance.msdk.api.j.xt xtVar = this.m;
        if (xtVar == null || xtVar.tl() == 1) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==--ra: 激励再得，一次链路只展示一次激励再得: " + this.up);
            return false;
        }
        com.bytedance.msdk.core.admanager.reward.rewardagain.j jVarG = com.bytedance.msdk.core.admanager.reward.rewardagain.cw.g(this.up);
        if (jVarG == null) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==--ra: 激励再得开关未开启: " + this.up);
            return false;
        }
        if (this.x) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "--==--ra: 激励再得，adn已经触发了再看一个: " + this.up);
            return false;
        }
        com.bytedance.msdk.core.admanager.reward.rewardagain.cw cwVar = this.v;
        if (cwVar != null) {
            int iJ = cwVar.j(this.m, jVarG, this.r);
            com.bytedance.msdk.up.m.j(this.m, iJ, com.bytedance.msdk.core.up.xt.r.j().cw(this.up, this.m.up()) ? this.w ? 4 : 2 : 1);
            if (iJ == 0) {
                this.v.j(jVarG, this.r);
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.msdk.cw.r.xt, com.bytedance.msdk.cw.xt.j.j
    public void ae() {
        com.bytedance.msdk.api.r.j.tl.xt xtVar = this.xt;
        if (xtVar != null) {
            xtVar.j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    @Override // com.bytedance.msdk.api.r.j.tl.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void i_() {
        String strJ;
        String str;
        long jCurrentTimeMillis;
        com.bytedance.msdk.xt.cw cwVar;
        if (!av.j() || (cwVar = this.r) == null || !MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
            strJ = null;
        } else {
            if (!av.xt()) {
                j(true);
                com.bytedance.msdk.api.j jVar = new com.bytedance.msdk.api.j(40063, com.bytedance.msdk.api.j.j(40063));
                com.bytedance.msdk.up.m.j(this.r, this.m, jVar, 1, 0, (String) null, 0L, mi.j());
                r(jVar);
                return;
            }
            if (av.r()) {
                strJ = mi.j();
            }
        }
        com.bytedance.msdk.api.r.j.tl.j jVar2 = this.av;
        if (jVar2 != null) {
            jVar2.i_();
        }
        if (this.tj.j()) {
            this.tj.j(new j.xt() { // from class: com.bytedance.msdk.cw.r.vl.7
                @Override // com.bytedance.msdk.core.admanager.reward.j.xt
                public void j(final com.bytedance.msdk.api.cw.j jVar3) {
                    com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.cw.r.vl.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (vl.this.av != null) {
                                vl.this.av.j(jVar3);
                                vl.this.j(jVar3, 0);
                            }
                        }
                    });
                }
            });
            this.tj.j(this.m, this.r);
        }
        com.bytedance.msdk.core.tl.jy.j().ae(this.up);
        if (this.r != null) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(this.up, "show_listen") + "adSlotId：" + this.r.qa() + "，广告类型：" + com.bytedance.msdk.xt.j.j(this.r.pz()));
            com.bytedance.msdk.core.tl.qv.j().xt(this.up, this.r.qa());
        }
        j(this.cw);
        cw(this.r);
        com.bytedance.msdk.xt.cw cwVar2 = this.r;
        if (cwVar2 != null) {
            com.bytedance.msdk.core.cw.cw.j(cwVar2.zz(), this.up, this.r.qa());
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (mi.j(this.r)) {
            String strXt = mi.xt();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            str = strXt;
        } else {
            str = null;
            jCurrentTimeMillis = -1;
        }
        com.bytedance.msdk.up.m.j(this.r, this.m, 0, str, jCurrentTimeMillis, strJ, false);
        com.bytedance.msdk.core.xt.j.ae(this.m.v());
        com.bytedance.msdk.core.xt.j.cw(this.m.v());
        com.bytedance.msdk.core.g.r.j(1, this.m.v(), this.r.om(), this.r.t());
        com.bytedance.msdk.core.ae.cw.j(this.up, this.r);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    @Override // com.bytedance.msdk.api.r.j.tl.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j_() {
        String str;
        String str2;
        long jCurrentTimeMillis;
        String strJ;
        com.bytedance.msdk.api.r.j.tl.j jVar;
        com.bytedance.msdk.core.xt.j.up(this.m.v());
        if (av.j()) {
            com.bytedance.msdk.xt.cw cwVar = this.r;
            if (cwVar == null || !MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                strJ = null;
                if (!ch() && (jVar = this.av) != null) {
                    jVar.j_();
                }
                str = strJ;
            } else {
                if (!av.xt()) {
                    com.bytedance.msdk.up.m.j(this.r, this.m, 5, 1, 0, mi.j());
                    return;
                }
                if (av.up()) {
                    strJ = mi.j();
                }
                if (!ch()) {
                    jVar.j_();
                }
                str = strJ;
            }
        } else {
            com.bytedance.msdk.api.r.j.tl.j jVar2 = this.av;
            if (jVar2 != null) {
                jVar2.j_();
            }
            str = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (mi.j(this.r)) {
            String strXt = mi.xt();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            str2 = strXt;
        } else {
            str2 = null;
            jCurrentTimeMillis = -1;
        }
        com.bytedance.msdk.xt.cw cwVar2 = this.r;
        com.bytedance.msdk.up.m.xt(cwVar2, this.m, 0, str2, jCurrentTimeMillis, str, cwVar2.gq());
    }

    @Override // com.bytedance.msdk.api.r.j.tl.j
    public void m() {
        if (!av.j()) {
            s();
            if (this.tj.j()) {
                this.tj.xt();
            }
            com.bytedance.msdk.api.r.j.tl.j jVar = this.av;
            if (jVar != null) {
                jVar.m();
                return;
            }
            return;
        }
        com.bytedance.msdk.xt.cw cwVar = this.r;
        if (cwVar != null && MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
            if (!av.xt()) {
                com.bytedance.msdk.up.m.j(this.r, this.m, 3, 1, 0, mi.j());
                return;
            }
            com.bytedance.msdk.up.m.j(this.r, this.m, 3, 0, 0, (String) null);
        }
        if (ch()) {
            return;
        }
        s();
        if (this.tj.j()) {
            this.tj.xt();
        }
        com.bytedance.msdk.api.r.j.tl.j jVar2 = this.av;
        if (jVar2 != null) {
            jVar2.m();
        }
    }

    @Override // com.bytedance.msdk.cw.r.xt, com.bytedance.msdk.cw.xt.j.j
    public void tl() {
        com.bytedance.msdk.api.r.j.tl.xt xtVar = this.xt;
        if (xtVar != null) {
            xtVar.xt();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw(final com.bytedance.msdk.api.j jVar) {
        com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.cw.r.vl.3
            @Override // java.lang.Runnable
            public void run() {
                if (vl.this.kt != null) {
                    vl.this.kt.j(jVar);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(final com.bytedance.msdk.api.j jVar) {
        com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.cw.r.vl.5
            @Override // java.lang.Runnable
            public void run() {
                if (vl.this.av != null) {
                    vl.this.av.j(jVar);
                }
            }
        });
    }

    @Override // com.bytedance.msdk.api.r.j.tl.j
    public void up() {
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
        com.bytedance.msdk.up.m.j(this.r, this.m, (com.bytedance.msdk.api.j) null, 2, 0, strXt, jCurrentTimeMillis);
        com.bytedance.msdk.api.r.j.tl.j jVar = this.av;
        if (jVar != null) {
            jVar.up();
        }
    }

    @Override // com.bytedance.msdk.api.r.j.tl.j
    public void cw() {
        com.bytedance.msdk.api.r.j.tl.j jVar;
        com.bytedance.msdk.api.r.j.tl.j jVar2;
        if (av.j()) {
            com.bytedance.msdk.xt.cw cwVar = this.r;
            if (cwVar != null && MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                if (!av.xt()) {
                    com.bytedance.msdk.up.m.j(this.r, this.m, 2, 1, 0, mi.j());
                    return;
                }
                com.bytedance.msdk.up.m.j(this.r, this.m, 2, 0, 0, (String) null);
            }
            if (ch()) {
                return;
            }
            s();
            if (f() || (jVar2 = this.av) == null) {
                return;
            }
            jVar2.cw();
            return;
        }
        s();
        if (f() || (jVar = this.av) == null) {
            return;
        }
        jVar.cw();
    }

    @Override // com.bytedance.msdk.api.r.j.tl.j
    public void r() {
        if (av.j()) {
            com.bytedance.msdk.xt.cw cwVar = this.r;
            if (cwVar != null && MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                if (!av.xt()) {
                    com.bytedance.msdk.up.m.j(this.r, this.m, 1, 1, 0, mi.j());
                    return;
                }
                com.bytedance.msdk.up.m.j(this.r, this.m, 1, 0, 0, (String) null);
            }
            if (ch()) {
                return;
            }
            s();
            if (this.tj.j()) {
                this.tj.up();
            }
            com.bytedance.msdk.api.r.j.tl.j jVar = this.av;
            if (jVar != null) {
                jVar.r();
                return;
            }
            return;
        }
        s();
        if (this.tj.j()) {
            this.tj.up();
        }
        com.bytedance.msdk.api.r.j.tl.j jVar2 = this.av;
        if (jVar2 != null) {
            jVar2.r();
        }
    }

    @Override // com.bytedance.msdk.cw.r.xt, com.bytedance.msdk.cw.xt.j.j
    public void xt(@NonNull com.bytedance.msdk.api.j jVar) {
        com.bytedance.msdk.api.r.j.tl.xt xtVar = this.xt;
        if (xtVar != null) {
            xtVar.j(jVar);
        }
    }

    public void j(com.bytedance.msdk.api.j.xt xtVar, @NonNull com.bytedance.msdk.api.r.j.tl.xt xtVar2) {
        j(xtVar);
        this.tj = new com.bytedance.msdk.core.admanager.reward.j(this.up);
        this.f = new com.bytedance.msdk.core.admanager.reward.j(this.up);
        this.xt = xtVar2;
        this.g = this;
        this.mi = this.j;
        if (com.bytedance.msdk.core.admanager.reward.rewardagain.cw.g(this.up) != null) {
            this.v = new com.bytedance.msdk.core.admanager.reward.rewardagain.cw(this.tl.get(), this.m, this.av, this.kt);
        }
        g();
    }

    public void xt(com.bytedance.msdk.api.r.j.tl.j jVar) {
        this.kt = jVar;
        com.bytedance.msdk.core.admanager.reward.rewardagain.cw cwVar = this.v;
        if (cwVar != null) {
            cwVar.xt(jVar);
        }
    }

    /* JADX INFO: renamed from: com.bytedance.msdk.cw.r.vl$2, reason: invalid class name */
    class AnonymousClass2 implements com.bytedance.msdk.api.r.j.tl.j {
        AnonymousClass2() {
        }

        @Override // com.bytedance.msdk.api.r.j.tl.j
        public void cw() {
            if (!av.j()) {
                if (vl.this.kt != null) {
                    vl.this.kt.cw();
                    return;
                }
                return;
            }
            com.bytedance.msdk.xt.cw cwVar = vl.this.r;
            if (cwVar != null && MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                if (!av.xt()) {
                    String strJ = mi.j();
                    vl vlVar = vl.this;
                    com.bytedance.msdk.up.m.j(vlVar.r, vlVar.m, 2, 1, 1, strJ);
                    return;
                }
                vl vlVar2 = vl.this;
                com.bytedance.msdk.up.m.j(vlVar2.r, vlVar2.m, 2, 0, 1, (String) null);
            }
            if (vl.this.ch() || vl.this.kt == null) {
                return;
            }
            vl.this.kt.cw();
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
        @Override // com.bytedance.msdk.api.r.j.tl.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void i_() {
            String strJ;
            long jCurrentTimeMillis;
            String strXt;
            com.bytedance.msdk.xt.cw cwVar;
            vl.this.x = true;
            if (!av.j() || (cwVar = vl.this.r) == null || !MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                strJ = null;
            } else {
                if (!av.xt()) {
                    vl.this.j(true);
                    com.bytedance.msdk.api.j jVar = new com.bytedance.msdk.api.j(40063, com.bytedance.msdk.api.j.j(40063));
                    String strJ2 = mi.j();
                    vl vlVar = vl.this;
                    com.bytedance.msdk.up.m.j(vlVar.r, vlVar.m, jVar, 1, 1, (String) null, 0L, strJ2);
                    vl.this.cw(jVar);
                    return;
                }
                if (av.r()) {
                    strJ = mi.j();
                }
            }
            if (vl.this.kt != null) {
                vl.this.kt.i_();
            }
            if (vl.this.f.j()) {
                vl.this.f.j(new j.xt() { // from class: com.bytedance.msdk.cw.r.vl.2.1
                    @Override // com.bytedance.msdk.core.admanager.reward.j.xt
                    public void j(final com.bytedance.msdk.api.cw.j jVar2) {
                        com.bytedance.msdk.j.up.m.cw(new Runnable() { // from class: com.bytedance.msdk.cw.r.vl.2.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (vl.this.kt != null) {
                                    vl.this.kt.j(jVar2);
                                    vl.this.j(jVar2, 1);
                                }
                            }
                        });
                    }
                });
                com.bytedance.msdk.core.admanager.reward.j jVar2 = vl.this.f;
                vl vlVar2 = vl.this;
                jVar2.j(vlVar2.m, vlVar2.r);
            }
            com.bytedance.msdk.core.tl.jy.j().ae(vl.this.up);
            if (vl.this.r != null) {
                com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, com.bytedance.msdk.j.up.up.j(vl.this.up, "show_listen") + "adSlotId：" + vl.this.r.qa() + "，广告类型：" + com.bytedance.msdk.xt.j.j(vl.this.r.pz()));
                com.bytedance.msdk.core.tl.qv qvVarJ = com.bytedance.msdk.core.tl.qv.j();
                vl vlVar3 = vl.this;
                qvVarJ.xt(vlVar3.up, vlVar3.r.qa());
            }
            com.bytedance.msdk.xt.cw cwVar2 = vl.this.r;
            if (cwVar2 != null) {
                String strZz = cwVar2.zz();
                vl vlVar4 = vl.this;
                com.bytedance.msdk.core.cw.cw.j(strZz, vlVar4.up, vlVar4.r.qa());
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (mi.j(vl.this.r)) {
                strXt = mi.xt();
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            } else {
                jCurrentTimeMillis = -1;
                strXt = null;
            }
            vl vlVar5 = vl.this;
            com.bytedance.msdk.up.m.j(vlVar5.r, vlVar5.m, 1, strXt, jCurrentTimeMillis, strJ, false);
        }

        @Override // com.bytedance.msdk.api.r.j.tl.j
        public void j(@NonNull com.bytedance.msdk.api.j jVar) {
            String strXt;
            long jCurrentTimeMillis;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (mi.j(vl.this.r)) {
                strXt = mi.xt();
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            } else {
                strXt = null;
                jCurrentTimeMillis = -1;
            }
            vl vlVar = vl.this;
            com.bytedance.msdk.up.m.j(vlVar.r, vlVar.m, jVar, 1, 1, strXt, jCurrentTimeMillis);
            vl.this.cw(jVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
        @Override // com.bytedance.msdk.api.r.j.tl.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void j_() {
            String str;
            String str2;
            long jCurrentTimeMillis;
            String strJ;
            if (av.j()) {
                com.bytedance.msdk.xt.cw cwVar = vl.this.r;
                if (cwVar == null || !MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                    strJ = null;
                    if (!vl.this.ch() && vl.this.kt != null) {
                        vl.this.kt.j_();
                    }
                    str = strJ;
                } else if (!av.xt()) {
                    String strJ2 = mi.j();
                    vl vlVar = vl.this;
                    com.bytedance.msdk.up.m.j(vlVar.r, vlVar.m, 5, 1, 1, strJ2);
                    return;
                } else {
                    if (av.up()) {
                        strJ = mi.j();
                    }
                    if (!vl.this.ch()) {
                        vl.this.kt.j_();
                    }
                    str = strJ;
                }
            } else {
                if (vl.this.kt != null) {
                    vl.this.kt.j_();
                }
                str = null;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (mi.j(vl.this.r)) {
                String strXt = mi.xt();
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                str2 = strXt;
            } else {
                str2 = null;
                jCurrentTimeMillis = -1;
            }
            vl vlVar2 = vl.this;
            com.bytedance.msdk.xt.cw cwVar2 = vlVar2.r;
            com.bytedance.msdk.up.m.xt(cwVar2, vlVar2.m, 1, str2, jCurrentTimeMillis, str, cwVar2.rn());
        }

        @Override // com.bytedance.msdk.api.r.j.tl.j
        public void m() {
            if (!av.j()) {
                if (vl.this.f.j()) {
                    vl.this.f.xt();
                }
                if (vl.this.kt != null) {
                    vl.this.kt.m();
                    return;
                }
                return;
            }
            com.bytedance.msdk.xt.cw cwVar = vl.this.r;
            if (cwVar != null && MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                if (!av.xt()) {
                    String strJ = mi.j();
                    vl vlVar = vl.this;
                    com.bytedance.msdk.up.m.j(vlVar.r, vlVar.m, 3, 1, 1, strJ);
                    return;
                }
                vl vlVar2 = vl.this;
                com.bytedance.msdk.up.m.j(vlVar2.r, vlVar2.m, 3, 0, 1, (String) null);
            }
            if (vl.this.ch()) {
                return;
            }
            if (vl.this.f.j()) {
                vl.this.f.xt();
            }
            if (vl.this.kt != null) {
                vl.this.kt.m();
            }
        }

        @Override // com.bytedance.msdk.api.r.j.tl.j
        public void r() {
            if (!av.j()) {
                if (vl.this.f.j()) {
                    vl.this.f.up();
                }
                if (vl.this.kt != null) {
                    vl.this.kt.r();
                    return;
                }
                return;
            }
            com.bytedance.msdk.xt.cw cwVar = vl.this.r;
            if (cwVar != null && MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                if (!av.xt()) {
                    String strJ = mi.j();
                    vl vlVar = vl.this;
                    com.bytedance.msdk.up.m.j(vlVar.r, vlVar.m, 1, 1, 1, strJ);
                    return;
                }
                vl vlVar2 = vl.this;
                com.bytedance.msdk.up.m.j(vlVar2.r, vlVar2.m, 1, 0, 1, (String) null);
            }
            if (vl.this.ch()) {
                return;
            }
            if (vl.this.f.j()) {
                vl.this.f.up();
            }
            if (vl.this.kt != null) {
                vl.this.kt.r();
            }
        }

        @Override // com.bytedance.msdk.api.r.j.tl.j
        public void up() {
            String strXt;
            long jCurrentTimeMillis;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (mi.j(vl.this.r)) {
                strXt = mi.xt();
                jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            } else {
                strXt = null;
                jCurrentTimeMillis = -1;
            }
            vl vlVar = vl.this;
            com.bytedance.msdk.up.m.j(vlVar.r, vlVar.m, (com.bytedance.msdk.api.j) null, 2, 1, strXt, jCurrentTimeMillis);
            if (vl.this.kt != null) {
                vl.this.kt.up();
            }
        }

        @Override // com.bytedance.msdk.api.r.j.tl.j
        public void j(@NonNull com.bytedance.msdk.api.cw.j jVar) {
            if (!av.j()) {
                if (vl.this.f.j()) {
                    vl.this.f.r();
                    return;
                } else {
                    if (vl.this.kt != null) {
                        com.bytedance.msdk.api.r.j.tl.j jVar2 = vl.this.kt;
                        vl vlVar = vl.this;
                        jVar2.j(vl.j(vlVar.m, jVar, vlVar.r));
                        vl.this.j((com.bytedance.msdk.api.cw.j) null, 1);
                        return;
                    }
                    return;
                }
            }
            com.bytedance.msdk.xt.cw cwVar = vl.this.r;
            if (cwVar != null && MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                if (!av.xt()) {
                    String strJ = mi.j();
                    vl vlVar2 = vl.this;
                    com.bytedance.msdk.up.m.j(vlVar2.r, vlVar2.m, 4, 1, 1, strJ);
                    return;
                } else {
                    String strJ2 = av.m() ? mi.j() : null;
                    vl vlVar3 = vl.this;
                    com.bytedance.msdk.up.m.j(vlVar3.r, vlVar3.m, 4, 0, 1, strJ2);
                }
            }
            if (vl.this.ch()) {
                return;
            }
            if (vl.this.f.j()) {
                vl.this.f.r();
            } else if (vl.this.kt != null) {
                com.bytedance.msdk.api.r.j.tl.j jVar3 = vl.this.kt;
                vl vlVar4 = vl.this;
                jVar3.j(vl.j(vlVar4.m, jVar, vlVar4.r));
                vl.this.j((com.bytedance.msdk.api.cw.j) null, 1);
            }
        }
    }

    @MainThread
    public void j(Activity activity, Object obj, String str) {
        com.bytedance.msdk.core.admanager.reward.rewardagain.cw cwVar = this.v;
        if (cwVar != null) {
            cwVar.j(activity, obj, str);
        }
        j(activity, obj, str, new oq.j() { // from class: com.bytedance.msdk.cw.r.vl.1
            @Override // com.bytedance.msdk.cw.r.oq.j
            public void j() {
                vl.this.r(new com.bytedance.msdk.api.j(40052, com.bytedance.msdk.api.j.j(40052)));
            }
        });
        if (this.av == null) {
            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "注意：未设置GMRewardedAdListener，将收不到广告播放/点击/关闭等回调信息");
        }
        j(this.r);
    }

    @MainThread
    public void j(Activity activity) {
        j(activity, (Object) null, (String) null);
    }

    @Override // com.bytedance.msdk.cw.r.oq
    public void j(com.bytedance.msdk.xt.cw cwVar, Activity activity, Object obj, String str) {
        if (cwVar != null) {
            if (cwVar.rh() != 6 && cwVar.rh() == 7) {
                this.g = this.ch;
            } else {
                this.g = this;
            }
        }
        super.j(cwVar, activity, obj, str);
    }

    public void j(com.bytedance.msdk.api.r.j.tl.j jVar) {
        this.av = jVar;
        com.bytedance.msdk.core.admanager.reward.rewardagain.cw cwVar = this.v;
        if (cwVar != null) {
            cwVar.j(jVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.msdk.api.cw.j jVar, int i) {
        String strXt;
        long jCurrentTimeMillis;
        String str;
        int i2;
        int iIntValue;
        Map<String, Object> mapR;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (mi.j(this.r)) {
            strXt = mi.xt();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
        } else {
            strXt = null;
            jCurrentTimeMillis = -1;
        }
        String str2 = strXt;
        long j = jCurrentTimeMillis;
        if (jVar == null || (mapR = jVar.r()) == null) {
            str = "";
            i2 = 0;
            iIntValue = 0;
        } else {
            Integer num = (Integer) mapR.get(MediationConstant.KEY_REASON);
            int iIntValue2 = num != null ? num.intValue() : 0;
            Integer num2 = (Integer) mapR.get("errorCode");
            iIntValue = num2 != null ? num2.intValue() : 0;
            str = (String) mapR.get(MediationConstant.KEY_ERROR_MSG);
            i2 = iIntValue2;
        }
        com.bytedance.msdk.up.m.j(this.r, this.m, i, str2, j, i2, iIntValue, str);
    }

    public static com.bytedance.msdk.api.cw.j j(final com.bytedance.msdk.api.j.xt xtVar, final com.bytedance.msdk.api.cw.j jVar, final com.bytedance.msdk.xt.cw cwVar) {
        if (jVar == null) {
            return null;
        }
        return new com.bytedance.msdk.api.cw.j() { // from class: com.bytedance.msdk.cw.r.vl.4
            @Override // com.bytedance.msdk.api.cw.j
            public String cw() {
                return jVar.cw();
            }

            @Override // com.bytedance.msdk.api.cw.j
            public boolean j() {
                return jVar.j();
            }

            @Override // com.bytedance.msdk.api.cw.j
            public Map<String, Object> r() {
                Map<String, Object> mapR = jVar.r();
                HashMap map = (mapR == null || mapR.size() <= 0) ? new HashMap() : new HashMap(mapR);
                com.bytedance.msdk.api.cw cwVarJ = ws.j(xtVar, cwVar, true);
                map.put(MediationConstant.KEY_ADN_NAME, cwVarJ != null ? cwVarJ.vl() : "");
                map.put(MediationConstant.KEY_ECPM, cwVarJ != null ? cwVarJ.jy() : "");
                return map;
            }

            @Override // com.bytedance.msdk.api.cw.j
            public float xt() {
                return jVar.xt();
            }
        };
    }

    @Override // com.bytedance.msdk.cw.r.oq, com.bytedance.msdk.cw.r.xt
    public void j() {
        if (this.r == null) {
            com.bytedance.msdk.core.up.j.j jVarJ = com.bytedance.msdk.core.up.j.j.j();
            List<com.bytedance.msdk.xt.cw> listKt = this.cw.kt();
            String str = this.up;
            com.bytedance.msdk.api.j.xt xtVar = this.m;
            jVarJ.j(listKt, str, xtVar, xtVar.up(), this.r);
        }
        super.j();
        this.tj.cw();
        this.f.cw();
        this.xt = null;
        this.av = null;
    }

    @Override // com.bytedance.msdk.api.r.j.tl.j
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
        r(jVar);
    }

    @Override // com.bytedance.msdk.api.r.j.tl.j
    public void j(@NonNull com.bytedance.msdk.api.cw.j jVar) {
        if (av.j()) {
            com.bytedance.msdk.xt.cw cwVar = this.r;
            if (cwVar != null && MediationConstant.ADN_PANGLE.equals(cwVar.ff())) {
                if (!av.xt()) {
                    com.bytedance.msdk.up.m.j(this.r, this.m, 4, 1, 0, mi.j());
                    return;
                }
                com.bytedance.msdk.up.m.j(this.r, this.m, 4, 0, 0, av.m() ? mi.j() : null);
            }
            if (ch()) {
                return;
            }
            com.bytedance.msdk.core.admanager.reward.rewardagain.cw cwVar2 = this.v;
            if (cwVar2 != null) {
                cwVar2.xt();
            }
            if (this.tj.j()) {
                this.tj.r();
                return;
            }
            com.bytedance.msdk.api.r.j.tl.j jVar2 = this.av;
            if (jVar2 != null) {
                jVar2.j(j(this.m, jVar, this.r));
                j((com.bytedance.msdk.api.cw.j) null, 0);
                return;
            }
            return;
        }
        com.bytedance.msdk.core.admanager.reward.rewardagain.cw cwVar3 = this.v;
        if (cwVar3 != null) {
            cwVar3.xt();
        }
        if (this.tj.j()) {
            this.tj.r();
            return;
        }
        com.bytedance.msdk.api.r.j.tl.j jVar3 = this.av;
        if (jVar3 != null) {
            jVar3.j(j(this.m, jVar, this.r));
            j((com.bytedance.msdk.api.cw.j) null, 0);
        }
    }
}
