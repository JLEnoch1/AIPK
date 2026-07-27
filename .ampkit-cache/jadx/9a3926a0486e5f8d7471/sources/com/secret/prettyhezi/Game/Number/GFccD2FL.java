package com.secret.prettyhezi.Game.Number;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.Game.I848yB;
import com.secret.prettyhezi.Game.Number.k;
import com.secret.prettyhezi.Game.RAWYIzrC;
import com.secret.prettyhezi.Game.Try.NmszvX;
import com.secret.prettyhezi.Game.j;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.z;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.t;
import java.util.ArrayList;
import java.util.Iterator;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class GFccD2FL extends QxCkV {
    int A;
    com.secret.prettyhezi.Game.Number.g C;
    LinearLayout D;
    com.secret.prettyhezi.Game.Number.i E;
    TextView G;
    TextView H;
    TextView I;
    TextView J;
    com.secret.prettyhezi.Game.Number.f K;
    k.e.a L;
    k.f.a M;
    com.secret.prettyhezi.Game.Number.j O;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    LinearLayout f6360v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    LinearLayout f6361w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    com.secret.prettyhezi.controls.i f6362x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f6363y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    com.secret.prettyhezi.Game.Number.l f6364z;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final String f6356r = "keyNumberGameTypeIdx";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f6357s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f6358t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f6359u = 0;
    long B = 0;
    int F = (int) (Math.random() * 5.0d);
    ArrayList N = new ArrayList();

    class a extends t.g {
        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            String str2;
            k.i iVar = (k.i) com.secret.prettyhezi.f.d(str, k.i.class);
            if (iVar.code != 200) {
                GFccD2FL.this.x0(iVar);
                return;
            }
            k.i.a aVar = iVar.data;
            if (aVar == null || (str2 = aVar.open_num) == null || str2.isEmpty()) {
                return;
            }
            k.i.a aVar2 = iVar.data;
            long j6 = aVar2.id;
            GFccD2FL gFccD2FL = GFccD2FL.this;
            if (j6 == gFccD2FL.M.id) {
                gFccD2FL.f6359u = Integer.parseInt(aVar2.open_num);
                GFccD2FL gFccD2FL2 = GFccD2FL.this;
                if (gFccD2FL2.f6358t == 2) {
                    gFccD2FL2.f6358t = 3;
                    gFccD2FL2.o1();
                }
            }
        }
    }

    class b extends Yclh4J3zF.s {
        b() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            GFccD2FL.this.Z0();
        }
    }

    class c extends t.g {

        class a implements com.secret.prettyhezi.e {
            a() {
            }

            @Override // com.secret.prettyhezi.e
            public void a(int i6) {
                GFccD2FL.this.s1();
                GFccD2FL.this.A("操作成功！");
            }
        }

        c(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            z zVar = (z) com.secret.prettyhezi.f.d(str, z.class);
            if (zVar.code == 200) {
                com.secret.prettyhezi.Game.Try.a.a(GFccD2FL.this, new a());
            } else {
                f(zVar.err);
            }
        }
    }

    class d extends g4.e {
        d() {
        }

        @Override // g4.e
        protected void a(View view) {
            GFccD2FL.this.N0(RAWYIzrC.class);
        }
    }

    class e implements com.secret.prettyhezi.e {
        e() {
        }

        @Override // com.secret.prettyhezi.e
        public void a(int i6) {
            GFccD2FL.this.f6364z.setVisibility(i6 > 0 ? 0 : 8);
            if (i6 > 0) {
                ((ScrollView) GFccD2FL.this.f6361w.getParent()).scrollTo(0, 0);
            }
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GFccD2FL.this.q1();
        }
    }

    class g extends g4.e {
        g() {
        }

        @Override // g4.e
        protected void a(View view) {
            GFccD2FL gFccD2FL = GFccD2FL.this;
            if (gFccD2FL.f6357s) {
                gFccD2FL.f1();
            } else {
                gFccD2FL.O0(I848yB.class, 0L);
            }
        }
    }

    class h extends t.g {

        class a extends Yclh4J3zF.s {
            a() {
            }
        }

        h(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            k.e eVar = (k.e) com.secret.prettyhezi.f.d(str, k.e.class);
            if (eVar.code != 200) {
                GFccD2FL.this.x0(eVar);
                return;
            }
            GFccD2FL gFccD2FL = GFccD2FL.this;
            k.e.a aVar = eVar.data;
            gFccD2FL.L = aVar;
            int i6 = aVar.open;
            if (i6 == 1 || i6 == 2) {
                gFccD2FL.E(i6 == 1 ? "没开场，请晚些再来" : "你已经暂停数字游戏，不能投注", new a(), true);
            }
            GFccD2FL gFccD2FL2 = GFccD2FL.this;
            if (gFccD2FL2.f6357s) {
                gFccD2FL2.O.f6450b.setVisibility(gFccD2FL2.L.day_show.equals("1") ? 0 : 8);
                GFccD2FL gFccD2FL3 = GFccD2FL.this;
                gFccD2FL3.O.f6451c.setVisibility(gFccD2FL3.L.week_show.equals("1") ? 0 : 8);
                k.e.a aVar2 = GFccD2FL.this.L;
                NmszvX.f6578w = aVar2.day_bonus;
                NmszvX.f6579x = aVar2.week_bonus;
            }
            GFccD2FL.this.h1();
        }
    }

    class i extends t.g {

        class a implements com.secret.prettyhezi.e {
            a() {
            }

            @Override // com.secret.prettyhezi.e
            public void a(int i6) {
                GFccD2FL.this.G.setText(HttpUrl.FRAGMENT_ENCODE_SET + com.secret.prettyhezi.Game.j.f6687a.integral);
            }
        }

        class b implements com.secret.prettyhezi.e {
            b() {
            }

            @Override // com.secret.prettyhezi.e
            public void a(int i6) {
                GFccD2FL.this.s1();
            }
        }

        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                GFccD2FL.this.K.d();
            }
        }

        i(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            k.f fVar = (k.f) com.secret.prettyhezi.f.d(str, k.f.class);
            if (fVar.code != 200) {
                GFccD2FL.this.x0(fVar);
                return;
            }
            GFccD2FL gFccD2FL = GFccD2FL.this;
            k.f.a aVar = fVar.data;
            gFccD2FL.M = aVar;
            gFccD2FL.C.f6429b.setText(aVar.number_no);
            GFccD2FL gFccD2FL2 = GFccD2FL.this;
            gFccD2FL2.A = gFccD2FL2.M.end_num;
            gFccD2FL2.B = System.currentTimeMillis();
            GFccD2FL.this.N.clear();
            GFccD2FL gFccD2FL3 = GFccD2FL.this;
            gFccD2FL3.f6358t = 0;
            gFccD2FL3.m1();
            GFccD2FL.this.q1();
            GFccD2FL.this.i1();
            GFccD2FL gFccD2FL4 = GFccD2FL.this;
            if (gFccD2FL4.f6357s) {
                com.secret.prettyhezi.Game.Try.a.a(gFccD2FL4, new b());
            } else {
                com.secret.prettyhezi.Game.j.b(gFccD2FL4, new a());
            }
            GFccD2FL.this.f6360v.postDelayed(new c(), 996L);
        }
    }

    class j extends t.g {
        j(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            k.d dVar = (k.d) com.secret.prettyhezi.f.d(str, k.d.class);
            if (dVar.code != 200) {
                GFccD2FL.this.x0(dVar);
                return;
            }
            GFccD2FL.this.N.clear();
            int i6 = 0;
            while (true) {
                k.c[] cVarArr = dVar.data;
                if (i6 >= cVarArr.length) {
                    GFccD2FL.this.d1();
                    GFccD2FL.this.r1();
                    return;
                } else {
                    GFccD2FL.this.N.add(cVarArr[i6]);
                    i6++;
                }
            }
        }
    }

    class k implements t.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k.b f6380a;

        k(k.b bVar) {
            this.f6380a = bVar;
        }

        @Override // com.secret.prettyhezi.t.f
        public void a(String str) {
            TextView textView;
            StringBuilder sb;
            int i6;
            GFccD2FL.this.E.c();
            GFccD2FL gFccD2FL = GFccD2FL.this;
            if (gFccD2FL.f6357s) {
                com.secret.prettyhezi.Game.Try.a.f6589a.integral -= this.f6380a.integralSum;
                textView = gFccD2FL.G;
                sb = new StringBuilder();
                sb.append(HttpUrl.FRAGMENT_ENCODE_SET);
                i6 = com.secret.prettyhezi.Game.Try.a.f6589a.integral;
            } else {
                com.secret.prettyhezi.Game.j.f6687a.integral -= this.f6380a.integralSum;
                textView = gFccD2FL.G;
                sb = new StringBuilder();
                sb.append(HttpUrl.FRAGMENT_ENCODE_SET);
                i6 = com.secret.prettyhezi.Game.j.f6687a.integral;
            }
            sb.append(i6);
            textView.setText(sb.toString());
            GFccD2FL.this.N.add(0, this.f6380a);
            GFccD2FL.this.d1();
            if (this.f6380a.isDXType()) {
                GFccD2FL.this.r1();
            }
            com.secret.prettyhezi.Game.Number.i iVar = GFccD2FL.this.E;
            if (iVar instanceof com.secret.prettyhezi.Game.Number.c) {
                ((com.secret.prettyhezi.Game.Number.c) iVar).o();
            }
        }
    }

    class l extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k.b f6382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t.f f6383b;

        class a implements a.g {
            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                GFccD2FL.this.J0();
                l.this.f6382a.passwd = com.secret.prettyhezi.Device.a.a();
                String str2 = GFccD2FL.this.k1() + "order/bet/json";
                String strE = com.secret.prettyhezi.f.e(l.this.f6382a);
                String str3 = com.secret.prettyhezi.Game.j.f6687a.token.token;
                l lVar = l.this;
                com.secret.prettyhezi.j.t(str2, strE, str3, 3, new t.e(GFccD2FL.this, lVar.f6383b));
            }
        }

        l(k.b bVar, t.f fVar) {
            this.f6382a = bVar;
            this.f6383b = fVar;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            GFccD2FL gFccD2FL = GFccD2FL.this;
            if (!gFccD2FL.f6357s) {
                com.secret.prettyhezi.Device.a.b(gFccD2FL, new a());
                return;
            }
            this.f6382a.passwd = HttpUrl.FRAGMENT_ENCODE_SET;
            com.secret.prettyhezi.j.t(GFccD2FL.this.k1() + "order/bet/json", com.secret.prettyhezi.f.e(this.f6382a), com.secret.prettyhezi.Game.j.f6687a.token.token, 3, new t.e(GFccD2FL.this, this.f6383b));
        }
    }

    void T0(k.b bVar) {
        int i6 = bVar.integralSum;
        if ((this.f6357s ? com.secret.prettyhezi.Game.Try.a.f6589a.integral : com.secret.prettyhezi.Game.j.f6687a.integral) < i6) {
            q(e1() + "不够");
            return;
        }
        k kVar = new k(bVar);
        String strName = bVar.Name();
        if (bVar.num > 1) {
            String str = strName + "(" + bVar.num + "期";
            if (bVar.is_bonus_stop > 0) {
                str = str + ",中奖即停";
            }
            strName = str + ")";
        }
        C("确定投注\n" + strName + "\n" + i6 + " " + e1() + "?", new l(bVar, kVar), false);
    }

    void U0() {
        this.f6364z = new com.secret.prettyhezi.Game.Number.l(this);
        this.f6361w.addView(this.f6364z, new LinearLayout.LayoutParams(-1, -2));
        this.f6364z.setVisibility(8);
        this.f6364z.setCurGameType(this.f6363y);
    }

    void V0() {
        R(this.f6361w, Color.parseColor("#cccccc"), 0.5f, 12, 12, 12);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setPadding(0, g4.h.r(6.0f), 0, g4.h.r(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setGravity(1);
        this.f6361w.addView(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        this.H = g4.d.b(this, 12.0f, Color.parseColor("#555555"), "可投注额度: ");
        this.I = g4.d.a(this, 14.0f, Color.parseColor("#ffcc00"));
        linearLayout.addView(this.H, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(this.I, new LinearLayout.LayoutParams(-2, -2));
        TextView textViewB = g4.d.b(this, 12.0f, Color.parseColor("#555555"), "   我的" + e1() + ": ");
        this.G = g4.d.a(this, 14.0f, Color.parseColor("#ffcc00"));
        linearLayout.addView(textViewB, new LinearLayout.LayoutParams(-2, -2));
        linearLayout.addView(this.G, new LinearLayout.LayoutParams(-2, -2));
        TextView textView = this.G;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f6357s ? com.secret.prettyhezi.Game.Try.a.f6589a.integral : com.secret.prettyhezi.Game.j.f6687a.integral);
        sb.append(HttpUrl.FRAGMENT_ENCODE_SET);
        textView.setText(sb.toString());
        this.J = g4.d.c(this, 14, -1, this.f6357s ? "免费领币" : "充币", 17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(66.0f), g4.h.r(26.0f));
        layoutParams.leftMargin = g4.h.r(12.0f);
        this.J.setBackground(g4.h.d(g4.h.b(-16777216, 5.0f), g4.h.b(Color.parseColor("#666666"), 6.0f)));
        linearLayout.addView(this.J, layoutParams);
        linearLayout.setOnClickListener(new g());
    }

    void W0() {
        this.K = new com.secret.prettyhezi.Game.Number.f(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iR = g4.h.r(12.0f);
        layoutParams.rightMargin = iR;
        layoutParams.leftMargin = iR;
        layoutParams.topMargin = g4.h.r(6.0f);
        this.f6361w.addView(this.K, layoutParams);
    }

    void X0(k.c cVar) {
        LinearLayout linearLayoutA = this.E.a();
        X(linearLayoutA, Color.parseColor("#666666"), 0.5f, 0, 0, 0);
        linearLayoutA.addView(com.secret.prettyhezi.Game.Number.f.c(this, cVar), new LinearLayout.LayoutParams(-1, g4.h.r(34.0f)));
    }

    void Y0() {
        this.O = new com.secret.prettyhezi.Game.Number.j(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = g4.h.r(8.0f);
        layoutParams.bottomMargin = g4.h.r(8.0f);
        this.f6361w.addView(this.O, layoutParams);
    }

    void Z0() {
        H0();
        com.secret.prettyhezi.j.t(k1() + "click/integral/json", com.secret.prettyhezi.f.e(new j.b()), com.secret.prettyhezi.Game.j.f6687a.token.token, 3, new c(this));
    }

    int a1() {
        Iterator it = this.N.iterator();
        int iValue = 0;
        while (it.hasNext()) {
            iValue += ((k.c) it.next()).Value();
        }
        return iValue;
    }

    int b1() {
        int iValue = 0;
        for (k.c cVar : this.N) {
            if (cVar.isDXType()) {
                iValue += cVar.Value();
            }
        }
        return iValue;
    }

    void c1() {
        this.f6363y = g4.f.a().d("keyNumberGameTypeIdx", 7);
        StringBuilder sb = new StringBuilder();
        sb.append(com.secret.prettyhezi.Game.Number.k.f6458a[this.f6363y].f6460b);
        sb.append(this.f6357s ? "(试玩)" : HttpUrl.FRAGMENT_ENCODE_SET);
        String string = sb.toString();
        RelativeLayout relativeLayoutO = O(this.f6360v, HttpUrl.FRAGMENT_ENCODE_SET, "往期回顾", new d());
        com.secret.prettyhezi.controls.i iVar = new com.secret.prettyhezi.controls.i(this, string);
        this.f6362x = iVar;
        iVar.a(new e());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(180.0f), g4.h.r(40.0f));
        layoutParams.addRule(13, -1);
        relativeLayoutO.addView(this.f6362x, layoutParams);
    }

    void d1() {
        this.E.a().removeAllViews();
        Iterator it = this.N.iterator();
        while (it.hasNext()) {
            X0((k.c) it.next());
        }
    }

    String e1() {
        return !this.f6357s ? "金币" : "玩币";
    }

    void f1() {
        String str;
        String str2;
        k.e.a aVar = this.L;
        if (aVar == null) {
            return;
        }
        long j6 = aVar.end_value;
        if (com.secret.prettyhezi.Game.Try.a.f6589a.integral + a1() >= j6) {
            F("提示", "当玩币数量低于" + j6 + "(包括已下注)时可以重新获取。", null, true);
            return;
        }
        String str3 = ("每局比赛每个人可以免费领取3次玩币，超过3次后需要花费" + com.secret.prettyhezi.Game.Try.a.f6589a.spend + "金币兑换玩币.") + "你已经免费领取" + com.secret.prettyhezi.Game.Try.a.f6589a.get_num + "次,";
        if (com.secret.prettyhezi.Game.Try.a.f6589a.get_num < 3) {
            str = str3 + "本次免费领取";
            str2 = "免费领取";
        } else {
            str = str3 + "本次领取需要花费" + com.secret.prettyhezi.Game.Try.a.f6589a.spend + "金币兑换.";
            str2 = com.secret.prettyhezi.Game.Try.a.f6589a.spend + "金币兑换";
        }
        D(str, new String[]{t0(R.string.cancel), str2}, new b(), true);
    }

    void g1() {
        J0();
        com.secret.prettyhezi.j.q(k1() + "order/button/json", com.secret.prettyhezi.Game.j.f6687a.token.token, 3, new h(this));
    }

    void h1() {
        com.secret.prettyhezi.j.t(k1() + "number/iscurrent/json", com.secret.prettyhezi.f.e(new j.b()), com.secret.prettyhezi.Game.j.f6687a.token.token, 3, new i(this));
    }

    void i1() {
        com.secret.prettyhezi.j.q(k1() + "order/record/current/json", com.secret.prettyhezi.Game.j.f6687a.token.token, 3, new j(this));
    }

    void j1() {
        com.secret.prettyhezi.j.q(com.secret.prettyhezi.Game.j.a() + "number/award/json?id=" + this.M.id, com.secret.prettyhezi.Game.j.f6687a.token.token, 3, new a(this));
    }

    String k1() {
        if (!this.f6357s) {
            return com.secret.prettyhezi.Game.j.a();
        }
        return com.secret.prettyhezi.Game.j.a() + "demo/";
    }

    void l1(int i6) {
        this.f6363y = i6;
        g4.f.a().o("keyNumberGameTypeIdx", i6);
        com.secret.prettyhezi.controls.i iVar = this.f6362x;
        StringBuilder sb = new StringBuilder();
        sb.append(com.secret.prettyhezi.Game.Number.k.f6458a[i6].f6460b);
        sb.append(this.f6357s ? "(试玩)" : HttpUrl.FRAGMENT_ENCODE_SET);
        iVar.b(false, sb.toString());
        this.f6364z.setVisibility(8);
        if (this.D == null || this.E == null) {
            return;
        }
        m1();
    }

    void m1() {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout linearLayout;
        View view;
        this.D.removeAllViews();
        if (this.f6363y == 7) {
            com.secret.prettyhezi.Game.Number.c cVar = new com.secret.prettyhezi.Game.Number.c(this);
            this.E = cVar;
            LinearLayout linearLayout2 = this.D;
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
            view = cVar;
            linearLayout = linearLayout2;
        } else {
            com.secret.prettyhezi.Game.Number.h hVar = new com.secret.prettyhezi.Game.Number.h(this, this.f6363y);
            this.E = hVar;
            LinearLayout linearLayout3 = this.D;
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
            view = hVar;
            linearLayout = linearLayout3;
        }
        linearLayout.addView(view, layoutParams);
        int i6 = this.f6358t;
        if (i6 == 1) {
            n1();
        } else if (i6 == 2) {
            p1();
        } else if (i6 == 3) {
            o1();
        }
        d1();
    }

    void n1() {
        this.C.f6430c.setText("下注剩余时间:");
        this.E.setGameEnabled(true);
    }

    void o1() {
        this.E.setGameEnabled(false);
        this.C.f6430c.setText("正在开奖:");
        this.E.b(this.f6359u);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f6357s = extras.getLong("id") == 1;
        } else {
            this.f6357s = false;
        }
        this.f6360v = D0();
        c1();
        this.f6360v.setBackgroundColor(-1);
        W(this.f6360v, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        LinearLayout linearLayoutE = e(this.f6360v);
        this.f6361w = linearLayoutE;
        linearLayoutE.setGravity(1);
        this.f6361w.setPadding(0, 0, 0, g4.h.r(40.0f));
        U0();
        this.A = 300;
        com.secret.prettyhezi.Game.Number.g gVar = new com.secret.prettyhezi.Game.Number.g(this);
        this.C = gVar;
        this.f6361w.addView(gVar, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout = new LinearLayout(this);
        this.D = linearLayout;
        linearLayout.setOrientation(1);
        this.f6361w.addView(this.D, new LinearLayout.LayoutParams(-1, -2));
        V0();
        if (this.f6357s) {
            Y0();
        }
        W0();
        g1();
    }

    void p1() {
        this.E.c();
        this.C.f6430c.setText("等待开奖:");
        this.E.setGameEnabled(false);
    }

    void q1() {
        int iCurrentTimeMillis = this.A - ((int) ((System.currentTimeMillis() - this.B) / 1000));
        if (iCurrentTimeMillis <= 0) {
            this.f6359u = 0;
            h1();
            return;
        }
        k.f.a aVar = this.M;
        int i6 = aVar.open_time + aVar.stop_time;
        if (iCurrentTimeMillis > i6) {
            iCurrentTimeMillis -= i6;
            this.f6358t = 1;
            n1();
            if (iCurrentTimeMillis % 5 == this.F && this.L.open != 1) {
                com.secret.prettyhezi.Game.Number.i iVar = this.E;
                if (iVar instanceof com.secret.prettyhezi.Game.Number.c) {
                    ((com.secret.prettyhezi.Game.Number.c) iVar).o();
                }
            }
        } else {
            int i7 = this.f6358t;
            if (i7 != 3) {
                if (i7 != 2) {
                    this.f6358t = 2;
                    com.secret.prettyhezi.Game.Number.i iVar2 = this.E;
                    if (iVar2 instanceof com.secret.prettyhezi.Game.Number.c) {
                        ((com.secret.prettyhezi.Game.Number.c) iVar2).o();
                    }
                    p1();
                }
                if (iCurrentTimeMillis <= this.M.stop_time) {
                    j1();
                }
                int i8 = this.M.stop_time;
                if (iCurrentTimeMillis >= i8 && this.f6358t == 2) {
                    iCurrentTimeMillis -= i8;
                }
            }
        }
        this.C.f6431d.setText(String.format("%02d:%02d", Integer.valueOf(iCurrentTimeMillis / 60), Integer.valueOf(iCurrentTimeMillis % 60)));
        if (isDestroyed() || isFinishing()) {
            return;
        }
        this.f6360v.postDelayed(new f(), 1000L);
    }

    void r1() {
        if (this.f6363y != 7) {
            this.H.setVisibility(8);
            this.I.setVisibility(8);
            return;
        }
        this.H.setVisibility(0);
        this.I.setVisibility(0);
        int i6 = com.secret.prettyhezi.Game.Number.c.f6393n;
        if (this.f6357s && i6 == 9999999) {
            this.I.setText("无限");
            return;
        }
        this.I.setText(HttpUrl.FRAGMENT_ENCODE_SET + (i6 - b1()));
    }

    void s1() {
        this.G.setText(HttpUrl.FRAGMENT_ENCODE_SET + com.secret.prettyhezi.Game.Try.a.f6589a.integral);
        this.J.setText(com.secret.prettyhezi.Game.Try.a.f6589a.get_num >= 3 ? "兑换玩币" : "免费领币");
    }
}
