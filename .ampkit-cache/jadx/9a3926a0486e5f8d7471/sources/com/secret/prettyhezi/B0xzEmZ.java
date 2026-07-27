package com.secret.prettyhezi;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.d0;
import com.secret.prettyhezi.Server.e0;
import e4.c;

/* JADX INFO: loaded from: classes.dex */
public class B0xzEmZ extends WV6yEmE {
    LinearLayout P;
    e4.c Q;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f6115d;

        a(int i6) {
            this.f6115d = i6;
        }

        @Override // g4.e
        protected void a(View view) {
            B0xzEmZ.this.Q1(this.f6115d);
        }
    }

    class b extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f6117d;

        b(int i6) {
            this.f6117d = i6;
        }

        @Override // g4.e
        public void a(View view) {
            B0xzEmZ.this.N1(this.f6117d);
        }
    }

    class c extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f6119d;

        c(int i6) {
            this.f6119d = i6;
        }

        @Override // g4.e
        public void a(View view) {
            B0xzEmZ.this.P1(this.f6119d);
        }
    }

    class d extends g4.e {
        d() {
        }

        @Override // g4.e
        public void a(View view) {
            if (!B0xzEmZ.this.E1()) {
                B0xzEmZ b0xzEmZ = B0xzEmZ.this;
                b0xzEmZ.G("兑换了年或永久热门视频权限即可获取下载权限", null, b0xzEmZ.t0(R.string.IKnow), null, true);
                return;
            }
            String strB1 = B0xzEmZ.this.B1();
            if (strB1 != null) {
                B0xzEmZ.this.Z0(strB1);
            }
            com.secret.prettyhezi.Cache.c cVarL = MainApplication.f6868r.l();
            B0xzEmZ b0xzEmZ2 = B0xzEmZ.this;
            cVarL.b(b0xzEmZ2.f6263r, b0xzEmZ2.N);
            B0xzEmZ b0xzEmZ3 = B0xzEmZ.this;
            b0xzEmZ3.Z0(b0xzEmZ3.t0(R.string.downloading));
        }
    }

    @Override // com.secret.prettyhezi.WV6yEmE
    public boolean D1() {
        return this.N.vs.length == 1;
    }

    @Override // com.secret.prettyhezi.WV6yEmE
    public boolean E1() {
        a0 a0VarR = MainApplication.f6868r.r();
        return a0VarR.f7293p1 || a0VarR.py1 > 0;
    }

    @Override // com.secret.prettyhezi.WV6yEmE
    boolean F1() {
        d0 d0Var = this.N;
        if (d0Var.fc >= 999 || d0Var.dur >= 600) {
            return MainApplication.f6868r.r().permission.f7298p1;
        }
        return true;
    }

    @Override // com.secret.prettyhezi.WV6yEmE
    public void H1() {
        Q1(0);
    }

    @Override // com.secret.prettyhezi.WV6yEmE
    public void I1() {
        String strB1;
        if (!F1()) {
            z1();
            return;
        }
        if (this.N.vs == null) {
            p1();
        } else if (!A1() || (strB1 = B1()) == null) {
            K1();
        } else {
            Z0(strB1);
        }
    }

    @Override // com.secret.prettyhezi.WV6yEmE
    public void J1() {
        super.J1();
        this.P.removeAllViews();
        this.Q = null;
        e0[] e0VarArr = this.N.vs;
        if (e0VarArr != null && e0VarArr.length > 1) {
            e4.c cVar = new e4.c(this);
            cVar.setPadding(0, g4.h.r(8.0f), g4.h.r(6.0f), 0);
            this.P.addView(cVar, new LinearLayout.LayoutParams(-1, -2));
            int i6 = 0;
            while (i6 < this.N.vs.length) {
                int i7 = i6 + 1;
                TextView textViewC = g4.d.c(this, 12, Color.parseColor("#000000"), String.format(t0(R.string.EpisodeFormat), Integer.valueOf(i7)), 17);
                textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#aaaa00"), 6.0f), g4.h.b(Color.parseColor("#ffff00"), 6.0f)));
                textViewC.setMinWidth(g4.h.r(60.0f));
                textViewC.setPadding(g4.h.r(8.0f), 0, g4.h.r(8.0f), 0);
                c.a aVar = new c.a(-2, g4.h.r(32.0f));
                ((ViewGroup.MarginLayoutParams) aVar).leftMargin = g4.h.r(8.0f);
                ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = g4.h.r(8.0f);
                cVar.addView(textViewC, aVar);
                textViewC.setOnClickListener(new a(i6));
                i6 = i7;
            }
        }
        d0.a[] aVarArr = this.N.as;
        if (aVarArr != null && aVarArr.length > 0) {
            int i8 = 0;
            while (true) {
                d0.a[] aVarArr2 = this.N.as;
                if (i8 >= aVarArr2.length) {
                    break;
                }
                TextView textViewL1 = L1(aVarArr2[i8].na);
                textViewL1.setBackground(g4.h.d(g4.h.c(0, 6.0f, Color.parseColor("#ff0000"), 1.0f), g4.h.c(Color.parseColor("#ffffff"), 6.0f, Color.parseColor("#ff0000"), 1.0f)));
                textViewL1.setOnClickListener(new b(i8));
                i8++;
            }
        }
        d0.a[] aVarArr3 = this.N.tg;
        if (aVarArr3 == null || aVarArr3.length <= 0) {
            return;
        }
        int i9 = 0;
        while (true) {
            d0.a[] aVarArr4 = this.N.tg;
            if (i9 >= aVarArr4.length) {
                return;
            }
            TextView textViewL12 = L1(aVarArr4[i9].na);
            textViewL12.setBackground(g4.h.d(g4.h.c(0, 6.0f, Color.parseColor("#000000"), 1.0f), g4.h.c(Color.parseColor("#ffffff"), 6.0f, Color.parseColor("#000000"), 1.0f)));
            textViewL12.setOnClickListener(new c(i9));
            i9++;
        }
    }

    void K1() {
        Z0(t0(R.string.Download)).setOnClickListener(new d());
    }

    TextView L1(String str) {
        TextView textViewC = g4.d.c(this, 12, Color.parseColor("#000000"), str, 17);
        textViewC.setMinWidth(g4.h.r(60.0f));
        textViewC.setPadding(g4.h.r(8.0f), 0, g4.h.r(8.0f), 0);
        c.a aVar = new c.a(-2, g4.h.r(32.0f));
        ((ViewGroup.MarginLayoutParams) aVar).leftMargin = g4.h.r(8.0f);
        ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = g4.h.r(8.0f);
        M1().addView(textViewC, aVar);
        return textViewC;
    }

    e4.c M1() {
        if (this.Q == null) {
            if (this.P.getChildCount() > 0) {
                X(this.P, Color.parseColor("#cccccc"), 0.5f, 6, 0, 6);
            }
            e4.c cVar = new e4.c(this);
            this.Q = cVar;
            cVar.setPadding(0, g4.h.r(8.0f), g4.h.r(6.0f), 0);
            this.P.addView(this.Q, new LinearLayout.LayoutParams(-1, -2));
        }
        return this.Q;
    }

    void N1(int i6) {
        A("演员: " + this.N.as[i6].na);
    }

    void O1(d0.a aVar, int i6) {
        DPn7B.T0(this, aVar.na, "film/json?t=" + i6 + "&id=" + aVar.id + "&page=999", 4);
    }

    void P1(int i6) {
        O1(this.N.tg[i6], 2);
    }

    void Q1(int i6) {
        if (F1()) {
            G1(this.N.vs[i6]);
        } else {
            C1();
        }
    }

    @Override // com.secret.prettyhezi.WV6yEmE, com.secret.prettyhezi.EkHbSOqG
    protected void Y0() {
        super.Y0();
        LinearLayout linearLayout = new LinearLayout(this);
        this.P = linearLayout;
        linearLayout.setOrientation(1);
        this.P.setBackgroundColor(Color.parseColor("#f0f0f0"));
        this.f6268w.addView(this.P, new LinearLayout.LayoutParams(-1, -2));
    }

    @Override // com.secret.prettyhezi.EkHbSOqG, com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }
}
