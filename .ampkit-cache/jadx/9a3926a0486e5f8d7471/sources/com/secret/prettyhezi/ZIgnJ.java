package com.secret.prettyhezi;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Device.BrmpD;
import com.secret.prettyhezi.Device.M1wBQT;
import com.secret.prettyhezi.Upload.g;
import com.secret.prettyhezi.User.UytRUHE;
import com.secret.prettyhezi.View.a0;
import com.secret.prettyhezi.View.b0;
import com.secret.prettyhezi.View.z;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.d0;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.message.Did3OM;
import java.text.SimpleDateFormat;
import java.util.Date;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class ZIgnJ extends Yclh4J3zF implements x0.b {
    public static ZIgnJ N;
    LinearLayout A;
    z B;
    b0 C;
    com.secret.prettyhezi.Upload.g D;
    long E;
    int F;
    int G;
    x0.a H;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f8279q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0226r f8280r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    TextView f8281s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    RelativeLayout f8283u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    TextView f8284v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    TextView f8285w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    com.secret.prettyhezi.controls.u f8286x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    com.secret.prettyhezi.controls.u f8287y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    com.secret.prettyhezi.controls.z f8288z;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    com.secret.prettyhezi.View.q f8282t = null;
    LinearLayout I = null;
    int J = 0;
    boolean K = true;
    ValueAnimator L = null;
    long M = 0;

    class a implements z.a {
        a() {
        }

        @Override // com.secret.prettyhezi.View.z.a
        public void a() {
            ZIgnJ.this.H.scrollTo(0, 0);
        }

        @Override // com.secret.prettyhezi.View.z.a
        public void b(int i6, boolean z5) {
            ZIgnJ.this.Y0();
            ZIgnJ.this.f1(i6, z5);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f8290a;

        b(View view) {
            this.f8290a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g4.h.j() != ZIgnJ.this) {
                ((com.secret.prettyhezi.View.t) this.f8290a).B();
            }
        }
    }

    class c extends Yclh4J3zF.s {
        c() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            try {
                com.secret.prettyhezi.Cache.c cVarP = com.secret.prettyhezi.Cache.c.p();
                if (cVarP != null) {
                    cVarP.u();
                }
                g4.b.b();
            } catch (Exception unused) {
            }
            ZIgnJ.this.finish();
            com.secret.prettyhezi.i.f8614j.c();
            System.exit(0);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ZIgnJ.this.a1();
        }
    }

    class e implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f8294a;

        e(int i6) {
            this.f8294a = i6;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZIgnJ.this.f8283u.getLayoutParams();
            marginLayoutParams.topMargin = iIntValue - this.f8294a;
            ZIgnJ.this.f8283u.setLayoutParams(marginLayoutParams);
        }
    }

    class f extends d0 {
        f() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ZIgnJ.this.L = null;
        }
    }

    class g implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.controls.x f8297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.Server.q f8298b;

        g(com.secret.prettyhezi.controls.x xVar, com.secret.prettyhezi.Server.q qVar) {
            this.f8297a = xVar;
            this.f8298b = qVar;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            if (ZIgnJ.this.j(this.f8297a) && i6 == 1) {
                ZIgnJ.this.O0(N7hXgY.class, this.f8298b.id);
            }
        }
    }

    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ZIgnJ.this.isFinishing() || ZIgnJ.this.isDestroyed()) {
                return;
            }
            MainApplication.f6868r.g(false);
            ZIgnJ.this.b1();
        }
    }

    class i extends g4.e {
        i() {
        }

        @Override // g4.e
        public void a(View view) {
            ZIgnJ.this.H.scrollTo(0, 0);
        }
    }

    class j extends g4.e {
        j() {
        }

        @Override // g4.e
        public void a(View view) {
            ZIgnJ.this.f8280r.c();
        }
    }

    class k extends g4.e {
        k() {
        }

        @Override // g4.e
        public void a(View view) {
            com.secret.prettyhezi.View.t tVar;
            boolean z5 = false;
            View childAt = ZIgnJ.this.H.getChildAt(0);
            if (ZIgnJ.this.f8285w.getText().toString().equals(ZIgnJ.this.t0(R.string.edit))) {
                ZIgnJ zIgnJ = ZIgnJ.this;
                zIgnJ.f8285w.setText(zIgnJ.t0(R.string.cancel));
                if (!(childAt instanceof com.secret.prettyhezi.View.t)) {
                    return;
                }
                tVar = (com.secret.prettyhezi.View.t) childAt;
                z5 = true;
            } else {
                ZIgnJ zIgnJ2 = ZIgnJ.this;
                zIgnJ2.f8285w.setText(zIgnJ2.t0(R.string.edit));
                if (!(childAt instanceof com.secret.prettyhezi.View.t)) {
                    return;
                } else {
                    tVar = (com.secret.prettyhezi.View.t) childAt;
                }
            }
            tVar.J(z5);
        }
    }

    class l extends g4.e {
        l() {
        }

        @Override // g4.e
        public void a(View view) {
            ZIgnJ zIgnJ = ZIgnJ.this;
            zIgnJ.P0(JDlkMCY.class, 0L, zIgnJ.f8279q);
        }
    }

    class m extends g4.e {
        m() {
        }

        @Override // g4.e
        public void a(View view) {
            ZIgnJ.this.N0(UQ71C.class);
        }
    }

    class n extends g4.e {
        n() {
        }

        @Override // g4.e
        public void a(View view) {
            ZIgnJ.this.H.scrollTo(0, 0);
            View viewS0 = ZIgnJ.this.S0();
            if (viewS0 instanceof com.secret.prettyhezi.View.t) {
                ((com.secret.prettyhezi.View.t) viewS0).C();
                ZIgnJ.this.f8281s.setVisibility(4);
            }
        }
    }

    class o implements g.d {
        o() {
        }

        @Override // com.secret.prettyhezi.Upload.g.d
        public void a(int i6, int i7) {
            ZIgnJ.this.C.a(i6, i7);
        }

        @Override // com.secret.prettyhezi.Upload.g.d
        public void b(long j6) {
            ZIgnJ zIgnJ = ZIgnJ.this;
            zIgnJ.E = j6;
            zIgnJ.Y0();
            ZIgnJ zIgnJ2 = ZIgnJ.this;
            zIgnJ2.j1(zIgnJ2.F, zIgnJ2.G);
        }
    }

    class p implements Runnable {
        p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ZIgnJ.this.N0(M1wBQT.class);
        }
    }

    class q implements b0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f8309a;

        q(int i6) {
            this.f8309a = i6;
        }

        @Override // com.secret.prettyhezi.View.b0.b
        public void a() {
            ZIgnJ.this.H.scrollTo(0, 0);
        }

        @Override // com.secret.prettyhezi.View.b0.b
        public void b(int i6, int i7) {
            ZIgnJ.this.Y0();
            if (i6 == 100) {
                ZIgnJ.this.D.setVisibility(8);
            } else {
                ZIgnJ.this.D.setVisibility(0);
                ZIgnJ zIgnJ = ZIgnJ.this;
                zIgnJ.D.a(this.f8309a, i6 == 3, zIgnJ.E);
            }
            ZIgnJ.this.j1(i6, i7);
        }
    }

    class r extends a0 {

        class a extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ ZIgnJ f8312d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f8313e;

            a(ZIgnJ zIgnJ, int i6) {
                this.f8312d = zIgnJ;
                this.f8313e = i6;
            }

            @Override // g4.e
            public void a(View view) {
                r rVar = r.this;
                boolean z5 = rVar.f7969f;
                ZIgnJ zIgnJ = ZIgnJ.this;
                if (z5) {
                    zIgnJ.H.scrollTo(0, 0);
                    return;
                }
                zIgnJ.f8279q = this.f8313e;
                zIgnJ.Y0();
                ((r) ZIgnJ.this.I.getChildAt(0)).b(ZIgnJ.this.f8279q == 104);
                ((r) ZIgnJ.this.I.getChildAt(1)).b(ZIgnJ.this.f8279q == 103);
                ZIgnJ zIgnJ2 = ZIgnJ.this;
                zIgnJ2.f8285w.setVisibility(zIgnJ2.f8279q != 103 ? 8 : 0);
                ZIgnJ.this.c1();
            }
        }

        public r(String str, int i6) {
            super(ZIgnJ.this, str);
            setOnClickListener(new a(ZIgnJ.this, i6));
        }
    }

    public View S0() {
        if (this.H.getChildCount() > 0) {
            return this.H.getChildAt(0);
        }
        return null;
    }

    void T0(LinearLayout linearLayout) {
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.f8283u = relativeLayout;
        relativeLayout.setBackgroundColor(-1);
        linearLayout.addView(this.f8283u, new LinearLayout.LayoutParams(-1, g4.h.r(52.0f)));
        this.f8283u.setOnClickListener(new i());
        com.secret.prettyhezi.controls.z zVar = new com.secret.prettyhezi.controls.z(this, R.drawable.home_menu);
        zVar.setId(1000);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(Yclh4J3zF.j0(48.0f), Yclh4J3zF.j0(48.0f));
        layoutParams.leftMargin = g4.h.r(4.0f);
        this.f8283u.addView(zVar, layoutParams);
        zVar.setOnClickListener(new j());
        this.f8284v = g4.d.b(this, 16.0f, -16777216, HttpUrl.FRAGMENT_ENCODE_SET);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13, -1);
        this.f8283u.addView(this.f8284v, layoutParams2);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams3.addRule(11, -1);
        this.f8283u.addView(linearLayout2, layoutParams3);
        TextView textViewB = g4.d.b(this, 14.0f, -16777216, t0(R.string.edit));
        this.f8285w = textViewB;
        textViewB.setGravity(17);
        this.f8285w.setBackground(g4.h.d(g4.h.b(-1, 12.0f), g4.h.b(-65536, 12.0f)));
        this.f8285w.setOnClickListener(new k());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(g4.h.r(52.0f), g4.h.r(36.0f));
        layoutParams4.rightMargin = g4.h.r(12.0f);
        linearLayout2.addView(this.f8285w, layoutParams4);
        com.secret.prettyhezi.controls.z zVar2 = new com.secret.prettyhezi.controls.z(this, R.drawable.ic_search);
        this.f8288z = zVar2;
        this.f8287y = com.secret.prettyhezi.controls.u.a(zVar2, 24, 24);
        linearLayout2.addView(this.f8287y, new LinearLayout.LayoutParams(g4.h.r(48.0f), -1));
        this.f8287y.setBackground(g4.h.i(0, Color.parseColor("#999999"), Color.parseColor("#aaaaaa")));
        this.f8287y.setOnClickListener(new l());
        com.secret.prettyhezi.controls.u uVarA = com.secret.prettyhezi.controls.u.a(new com.secret.prettyhezi.controls.z(this, R.drawable.btn_add), 24, 24);
        this.f8286x = uVarA;
        uVarA.setBackground(g4.h.f(0, Color.parseColor("#e2e2e2")));
        this.f8286x.setOnClickListener(new m());
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(g4.h.r(48.0f), -1);
        layoutParams5.leftMargin = g4.h.r(2.0f);
        linearLayout2.addView(this.f8286x, layoutParams5);
        LinearLayout linearLayout3 = new LinearLayout(this);
        this.A = linearLayout3;
        linearLayout3.setOrientation(0);
        this.A.setGravity(16);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams6.addRule(11, -1);
        layoutParams6.leftMargin = g4.h.r(52.0f);
        layoutParams6.rightMargin = g4.h.r(48.0f);
        this.f8283u.addView(this.A, layoutParams6);
    }

    void U0(RelativeLayout relativeLayout) {
        this.f8282t = new com.secret.prettyhezi.View.q(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(g4.h.r(60.0f), -1);
        layoutParams.addRule(11, -1);
        relativeLayout.addView(this.f8282t, layoutParams);
        this.f8282t.setVisibility(4);
    }

    void V0(com.secret.prettyhezi.View.t tVar) {
        int i6 = this.f8279q;
        if (i6 == 101 || i6 == 103 || i6 == 104) {
            this.f8282t.setVisibility(8);
            this.f8281s.setVisibility(8);
        } else {
            this.f8282t.setVisibility(4);
            this.f8281s.setVisibility(4);
            tVar.e(this.f8282t, this.f8281s);
        }
        this.H.addView(tVar, new ViewGroup.LayoutParams(-1, -2));
    }

    void W0(RelativeLayout relativeLayout) {
        this.f8281s = com.secret.prettyhezi.View.q.e(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, g4.h.r(42.0f));
        layoutParams.addRule(12, -1);
        layoutParams.rightMargin = g4.h.r(60.0f);
        relativeLayout.addView(this.f8281s, layoutParams);
        this.f8281s.setOnClickListener(new n());
    }

    void X0(boolean z5) {
        this.K = z5;
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i6 = this.f8279q;
        if (i6 >= 1 && i6 <= 100) {
            if (this.f8281s.getVisibility() != 8) {
                this.f8281s.setVisibility(z5 ? 0 : 4);
            }
            if (this.f8282t.getVisibility() != 8) {
                this.f8282t.setVisibility(z5 ? 0 : 4);
            }
            this.M = System.currentTimeMillis();
            this.f8283u.postDelayed(new d(), 3000L);
        }
        int height = this.f8283u.getHeight();
        int i7 = ((LinearLayout.LayoutParams) this.f8283u.getLayoutParams()).topMargin + height;
        ValueAnimator valueAnimatorOfInt = z5 ? ValueAnimator.ofInt(i7, height) : ValueAnimator.ofInt(i7, 0);
        this.L = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(300L);
        this.L.setInterpolator(new DecelerateInterpolator());
        this.L.addUpdateListener(new e(height));
        this.L.addListener(new f());
        this.L.start();
    }

    void Y0() {
        View viewS0 = S0();
        if (viewS0 != null && (viewS0 instanceof com.secret.prettyhezi.View.t)) {
            ((com.secret.prettyhezi.View.t) viewS0).b();
        }
        if (!this.K) {
            this.f8283u.setVisibility(0);
            X0(true);
        }
        this.H.removeAllViews();
    }

    void Z0() {
        String strI = g4.f.a().i("keyLastPopupNoticeDate", HttpUrl.FRAGMENT_ENCODE_SET);
        String str = new SimpleDateFormat("yyyy-MM-dd").format(new Date()) + MainApplication.f6868r.t();
        com.secret.prettyhezi.Server.q qVarGetPopItem = com.secret.prettyhezi.Server.r.GetPopItem();
        if (strI.equals(str) || qVarGetPopItem == null) {
            if (MainApplication.f6868r.r() == null || g4.f.a().i("keyLastPopupNoticeDateALL", HttpUrl.FRAGMENT_ENCODE_SET).equals(new SimpleDateFormat("yyyy-MM-dd").format(new Date()))) {
                return;
            }
            N0(Did3OM.class);
            return;
        }
        g4.f.a().q("keyLastPopupNoticeDate", str);
        if (qVarGetPopItem.content.length() < 400) {
            F(qVarGetPopItem.name, qVarGetPopItem.content, null, true).f8604f.setGravity(3);
            return;
        }
        com.secret.prettyhezi.controls.x xVar = new com.secret.prettyhezi.controls.x(this);
        xVar.i(qVarGetPopItem.name, qVarGetPopItem.content.substring(0, 400));
        xVar.f8604f.setGravity(3);
        xVar.d(new String[]{t0(R.string.cancel), "详情"}, new g(xVar, qVarGetPopItem));
        y(xVar, null, false);
    }

    @Override // x0.b
    public void a(x0.c cVar) {
        if (cVar == null) {
            return;
        }
        if (this.H.getScrollY() == 0) {
            cVar = x0.c.DOWN;
        }
        if (cVar != x0.c.DOWN) {
            if (this.K) {
                X0(false);
            }
        } else {
            if (this.K) {
                return;
            }
            this.f8283u.setVisibility(0);
            X0(true);
        }
    }

    void a1() {
        if (System.currentTimeMillis() - this.M > 2900) {
            if (this.f8281s.getVisibility() != 8) {
                this.f8281s.setVisibility(4);
            }
            if (this.f8282t.getVisibility() != 8) {
                this.f8282t.setVisibility(4);
            }
        }
    }

    @Override // x0.b
    public void b() {
    }

    void b1() {
        this.f8283u.postDelayed(new h(), 300000L);
    }

    @Override // x0.b
    public void c(int i6, boolean z5, boolean z6) {
        if (this.J == i6) {
            return;
        }
        this.J = i6;
        if (this.H.getChildCount() > 0) {
            View childAt = this.H.getChildAt(0);
            if (childAt instanceof com.secret.prettyhezi.View.t) {
                ((com.secret.prettyhezi.View.t) childAt).D(i6);
            }
        }
    }

    void c1() {
        com.secret.prettyhezi.View.t fVar;
        int i6;
        int i7 = this.f8279q;
        if (i7 == 103) {
            fVar = new com.secret.prettyhezi.View.f(this, 103, 0);
            fVar.A = t0(R.string.Unfollow);
            i6 = R.string.NoFollowingBoxHint;
        } else {
            if (i7 != 104) {
                return;
            }
            fVar = new com.secret.prettyhezi.View.v(this);
            i6 = R.string.DefaultNoDataHint;
        }
        fVar.f(t0(i6));
        V0(fVar);
    }

    void d1() {
        if (this.I == null) {
            LinearLayout linearLayout = new LinearLayout(this);
            this.I = linearLayout;
            linearLayout.setOrientation(0);
            this.I.setGravity(1);
            r rVar = new r(t0(R.string.Default), 104);
            r rVar2 = new r(t0(R.string.Box), 103);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(60.0f), -1);
            this.I.addView(rVar, layoutParams);
            this.I.addView(rVar2, layoutParams);
        }
        if (this.I.getParent() == null) {
            this.A.addView(this.I, new LinearLayout.LayoutParams(-1, -1));
        }
    }

    void e1(int i6) {
        this.f8279q = i6;
        Y0();
        this.D.setVisibility(8);
        this.f8284v.setVisibility(8);
        this.f8287y.setVisibility(8);
        this.f8286x.setVisibility(8);
        this.f8285w.setVisibility(i6 == 103 ? 0 : 8);
        this.f8285w.setText(t0(R.string.edit));
        this.A.setVisibility(0);
        this.A.removeAllViews();
        d1();
        ((r) this.I.getChildAt(0)).b(i6 == 104);
        ((r) this.I.getChildAt(1)).b(i6 == 103);
        c1();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void f1(int i6, boolean z5) {
        View viewS0;
        com.secret.prettyhezi.View.t fVar;
        int i7 = this.f8279q;
        if (i7 == 1 || i7 == 2) {
            com.secret.prettyhezi.View.j jVar = new com.secret.prettyhezi.View.j(this, this.f8279q);
            jVar.O(i6);
            fVar = jVar;
            V0(fVar);
        } else {
            if (i7 == 3) {
                com.secret.prettyhezi.View.k kVar = new com.secret.prettyhezi.View.k(this, 3);
                kVar.O(i6);
                fVar = kVar;
            } else if (i7 != 4) {
                if (i7 == 100) {
                    fVar = new com.secret.prettyhezi.View.f(this, this.f8279q, i6);
                }
            }
            V0(fVar);
        }
        if (i6 == 0 || !z5 || (viewS0 = S0()) == null || !(viewS0 instanceof com.secret.prettyhezi.View.t)) {
            return;
        }
        ((com.secret.prettyhezi.View.t) viewS0).c();
    }

    public void g1(int i6, int i7, boolean z5) {
        i1();
        this.D.setVisibility(8);
        this.f8279q = i6;
        z zVar = new z(this, i6);
        this.B = zVar;
        zVar.b(i7, z5);
        this.B.setListener(new a());
        this.A.addView(this.B, new LinearLayout.LayoutParams(-1, -1));
        f1(this.B.d(i7), z5);
    }

    void h1() {
        this.f8279q = 101;
        Y0();
        this.D.setVisibility(8);
        this.f8287y.setVisibility(8);
        this.f8286x.setVisibility(0);
        this.f8285w.setVisibility(0);
        this.f8285w.setText(t0(R.string.edit));
        this.A.setVisibility(8);
        this.f8284v.setVisibility(0);
        this.f8284v.setText(R.string.my_boxes);
        com.secret.prettyhezi.View.f fVar = new com.secret.prettyhezi.View.f(this, this.f8279q, 0);
        fVar.f8153z = true;
        V0(fVar);
    }

    void i1() {
        Y0();
        this.f8284v.setVisibility(8);
        this.f8287y.setVisibility(0);
        this.f8286x.setVisibility(8);
        this.f8285w.setVisibility(8);
        this.A.setVisibility(0);
        this.A.removeAllViews();
        this.B = null;
        this.C = null;
    }

    void j1(int i6, int i7) {
        com.secret.prettyhezi.View.t tVar;
        this.F = i6;
        this.G = i7;
        int i8 = this.f8279q;
        if (i8 == 5 || i8 == 6) {
            com.secret.prettyhezi.View.j jVar = new com.secret.prettyhezi.View.j(this, this.f8279q);
            jVar.S(i6, i7, this.E);
            tVar = jVar;
        } else {
            if (i8 != 7) {
                return;
            }
            com.secret.prettyhezi.View.k kVar = new com.secret.prettyhezi.View.k(this, 7);
            kVar.S(i6, i7, this.E);
            tVar = kVar;
        }
        V0(tVar);
    }

    public void k1(int i6, int i7) {
        this.E = i7;
        if (i6 != this.f8279q || this.F == 100) {
            this.f8279q = i6;
            i1();
            this.D.setVisibility(0);
            this.G = 0;
            this.F = 2;
            b0 b0Var = new b0(this, i6);
            this.C = b0Var;
            b0Var.setListener(new q(i6));
            this.A.addView(this.C, new LinearLayout.LayoutParams(-1, -1));
        } else {
            Y0();
        }
        this.D.a(i6, this.F == 3, this.E);
        j1(this.F, this.G);
    }

    public void l1(long j6) {
        z zVar = this.B;
        if (zVar != null) {
            zVar.a(j6 + HttpUrl.FRAGMENT_ENCODE_SET);
        }
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        N = this;
        MainApplication.f6868r.K(this);
        RelativeLayout relativeLayoutE0 = E0(3, 4);
        this.f8280r = new C0226r(this);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        relativeLayoutE0.addView(linearLayout, new RelativeLayout.LayoutParams(-1, -1));
        W0(relativeLayoutE0);
        T0(linearLayout);
        com.secret.prettyhezi.Upload.g gVar = new com.secret.prettyhezi.Upload.g(this, new o());
        this.D = gVar;
        linearLayout.addView(gVar, new LinearLayout.LayoutParams(-1, g4.h.r(46.0f)));
        RelativeLayout relativeLayout = new RelativeLayout(this);
        linearLayout.addView(relativeLayout, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        x0.a aVar = new x0.a(this);
        this.H = aVar;
        aVar.setScrollViewCallbacks(this);
        relativeLayout.addView(this.H, new RelativeLayout.LayoutParams(-1, -1));
        U0(relativeLayout);
        if (MainApplication.f6868r.r() != null) {
            e1(104);
        } else {
            g1(100, 2, true);
        }
        System.setProperty("http.keepAlive", "false");
        Z0();
        b1();
        if (!BrmpD.f6166y) {
            UytRUHE.T0(this);
        } else {
            BrmpD.f6166y = false;
            linearLayout.postDelayed(new p(), 500L);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (i6 == 4 && keyEvent.getAction() == 0) {
            if (this.f8280r.b()) {
                this.f8280r.a();
                return true;
            }
            C(t0(R.string.ExitConfirm), new c(), true);
        }
        return super.onKeyDown(i6, keyEvent);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onPause() {
        super.onPause();
        View viewS0 = S0();
        if (viewS0 == null || !(viewS0 instanceof com.secret.prettyhezi.View.t)) {
            return;
        }
        viewS0.postDelayed(new b(viewS0), 1000L);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onResume() {
        super.onResume();
        View viewS0 = S0();
        if (viewS0 != null) {
            boolean z5 = viewS0 instanceof com.secret.prettyhezi.View.t;
        }
        com.secret.prettyhezi.User.Ticket.a.a();
        com.secret.prettyhezi.message.c.c();
    }
}
