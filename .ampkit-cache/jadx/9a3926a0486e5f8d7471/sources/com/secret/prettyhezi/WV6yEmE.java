package com.secret.prettyhezi;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Server.d0;
import com.secret.prettyhezi.Server.e0;
import com.secret.prettyhezi.Video.DDnZkFhT;
import com.secret.prettyhezi.Video.RgO4o3I0L;
import com.secret.prettyhezi.View.c0;
import com.secret.prettyhezi.controls.z;
import com.secret.prettyhezi.share.HYAOV;

/* JADX INFO: loaded from: classes.dex */
public class WV6yEmE extends EkHbSOqG {
    public d0 N;
    RelativeLayout O;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            WV6yEmE.this.H1();
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            WV6yEmE.this.C1();
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        public void a(View view) {
            if (MainApplication.f6868r.l().c(WV6yEmE.this)) {
                if (MainApplication.f6868r.r().grade == 0) {
                    com.secret.prettyhezi.User.g.j(WV6yEmE.this);
                    return;
                }
                WV6yEmE wV6yEmE = WV6yEmE.this;
                wV6yEmE.Z0(wV6yEmE.t0(R.string.downloading));
                com.secret.prettyhezi.Cache.c cVarL = MainApplication.f6868r.l();
                WV6yEmE wV6yEmE2 = WV6yEmE.this;
                cVarL.b(wV6yEmE2.f6263r, wV6yEmE2.N);
            }
        }
    }

    public boolean A1() {
        return E1() && D1();
    }

    String B1() {
        int i6;
        com.secret.prettyhezi.Cache.c cVarL = MainApplication.f6868r.l();
        if (cVarL.e(this.f6263r, true, this.f6264s) != null) {
            i6 = R.string.Downloaded;
        } else {
            if (cVarL.e(this.f6263r, false, this.f6264s) == null) {
                return null;
            }
            i6 = R.string.downloading;
        }
        return t0(i6);
    }

    public void C1() {
        HYAOV.T0(R.string.NoPlayHotResource);
    }

    public boolean D1() {
        return this.N.f7301me.downloadUrl().endsWith(".mp4");
    }

    public boolean E1() {
        return true;
    }

    boolean F1() {
        e0 e0Var = this.N.f7301me;
        if (e0Var == null || e0Var.f7319p == null) {
            return MainApplication.f6868r.r().permission.f7298p1;
        }
        return true;
    }

    public void G1(e0 e0Var) {
        if (!g4.f.a().b("keyVideoAutoLandscape") || e0Var.f7320w <= e0Var.f7318h) {
            DDnZkFhT.U0(this, e0Var.f7319p, this.f6263r, this.f6264s, 0L);
        } else {
            RgO4o3I0L.A1(this, e0Var.f7319p, this.f6263r, this.f6264s, 0L);
        }
    }

    public void H1() {
        e0 e0Var = this.N.f7301me;
        if (e0Var != null) {
            G1(e0Var);
        } else {
            if (MainApplication.f6868r.r().grade != 0) {
                C1();
                return;
            }
            Yclh4J3zF yclh4J3zFY0 = y0();
            finish();
            com.secret.prettyhezi.User.g.k(yclh4J3zFY0, 2);
        }
    }

    public void I1() {
        m1();
        if (!F1()) {
            z1();
            return;
        }
        if (this.N.f7301me == null) {
            p1();
            return;
        }
        if (A1()) {
            String strB1 = B1();
            if (strB1 == null && f4.b.c(this.N.f7301me.f7319p, this)) {
                strB1 = t0(R.string.Cached);
            }
            if (strB1 != null) {
                Z0(strB1);
            } else {
                Z0(t0(R.string.Download)).setOnClickListener(new c());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0029 A[PHI: r1
      0x0029: PHI (r1v1 int) = (r1v0 int), (r1v5 int) binds: [B:3:0x0022, B:6:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void J1() {
        super.w1(this.N);
        this.O.removeAllViews();
        int i6 = o().x;
        int iC1 = c1();
        com.secret.prettyhezi.Server.l lVar = this.N.co;
        int i7 = lVar.f7320w;
        int i8 = lVar.f7318h;
        int i9 = (i7 * iC1) / i8;
        int i10 = (i8 * i6) / i7;
        if (i10 > iC1) {
            i6 = i9;
        } else {
            iC1 = i10;
            if (i9 <= i6) {
            }
        }
        this.O.setLayoutParams(new LinearLayout.LayoutParams(i6, iC1));
        com.secret.prettyhezi.controls.r rVar = new com.secret.prettyhezi.controls.r(this, this.N.co.f7319p);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i6, iC1);
        layoutParams.addRule(13, -1);
        this.O.addView(rVar, layoutParams);
        if (this.f6263r == 5) {
            c0 c0Var = new c0(this, this.N.uc);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(10, -1);
            this.O.addView(c0Var, layoutParams2);
        }
        TextView textViewC = g4.d.c(this, 12, -1, g4.h.I(this.N.dur), 16);
        textViewC.setBackgroundColor(Color.parseColor("#55000000"));
        textViewC.setPadding(g4.h.r(4.0f), g4.h.r(2.0f), g4.h.r(4.0f), g4.h.r(2.0f));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(21, -1);
        layoutParams3.addRule(10, -1);
        this.O.addView(textViewC, layoutParams3);
        z zVar = new z(this, R.drawable.play_normal);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(g4.h.r(40.0f), g4.h.r(40.0f));
        layoutParams4.addRule(13, -1);
        this.O.addView(zVar, layoutParams4);
        this.O.setOnClickListener(new a());
        I1();
    }

    @Override // com.secret.prettyhezi.EkHbSOqG
    protected void Y0() {
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.O = relativeLayout;
        this.f6268w.addView(relativeLayout, new LinearLayout.LayoutParams(-1, c1()));
    }

    @Override // com.secret.prettyhezi.EkHbSOqG
    protected void i1(String str) {
        u uVar = (u) f.d(str, u.class);
        if (uVar.code != 200) {
            x0(uVar);
        } else {
            this.N = uVar.data;
            J1();
        }
    }

    @Override // com.secret.prettyhezi.EkHbSOqG, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.N != null) {
            I1();
        }
    }

    public void z1() {
        Z0("兑换热门视频权限").setOnClickListener(new b());
    }
}
