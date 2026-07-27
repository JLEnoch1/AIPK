package com.secret.prettyhezi;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.secret.prettyhezi.Device.a;
import com.secret.prettyhezi.Server.d0;
import com.secret.prettyhezi.Server.j;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Upload.BaAmY;
import com.secret.prettyhezi.Upload.XZRSIRnHS;
import com.secret.prettyhezi.Upload.j;
import com.secret.prettyhezi.User.Ticket.O3FiaPAJ;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.controls.z;
import com.secret.prettyhezi.share.Fr0m1CD;
import com.secret.prettyhezi.share.HYAOV;
import com.secret.prettyhezi.t;
import java.io.Serializable;
import java.util.HashSet;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class EkHbSOqG extends QxCkV {
    TextView A;
    RelativeLayout B;
    com.secret.prettyhezi.View.g C;
    TextView D;
    LinearLayout E;
    TextView F;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f6263r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f6264s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public com.secret.prettyhezi.Server.j f6265t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    LinearLayout f6266u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    ScrollView f6267v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public LinearLayout f6268w;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    TextView f6271z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public TextView f6269x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public TextView f6270y = null;
    protected com.secret.AD.d G = null;
    LinearLayout H = null;
    TextView I = null;
    protected com.secret.prettyhezi.View.m J = null;
    HashSet K = new HashSet();
    int L = 0;
    o.a M = null;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            EkHbSOqG ekHbSOqG = EkHbSOqG.this;
            ekHbSOqG.O0(NoVpG.class, ekHbSOqG.f6265t.cl.id);
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            EkHbSOqG.this.n1();
        }
    }

    class c extends t.g {
        c(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            o oVar = (o) com.secret.prettyhezi.f.d(str, o.class);
            if (oVar.code != 200) {
                f(oVar.err);
                return;
            }
            EkHbSOqG ekHbSOqG = EkHbSOqG.this;
            o.a aVar = oVar.data;
            ekHbSOqG.L = aVar.pages;
            ekHbSOqG.M = aVar;
            ekHbSOqG.v1();
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Yclh4J3zF yclh4J3zFJ = g4.h.j();
            EkHbSOqG ekHbSOqG = EkHbSOqG.this;
            if (yclh4J3zFJ != ekHbSOqG) {
                ekHbSOqG.H.removeView(ekHbSOqG.J);
                EkHbSOqG.this.J = null;
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Yclh4J3zF yclh4J3zFJ = g4.h.j();
            EkHbSOqG ekHbSOqG = EkHbSOqG.this;
            if (yclh4J3zFJ == ekHbSOqG) {
                ekHbSOqG.v1();
            }
        }
    }

    class f extends g4.e {
        f() {
        }

        @Override // g4.e
        public void a(View view) {
            Intent intent = new Intent(EkHbSOqG.this, (Class<?>) BaAmY.class);
            Bundle bundle = new Bundle();
            bundle.putInt("type", EkHbSOqG.this.f6263r);
            bundle.putLong("id", EkHbSOqG.this.f6264s);
            bundle.putLong("extra", EkHbSOqG.this.f6265t.ct);
            intent.putExtras(bundle);
            EkHbSOqG.this.startActivity(intent);
        }
    }

    class g extends g4.e {
        g() {
        }

        @Override // g4.e
        public void a(View view) {
            EkHbSOqG.this.N0(Fr0m1CD.class);
        }
    }

    class h extends g4.e {

        class a extends Yclh4J3zF.s {
            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                EkHbSOqG.this.finish();
            }
        }

        h() {
        }

        @Override // g4.e
        public void a(View view) {
            EkHbSOqG ekHbSOqG = EkHbSOqG.this;
            j.a aVar = ekHbSOqG.f6263r == 2 ? com.secret.prettyhezi.Upload.j.f7615a : com.secret.prettyhezi.Upload.j.f7616b;
            aVar.a((d0) ekHbSOqG.f6265t);
            if (aVar.f7618b == null) {
                EkHbSOqG ekHbSOqG2 = EkHbSOqG.this;
                ekHbSOqG2.E(ekHbSOqG2.f6263r == 2 ? "请找到另一与此视频重复的短视频并举报" : "请找到另一与此视频重复的长视频并举报", new a(), false);
            } else {
                EkHbSOqG.this.f6270y.setVisibility(8);
                EkHbSOqG ekHbSOqG3 = EkHbSOqG.this;
                ekHbSOqG3.P0(XZRSIRnHS.class, 0L, ekHbSOqG3.f6263r);
            }
        }
    }

    class i extends g4.e {
        i() {
        }

        @Override // g4.e
        public void a(View view) {
            EkHbSOqG ekHbSOqG = EkHbSOqG.this;
            T8qahoxN.T0(ekHbSOqG, ekHbSOqG.f6264s, com.secret.prettyhezi.g.a(ekHbSOqG.f6263r));
        }
    }

    class j extends t.g {
        j(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            if (EkHbSOqG.this.isDestroyed() || EkHbSOqG.this.isFinishing()) {
                return;
            }
            EkHbSOqG.this.i1(str);
        }
    }

    class k implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f6283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.controls.x f6284b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f6285c;

        k(Yclh4J3zF yclh4J3zF, com.secret.prettyhezi.controls.x xVar, boolean z5) {
            this.f6283a = yclh4J3zF;
            this.f6284b = xVar;
            this.f6285c = z5;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
        /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
        @Override // com.secret.prettyhezi.controls.x.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a(int i6) {
            Yclh4J3zF yclh4J3zF;
            Class cls;
            if (!this.f6283a.j(this.f6284b)) {
                return;
            }
            if (i6 != 1) {
                if (i6 == 2) {
                    yclh4J3zF = this.f6283a;
                    cls = HYAOV.class;
                }
                if (this.f6285c) {
                    return;
                }
                this.f6283a.finish();
                return;
            }
            yclh4J3zF = this.f6283a;
            cls = O3FiaPAJ.class;
            yclh4J3zF.N0(cls);
            if (this.f6285c) {
            }
        }
    }

    class l extends g4.e {
        l() {
        }

        @Override // g4.e
        protected void a(View view) {
            EkHbSOqG.this.k1();
        }
    }

    class m extends Yclh4J3zF.s {

        class a implements a.g {

            /* JADX INFO: renamed from: com.secret.prettyhezi.EkHbSOqG$m$a$a, reason: collision with other inner class name */
            class C0077a extends t.g {
                C0077a(Yclh4J3zF yclh4J3zF) {
                    super(yclh4J3zF);
                }

                @Override // com.secret.prettyhezi.t.g
                public void g(String str) {
                    MainApplication.f6868r.m().f(EkHbSOqG.this.f6263r);
                    if (EkHbSOqG.this.isDestroyed() || EkHbSOqG.this.isFinishing()) {
                        return;
                    }
                    EkHbSOqG.this.l1(str);
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.Device.a.g
            public void a(String str) {
                com.secret.prettyhezi.j.r(com.secret.prettyhezi.Server.v.f7323a + EkHbSOqG.this.g1(), new v.g(EkHbSOqG.this.f6264s), true, new C0077a(EkHbSOqG.this));
            }
        }

        m() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            com.secret.prettyhezi.Device.a.b(EkHbSOqG.this, new a());
        }
    }

    class n implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.controls.x f6290a;

        n(com.secret.prettyhezi.controls.x xVar) {
            this.f6290a = xVar;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            if (EkHbSOqG.this.j(this.f6290a) && i6 == 1) {
                EkHbSOqG.this.startActivity(new Intent(EkHbSOqG.this, (Class<?>) HYAOV.class));
                EkHbSOqG.this.finish();
            }
        }
    }

    public class o extends com.secret.prettyhezi.Server.w {
        public a data;

        public class a implements Serializable {
            public com.secret.prettyhezi.Server.d[] items;
            public int pages;

            public a() {
            }
        }

        public o() {
        }
    }

    public static Class a1(int i6) {
        if (com.secret.prettyhezi.g.c(i6)) {
            return JHRkvG.class;
        }
        if (i6 == 2) {
            return WV6yEmE.class;
        }
        if (i6 == 3) {
            return EhFmSgT.class;
        }
        if (i6 == 4) {
            return B0xzEmZ.class;
        }
        if (i6 == 5) {
            return VOGkBN.class;
        }
        if (i6 != 7) {
            return null;
        }
        return BbNzcWfxR.class;
    }

    public static void s1(Yclh4J3zF yclh4J3zF, String str, boolean z5) {
        com.secret.prettyhezi.controls.x xVar = new com.secret.prettyhezi.controls.x(yclh4J3zF);
        xVar.f(str);
        xVar.d(new String[]{yclh4J3zF.t0(R.string.cancel), "使用权限卡", "开通权限"}, new k(yclh4J3zF, xVar, z5));
        yclh4J3zF.y(xVar, null, false);
    }

    public static void t1(Yclh4J3zF yclh4J3zF, boolean z5) {
        s1(yclh4J3zF, "需要热门权限才能观看本内容，使用超级浏览权限卡或开通热门权限无限制观看。", z5);
    }

    void T0() {
        if (com.secret.prettyhezi.Game.c.a() && (!com.secret.AD.c.b(5) || Math.random() > 0.75d)) {
            com.secret.prettyhezi.Game.d dVar = new com.secret.prettyhezi.Game.d(this);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dVar.f());
            layoutParams.topMargin = g4.h.r(6.0f);
            this.f6268w.addView(dVar, layoutParams);
            return;
        }
        if (com.secret.AD.c.b(5)) {
            com.secret.AD.d dVar2 = new com.secret.AD.d(this, 5);
            this.G = dVar2;
            dVar2.g();
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, this.G.f());
            layoutParams2.topMargin = g4.h.r(6.0f);
            this.f6268w.addView(this.G, layoutParams2);
        }
    }

    void U0() {
        LinearLayout linearLayout = new LinearLayout(this);
        this.H = linearLayout;
        linearLayout.setOrientation(1);
        this.f6268w.addView(this.H, new LinearLayout.LayoutParams(-1, -2));
        W(this.H, Color.parseColor("#cccccc"), 0.5f, 0, 2);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setBackgroundColor(Color.parseColor("#dddddd"));
        this.H.addView(linearLayout2, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewB = g4.d.b(this, 16.0f, -16777216, String.format(t0(R.string.CollectedByBoxesFormat), d1()));
        textViewB.setGravity(19);
        textViewB.setPadding(g4.h.r(12.0f), 0, 0, 0);
        linearLayout2.addView(textViewB, new LinearLayout.LayoutParams(0, g4.h.r(40.0f), 1.0f));
        this.I = g4.d.c(this, 14, -65536, t0(R.string.Switch), 17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(80.0f), g4.h.r(32.0f));
        layoutParams.rightMargin = g4.h.r(8.0f);
        int iR = g4.h.r(6.0f);
        layoutParams.bottomMargin = iR;
        layoutParams.topMargin = iR;
        this.I.setBackground(g4.h.b(-1, 8.0f));
        linearLayout2.addView(this.I, layoutParams);
        this.I.setOnClickListener(new b());
        W(this.H, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        n1();
    }

    void V0() {
        LinearLayout linearLayout = new LinearLayout(this);
        this.E = linearLayout;
        linearLayout.setOrientation(0);
        this.E.setGravity(16);
        this.E.setPadding(g4.h.r(6.0f), 0, g4.h.r(6.0f), 0);
        this.f6268w.addView(this.E, new LinearLayout.LayoutParams(-1, -2));
        this.E.addView(g4.d.b(this, 12.0f, Color.parseColor("#333333"), "该内容最早由此盒子收藏："), new LinearLayout.LayoutParams(-2, -2));
        TextView textViewA = g4.d.a(this, 14.0f, -65536);
        this.F = textViewA;
        textViewA.setPadding(g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f));
        this.F.setOnClickListener(new a());
        this.E.addView(this.F, new LinearLayout.LayoutParams(-2, -2));
        this.E.setVisibility(8);
    }

    public void W0() {
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.B = relativeLayout;
        relativeLayout.setPadding(g4.h.r(8.0f), g4.h.r(4.0f), g4.h.r(12.0f), g4.h.r(4.0f));
        this.f6268w.addView(this.B, new LinearLayout.LayoutParams(-1, g4.h.r(32.0f)));
        TextView textViewB = g4.d.b(this, 12.0f, -16777216, "ID:" + this.f6264s);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15, -1);
        this.B.addView(textViewB, layoutParams);
        this.C = new com.secret.prettyhezi.View.g(this, 0);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, com.secret.prettyhezi.View.g.b());
        layoutParams2.addRule(15, -1);
        layoutParams2.leftMargin = g4.h.r(72.0f);
        this.B.addView(this.C, layoutParams2);
        this.D = g4.d.a(this, 12.0f, Color.parseColor("#888888"));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(15, -1);
        layoutParams3.addRule(11, -1);
        this.B.addView(this.D, layoutParams3);
    }

    void X0() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        this.f6268w.addView(linearLayout, this.f6263r == 3 ? 0 : -1, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewA = g4.d.a(this, 14.0f, -16777216);
        this.f6271z = textViewA;
        textViewA.setPadding(g4.h.r(4.0f), g4.h.r(4.0f), g4.h.r(2.0f), g4.h.r(4.0f));
        this.f6271z.setGravity(16);
        linearLayout.addView(this.f6271z, new LinearLayout.LayoutParams(-1, -2));
        TextView textViewA2 = g4.d.a(this, 14.0f, -16777216);
        this.A = textViewA2;
        textViewA2.setPadding(g4.h.r(4.0f), 0, g4.h.r(2.0f), 0);
        linearLayout.addView(this.A, new LinearLayout.LayoutParams(-1, -2));
    }

    protected void Y0() {
    }

    TextView Z0(String str) {
        m1();
        TextView textViewC = g4.d.c(this, 14, -65536, str, 17);
        textViewC.setBackground(g4.h.d(g4.h.c(-256, 5.0f, -16777216, 1.0f), g4.h.c(-7829368, 5.0f, -16777216, 1.0f)));
        textViewC.setPadding(g4.h.r(6.0f), 0, g4.h.r(6.0f), 0);
        textViewC.setMinWidth(g4.h.r(80.0f));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, g4.h.r(46.0f));
        layoutParams.addRule(13, -1);
        this.B.addView(textViewC, layoutParams);
        return textViewC;
    }

    public String b1() {
        return com.secret.prettyhezi.g.b(this.f6263r) + "/show/json?id=" + this.f6264s;
    }

    protected int c1() {
        return Math.min(g4.h.r(320.0f), (o().y * 6) / 10);
    }

    protected String d1() {
        int i6;
        int i7 = this.f6263r;
        if (i7 == 1) {
            return t0(R.string.Image);
        }
        if (i7 == 6) {
            i6 = R.string.Gallery;
        } else if (i7 == 7) {
            i6 = R.string.Audios;
        } else if (i7 == 2) {
            i6 = R.string.ShortVideo;
        } else if (i7 == 4) {
            i6 = R.string.Film;
        } else if (i7 == 3) {
            i6 = R.string.Novel;
        } else {
            if (i7 != 5) {
                return t0(R.string.Image);
            }
            i6 = R.string.LongVideo;
        }
        return t0(i6);
    }

    String e1() {
        String str;
        if (this.f6265t.f7317p2) {
            str = "兑换精华上传权限";
        } else {
            str = g4.h.F(this.f6265t.sc) + "积分解锁";
        }
        return str + f1();
    }

    String f1() {
        return HttpUrl.FRAGMENT_ENCODE_SET;
    }

    public String g1() {
        return com.secret.prettyhezi.g.b(this.f6263r) + "/unlock/json";
    }

    void h1() {
        View zVar;
        View.OnClickListener hVar;
        RelativeLayout relativeLayoutM = M(this.f6266u);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(11, -1);
        relativeLayoutM.addView(linearLayout, layoutParams);
        int i6 = this.f6263r;
        if (i6 != 3 && i6 != 7 && i6 != 4) {
            TextView textViewB = g4.d.b(this, 14.0f, -1, "举报有奖");
            this.f6269x = textViewB;
            textViewB.setGravity(17);
            this.f6269x.setBackground(g4.h.d(g4.h.b(-65536, 4.0f), g4.h.b(Color.parseColor("#aa0000"), 4.0f)));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(66.0f), g4.h.r(30.0f));
            layoutParams2.rightMargin = g4.h.r(12.0f);
            linearLayout.addView(this.f6269x, layoutParams2);
            this.f6269x.setOnClickListener(new f());
        }
        int i7 = this.f6263r;
        if (i7 != 2 && i7 != 5) {
            if (MainApplication.f6868r.a()) {
                zVar = new z(this, R.drawable.ic_share);
                int iR = g4.h.r(8.0f);
                zVar.setPadding(iR, iR, iR, iR);
                zVar.setBackground(g4.h.d(null, g4.h.b(Color.parseColor("#cccccc"), 4.0f)));
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(g4.h.r(42.0f), g4.h.r(42.0f));
                layoutParams3.rightMargin = g4.h.r(18.0f);
                layoutParams3.leftMargin = g4.h.r(6.0f);
                linearLayout.addView(zVar, layoutParams3);
                hVar = new g();
            }
            TextView textViewB2 = g4.d.b(this, 14.0f, -1, t0(R.string.collect));
            textViewB2.setGravity(17);
            textViewB2.setBackground(g4.h.d(g4.h.b(-65536, 4.0f), g4.h.b(Color.parseColor("#aa0000"), 4.0f)));
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(g4.h.r(58.0f), g4.h.r(30.0f));
            layoutParams4.rightMargin = g4.h.r(18.0f);
            linearLayout.addView(textViewB2, layoutParams4);
            textViewB2.setOnClickListener(new i());
        }
        TextView textViewB3 = g4.d.b(this, 14.0f, -1, "举报重复视频");
        this.f6270y = textViewB3;
        textViewB3.setGravity(17);
        this.f6270y.setPadding(g4.h.r(6.0f), 0, g4.h.r(6.0f), 0);
        this.f6270y.setBackground(g4.h.d(g4.h.b(-65536, 4.0f), g4.h.b(Color.parseColor("#aa0000"), 4.0f)));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, g4.h.r(30.0f));
        layoutParams5.rightMargin = g4.h.r(12.0f);
        linearLayout.addView(this.f6270y, layoutParams5);
        this.f6270y.setVisibility(8);
        zVar = this.f6270y;
        hVar = new h();
        zVar.setOnClickListener(hVar);
        TextView textViewB22 = g4.d.b(this, 14.0f, -1, t0(R.string.collect));
        textViewB22.setGravity(17);
        textViewB22.setBackground(g4.h.d(g4.h.b(-65536, 4.0f), g4.h.b(Color.parseColor("#aa0000"), 4.0f)));
        LinearLayout.LayoutParams layoutParams42 = new LinearLayout.LayoutParams(g4.h.r(58.0f), g4.h.r(30.0f));
        layoutParams42.rightMargin = g4.h.r(18.0f);
        linearLayout.addView(textViewB22, layoutParams42);
        textViewB22.setOnClickListener(new i());
    }

    protected void i1(String str) {
    }

    public void j1() {
        TextView textView = this.f6269x;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.f6270y;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    public void k1() {
        com.secret.prettyhezi.Server.j jVar = this.f6265t;
        if (jVar.f7317p2) {
            r1();
        } else {
            q1(jVar.sc);
        }
    }

    protected void l1(String str) {
    }

    public void m1() {
        while (this.B.getChildCount() > 3) {
            this.B.removeViewAt(3);
        }
    }

    public void n1() {
        int iRandom;
        int i6 = this.L;
        int i7 = 1;
        if (i6 == 0) {
            i6 = (this.f6265t.fc / 6) - 1;
        }
        int i8 = 0;
        int i9 = -1;
        if (this.f6265t.fc < 50) {
            while (i8 < 10) {
                iRandom = ((int) (Math.random() * ((double) i6))) + 1;
                if (!this.K.contains(new Integer(iRandom))) {
                    i9 = iRandom;
                    break;
                }
                i8++;
            }
        } else {
            while (i8 < 10) {
                iRandom = i6 - ((int) ((Math.random() * ((double) i6)) / 2.0d));
                if (!this.K.contains(new Integer(iRandom))) {
                    i9 = iRandom;
                    break;
                }
                i8++;
            }
        }
        if (i9 < 0 && i6 > 0) {
            int i10 = i6;
            while (true) {
                if (i10 <= 0) {
                    break;
                }
                if (!this.K.contains(new Integer(i10))) {
                    i9 = i10;
                    break;
                }
                i10--;
            }
        }
        if (i9 > 0 && i9 <= i6) {
            i7 = i9;
        }
        this.K.add(new Integer(i7));
        o1(i7);
    }

    void o1(int i6) {
        com.secret.prettyhezi.j.m(com.secret.prettyhezi.Server.v.f7323a + "box/tips/json?t=" + this.f6263r + "&id=" + this.f6264s + "&page=" + i6, new c(this));
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        MainApplication.f6868r.u();
        BbNzcWfxR.z1(this);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f6264s = extras.getLong("id");
            int i6 = extras.getInt("type");
            this.f6263r = i6;
            if (i6 == 0) {
                return;
            }
        }
        LinearLayout linearLayoutC0 = C0(3, 4);
        this.f6266u = linearLayoutC0;
        linearLayoutC0.setBackgroundColor(-1);
        h1();
        ScrollView scrollView = new ScrollView(this);
        this.f6267v = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.f6266u.addView(this.f6267v, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        LinearLayout linearLayout = new LinearLayout(this);
        this.f6268w = linearLayout;
        linearLayout.setOrientation(1);
        this.f6268w.setGravity(1);
        this.f6267v.addView(this.f6268w, new FrameLayout.LayoutParams(-1, -2));
        Y0();
        W0();
        W(this.f6268w, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        T0();
        W(this.f6268w, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        V0();
        X0();
        p1();
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.secret.AD.d dVar = this.G;
        if (dVar != null) {
            dVar.b();
        }
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.J != null) {
            this.f6266u.postDelayed(new d(), 200L);
        }
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.M != null) {
            this.f6266u.postDelayed(new e(), 300L);
        }
    }

    void p1() {
        H0();
        com.secret.prettyhezi.j.m(com.secret.prettyhezi.Server.v.f7323a + b1(), new j(this));
    }

    public void q1(double d6) {
        String strD1 = d1();
        com.secret.prettyhezi.controls.f fVar = new com.secret.prettyhezi.controls.f(this);
        fVar.a("解锁该" + strD1 + "永久观看权限，并消耗", -16777216, 16.0f).a(g4.h.F(d6), -65536, 16.0f).a("积分感谢你的邀请人和上传内容者？", -16777216, 16.0f);
        C("解锁该" + strD1 + "永久观看权限，并消耗" + g4.h.F(d6) + "积分感谢你的邀请人和上传内容者？", new m(), true).f8603e.setText(fVar.f8442d);
    }

    void r1() {
        com.secret.prettyhezi.controls.x xVar = new com.secret.prettyhezi.controls.x(this);
        xVar.f("兑换精华上传内容权限？");
        xVar.d(new String[]{t0(R.string.cancel), t0(R.string.RedeemNow)}, new n(xVar));
        y(xVar, null, false);
    }

    void u1() {
        Z0(e1()).setOnClickListener(new l());
    }

    void v1() {
        com.secret.prettyhezi.Server.d[] dVarArr = this.M.items;
        if (dVarArr != null && dVarArr.length > 0) {
            com.secret.prettyhezi.View.m mVar = this.J;
            if (mVar != null) {
                this.H.removeView(mVar);
            }
            com.secret.prettyhezi.View.m mVar2 = new com.secret.prettyhezi.View.m(this, 100);
            this.J = mVar2;
            this.H.addView(mVar2, new LinearLayout.LayoutParams(-1, -2));
            for (com.secret.prettyhezi.Server.d dVar : this.M.items) {
                this.J.a(dVar);
            }
            this.J.c();
        }
        this.I.setVisibility(this.L <= this.K.size() ? 8 : 0);
    }

    public void w1(com.secret.prettyhezi.Server.j jVar) {
        this.f6265t = jVar;
        TextView textView = this.f6269x;
        if (textView != null) {
            textView.setVisibility(jVar.ir ? 8 : 0);
        }
        TextView textView2 = this.f6270y;
        if (textView2 != null) {
            if (jVar.ry) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                d0 d0Var = (this.f6263r == 2 ? com.secret.prettyhezi.Upload.j.f7615a : com.secret.prettyhezi.Upload.j.f7616b).f7617a;
                if (d0Var != null && d0Var.id == this.f6264s) {
                    this.f6270y.setText("请找到另一视频并举报");
                    this.f6270y.setEnabled(false);
                }
            }
        }
        this.C.c(jVar.fc);
        this.D.setText(g4.h.u(jVar.ct));
        j.a aVar = jVar.cl;
        if (aVar != null && aVar.id > 0 && !aVar.na.isEmpty() && (jVar.fc >= 199 || this.f6263r != 4)) {
            this.E.setVisibility(0);
            this.F.setText(jVar.cl.na);
        }
        x1();
        if (jVar.fc <= 0 || this.H != null) {
            return;
        }
        U0();
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF
    public void x0(com.secret.prettyhezi.Server.w wVar) {
        int i6;
        String str = wVar.err;
        if (MainApplication.f6868r.r().grade == 0 && (str.equals("LimitReached") || str.equals("PermissionDenied"))) {
            Yclh4J3zF yclh4J3zFY0 = y0();
            finish();
            com.secret.prettyhezi.User.g.k(yclh4J3zFY0, str.equals("LimitReached") ? 3 : 1);
        } else {
            if (str.equals("LimitReached")) {
                s1(this, "今日额度已用完，使用超级浏览权限卡或开通热门权限无限制观看。", true);
                return;
            }
            if (str.equals("PermissionDenied") && MainApplication.f6868r.r().grade > 0 && ((i6 = this.f6263r) == 3 || i6 == 2 || i6 == 4 || i6 == 1)) {
                t1(this, true);
            } else {
                super.x0(wVar);
            }
        }
    }

    void x1() {
        String str;
        com.secret.prettyhezi.Server.j jVar;
        String str2;
        String str3 = this.f6265t.na;
        String str4 = null;
        if (str3 == null || str3.isEmpty() || ((str2 = (jVar = this.f6265t).mt) != null && str2.contains(jVar.na))) {
            str = null;
        } else {
            str = this.f6265t.na;
            this.f6271z.setText(str);
        }
        String str5 = this.f6265t.mt;
        if (str5 != null && !str5.isEmpty()) {
            str4 = this.f6265t.mt;
            this.A.setText(str4);
        }
        this.f6271z.setVisibility(str == null ? 8 : 0);
        this.A.setVisibility(str4 != null ? 0 : 8);
    }

    public void y1() {
        MainApplication.f6868r.r().integral.all -= this.f6265t.sc;
        MainApplication.f6868r.x();
        ZIgnJ.N.f8280r.j();
        ZIgnJ.N.f8280r.i();
    }
}
