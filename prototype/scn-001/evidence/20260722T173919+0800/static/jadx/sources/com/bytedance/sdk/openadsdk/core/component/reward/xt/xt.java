package com.bytedance.sdk.openadsdk.core.component.reward.xt;

import android.graphics.Color;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.endcard.layout.AbstractEndCardFrameLayout;
import com.bytedance.sdk.openadsdk.core.component.reward.r.g;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.rn;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.tj;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.kt;
import com.bytedance.sdk.openadsdk.core.tj.l;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private AbstractEndCardFrameLayout ae;
    private boolean az;
    private String cw;
    private boolean f;
    private com.bytedance.sdk.openadsdk.core.component.reward.xt.j g;
    private final TTBaseVideoActivity j;
    private final com.bytedance.sdk.openadsdk.core.component.reward.view.j jy;
    private int m;
    private com.bytedance.sdk.openadsdk.core.xt.xt oq;
    private com.bytedance.sdk.openadsdk.core.component.reward.endcard.xt qv;
    private boolean r;
    private up tl;
    private int up;
    private com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw vl;
    private com.bytedance.sdk.openadsdk.core.component.reward.endcard.j ws;
    private n xt;
    private int av = -1;
    private boolean i = false;
    private final AtomicBoolean w = new AtomicBoolean(false);
    private final AtomicBoolean mi = new AtomicBoolean(false);
    private int tj = 0;
    private boolean kt = false;

    public interface j {
        void j();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.component.reward.xt.xt$xt, reason: collision with other inner class name */
    public interface InterfaceC0323xt {
        up cw();

        void j();

        void xt();
    }

    public xt(TTBaseVideoActivity tTBaseVideoActivity) {
        this.j = tTBaseVideoActivity;
        this.jy = new com.bytedance.sdk.openadsdk.core.component.reward.view.j(tTBaseVideoActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        if (this.j.isDestroyed()) {
            return;
        }
        Toast toast = new Toast(this.j);
        toast.setDuration(1);
        toast.setGravity(17, 0, 0);
        LinearLayout linearLayout = new LinearLayout(this.j);
        linearLayout.setBackgroundColor(Color.parseColor("#CC161823"));
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ed.cw(this.j, 20.0f), ed.cw(this.j, 12.0f), ed.cw(this.j, 20.0f), ed.cw(this.j, 12.0f));
        TextView textView = new TextView(this.j);
        textView.setTextColor(-1);
        textView.setText("请求异常无法发放奖励，请关闭重试");
        textView.setTextSize(2, 14.0f);
        linearLayout.addView(textView);
        toast.setView(linearLayout);
        toast.show();
        this.j.uf().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.xt.xt.5
            @Override // java.lang.Runnable
            public void run() {
                xt.this.n();
            }
        }, 6000L);
    }

    private void nd() {
        try {
            if (!l.j(this.xt) || this.f) {
                return;
            }
            float[] fArrJ = com.bytedance.sdk.openadsdk.core.component.reward.up.xt.j(this.j.getApplicationContext(), this.xt.uo(), this.xt.zw());
            float f = fArrJ[0];
            float f2 = fArrJ[1];
            if (this.xt.uo() == 100.0f) {
                this.up = (int) f;
                this.m = (int) f2;
                return;
            }
            int[] iArrJ = com.bytedance.sdk.openadsdk.core.component.reward.up.xt.j(this.j.getApplicationContext(), this.xt.uo(), this.xt.bh(), this.xt.zw());
            int i = iArrJ[0];
            int i2 = iArrJ[1];
            int i3 = iArrJ[2];
            int i4 = iArrJ[3];
            float f3 = i;
            float f4 = i3;
            this.up = (int) ((f - f3) - f4);
            float f5 = i2;
            float f6 = i4;
            this.m = (int) ((f2 - f5) - f6);
            this.j.getWindow().getDecorView().setPadding(ed.cw(this.j, f3), ed.cw(this.j, f5), ed.cw(this.j, f4), ed.cw(this.j, f6));
        } catch (Throwable unused) {
        }
    }

    public void a() {
        cw(false);
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw cwVar = this.vl;
        if (cwVar != null) {
            cwVar.m();
        }
        if (this.i) {
            wq();
        }
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.xt xtVar = this.qv;
        if (xtVar != null) {
            this.ws = xtVar;
        }
    }

    public void ae() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            jVar.av();
        }
    }

    public boolean av() {
        boolean zI = ln.oq(this.xt) ? i() : w();
        if (mi()) {
            return zI || tj.xt(this.xt);
        }
        return false;
    }

    public void az() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            jVar.tl();
        }
    }

    public boolean c() {
        return rn() && this.mi.get();
    }

    public boolean ch() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw cwVar = this.vl;
        return cwVar != null && cwVar.cw();
    }

    public void ed() {
        this.tj = e.xt(this.xt, this.j.e().uf());
        this.mi.set(e.tj(this.xt));
        com.bytedance.sdk.openadsdk.core.tl.r.cw = true;
    }

    public void f() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.xt xtVar = this.qv;
        if (xtVar != null) {
            xtVar.g();
        }
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw cwVar = this.vl;
        if (cwVar != null) {
            cwVar.g();
        }
    }

    public int g() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            return jVar.oq();
        }
        return 0;
    }

    public boolean gq() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw cwVar = this.vl;
        if (cwVar != null) {
            return cwVar.gq();
        }
        return false;
    }

    public int gx() {
        return this.tj;
    }

    public boolean h() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.xt xtVar = this.qv;
        if (xtVar == null) {
            return false;
        }
        return xtVar.tj();
    }

    public boolean i() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            return jVar.xt();
        }
        return false;
    }

    public void jy() {
        if (!e.i(this.xt)) {
            v();
        }
        this.tl.cw(false);
        this.tl.m(false);
        this.tl.xt(this.xt.xa());
        this.tl.ae(false);
        this.tl.up(!(this.ws instanceof com.bytedance.sdk.openadsdk.core.component.reward.endcard.xt));
        nd();
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            jVar.up();
            this.ws.j(1);
        }
    }

    public boolean kt() {
        if (this.i) {
            return true;
        }
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        return jVar instanceof com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw ? this.vl.h() : jVar instanceof com.bytedance.sdk.openadsdk.core.component.reward.endcard.xt;
    }

    public boolean l() {
        return this.ws instanceof com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw;
    }

    public void la() {
        j(1000L);
    }

    public boolean mi() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            return jVar.r();
        }
        return false;
    }

    public String oq() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        return jVar != null ? jVar.qv() : "";
    }

    public boolean p() {
        return this.az;
    }

    public void qv() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            jVar.i();
        }
    }

    public boolean rn() {
        return this.w.get();
    }

    public rn s() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw cwVar = this.vl;
        if (cwVar != null) {
            return cwVar.la();
        }
        return null;
    }

    public void tj() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.xt xtVar = this.qv;
        if (xtVar != null) {
            this.ws = xtVar;
        }
    }

    public void tl() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            jVar.s();
        }
    }

    public String uf() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        return jVar != null ? jVar.x() : "endcard";
    }

    public void v() {
        if (tj.cw(this.xt) || c()) {
            return;
        }
        this.av = Math.max(j(this.xt), 0);
        j(0L);
    }

    public void vl() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            jVar.mi();
        }
    }

    public boolean w() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            return jVar.cw();
        }
        return false;
    }

    public void wq() {
        this.jy.cw();
    }

    public boolean ws() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            return jVar.ae();
        }
        return false;
    }

    public void x() {
        cw(true);
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw cwVar = this.vl;
        if (cwVar == null || !cwVar.cw()) {
            up(false);
        } else {
            this.vl.j(this.j.e() instanceof g ? 2 : 0);
        }
        if (this.qv != null) {
            this.ws = this.vl;
        }
    }

    public void cw() {
        if (c()) {
            return;
        }
        int i = this.av;
        if (i >= 0) {
            this.j.xt(i);
            j(0L);
        }
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            jVar.ch();
        }
    }

    public void j(up upVar, com.bytedance.sdk.openadsdk.core.component.reward.xt.j jVar, boolean z, String str, int i, int i2) {
        this.r = z;
        this.tl = upVar;
        this.g = jVar;
        this.cw = str;
        this.up = i;
        this.m = i2;
    }

    public void m() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.xt xtVar = this.qv;
        if (xtVar != null) {
            xtVar.az();
        }
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw cwVar = this.vl;
        if (cwVar != null) {
            cwVar.az();
        }
    }

    public void r() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            jVar.jy();
        }
    }

    public void up() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            jVar.w();
        }
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar2 = this.ws;
        if (jVar2 != null) {
            jVar2.ws();
        }
    }

    public void xt() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            jVar.vl();
        }
    }

    public void r(boolean z) {
        this.w.set(z);
    }

    public void xt(boolean z) {
        if (this.av >= 0) {
            this.j.ws();
        }
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            jVar.r(z);
        }
    }

    public void m(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw cwVar = this.vl;
        if (cwVar != null) {
            cwVar.up(z);
        }
    }

    public void up(boolean z) {
        if (rn() || p()) {
            this.i = true;
            com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
            if (jVar != null) {
                jVar.kt();
                this.ws.m();
            }
            com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw cwVar = this.vl;
            if (cwVar != null) {
                cwVar.v();
            }
            up upVar = this.tl;
            if (upVar != null) {
                upVar.ae();
            }
            ws.j().m(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.xt.xt.3
                @Override // com.bytedance.sdk.openadsdk.vl.j.j
                public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                    com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarM = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j(xt.this.r ? 7 : 8).cw(String.valueOf(uf.g(xt.this.xt))).m(uf.jy(xt.this.xt));
                    xtVarM.xt(xt.this.g()).ae(xt.this.oq());
                    xtVarM.tl(xt.this.xt.os()).r(xt.this.xt.fs());
                    return xtVarM;
                }
            });
            this.jy.j();
            if (kt.j(this.xt)) {
                this.j.vl(8);
            }
            this.tl.j(true);
            this.tl.ae(false);
            this.j.uf().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.xt.xt.4
                @Override // java.lang.Runnable
                public void run() {
                    xt.this.tl.j(true);
                    if (xt.this.tl.up()) {
                        return;
                    }
                    xt.this.tl.j(false, null, null, true, true);
                    if (xt.this.gq() && xt.this.r) {
                        xt.this.n();
                    }
                }
            }, 500L);
            if (z) {
                if (!e.i(this.xt)) {
                    this.tl.j(false, null, null, true, true);
                }
                this.tl.up(false);
                this.tl.xt(this.xt.xa());
            }
        }
    }

    public void cw(boolean z) {
        this.az = z;
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw cwVar = this.vl;
        if (cwVar != null) {
            cwVar.m(z);
        }
    }

    public void j(n nVar, com.bytedance.sdk.openadsdk.core.xt.xt xtVar, com.bytedance.sdk.openadsdk.core.multipro.xt.j jVar, AbstractEndCardFrameLayout abstractEndCardFrameLayout) {
        if (this.kt) {
            return;
        }
        this.kt = true;
        this.xt = nVar;
        this.oq = xtVar;
        this.jy.j(nVar);
        this.ae = abstractEndCardFrameLayout;
        j(abstractEndCardFrameLayout);
        j(jVar);
        this.f = com.bytedance.sdk.openadsdk.core.ws.r.j(String.valueOf(uf.g(this.xt)));
    }

    public void xt(int i, int i2) {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw cwVar = this.vl;
        if (cwVar != null) {
            cwVar.xt(i, i2);
        }
    }

    void j(AbstractEndCardFrameLayout abstractEndCardFrameLayout) {
        if (this.xt.l() == 1) {
            return;
        }
        if (tj.xt(this.xt)) {
            this.vl = new com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw(this.j, this.xt, this.cw, this.up, this.m, this.r, this.ae);
        }
        if (!TextUtils.isEmpty(ln.j(this.xt))) {
            this.qv = new com.bytedance.sdk.openadsdk.core.component.reward.endcard.xt(this.j, this.xt, this.cw, this.up, this.m, this.r, this.ae);
        }
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.vl;
        if (jVar == null) {
            jVar = this.qv;
        }
        this.ws = jVar;
    }

    public void j(long j2, long j3, int i) {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            jVar.j(j2, j3, i);
        }
    }

    public void j(int i, int i2) {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            jVar.j(i, i2);
        }
    }

    public void j(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            jVar.xt(z);
        }
    }

    public void j(com.bytedance.sdk.openadsdk.core.multipro.xt.j jVar) {
        Map<String, Object> mapNd = this.j.nd();
        this.jy.j(this.oq);
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw cwVar = this.vl;
        if (cwVar != null) {
            cwVar.j(jVar);
            this.vl.j(this.r, mapNd, this.tl.r());
            this.vl.j(this.g.ae(), this.oq);
            this.vl.j(new j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.xt.xt.1
                @Override // com.bytedance.sdk.openadsdk.core.component.reward.xt.xt.j
                public void j() {
                    xt.this.up(false);
                }
            });
            this.vl.j(new InterfaceC0323xt() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.xt.xt.2
                @Override // com.bytedance.sdk.openadsdk.core.component.reward.xt.xt.InterfaceC0323xt
                public up cw() {
                    return xt.this.tl;
                }

                @Override // com.bytedance.sdk.openadsdk.core.component.reward.xt.xt.InterfaceC0323xt
                public void j() {
                    xt.this.j.xt(true, true);
                }

                @Override // com.bytedance.sdk.openadsdk.core.component.reward.xt.xt.InterfaceC0323xt
                public void xt() {
                    xt.this.j.qv();
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.xt xtVar = this.qv;
        if (xtVar != null) {
            xtVar.j(this.r, mapNd, this.tl.r());
            this.qv.j(this.g.ae(), this.oq);
        }
    }

    public void j() {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw cwVar = this.vl;
        if (cwVar != null) {
            cwVar.a();
        }
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.xt xtVar = this.qv;
        if (xtVar != null) {
            xtVar.l();
        }
    }

    public void j(Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            jVar.j(map);
        }
    }

    public void j(boolean z, int i, String str) {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            jVar.j(z, i, str);
        }
    }

    private int j(n nVar) {
        return nVar.cr();
    }

    private void j(long j2) {
        int i = this.av / 1000;
        if (!e.i(this.xt)) {
            if (i > 0) {
                this.tl.j(false, i + "s", null, false, false);
            } else {
                this.tl.j(false, null, null, true, true);
            }
        }
        if (i > 0) {
            this.av = (int) (((long) this.av) - j2);
            this.j.j(j2);
        }
    }

    public void j(n nVar, com.bytedance.sdk.openadsdk.core.xt.xt xtVar) {
        this.xt = nVar;
        this.oq = xtVar;
        this.jy.j(nVar);
        this.jy.j(this.oq);
        if (tj.xt(nVar)) {
            if (this.vl == null) {
                this.vl = new com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw(this.j, nVar, this.cw, this.up, this.m, this.r, this.ae);
            }
            com.bytedance.sdk.openadsdk.core.component.reward.endcard.cw cwVar = this.vl;
            this.ws = cwVar;
            cwVar.j(new j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.xt.xt.6
                @Override // com.bytedance.sdk.openadsdk.core.component.reward.xt.xt.j
                public void j() {
                    xt.this.up(false);
                }
            });
            this.vl.j(new InterfaceC0323xt() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.xt.xt.7
                @Override // com.bytedance.sdk.openadsdk.core.component.reward.xt.xt.InterfaceC0323xt
                public up cw() {
                    return xt.this.tl;
                }

                @Override // com.bytedance.sdk.openadsdk.core.component.reward.xt.xt.InterfaceC0323xt
                public void j() {
                    xt.this.j.xt(true, true);
                }

                @Override // com.bytedance.sdk.openadsdk.core.component.reward.xt.xt.InterfaceC0323xt
                public void xt() {
                    xt.this.j.qv();
                }
            });
        } else {
            this.ws = this.qv;
        }
        try {
            com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
            if (jVar != null) {
                jVar.j(this.xt);
                this.ws.j(this.r, this.j.nd(), this.tl.r());
                this.ws.j(this.g.ae(), this.oq);
                j();
            }
        } catch (Throwable unused) {
        }
    }

    public void j(final String str) {
        this.j.uf().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.xt.xt.8
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                xt.this.jy.j(str);
            }
        });
    }

    public void j(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.j jVar = this.ws;
        if (jVar != null) {
            jVar.j(jSONObject);
        }
    }

    public void j(com.bytedance.sdk.component.adexpress.xt.ws wsVar) {
        com.bytedance.sdk.openadsdk.core.component.reward.endcard.xt xtVar = this.qv;
        if (xtVar == null) {
            return;
        }
        xtVar.j(wsVar);
    }
}
