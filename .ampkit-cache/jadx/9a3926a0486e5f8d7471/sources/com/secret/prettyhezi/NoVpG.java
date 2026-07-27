package com.secret.prettyhezi;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.c;
import com.secret.prettyhezi.Server.c0;
import com.secret.prettyhezi.Server.d;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.l;
import com.secret.prettyhezi.j;
import com.secret.prettyhezi.t;
import java.io.IOException;
import java.util.ArrayList;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class NoVpG extends QxCkV {
    com.secret.prettyhezi.View.j A;
    com.secret.prettyhezi.View.j B;
    com.secret.prettyhezi.View.k C;
    com.secret.prettyhezi.View.j D;
    LinearLayout E;
    int F;
    q M;
    TextView N;
    TextView O;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f6911s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    FrameLayout f6913u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    RelativeLayout f6914v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    com.secret.prettyhezi.controls.l f6915w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    l f6916x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    com.secret.prettyhezi.View.j[] f6917y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    com.secret.prettyhezi.View.k f6918z;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public c.a f6910r = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    View.OnClickListener f6912t = new c();
    boolean G = false;
    com.secret.prettyhezi.Server.d H = null;
    com.secret.prettyhezi.View.t I = null;
    int J = 0;
    ArrayList K = null;
    int L = -1;
    l.f P = new b();

    class a extends t.g {
        a(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            com.secret.prettyhezi.Server.c cVar = (com.secret.prettyhezi.Server.c) com.secret.prettyhezi.f.d(str, com.secret.prettyhezi.Server.c.class);
            if (cVar.code != 200) {
                NoVpG.this.x0(cVar);
                return;
            }
            NoVpG noVpG = NoVpG.this;
            noVpG.f6910r = cVar.data;
            noVpG.Y0();
        }
    }

    class b implements l.f {
        b() {
        }

        @Override // com.secret.prettyhezi.controls.l.f
        public int a() {
            return NoVpG.this.F;
        }

        @Override // com.secret.prettyhezi.controls.l.f
        public String b(int i6) {
            NoVpG noVpG;
            int i7;
            switch (i6) {
                case 0:
                    noVpG = NoVpG.this;
                    i7 = R.string.Images;
                    break;
                case 1:
                    noVpG = NoVpG.this;
                    i7 = R.string.Gallerys;
                    break;
                case 2:
                    noVpG = NoVpG.this;
                    i7 = R.string.Audios;
                    break;
                case 3:
                    noVpG = NoVpG.this;
                    i7 = R.string.ShortVideos;
                    break;
                case 4:
                    noVpG = NoVpG.this;
                    i7 = R.string.Films;
                    break;
                case 5:
                    noVpG = NoVpG.this;
                    i7 = R.string.Novels;
                    break;
                case 6:
                    noVpG = NoVpG.this;
                    i7 = R.string.LongVideo;
                    break;
                default:
                    return null;
            }
            return noVpG.t0(i7);
        }

        @Override // com.secret.prettyhezi.controls.l.f
        public String c(int i6) {
            StringBuilder sb;
            int i7;
            switch (i6) {
                case 0:
                    sb = new StringBuilder();
                    i7 = NoVpG.this.f6910r.tj.pc;
                    break;
                case 1:
                    sb = new StringBuilder();
                    i7 = NoVpG.this.f6910r.tj.gc;
                    break;
                case 2:
                    sb = new StringBuilder();
                    i7 = NoVpG.this.f6910r.tj.mc;
                    break;
                case 3:
                    sb = new StringBuilder();
                    i7 = NoVpG.this.f6910r.tj.vc;
                    break;
                case 4:
                    sb = new StringBuilder();
                    i7 = NoVpG.this.f6910r.tj.lc;
                    break;
                case 5:
                    sb = new StringBuilder();
                    i7 = NoVpG.this.f6910r.tj.bc;
                    break;
                case 6:
                    sb = new StringBuilder();
                    i7 = NoVpG.this.f6910r.tj.rc;
                    break;
                default:
                    return null;
            }
            sb.append(i7);
            sb.append(HttpUrl.FRAGMENT_ENCODE_SET);
            return sb.toString();
        }

        @Override // com.secret.prettyhezi.controls.l.f
        public View d(int i6) {
            NoVpG noVpG = NoVpG.this;
            d.a aVar = noVpG.f6910r.tj;
            if (i6 == 0 || i6 == 1) {
                int i7 = i6 == 0 ? aVar.pc : i6 == 1 ? aVar.gc : aVar.mc;
                int i8 = i6 == 0 ? 1 : 6;
                if (i7 <= 0) {
                    return noVpG.f6915w.r();
                }
                com.secret.prettyhezi.View.j[] jVarArr = noVpG.f6917y;
                if (jVarArr[i6] == null) {
                    jVarArr[i6] = new com.secret.prettyhezi.View.j(NoVpG.this, i8);
                    NoVpG noVpG2 = NoVpG.this;
                    noVpG2.f6917y[i6].N(noVpG2.f6910r.id, noVpG2.G);
                }
                return NoVpG.this.f6917y[i6];
            }
            if (i6 == 2) {
                if (aVar.mc <= 0) {
                    return noVpG.f6915w.r();
                }
                if (noVpG.f6918z == null) {
                    noVpG.f6918z = new com.secret.prettyhezi.View.k(NoVpG.this, 7);
                    NoVpG noVpG3 = NoVpG.this;
                    noVpG3.f6918z.N(noVpG3.f6911s, noVpG3.G);
                }
                return NoVpG.this.f6918z;
            }
            if (i6 == 3) {
                if (aVar.vc <= 0) {
                    return noVpG.f6915w.r();
                }
                if (noVpG.A == null) {
                    noVpG.A = new com.secret.prettyhezi.View.j(NoVpG.this, 2);
                    NoVpG noVpG4 = NoVpG.this;
                    noVpG4.A.N(noVpG4.f6910r.id, noVpG4.G);
                }
                return NoVpG.this.A;
            }
            if (i6 == 4) {
                if (aVar.lc <= 0) {
                    return noVpG.f6915w.r();
                }
                if (noVpG.B == null) {
                    noVpG.B = new com.secret.prettyhezi.View.j(NoVpG.this, 4);
                    NoVpG noVpG5 = NoVpG.this;
                    noVpG5.B.N(noVpG5.f6910r.id, noVpG5.G);
                }
                return NoVpG.this.B;
            }
            if (i6 == 5) {
                if (aVar.bc <= 0) {
                    return noVpG.f6915w.r();
                }
                if (noVpG.C == null) {
                    noVpG.C = new com.secret.prettyhezi.View.k(NoVpG.this, 3);
                    NoVpG noVpG6 = NoVpG.this;
                    noVpG6.C.N(noVpG6.f6911s, noVpG6.G);
                }
                return NoVpG.this.C;
            }
            if (i6 != 6) {
                return null;
            }
            if (aVar.rc <= 0) {
                return noVpG.f6915w.r();
            }
            if (noVpG.D == null) {
                noVpG.D = new com.secret.prettyhezi.View.j(NoVpG.this, 5);
                NoVpG noVpG7 = NoVpG.this;
                com.secret.prettyhezi.View.j jVar = noVpG7.D;
                jVar.R = 2;
                jVar.N(noVpG7.f6910r.id, noVpG7.G);
            }
            return NoVpG.this.D;
        }

        @Override // com.secret.prettyhezi.controls.l.f
        public View e() {
            return NoVpG.this.E;
        }
    }

    class c extends g4.e {
        c() {
        }

        @Override // g4.e
        public void a(View view) {
            NoVpG.this.O0(FCd0Bs2CH.class, r4.f6910r.uf.uu);
        }
    }

    class d extends g4.e {
        d() {
        }

        @Override // g4.e
        public void a(View view) {
            if (NoVpG.this.N.getText().toString().equals(NoVpG.this.t0(R.string.edit))) {
                NoVpG.this.c1();
            } else {
                NoVpG.this.T0();
            }
        }
    }

    class e extends g4.e {
        e() {
        }

        @Override // g4.e
        public void a(View view) {
            NoVpG.this.d1();
        }
    }

    class f extends g4.e {

        class a extends Yclh4J3zF.s {

            /* JADX INFO: renamed from: com.secret.prettyhezi.NoVpG$f$a$a, reason: collision with other inner class name */
            class C0087a implements t.f {
                C0087a() {
                }

                @Override // com.secret.prettyhezi.t.f
                public void a(String str) {
                    NoVpG.this.M.b(false);
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                NoVpG noVpG = NoVpG.this;
                t.f(noVpG.f6911s, noVpG, new C0087a());
            }
        }

        class b implements t.f {
            b() {
            }

            @Override // com.secret.prettyhezi.t.f
            public void a(String str) {
                NoVpG.this.M.b(true);
                MainApplication.f6868r.r().integral.all -= (double) MainApplication.f6868r.j();
                MainApplication.f6868r.x();
                ZIgnJ.N.f8280r.j();
                ZIgnJ.N.f8280r.i();
            }
        }

        f() {
        }

        @Override // g4.e
        public void a(View view) {
            NoVpG noVpG = NoVpG.this;
            if (noVpG.M.f8867d) {
                noVpG.C(noVpG.t0(R.string.UnfollowBox), new a(), true);
            } else {
                t.b(noVpG.f6911s, noVpG, new b());
            }
        }
    }

    class g extends g4.e {

        class a extends Yclh4J3zF.s {

            /* JADX INFO: renamed from: com.secret.prettyhezi.NoVpG$g$a$a, reason: collision with other inner class name */
            class C0088a implements t.f {
                C0088a() {
                }

                @Override // com.secret.prettyhezi.t.f
                public void a(String str) {
                    NoVpG.this.I("操作成功");
                    NoVpG.this.finish();
                }
            }

            a() {
            }

            @Override // com.secret.prettyhezi.Yclh4J3zF.s
            public void b() {
                NoVpG.this.J0();
                com.secret.prettyhezi.j.o(com.secret.prettyhezi.Server.v.f7323a + "box/del/json?id=" + NoVpG.this.f6911s, true, new t.e(NoVpG.this, new C0088a()));
            }
        }

        g() {
        }

        @Override // g4.e
        protected void a(View view) {
            NoVpG.this.C("删除该盒子?", new a(), true);
        }
    }

    class h extends Yclh4J3zF.s {
        h() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            NoVpG noVpG = NoVpG.this;
            noVpG.K0(noVpG.L == 0 ? "正在删除" : "正在迁移");
            NoVpG.this.a1();
        }
    }

    class i extends j.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String[] f6932a;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NoVpG.this.V0();
            }
        }

        class b extends j.e {
            b() {
            }

            @Override // com.secret.prettyhezi.j.e
            public void a(IOException iOException) {
                i.this.d();
            }

            @Override // com.secret.prettyhezi.j.e
            public void b(int i6) {
                i.this.d();
            }

            @Override // com.secret.prettyhezi.j.e
            public void c(String str) {
                i.this.g();
            }
        }

        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NoVpG.this.a1();
            }
        }

        class d implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ArrayList f6937a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ com.secret.prettyhezi.View.t f6938b;

            d(ArrayList arrayList, com.secret.prettyhezi.View.t tVar) {
                this.f6937a = arrayList;
                this.f6938b = tVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                for (com.secret.prettyhezi.Server.n nVar : this.f6937a) {
                    com.secret.prettyhezi.View.t tVar = this.f6938b;
                    tVar.z(nVar, tVar.t(nVar));
                }
            }
        }

        i(String[] strArr) {
            this.f6932a = strArr;
        }

        @Override // com.secret.prettyhezi.j.e
        public void a(IOException iOException) {
            d();
        }

        @Override // com.secret.prettyhezi.j.e
        public void b(int i6) {
            d();
        }

        @Override // com.secret.prettyhezi.j.e
        public void c(String str) {
            com.secret.prettyhezi.Server.d dVar;
            f();
            NoVpG noVpG = NoVpG.this;
            if (noVpG.L != 1 || (dVar = noVpG.H) == null) {
                g();
            } else {
                com.secret.prettyhezi.Server.v.o(this.f6932a, noVpG.J, dVar.id, new b());
            }
        }

        void d() {
            NoVpG.this.runOnUiThread(new a());
        }

        void e() {
            NoVpG.this.runOnUiThread(new c());
        }

        void f() {
            NoVpG noVpG = NoVpG.this;
            noVpG.runOnUiThread(new d(noVpG.K, noVpG.I));
        }

        void g() {
            e();
        }
    }

    class j extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.controls.w f6940d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f6941e;

        class a extends t.g {

            /* JADX INFO: renamed from: com.secret.prettyhezi.NoVpG$j$a$a, reason: collision with other inner class name */
            class C0089a extends g4.e {

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ com.secret.prettyhezi.controls.w f6944d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ com.secret.prettyhezi.Server.d f6945e;

                C0089a(com.secret.prettyhezi.controls.w wVar, com.secret.prettyhezi.Server.d dVar) {
                    this.f6944d = wVar;
                    this.f6945e = dVar;
                }

                @Override // g4.e
                public void a(View view) {
                    NoVpG.this.j(this.f6944d);
                    NoVpG.this.b1(1);
                    NoVpG.this.H = this.f6945e;
                }
            }

            a(Yclh4J3zF yclh4J3zF) {
                super(yclh4J3zF);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.secret.prettyhezi.t.g
            public void g(String str) {
                ViewGroup viewGroup;
                com.secret.prettyhezi.Server.o oVarC = com.secret.prettyhezi.f.c(str, com.secret.prettyhezi.Server.d.class);
                if (oVarC.code != 200) {
                    f(oVarC.err);
                    return;
                }
                if (oVarC.data.total > 0) {
                    ArrayList<com.secret.prettyhezi.Server.d> arrayList = new ArrayList();
                    for (com.secret.prettyhezi.Server.n nVar : oVarC.data.items) {
                        com.secret.prettyhezi.Server.d dVar = (com.secret.prettyhezi.Server.d) nVar;
                        if (dVar.id != NoVpG.this.f6911s) {
                            arrayList.add(dVar);
                        }
                    }
                    if (arrayList.size() == 0) {
                        NoVpG.this.E("你没有其他盒子可以转移，请先创建", null, true);
                        return;
                    }
                    com.secret.prettyhezi.controls.w wVar = new com.secret.prettyhezi.controls.w(NoVpG.this);
                    wVar.setPadding(g4.h.r(6.0f), g4.h.r(10.0f), g4.h.r(10.0f), g4.h.r(10.0f));
                    wVar.setOrientation(1);
                    wVar.addView(g4.d.c(NoVpG.this, 16, -16777216, "请选择目标盒子", 17), new LinearLayout.LayoutParams(-1, g4.h.r(32.0f)));
                    if (arrayList.size() > 6) {
                        ScrollView scrollView = new ScrollView(NoVpG.this);
                        scrollView.setHorizontalScrollBarEnabled(false);
                        scrollView.setVerticalScrollBarEnabled(false);
                        wVar.addView(scrollView, new LinearLayout.LayoutParams(-1, g4.h.r(320.0f)));
                        LinearLayout linearLayout = new LinearLayout(NoVpG.this);
                        linearLayout.setOrientation(1);
                        scrollView.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
                        viewGroup = linearLayout;
                    } else {
                        viewGroup = wVar;
                    }
                    for (com.secret.prettyhezi.Server.d dVar2 : arrayList) {
                        View viewC = g4.d.c(NoVpG.this, 16, -16777216, dVar2.na, 17);
                        viewC.setBackground(g4.h.d(g4.h.c(Color.parseColor("#f0f0f0"), 5.0f, Color.parseColor("#888888"), 1.0f), g4.h.b(-7829368, 5.0f)));
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(42));
                        int iR = g4.h.r(4.0f);
                        layoutParams.bottomMargin = iR;
                        layoutParams.topMargin = iR;
                        viewGroup.addView(viewC, layoutParams);
                        viewC.setOnClickListener(new C0089a(wVar, dVar2));
                    }
                    NoVpG.this.y(wVar, null, true);
                }
            }
        }

        j(com.secret.prettyhezi.controls.w wVar, int i6) {
            this.f6940d = wVar;
            this.f6941e = i6;
        }

        @Override // g4.e
        public void a(View view) {
            NoVpG.this.j(this.f6940d);
            int i6 = this.f6941e;
            if (i6 == 0) {
                NoVpG.this.b1(i6);
                return;
            }
            if (i6 == 1) {
                NoVpG.this.K0("正在获取盒子列表");
                com.secret.prettyhezi.j.o(com.secret.prettyhezi.Server.v.f7323a + com.secret.prettyhezi.Server.v.k(MainApplication.f(), 1), true, new a(NoVpG.this));
                return;
            }
            if (i6 == 2) {
                NoVpG noVpG = NoVpG.this;
                noVpG.N.setText(noVpG.t0(R.string.cancel));
                NoVpG.this.f6915w.g(true);
            }
        }
    }

    class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Yclh4J3zF yclh4J3zFJ = g4.h.j();
            NoVpG noVpG = NoVpG.this;
            if (yclh4J3zFJ != noVpG) {
                noVpG.f6915w.t();
            }
        }
    }

    class l extends LinearLayout {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        LinearLayout f6948b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f6949c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        TextView f6950d;

        class a extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ NoVpG f6952d;

            a(NoVpG noVpG) {
                this.f6952d = noVpG;
            }

            @Override // g4.e
            public void a(View view) {
                NoVpG noVpG = NoVpG.this;
                noVpG.P0(UeNRoK.class, noVpG.f6911s, 1);
            }
        }

        public l() {
            super(NoVpG.this);
            setOrientation(1);
            setBackgroundColor(-1);
            LinearLayout linearLayout = new LinearLayout(NoVpG.this);
            this.f6948b = linearLayout;
            linearLayout.setOrientation(0);
            this.f6948b.setGravity(16);
            this.f6949c = g4.d.b(NoVpG.this, 12.0f, Color.parseColor("#aaaaaa"), NoVpG.this.f6910r.tj.cc + NoVpG.this.t0(R.string.items));
            String str = NoVpG.this.f6910r.tj.fc + NoVpG.this.t0(R.string.followers);
            if (NoVpG.this.f6910r.tj.fc > 0) {
                str = str + ">";
            }
            TextView textViewB = g4.d.b(NoVpG.this, 12.0f, -16777216, str);
            this.f6950d = textViewB;
            textViewB.setPadding(g4.h.r(6.0f), 0, g4.h.r(6.0f), 0);
            this.f6950d.setGravity(17);
            this.f6950d.setBackground(g4.h.d(null, g4.h.b(Color.parseColor("#e2e2e2"), 4.0f)));
            if (NoVpG.this.f6910r.tj.fc > 0) {
                this.f6950d.setOnClickListener(new a(NoVpG.this));
            }
            this.f6948b.setPadding(g4.h.r(12.0f), 0, g4.h.r(12.0f), 0);
            c0 c0Var = NoVpG.this.f6910r.uf;
            if (c0Var != null) {
                com.secret.prettyhezi.View.d dVar = new com.secret.prettyhezi.View.d(NoVpG.this);
                dVar.setOnClickListener(NoVpG.this.f6912t);
                TextView textViewB2 = g4.d.b(NoVpG.this, 14.0f, -16777216, c0Var.nk);
                textViewB2.setOnClickListener(NoVpG.this.f6912t);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(36.0f), g4.h.r(36.0f));
                layoutParams.rightMargin = g4.h.r(8.0f);
                this.f6948b.addView(dVar, layoutParams);
                this.f6948b.addView(textViewB2, new LinearLayout.LayoutParams(0, -2, 1.0f));
            }
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams2.rightMargin = g4.h.r(12.0f);
            this.f6949c.setGravity(5);
            this.f6948b.addView(this.f6949c, layoutParams2);
            this.f6948b.addView(this.f6950d, new LinearLayout.LayoutParams(-2, g4.h.r(40)));
            addView(this.f6948b, new LinearLayout.LayoutParams(-1, g4.h.r(60.0f)));
        }
    }

    void T0() {
        this.N.setText(t0(R.string.edit));
        this.f6915w.g(false);
        if (this.L != -1) {
            this.L = -1;
            this.H = null;
            this.O.setVisibility(8);
            this.f6915w.h(false);
            U0();
        }
    }

    void U0() {
        com.secret.prettyhezi.View.j jVar = this.D;
        if (jVar != null) {
            jVar.m();
            this.D.K(false);
        }
        com.secret.prettyhezi.View.j jVar2 = this.B;
        if (jVar2 != null) {
            jVar2.m();
            this.B.K(false);
        }
        com.secret.prettyhezi.View.k kVar = this.C;
        if (kVar != null) {
            kVar.m();
            this.C.K(false);
        }
        int i6 = 0;
        while (true) {
            com.secret.prettyhezi.View.j[] jVarArr = this.f6917y;
            if (i6 >= jVarArr.length) {
                break;
            }
            com.secret.prettyhezi.View.j jVar3 = jVarArr[i6];
            if (jVar3 != null) {
                jVar3.m();
                this.f6917y[i6].K(false);
            }
            i6++;
        }
        com.secret.prettyhezi.View.k kVar2 = this.f6918z;
        if (kVar2 != null) {
            kVar2.m();
            this.f6918z.K(false);
        }
        com.secret.prettyhezi.View.j jVar4 = this.A;
        if (jVar4 != null) {
            jVar4.m();
            this.A.K(false);
        }
    }

    void V0() {
        String str;
        k0();
        if (this.L == 0) {
            str = "删除资源出错";
        } else {
            str = "转移资源到" + this.H.na + "出错";
        }
        E(str, null, false);
    }

    void W0() {
        String str;
        k0();
        if (this.L == 0) {
            str = "成功删除所选资源";
        } else {
            str = "成功转移所选资源到" + this.H.na;
        }
        E(str, null, true);
        T0();
    }

    int X0() {
        d.a aVar = this.f6910r.tj;
        if (aVar.pc > 0) {
            return 0;
        }
        if (aVar.gc > 0) {
            return 1;
        }
        if (aVar.mc > 0) {
            return 2;
        }
        if (aVar.vc > 0) {
            return 3;
        }
        if (aVar.lc > 0) {
            return 4;
        }
        if (aVar.bc > 0) {
            return 5;
        }
        return aVar.rc > 0 ? 6 : 0;
    }

    void Y0() {
        a0 a0VarR;
        LinearLayout linearLayout = new LinearLayout(this);
        this.E = linearLayout;
        linearLayout.setOrientation(1);
        this.E.setBackgroundColor(-1);
        RelativeLayout relativeLayoutP = P(this.E, this.f6910r.na);
        this.f6914v = relativeLayoutP;
        this.F = relativeLayoutP.getLayoutParams().height;
        if (MainApplication.f() == this.f6910r.uf.uu) {
            this.G = true;
        } else {
            this.G = false;
        }
        this.M = new q(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(11, -1);
        this.f6914v.addView(this.M, layoutParams);
        if (this.G) {
            q qVar = this.M;
            qVar.removeView(qVar.f8865b);
            TextView textViewB = g4.d.b(this, 14.0f, -16777216, t0(R.string.edit));
            this.N = textViewB;
            textViewB.setGravity(17);
            this.N.setBackground(g4.h.d(g4.h.b(-1, 10.0f), g4.h.b(-65536, 10.0f)));
            this.N.setOnClickListener(new d());
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(52.0f), g4.h.r(36.0f));
            layoutParams2.rightMargin = g4.h.r(12.0f);
            this.M.addView(this.N, 0, layoutParams2);
            TextView textViewB2 = g4.d.b(this, 14.0f, -16777216, t0(R.string.edit));
            this.O = textViewB2;
            textViewB2.setPadding(g4.h.r(10.0f), 0, g4.h.r(10.0f), 0);
            this.O.setGravity(17);
            this.O.setBackground(g4.h.d(g4.h.b(-65536, 10.0f), g4.h.b(-256, 10.0f)));
            this.O.setOnClickListener(new e());
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, g4.h.r(36.0f));
            layoutParams3.rightMargin = g4.h.r(0.0f);
            this.M.addView(this.O, 0, layoutParams3);
            this.O.setVisibility(8);
        } else {
            this.M.f8865b.setOnClickListener(new f());
        }
        l lVar = new l();
        this.f6916x = lVar;
        this.E.addView(lVar, new LinearLayout.LayoutParams(-1, -2));
        this.F += g4.h.r(60.0f);
        this.f6917y = new com.secret.prettyhezi.View.j[2];
        com.secret.prettyhezi.controls.l lVar2 = new com.secret.prettyhezi.controls.l(this, 7, this.P);
        this.f6915w = lVar2;
        lVar2.f8509r = true;
        lVar2.f(X0());
        this.f6913u.addView(this.f6915w, new FrameLayout.LayoutParams(-1, -1));
        this.M.b(this.f6910r.ff);
        if (IfiGsMFRT.f6777z && (a0VarR = MainApplication.f6868r.r()) != null && a0VarR.mas) {
            this.M.setVisibility(8);
            TextView textViewC = g4.d.c(this, 14, -1, getString(R.string.Delete), 17);
            textViewC.setBackground(g4.h.d(g4.h.b(-65536, 5.0f), g4.h.b(Color.parseColor("#88ff0000"), 5.0f)));
            textViewC.setOnClickListener(new g());
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(g4.h.r(60.0f), g4.h.r(36.0f));
            layoutParams4.addRule(11, -1);
            layoutParams4.addRule(15, -1);
            layoutParams4.rightMargin = g4.h.r(12.0f);
            this.f6914v.addView(textViewC, layoutParams4);
        }
    }

    void Z0(Intent intent) {
        this.f6917y = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = null;
        this.f6918z = null;
        J0();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            this.f6911s = extras.getLong("id");
        }
        com.secret.prettyhezi.j.o(com.secret.prettyhezi.Server.v.f7323a + com.secret.prettyhezi.Server.v.d(this.f6911s), true, new a(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void a1() {
        int i6;
        this.K = null;
        com.secret.prettyhezi.View.j jVar = this.f6917y[0];
        if (jVar != null) {
            ArrayList<com.secret.prettyhezi.Server.n> selectedItems = jVar.getSelectedItems();
            this.K = selectedItems;
            if (selectedItems != null) {
                this.I = this.f6917y[0];
                this.J = 1;
            } else {
                com.secret.prettyhezi.View.j jVar2 = this.f6917y[1];
                if (jVar2 != null) {
                    ArrayList<com.secret.prettyhezi.Server.n> selectedItems2 = jVar2.getSelectedItems();
                    this.K = selectedItems2;
                    if (selectedItems2 != null) {
                        this.I = this.f6917y[1];
                        i6 = 6;
                    } else {
                        com.secret.prettyhezi.View.k kVar = this.f6918z;
                        if (kVar != null) {
                            ArrayList<com.secret.prettyhezi.Server.n> selectedItems3 = kVar.getSelectedItems();
                            this.K = selectedItems3;
                            if (selectedItems3 != null) {
                                this.I = this.f6918z;
                                i6 = 7;
                            } else {
                                com.secret.prettyhezi.View.j jVar3 = this.A;
                                if (jVar3 != null) {
                                    ArrayList<com.secret.prettyhezi.Server.n> selectedItems4 = jVar3.getSelectedItems();
                                    this.K = selectedItems4;
                                    if (selectedItems4 != null) {
                                        this.I = this.A;
                                        i6 = 2;
                                    } else {
                                        com.secret.prettyhezi.View.k kVar2 = this.C;
                                        if (kVar2 != null) {
                                            ArrayList<com.secret.prettyhezi.Server.n> selectedItems5 = kVar2.getSelectedItems();
                                            this.K = selectedItems5;
                                            if (selectedItems5 != null) {
                                                this.I = this.C;
                                                i6 = 3;
                                            } else {
                                                com.secret.prettyhezi.View.j jVar4 = this.B;
                                                if (jVar4 != null) {
                                                    ArrayList<com.secret.prettyhezi.Server.n> selectedItems6 = jVar4.getSelectedItems();
                                                    this.K = selectedItems6;
                                                    if (selectedItems6 != null) {
                                                        this.I = this.B;
                                                        i6 = 4;
                                                    } else {
                                                        com.secret.prettyhezi.View.j jVar5 = this.D;
                                                        if (jVar5 != null) {
                                                            ArrayList<com.secret.prettyhezi.Server.n> selectedItems7 = jVar5.getSelectedItems();
                                                            this.K = selectedItems7;
                                                            if (selectedItems7 != null) {
                                                                this.I = this.D;
                                                                i6 = 5;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    this.J = i6;
                }
            }
        }
        ArrayList arrayList = this.K;
        if (arrayList == null) {
            W0();
            return;
        }
        String[] strArr = new String[arrayList.size()];
        for (int i7 = 0; i7 < this.K.size(); i7++) {
            strArr[i7] = ((com.secret.prettyhezi.Server.n) this.K.get(i7)).id + HttpUrl.FRAGMENT_ENCODE_SET;
        }
        com.secret.prettyhezi.Server.v.z(strArr, this.J, this.f6911s, new i(strArr));
    }

    void b1(int i6) {
        this.O.setVisibility(0);
        this.O.setText(i6 == 0 ? "删除" : "迁移");
        this.N.setText(t0(R.string.cancel));
        this.L = i6;
        this.f6915w.h(true);
    }

    void c1() {
        com.secret.prettyhezi.controls.w wVar = new com.secret.prettyhezi.controls.w(this);
        wVar.setOrientation(1);
        wVar.setPadding(g4.h.r(10.0f), g4.h.r(20.0f), g4.h.r(10.0f), g4.h.r(20.0f));
        String[] strArr = {"批量删除", "批量迁移到其他盒子", "修改封面", t0(R.string.cancel)};
        for (int i6 = 0; i6 < 4; i6++) {
            TextView textViewC = g4.d.c(this, 16, -16777216, strArr[i6], 17);
            textViewC.setBackground(g4.h.d(g4.h.c(Color.parseColor("#f0f0f0"), 5.0f, Color.parseColor("#888888"), 1.0f), g4.h.b(-7829368, 5.0f)));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, g4.h.r(46.0f));
            int iR = g4.h.r(5.0f);
            layoutParams.bottomMargin = iR;
            layoutParams.topMargin = iR;
            wVar.addView(textViewC, layoutParams);
            textViewC.setOnClickListener(new j(wVar, i6));
        }
        y(wVar, null, true);
    }

    void d1() {
        String str;
        if (this.L == 0) {
            str = "确定删除所选的所有资源？";
        } else {
            str = "确定移动所选的所有资源到" + this.H.na + "？";
        }
        C(str, new h(), true);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF
    public String n() {
        String str = " boxId" + this.f6911s;
        if (this.f6915w == null) {
            return str;
        }
        return str + " tabIndex:" + this.f6915w.e() + "       ";
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f6913u = B0(3, 4);
        Z0(getIntent());
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.secret.prettyhezi.View.j jVar = this.D;
        if (jVar != null) {
            jVar.b();
        }
        com.secret.prettyhezi.View.j jVar2 = this.B;
        if (jVar2 != null) {
            jVar2.b();
        }
        com.secret.prettyhezi.View.k kVar = this.C;
        if (kVar != null) {
            kVar.b();
        }
        if (this.f6917y != null) {
            int i6 = 0;
            while (true) {
                com.secret.prettyhezi.View.j[] jVarArr = this.f6917y;
                if (i6 >= jVarArr.length) {
                    break;
                }
                com.secret.prettyhezi.View.j jVar3 = jVarArr[i6];
                if (jVar3 != null) {
                    jVar3.b();
                }
                i6++;
            }
        }
        com.secret.prettyhezi.View.k kVar2 = this.f6918z;
        if (kVar2 != null) {
            kVar2.b();
        }
        com.secret.prettyhezi.View.j jVar4 = this.A;
        if (jVar4 != null) {
            jVar4.b();
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.f6913u.removeAllViews();
        Z0(intent);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onPause() {
        super.onPause();
        com.secret.prettyhezi.controls.l lVar = this.f6915w;
        if (lVar != null) {
            lVar.postDelayed(new k(), 1000L);
        }
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        com.secret.prettyhezi.controls.l lVar = this.f6915w;
        if (lVar != null) {
            lVar.u();
        }
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        if (this.f6915w == null || System.currentTimeMillis() - this.f6915w.A >= 500) {
            super.startActivity(intent);
        }
    }
}
