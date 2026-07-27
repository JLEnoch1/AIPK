package com.secret.prettyhezi;

import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import c.abc;
import com.secret.SideMenu.c;
import com.secret.prettyhezi.Device.CLMOi1Z;
import com.secret.prettyhezi.Device.Q8ZRX;
import com.secret.prettyhezi.Game.QYcbE;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.z;
import com.secret.prettyhezi.Upload.AJVbdjmiL;
import com.secret.prettyhezi.Upload.GNWAUvF;
import com.secret.prettyhezi.Upload.WThecgSfT;
import com.secret.prettyhezi.User.CfTs9fWO;
import com.secret.prettyhezi.User.Erz2upqUN;
import com.secret.prettyhezi.User.H31XrKXH;
import com.secret.prettyhezi.User.NWkqT;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.message.Did3OM;
import com.secret.prettyhezi.message.d;
import com.secret.prettyhezi.share.Fr0m1CD;
import com.secret.prettyhezi.share.HYAOV;
import com.secret.prettyhezi.t;
import java.util.Date;

/* JADX INFO: renamed from: com.secret.prettyhezi.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0226r extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ZIgnJ f8869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    com.secret.SideMenu.c f8870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f8871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    LinearLayout f8872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    LinearLayout f8873f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    LinearLayout f8874g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    LinearLayout f8875h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    LinearLayout f8876i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    LinearLayout f8877j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    LinearLayout f8878k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    LinearLayout f8879l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    com.secret.prettyhezi.controls.y f8880m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    TextView f8881n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    TextView f8882o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    LinearLayout f8883p;

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$a */
    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ZIgnJ f8884d;

        a(ZIgnJ zIgnJ) {
            this.f8884d = zIgnJ;
        }

        @Override // g4.e
        public void a(View view) {
            this.f8884d.N0(IfiGsMFRT.class);
            C0226r.this.h();
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$b */
    class b implements c.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ZIgnJ f8886a;

        /* JADX INFO: renamed from: com.secret.prettyhezi.r$b$a */
        class a extends j.e {

            /* JADX INFO: renamed from: com.secret.prettyhezi.r$b$a$a, reason: collision with other inner class name */
            class RunnableC0134a implements Runnable {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ com.secret.prettyhezi.message.d f8889a;

                RunnableC0134a(com.secret.prettyhezi.message.d dVar) {
                    this.f8889a = dVar;
                }

                @Override // java.lang.Runnable
                public void run() {
                    MainApplication.f6872v = this.f8889a.data;
                    C0226r.this.l();
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.j.e
            public void c(String str) {
                com.secret.prettyhezi.message.d dVar = (com.secret.prettyhezi.message.d) com.secret.prettyhezi.f.d(str, com.secret.prettyhezi.message.d.class);
                if (dVar.code == 200) {
                    b.this.f8886a.runOnUiThread(new RunnableC0134a(dVar));
                }
            }
        }

        b(ZIgnJ zIgnJ) {
            this.f8886a = zIgnJ;
        }

        @Override // com.secret.SideMenu.c.f
        public void a() {
            C0226r.this.e();
            C0226r.this.d();
            C0226r.this.l();
            if (MainApplication.f6868r.r() == null) {
                return;
            }
            com.secret.prettyhezi.j.o(com.secret.prettyhezi.Server.v.f7323a + "notify/isread/json", true, new a());
            com.secret.prettyhezi.message.c.c();
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$c */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0226r.this.a();
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$d */
    class d extends g4.e {
        d() {
        }

        @Override // g4.e
        protected void a(View view) {
            C0226r.this.f8869b.O0(AJVbdjmiL.class, 1L);
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$e */
    class e extends g4.e {
        e() {
        }

        @Override // g4.e
        protected void a(View view) {
            C0226r.this.f8869b.N0(GNWAUvF.class);
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$f */
    class f extends g4.e {
        f() {
        }

        @Override // g4.e
        protected void a(View view) {
            C0226r.this.f8869b.N0(ZmymsHP.class);
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$g */
    class g extends g4.e {
        g() {
        }

        @Override // g4.e
        public void a(View view) {
            C0226r.this.f8869b.N0(HYAOV.class);
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$h */
    class h extends g4.e {
        h() {
        }

        @Override // g4.e
        public void a(View view) {
            C0226r.this.f8869b.Y();
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$i */
    class i extends g4.e {
        i() {
        }

        @Override // g4.e
        public void a(View view) {
            C0226r.this.f8869b.N0(H31XrKXH.class);
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$j */
    class j extends t.g {
        j(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            x xVar = (x) com.secret.prettyhezi.f.d(str, x.class);
            if (xVar.code != 200) {
                f(xVar.err);
                return;
            }
            MainApplication.f6868r.r().level = xVar.data;
            MainApplication.f6868r.x();
            C0226r.this.m();
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$k */
    class k extends g4.e {
        k() {
        }

        @Override // g4.e
        protected void a(View view) {
            C0226r.this.a();
            C0226r.this.f8869b.N0(Q8ZRX.class);
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$l */
    class l extends g4.e {
        l() {
        }

        @Override // g4.e
        public void a(View view) {
            C0226r.this.f8869b.N0(Fr0m1CD.class);
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$m */
    class m extends g4.e {
        m() {
        }

        @Override // g4.e
        public void a(View view) {
            C0226r.this.f8869b.N0(NWkqT.class);
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$n */
    class n extends g4.e {
        n() {
        }

        @Override // g4.e
        public void a(View view) {
            C0226r.this.f8869b.N0(CfTs9fWO.class);
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$o */
    class o extends g4.e {
        o() {
        }

        @Override // g4.e
        public void a(View view) {
            C0226r.this.f8869b.N0(Erz2upqUN.class);
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$p */
    class p extends g4.e {
        p() {
        }

        @Override // g4.e
        protected void a(View view) {
            C0226r.this.a();
            C0226r.this.f8869b.N0(CLMOi1Z.class);
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$q */
    class q extends g4.e {
        q() {
        }

        @Override // g4.e
        public void a(View view) {
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$r, reason: collision with other inner class name */
    class C0135r extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ZIgnJ f8906d;

        /* JADX INFO: renamed from: com.secret.prettyhezi.r$r$a */
        class a extends t.g {
            a(Yclh4J3zF yclh4J3zF) {
                super(yclh4J3zF);
            }

            @Override // com.secret.prettyhezi.t.g
            public void g(String str) {
                z zVar = (z) com.secret.prettyhezi.f.d(str, z.class);
                if (zVar.code != 200) {
                    f(zVar.err);
                    return;
                }
                a0 a0VarR = MainApplication.f6868r.r();
                a0VarR.upload = true;
                a0VarR.is_up = false;
                MainApplication.f6868r.A(a0VarR);
                this.f9252a.N0(WThecgSfT.class);
                C0226r.this.h();
            }
        }

        C0135r(ZIgnJ zIgnJ) {
            this.f8906d = zIgnJ;
        }

        @Override // g4.e
        public void a(View view) {
            a0 a0VarR = MainApplication.f6868r.r();
            if (a0VarR.upload) {
                this.f8906d.N0(WThecgSfT.class);
                C0226r.this.h();
            } else if (a0VarR.is_up) {
                this.f8906d.J0();
                com.secret.prettyhezi.j.o(com.secret.prettyhezi.Server.v.f7323a + "/user/upuser/json", true, new a(this.f8906d));
            }
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$s */
    class s extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ZIgnJ f8909d;

        s(ZIgnJ zIgnJ) {
            this.f8909d = zIgnJ;
        }

        @Override // g4.e
        public void a(View view) {
            if (MainApplication.f6868r.r() == null) {
                this.f8909d.N0(CfTs9fWO.class);
            } else {
                this.f8909d.N0(YejsEebRJ.class);
                C0226r.this.h();
            }
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$t */
    class t extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ZIgnJ f8911d;

        t(ZIgnJ zIgnJ) {
            this.f8911d = zIgnJ;
        }

        @Override // g4.e
        public void a(View view) {
            ZIgnJ zIgnJ;
            Class cls;
            if (MainApplication.f6868r.r() == null) {
                zIgnJ = this.f8911d;
                cls = JQqz5C.class;
            } else {
                zIgnJ = this.f8911d;
                cls = Did3OM.class;
            }
            zIgnJ.N0(cls);
            C0226r.this.h();
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$u */
    class u extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ZIgnJ f8913d;

        u(ZIgnJ zIgnJ) {
            this.f8913d = zIgnJ;
        }

        @Override // g4.e
        public void a(View view) {
            if (!MainApplication.f6868r.r().isa) {
                this.f8913d.A("正在开发中");
            } else {
                if (this.f8913d.Y()) {
                    return;
                }
                this.f8913d.N0(QYcbE.class);
            }
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$v */
    class v extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ZIgnJ f8915d;

        v(ZIgnJ zIgnJ) {
            this.f8915d = zIgnJ;
        }

        @Override // g4.e
        public void a(View view) {
            this.f8915d.N0(Fr0m1CD.class);
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$w */
    class w extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ZIgnJ f8917d;

        w(ZIgnJ zIgnJ) {
            this.f8917d = zIgnJ;
        }

        @Override // g4.e
        public void a(View view) {
            this.f8917d.N0(O0icrqwX.class);
            C0226r.this.h();
        }
    }

    /* JADX INFO: renamed from: com.secret.prettyhezi.r$x */
    static class x extends com.secret.prettyhezi.Server.w {
        public a0.f data;

        x() {
        }
    }

    public C0226r(ZIgnJ zIgnJ) {
        super(zIgnJ);
        this.f8872e = null;
        this.f8873f = null;
        this.f8874g = null;
        this.f8875h = null;
        this.f8876i = null;
        this.f8877j = null;
        this.f8878k = null;
        this.f8879l = null;
        this.f8880m = null;
        this.f8881n = null;
        this.f8882o = null;
        this.f8869b = zIgnJ;
        this.f8871d = g4.h.r(290.0f);
        com.secret.SideMenu.c cVar = new com.secret.SideMenu.c(zIgnJ);
        this.f8870c = cVar;
        cVar.setMode(0);
        this.f8870c.setTouchModeAbove(1);
        this.f8870c.setTouchModeBehind(1);
        this.f8870c.setShadowWidth(0);
        this.f8870c.setBehindOffset(zIgnJ.o().x - this.f8871d);
        this.f8870c.setFadeDegree(0.35f);
        this.f8870c.e(zIgnJ, 1);
        this.f8870c.setMenu(this);
        setBackgroundColor(-1);
        setOrientation(1);
        setGravity(1);
        setOnClickListener(new q());
        LinearLayout linearLayout = new LinearLayout(zIgnJ);
        this.f8872e = linearLayout;
        linearLayout.setOrientation(0);
        this.f8872e.setBackgroundColor(Color.parseColor("#171616"));
        this.f8872e.setGravity(17);
        addView(this.f8872e, new LinearLayout.LayoutParams(-1, -2));
        RelativeLayout relativeLayout = new RelativeLayout(zIgnJ);
        addView(relativeLayout, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        relativeLayout.setBackgroundColor(Color.parseColor("#e1e1e1"));
        ScrollView scrollView = new ScrollView(zIgnJ);
        scrollView.setVerticalScrollBarEnabled(false);
        relativeLayout.addView(scrollView, new RelativeLayout.LayoutParams(-1, -1));
        View view = new View(zIgnJ);
        view.setBackgroundResource(R.drawable.ic_shadow);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(13.0f), -1);
        layoutParams.addRule(11, -1);
        relativeLayout.addView(view, layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(zIgnJ);
        this.f8883p = linearLayout2;
        linearLayout2.setPadding(0, g4.h.r(0.0f), 0, 0);
        scrollView.addView(this.f8883p, new FrameLayout.LayoutParams(-1, -2));
        this.f8883p.setOrientation(1);
        com.secret.prettyhezi.s sVar = new com.secret.prettyhezi.s(zIgnJ, this);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.bottomMargin = g4.h.r(10.0f);
        this.f8883p.addView(sVar, layoutParams2);
        LinearLayout linearLayoutF = f(this.f8883p, R.drawable.ic_my_downloads, g(R.string.my_uploads));
        this.f8875h = linearLayoutF;
        linearLayoutF.getChildAt(0).setRotation(90.0f);
        this.f8875h.setOnClickListener(new C0135r(zIgnJ));
        f(this.f8883p, R.drawable.ic_my_downloads, g(R.string.Downloads)).setOnClickListener(new s(zIgnJ));
        this.f8879l = f(this.f8883p, R.drawable.ic_feedback, g(R.string.BulletinAndSuggest));
        this.f8880m = new com.secret.prettyhezi.controls.y(zIgnJ);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(g4.h.r(24.0f), g4.h.r(20.0f));
        layoutParams3.leftMargin = g4.h.r(4.0f);
        this.f8879l.addView(this.f8880m, layoutParams3);
        this.f8879l.setOnClickListener(new t(zIgnJ));
        LinearLayout linearLayoutF2 = f(this.f8883p, R.drawable.ic_my_application, "金币游戏");
        linearLayoutF2.setOnClickListener(new u(zIgnJ));
        if (MainApplication.f6868r.r().isa) {
            ((TextView) linearLayoutF2.getChildAt(1)).setTextColor(-65536);
        }
        f(this.f8883p, R.drawable.ic_share, g(R.string.ShareToFriends)).setOnClickListener(new v(zIgnJ));
        f(this.f8883p, R.drawable.ic_help, g(R.string.FAQ)).setOnClickListener(new w(zIgnJ));
        f(this.f8883p, R.drawable.ic_settings, g(R.string.Settings)).setOnClickListener(new a(zIgnJ));
        j();
        this.f8870c.setOnOpenListener(new b(zIgnJ));
    }

    private void k() {
        this.f8872e.removeAllViews();
        a0 a0VarR = MainApplication.f6868r.r();
        if (a0VarR == null) {
            this.f8872e.setOrientation(0);
            TextView textViewB = g4.d.b(this.f8869b, 16.0f, Color.parseColor("#b9b9b9"), g(R.string.sign_in));
            textViewB.setGravity(17);
            textViewB.setBackground(g4.h.d(g4.h.c(Color.parseColor("#171616"), 5.0f, Color.parseColor("#717070"), 0.5f), g4.h.c(Color.parseColor("#3d3d3d"), 5.0f, Color.parseColor("#717070"), 0.5f)));
            TextView textViewB2 = g4.d.b(this.f8869b, 16.0f, Color.parseColor("#171616"), g(R.string.sign_up));
            textViewB2.setBackground(g4.h.d(g4.h.c(Color.parseColor("#c6c6c6"), 5.0f, Color.parseColor("#717070"), 0.5f), g4.h.c(Color.parseColor("#818181"), 5.0f, Color.parseColor("#717070"), 0.5f)));
            textViewB2.setGravity(17);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(96.0f), g4.h.r(40.0f));
            int iR = g4.h.r(13.0f);
            layoutParams.bottomMargin = iR;
            layoutParams.topMargin = iR;
            this.f8872e.addView(textViewB, layoutParams);
            textViewB.setOnClickListener(new n());
            if (MainApplication.f6868r.c()) {
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(96.0f), g4.h.r(40.0f));
                layoutParams2.leftMargin = g4.h.r(16.0f);
                this.f8872e.addView(textViewB2, layoutParams2);
                textViewB2.setOnClickListener(new o());
            }
            this.f8872e.setOnClickListener(null);
            return;
        }
        this.f8872e.setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(this.f8869b);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        this.f8872e.addView(linearLayout, new LinearLayout.LayoutParams(-1, g4.h.r(56.0f)));
        com.secret.prettyhezi.View.d dVar = new com.secret.prettyhezi.View.d(this.f8869b);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(g4.h.r(40.0f), g4.h.r(40.0f));
        layoutParams3.leftMargin = g4.h.r(15.0f);
        layoutParams3.rightMargin = g4.h.r(12.0f);
        linearLayout.addView(dVar, layoutParams3);
        linearLayout.addView(g4.d.b(this.f8869b, 16.0f, Color.parseColor("#9a9a9a"), MainApplication.f6868r.r().nickname), new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textViewC = g4.d.c(this.f8869b, 12, -16777216, "APK备份&分享", 17);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(g4.h.r(90.0f), g4.h.r(32.0f));
        layoutParams4.rightMargin = g4.h.r(12.0f);
        linearLayout.addView(textViewC, layoutParams4);
        textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#fcfcfc"), 5.0f), g4.h.b(Color.parseColor("#8c8c8c"), 5.0f)));
        textViewC.setOnClickListener(new l());
        linearLayout.setOnClickListener(new m());
        LinearLayout linearLayout2 = new LinearLayout(this.f8869b);
        this.f8873f = linearLayout2;
        linearLayout2.setOrientation(0);
        this.f8873f.setGravity(16);
        this.f8873f.setPadding(g4.h.r(15.0f), g4.h.r(0.0f), g4.h.r(12.0f), g4.h.r(6.0f));
        this.f8872e.addView(this.f8873f, new LinearLayout.LayoutParams(-1, -2));
        n();
        if (a0VarR.grade > 0) {
            LinearLayout linearLayout3 = new LinearLayout(this.f8869b);
            this.f8874g = linearLayout3;
            linearLayout3.setOrientation(0);
            this.f8874g.setGravity(16);
            this.f8874g.setBackground(g4.h.d(g4.h.b(Color.parseColor("#fcfcfc"), 5.0f), g4.h.b(Color.parseColor("#8c8c8c"), 5.0f)));
            this.f8874g.setPadding(g4.h.r(5.0f), g4.h.r(5.0f), g4.h.r(5.0f), g4.h.r(5.0f));
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams5.leftMargin = g4.h.r(15.0f);
            layoutParams5.rightMargin = g4.h.r(12.0f);
            layoutParams5.topMargin = g4.h.r(4.0f);
            layoutParams5.bottomMargin = g4.h.r(8.0f);
            this.f8872e.addView(this.f8874g, layoutParams5);
            m();
        }
    }

    public void a() {
        this.f8870c.i();
    }

    public boolean b() {
        return this.f8870c.g();
    }

    public void c() {
        this.f8870c.k();
    }

    public void d() {
        TextView textView = this.f8882o;
        if (textView != null) {
            removeView(textView);
            this.f8882o = null;
        }
        a0 a0VarR = MainApplication.f6868r.r();
        if (a0VarR == null || !a0VarR.HasForgetBindDevice()) {
            return;
        }
        this.f8882o = g4.d.c(this.f8869b, 14, -65536, "你已挂失绑定设备\n若非本人操作，请取消", 17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(50.0f));
        this.f8882o.setBackgroundColor(-1);
        addView(this.f8882o, 1, layoutParams);
        this.f8882o.setOnClickListener(new p());
    }

    public void e() {
        String str;
        TextView textView = this.f8881n;
        if (textView != null) {
            removeView(textView);
            this.f8881n = null;
        }
        a0 a0VarR = MainApplication.f6868r.r();
        if (a0VarR == null || !a0VarR.HasForgetExchangePassword()) {
            return;
        }
        if (a0VarR.IsTimeToResetExchangePassword()) {
            str = "你已挂失支付密码，\n现在可以重置";
        } else {
            Date date = new Date(a0VarR.fp.created_at * 1000);
            str = "你已挂失支付密码,\n" + String.format("%02d月%02d日%02d时%02d分", Integer.valueOf(date.getMonth() + 1), Integer.valueOf(date.getDate()), Integer.valueOf(date.getHours()), Integer.valueOf(date.getMinutes())) + "后可以重置";
        }
        this.f8881n = g4.d.c(this.f8869b, 14, -65536, str, 17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(50.0f));
        this.f8881n.setBackgroundColor(-1);
        addView(this.f8881n, 1, layoutParams);
        this.f8881n.setOnClickListener(new k());
    }

    public LinearLayout f(LinearLayout linearLayout, int i6, String str) {
        LinearLayout linearLayout2 = new LinearLayout(this.f8869b);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setBackground(g4.h.f(0, Color.parseColor("#a4a4a4")));
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, g4.h.r(42.0f)));
        com.secret.prettyhezi.controls.z zVar = new com.secret.prettyhezi.controls.z(this.f8869b, i6);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(24.0f), g4.h.r(22.5f));
        layoutParams.leftMargin = g4.h.r(21.0f);
        layoutParams.rightMargin = g4.h.r(16.0f);
        linearLayout2.addView(zVar, layoutParams);
        linearLayout2.addView(g4.d.b(this.f8869b, 16.0f, Color.parseColor("#212121"), str), new LinearLayout.LayoutParams(-2, -2));
        return linearLayout2;
    }

    String g(int i6) {
        return this.f8869b.t0(i6);
    }

    void h() {
        postDelayed(new c(), 200L);
    }

    public void i() {
        if (MainApplication.f6868r.r().grade == 0) {
            return;
        }
        com.secret.prettyhezi.j.m(com.secret.prettyhezi.Server.v.f7323a + "user/level/json", new j(this.f8869b));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j() {
        boolean z5;
        k();
        a0 a0VarR = MainApplication.f6868r.r();
        TextView textView = (TextView) this.f8879l.getChildAt(1);
        if (a0VarR != null) {
            textView.setText(g(R.string.BulletinAndMessage));
            if (MainApplication.f6872v != null) {
                this.f8880m.b(r2.GetTotalCount());
            }
        } else {
            textView.setText(g(R.string.BulletinAndSuggest));
            this.f8880m.b(0L);
        }
        if (a0VarR == null) {
            this.f8875h.setVisibility(8);
        } else if (a0VarR.upload) {
            ((TextView) this.f8875h.getChildAt(1)).setText(g(R.string.my_uploads));
            this.f8875h.setVisibility(0);
        } else if (a0VarR.is_up) {
            int iD = g4.f.a().d("lastShowAskUploadTime", 0);
            int iCurrentTimeMillis = (int) (((System.currentTimeMillis() / 1000) / 3600) / 24);
            if (iCurrentTimeMillis - iD >= 30) {
                g4.f.a().o("lastShowAskUploadTime", iCurrentTimeMillis);
            } else {
                if (iCurrentTimeMillis != iD) {
                    z5 = false;
                }
                if (!z5) {
                    this.f8875h.setVisibility(0);
                    TextView textView2 = (TextView) this.f8875h.getChildAt(1);
                    textView2.setText("申请上传");
                    textView2.setTextColor(-65536);
                }
            }
            z5 = true;
            if (!z5) {
            }
        }
        if (IfiGsMFRT.f6777z && a0VarR != null) {
            if (a0VarR.mas && this.f8876i == null) {
                LinearLayout linearLayoutF = f(this.f8883p, R.drawable.ic_examine, abc.ams("s0"));
                this.f8876i = linearLayoutF;
                linearLayoutF.setOnClickListener(new d());
            }
            if (a0VarR.rer && this.f8877j == null) {
                LinearLayout linearLayoutF2 = f(this.f8883p, R.drawable.ic_examine, abc.ams("s2"));
                this.f8877j = linearLayoutF2;
                linearLayoutF2.setOnClickListener(new e());
            }
            if (a0VarR.isb && this.f8878k == null) {
                LinearLayout linearLayoutF3 = f(this.f8883p, R.drawable.ic_examine, abc.ams("s3"));
                this.f8878k = linearLayoutF3;
                linearLayoutF3.setOnClickListener(new f());
            }
        }
    }

    public void l() {
        int iGetTotalCount = com.secret.prettyhezi.Server.r.GetNoticeVersion() > g4.f.a().d(com.secret.prettyhezi.Server.r.keyCheckedNoticeVersion, 0) ? 1 : 0;
        d.a aVar = MainApplication.f6872v;
        if (aVar != null) {
            iGetTotalCount += aVar.GetTotalCount();
        }
        this.f8880m.b(iGetTotalCount + com.secret.prettyhezi.message.c.e());
    }

    void m() {
        if (MainApplication.f6868r.r().grade == 0) {
            return;
        }
        this.f8874g.removeAllViews();
        a0 a0VarR = MainApplication.f6868r.r();
        if (a0VarR == null || a0VarR.level == null) {
            this.f8874g.setVisibility(8);
            return;
        }
        this.f8874g.addView(g4.d.b(this.f8869b, 14.0f, Color.parseColor("#333333"), "经验值:" + a0VarR.level.exp + " 等级:" + a0VarR.level.level + " >"), new LinearLayout.LayoutParams(-2, -2));
        this.f8874g.setOnClickListener(new i());
    }

    public void n() {
        this.f8873f.removeAllViews();
        if (MainApplication.f6868r.r().grade <= 0) {
            this.f8873f.addView(g4.d.b(this.f8869b, 14.0f, -65536, "非正式会员只能使用部分功能"), new LinearLayout.LayoutParams(-2, -2));
            this.f8873f.setOnClickListener(new h());
            return;
        }
        float f6 = 14;
        this.f8873f.addView(g4.d.b(this.f8869b, f6, Color.parseColor("#9a9a9a"), this.f8869b.t0(R.string.Score) + ": "), new LinearLayout.LayoutParams(-2, -2));
        a0.e eVar = MainApplication.f6868r.r().integral;
        double d6 = eVar.last;
        StringBuilder sb = new StringBuilder();
        sb.append(d6 < 0.0d ? "-" : k5.d.ANY_NON_NULL_MARKER);
        sb.append(g4.h.F(Math.abs(d6)));
        String string = sb.toString();
        this.f8873f.addView(g4.d.b(this.f8869b, f6, Color.parseColor("#9a9a9a"), g4.h.F(eVar.all) + "(" + string + ")"), new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.f8873f.setOnClickListener(new g());
        TextView textViewC = g4.d.c(this.f8869b, 16, Color.parseColor("#000000"), this.f8869b.t0(R.string.ScoreAndAccess), 17);
        this.f8873f.addView(textViewC, new LinearLayout.LayoutParams(g4.h.r(110.0f), g4.h.r(32.0f)));
        textViewC.setBackground(g4.h.d(g4.h.b(Color.parseColor("#fcfcfc"), 5.0f), g4.h.b(Color.parseColor("#8c8c8c"), 5.0f)));
    }
}
