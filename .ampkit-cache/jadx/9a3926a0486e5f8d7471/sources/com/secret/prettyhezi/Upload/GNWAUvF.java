package com.secret.prettyhezi.Upload;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import c.abc;
import com.secret.prettyhezi.HjGjS6Q;
import com.secret.prettyhezi.NoVpG;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.d0;
import com.secret.prettyhezi.Server.e0;
import com.secret.prettyhezi.Server.j;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.w;
import com.secret.prettyhezi.Server.z;
import com.secret.prettyhezi.Upload.f;
import com.secret.prettyhezi.Video.DDnZkFhT;
import com.secret.prettyhezi.Video.RgO4o3I0L;
import com.secret.prettyhezi.View.n;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.PullToRefresh.f;
import com.secret.prettyhezi.t;
import e4.c;
import java.io.Serializable;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class GNWAUvF extends QxCkV {
    d0 A;
    LinearLayout B;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7471r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f7475v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    long f7476w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    com.secret.prettyhezi.controls.PullToRefresh.i f7477x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    LinearLayout f7478y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    d0 f7479z;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int[] f7472s = {2, 5};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int[] f7473t = {R.string.ShortVideo, R.string.LongVideo};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f7474u = -1;
    String[] C = {"左边包含广告", "右边包含广告"};
    com.secret.prettyhezi.controls.c[] D = new com.secret.prettyhezi.controls.c[2];
    String[] E = {"左边更清晰", "右边更清晰", "差不多清晰"};
    com.secret.prettyhezi.controls.c[] F = new com.secret.prettyhezi.controls.c[3];
    String[] G = {"左边更完整", "右边更完整", "差不多完整"};
    com.secret.prettyhezi.controls.c[] H = new com.secret.prettyhezi.controls.c[3];

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        protected void a(View view) {
            GNWAUvF.this.c1();
        }
    }

    class b extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f.a[] f7481a;

        b(f.a[] aVarArr) {
            this.f7481a = aVarArr;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            GNWAUvF.this.a1(true, this.f7481a);
        }
    }

    class c extends t.g {
        c(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            if (GNWAUvF.this.isDestroyed() || GNWAUvF.this.isFinishing()) {
                return;
            }
            z zVar = (z) com.secret.prettyhezi.f.d(str, z.class);
            if (zVar.code != 200) {
                d(zVar.err);
            } else {
                GNWAUvF.this.I("操作成功!");
                GNWAUvF.this.e1();
            }
        }
    }

    class d implements n.b {
        d() {
        }

        @Override // com.secret.prettyhezi.View.n.b
        public void a(int i6) {
            GNWAUvF gNWAUvF = GNWAUvF.this;
            gNWAUvF.f7474u = i6;
            gNWAUvF.f7475v = gNWAUvF.f7472s[i6];
            gNWAUvF.f7477x.p(true, 0L);
        }

        @Override // com.secret.prettyhezi.View.n.b
        public void b(int i6) {
            GNWAUvF.this.f7477x.p(true, 0L);
        }
    }

    class e extends f.h {
        e() {
        }

        @Override // com.secret.prettyhezi.controls.PullToRefresh.f.h
        public void a(com.secret.prettyhezi.controls.PullToRefresh.f fVar) {
            super.a(fVar);
            GNWAUvF.this.e1();
        }
    }

    class f extends t.g {
        f(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            if (GNWAUvF.this.isDestroyed() || GNWAUvF.this.isFinishing()) {
                return;
            }
            GNWAUvF.this.f7477x.z();
            m mVar = (m) com.secret.prettyhezi.f.d(str, m.class);
            if (mVar.code != 200) {
                if (!mVar.err.equals("Empty")) {
                    t.d(GNWAUvF.this, mVar.err);
                    return;
                } else {
                    GNWAUvF.this.f7478y.addView(g4.d.c(GNWAUvF.this, 18, -16777216, "该类型没有内容需要审核", 17), new LinearLayout.LayoutParams(-1, g4.h.r(120.0f)));
                    return;
                }
            }
            GNWAUvF gNWAUvF = GNWAUvF.this;
            m.a aVar = mVar.data;
            gNWAUvF.f7476w = aVar.id;
            d0[] d0VarArr = aVar.items;
            gNWAUvF.f7479z = d0VarArr[0];
            gNWAUvF.A = d0VarArr[1];
            gNWAUvF.g1();
        }
    }

    class g extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d0 f7487d;

        g(d0 d0Var) {
            this.f7487d = d0Var;
        }

        @Override // g4.e
        protected void a(View view) {
            d0 d0Var = this.f7487d;
            String[] strArr = d0Var.ps;
            if (strArr == null || strArr.length <= 0) {
                GNWAUvF.this.d1(d0Var.f7301me);
            } else {
                HjGjS6Q.U0(GNWAUvF.this, strArr, d0Var.f7301me.f7319p);
            }
        }
    }

    class h extends g4.e {
        h() {
        }

        @Override // g4.e
        protected void a(View view) {
            GNWAUvF gNWAUvF = GNWAUvF.this;
            gNWAUvF.O0(NoVpG.class, gNWAUvF.f7479z.cl.id);
        }
    }

    class i extends g4.e {
        i() {
        }

        @Override // g4.e
        protected void a(View view) {
            GNWAUvF gNWAUvF = GNWAUvF.this;
            gNWAUvF.O0(NoVpG.class, gNWAUvF.A.cl.id);
        }
    }

    class j extends g4.e {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                GNWAUvF.this.a1(false, null);
            }
        }

        j() {
        }

        @Override // g4.e
        protected void a(View view) {
            GNWAUvF.this.C("确认视频内容不重复？", new a(), false);
        }
    }

    class k extends g4.e {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                GNWAUvF.this.b1();
            }
        }

        k() {
        }

        @Override // g4.e
        protected void a(View view) {
            GNWAUvF.this.C("确认视频内容重复？", new a(), false);
        }
    }

    class l extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.controls.c[] f7495d;

        l(com.secret.prettyhezi.controls.c[] cVarArr) {
            this.f7495d = cVarArr;
        }

        @Override // g4.e
        protected void a(View view) {
            int i6 = 0;
            while (true) {
                com.secret.prettyhezi.controls.c[] cVarArr = this.f7495d;
                if (i6 >= cVarArr.length) {
                    return;
                }
                com.secret.prettyhezi.controls.c cVar = cVarArr[i6];
                if (view != cVar) {
                    cVar.setSelected(false);
                } else {
                    cVar.setSelected(true);
                }
                i6++;
            }
        }
    }

    static class m extends w {
        a data;

        static class a implements Serializable {
            long id;
            d0[] items;

            a() {
            }
        }

        m() {
        }
    }

    void T0() {
        LinearLayout linearLayout = new LinearLayout(this);
        this.B = linearLayout;
        linearLayout.setOrientation(1);
        this.f7478y.addView(this.B, new LinearLayout.LayoutParams(-1, -2));
        V(this.B, "视频内容不重复", 30, 30).setOnClickListener(new j());
        V(this.B, "视频内容重复", 40, 30).setOnClickListener(new k());
    }

    void U0() {
        int iR = g4.h.r(160.0f);
        int iR2 = o().x - g4.h.r(18.0f);
        if (iR2 > iR * 3) {
            iR2 /= 3;
        } else if (iR2 > iR * 2) {
            iR2 /= 2;
        }
        e4.c cVarW0 = W0();
        int i6 = 0;
        while (true) {
            com.secret.prettyhezi.controls.c[] cVarArr = this.D;
            if (i6 >= cVarArr.length) {
                break;
            }
            cVarArr[i6] = new com.secret.prettyhezi.controls.c(this, this.C[i6]);
            cVarW0.addView(this.D[i6], new c.a(iR2, -2));
            i6++;
        }
        W(this.B, Color.parseColor("#888888"), 0.5f, 0, 0);
        Y0(this.F, this.E, iR2);
        if (this.f7475v == 5) {
            W(this.B, Color.parseColor("#888888"), 0.5f, 0, 0);
            Y0(this.H, this.G, iR2);
        }
    }

    void V0() {
        LinearLayout linearLayoutX0 = X0(this.f7478y);
        linearLayoutX0.setGravity(17);
        int iR = (o().x - g4.h.r(10.0f)) / 2;
        com.secret.prettyhezi.Server.l lVar = this.f7479z.co;
        int i6 = (lVar.f7318h * iR) / lVar.f7320w;
        com.secret.prettyhezi.Server.l lVar2 = this.A.co;
        int iMax = Math.max(i6, (lVar2.f7318h * iR) / lVar2.f7320w);
        linearLayoutX0.addView(Z0(this.f7479z, iR, iMax), 0, new LinearLayout.LayoutParams(0, iMax, 1.0f));
        linearLayoutX0.addView(Z0(this.A, iR, iMax), new LinearLayout.LayoutParams(0, iMax, 1.0f));
        int iR2 = g4.h.r(6.0f);
        TextView textViewB = g4.d.b(this, 12.0f, Color.parseColor("#333333"), g4.h.w(this.f7479z.ct));
        TextView textViewB2 = g4.d.b(this, 12.0f, Color.parseColor("#333333"), g4.h.w(this.A.ct));
        textViewB.setPadding(iR2, iR2, iR2, iR2);
        textViewB2.setPadding(iR2, iR2, iR2, iR2);
        LinearLayout linearLayoutX02 = X0(this.f7478y);
        linearLayoutX02.addView(textViewB, 0, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayoutX02.addView(textViewB2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        StringBuilder sb = new StringBuilder();
        sb.append("标题：");
        String str = this.f7479z.na;
        if (str == null) {
            str = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        sb.append(str);
        TextView textViewB3 = g4.d.b(this, 12.0f, -16777216, sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("标题：");
        String str2 = this.A.na;
        if (str2 == null) {
            str2 = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        sb2.append(str2);
        TextView textViewB4 = g4.d.b(this, 12.0f, -16777216, sb2.toString());
        textViewB3.setPadding(iR2, iR2, iR2, iR2);
        textViewB4.setPadding(iR2, iR2, iR2, iR2);
        LinearLayout linearLayoutX03 = X0(this.f7478y);
        linearLayoutX03.addView(textViewB3, 0, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayoutX03.addView(textViewB4, new LinearLayout.LayoutParams(0, -2, 1.0f));
        int iR3 = g4.h.r(26.0f);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("大小：");
        long j6 = this.f7479z.sz;
        sb3.append(j6 > 0 ? g4.h.D(j6) : "未知");
        TextView textViewC = g4.d.c(this, 12, -16777216, sb3.toString(), 16);
        StringBuilder sb4 = new StringBuilder();
        sb4.append("大小：");
        long j7 = this.A.sz;
        sb4.append(j7 > 0 ? g4.h.D(j7) : "未知");
        TextView textViewC2 = g4.d.c(this, 12, -16777216, sb4.toString(), 16);
        textViewC.setPadding(iR2, 0, 0, 0);
        textViewC2.setPadding(iR2, 0, 0, 0);
        LinearLayout linearLayoutX04 = X0(this.f7478y);
        linearLayoutX04.addView(textViewC, 0, new LinearLayout.LayoutParams(0, iR3, 1.0f));
        linearLayoutX04.addView(textViewC2, new LinearLayout.LayoutParams(0, iR3, 1.0f));
        StringBuilder sb5 = new StringBuilder();
        sb5.append("时长：");
        int i7 = this.f7479z.dur;
        sb5.append(i7 > 0 ? g4.h.I(i7) : "未知");
        TextView textViewC3 = g4.d.c(this, 12, -16777216, sb5.toString(), 16);
        StringBuilder sb6 = new StringBuilder();
        sb6.append("时长：");
        int i8 = this.A.dur;
        sb6.append(i8 > 0 ? g4.h.I(i8) : "未知");
        TextView textViewC4 = g4.d.c(this, 12, -16777216, sb6.toString(), 16);
        textViewC3.setPadding(g4.h.r(6.0f), 0, 0, 0);
        textViewC4.setPadding(g4.h.r(6.0f), 0, 0, 0);
        LinearLayout linearLayoutX05 = X0(this.f7478y);
        linearLayoutX05.addView(textViewC3, 0, new LinearLayout.LayoutParams(0, iR3, 1.0f));
        linearLayoutX05.addView(textViewC4, new LinearLayout.LayoutParams(0, iR3, 1.0f));
        TextView textViewC5 = g4.d.c(this, 12, -65536, "盒子：无", 16);
        TextView textViewC6 = g4.d.c(this, 12, -65536, "盒子：无", 16);
        j.a aVar = this.f7479z.cl;
        if (aVar != null) {
            String str3 = aVar.na;
            if (str3 == null || str3.isEmpty()) {
                str3 = HttpUrl.FRAGMENT_ENCODE_SET + this.f7479z.cl.id;
            }
            textViewC5.setText("盒子：" + str3);
            if (this.f7479z.cl.id > 0) {
                textViewC5.setOnClickListener(new h());
            }
        }
        j.a aVar2 = this.A.cl;
        if (aVar2 != null) {
            String str4 = aVar2.na;
            if (str4 == null || str4.isEmpty()) {
                str4 = HttpUrl.FRAGMENT_ENCODE_SET + this.A.cl.id;
            }
            textViewC5.setText("盒子：" + str4);
            if (this.A.cl.id > 0) {
                textViewC5.setOnClickListener(new i());
            }
        }
        textViewC5.setPadding(g4.h.r(6.0f), 0, 0, 0);
        textViewC6.setPadding(g4.h.r(6.0f), 0, 0, 0);
        LinearLayout linearLayoutX06 = X0(this.f7478y);
        linearLayoutX06.addView(textViewC5, 0, new LinearLayout.LayoutParams(0, iR3, 1.0f));
        linearLayoutX06.addView(textViewC6, new LinearLayout.LayoutParams(0, iR3, 1.0f));
    }

    e4.c W0() {
        e4.c cVar = new e4.c(this);
        cVar.setPadding(0, g4.h.r(20.0f), 0, g4.h.r(10.0f));
        this.B.addView(cVar, new LinearLayout.LayoutParams(-1, -2));
        return cVar;
    }

    LinearLayout X0(LinearLayout linearLayout) {
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        linearLayout2.setOrientation(0);
        View view = new View(this);
        view.setBackgroundColor(Color.parseColor("#888888"));
        linearLayout2.addView(view, new LinearLayout.LayoutParams(g4.h.r(1.5f), -1));
        return linearLayout2;
    }

    void Y0(com.secret.prettyhezi.controls.c[] cVarArr, String[] strArr, int i6) {
        e4.c cVarW0 = W0();
        for (int i7 = 0; i7 < cVarArr.length; i7++) {
            cVarArr[i7] = new com.secret.prettyhezi.controls.c(this, R.drawable.gesture_normal_red, R.drawable.gesture_pressed_red, strArr[i7]);
            c.a aVar = new c.a(i6, -2);
            ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = g4.h.r(6.0f);
            cVarW0.addView(cVarArr[i7], aVar);
            cVarArr[i7].setOnClickListener(new l(cVarArr));
        }
    }

    RelativeLayout Z0(d0 d0Var, int i6, int i7) {
        RelativeLayout relativeLayout = new RelativeLayout(this);
        com.secret.prettyhezi.controls.q qVar = new com.secret.prettyhezi.controls.q(this, d0Var.co.f7319p, i6, i7);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13, -1);
        relativeLayout.addView(qVar, layoutParams);
        com.secret.prettyhezi.controls.z zVar = new com.secret.prettyhezi.controls.z(this, R.drawable.play_normal);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(g4.h.r(40.0f), g4.h.r(40.0f));
        layoutParams2.addRule(13, -1);
        relativeLayout.addView(zVar, layoutParams2);
        g gVar = new g(d0Var);
        zVar.setOnClickListener(gVar);
        qVar.setOnClickListener(gVar);
        return relativeLayout;
    }

    void a1(boolean z5, f.a[] aVarArr) {
        com.secret.prettyhezi.Upload.f fVar = new com.secret.prettyhezi.Upload.f(this.f7476w, z5, this.f7475v);
        fVar.items = aVarArr;
        com.secret.prettyhezi.j.r(v.f7323a + "repeatedly/audit/json", fVar, true, new c(this));
    }

    void b1() {
        this.B.removeAllViews();
        this.B.setPadding(g4.h.r(8.0f), g4.h.r(20.0f), g4.h.r(8.0f), g4.h.r(20.0f));
        this.B.addView(g4.d.b(this, 14.0f, -65536, "请填写如下选项再次提交"), new LinearLayout.LayoutParams(-1, -2));
        U0();
        V(this.B, "提交举报", 40, 30).setOnClickListener(new a());
    }

    void c1() {
        boolean zIsSelected = this.D[0].isSelected();
        String str = HttpUrl.FRAGMENT_ENCODE_SET;
        if (zIsSelected) {
            str = HttpUrl.FRAGMENT_ENCODE_SET + this.C[0] + "\n";
        }
        if (this.D[1].isSelected()) {
            str = str + this.C[1] + "\n";
        }
        String str2 = this.D[0].isSelected() ? "1" : "0";
        String str3 = this.D[1].isSelected() ? "1" : "0";
        int i6 = 0;
        while (true) {
            if (i6 >= this.E.length) {
                i6 = -1;
                break;
            } else if (this.F[i6].isSelected()) {
                break;
            } else {
                i6++;
            }
        }
        if (i6 == -1) {
            z("请判断清晰度");
            return;
        }
        String str4 = str + this.E[i6] + "\n";
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(this.F[0].isSelected() ? "1" : "0");
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str3);
        sb2.append(this.F[1].isSelected() ? "1" : "0");
        String string2 = sb2.toString();
        if (this.f7475v == 5) {
            int i7 = 0;
            while (true) {
                if (i7 >= this.G.length) {
                    i7 = -1;
                    break;
                } else if (this.H[i7].isSelected()) {
                    break;
                } else {
                    i7++;
                }
            }
            if (i7 == -1) {
                z("请判断完整度");
                return;
            }
            str4 = str4 + this.G[i7] + "\n";
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            sb3.append(this.H[0].isSelected() ? "1" : "0");
            string = sb3.toString();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(string2);
            sb4.append(this.H[1].isSelected() ? "1" : "0");
            string2 = sb4.toString();
        }
        f.a aVar = new f.a();
        f.a[] aVarArr = {new f.a(), aVar};
        f.a aVar2 = aVarArr[0];
        aVar2.id = this.f7479z.id;
        aVar2.res = string;
        aVar.id = this.A.id;
        aVar.res = string2;
        C(str4, new b(aVarArr), false);
    }

    public void d1(e0 e0Var) {
        if (!g4.f.a().b("keyVideoAutoLandscape") || e0Var.f7320w <= e0Var.f7318h) {
            DDnZkFhT.U0(this, e0Var.f7319p, this.f7475v, 0L, 0L);
        } else {
            RgO4o3I0L.A1(this, e0Var.f7319p, this.f7475v, 0L, 0L);
        }
    }

    void e1() {
        this.f7478y.removeAllViews();
        f1();
    }

    void f1() {
        com.secret.prettyhezi.j.m(v.f7323a + "repeatedly/audit/show/json?t=" + this.f7475v, new f(this));
    }

    void g1() {
        V0();
        T0();
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LinearLayout linearLayoutD0 = D0();
        this.f7471r = linearLayoutD0;
        N(linearLayoutD0, abc.ams("s2"));
        com.secret.prettyhezi.View.n nVar = new com.secret.prettyhezi.View.n(this, this.f7473t, new d());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(42.0f));
        layoutParams.topMargin = g4.h.r(1.0f);
        this.f7471r.addView(nVar, layoutParams);
        com.secret.prettyhezi.controls.PullToRefresh.i iVar = new com.secret.prettyhezi.controls.PullToRefresh.i(this);
        this.f7477x = iVar;
        iVar.setScrollBarSize(0);
        this.f7471r.addView(this.f7477x, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        this.f7477x.setOnRefreshListener(new e());
        LinearLayout linearLayout = new LinearLayout(this);
        this.f7478y = linearLayout;
        linearLayout.setOrientation(1);
        this.f7478y.setGravity(1);
        this.f7478y.setPadding(0, 0, 0, g4.h.r(30.0f));
        ((ScrollView) this.f7477x.getRefreshableView()).addView(this.f7478y, new ViewGroup.LayoutParams(-1, -2));
        nVar.setCurrentTab(0);
    }
}
