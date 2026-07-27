package com.secret.prettyhezi.controls;

import android.graphics.Color;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import android.widget.TextView;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Yclh4J3zF;
import x0.d;

/* JADX INFO: loaded from: classes.dex */
public class l extends FrameLayout implements x0.b {
    public long A;
    float B;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Yclh4J3zF f8493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    x0.d f8494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    x0.a f8495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    View f8496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    g[] f8497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f8498g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f8499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    LinearLayout f8500i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    f f8501j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    TextView f8502k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    com.secret.prettyhezi.View.q f8503l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private VelocityTracker f8504m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private OverScroller f8505n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f8506o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f8507p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f8508q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f8509r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    long f8510s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f8511t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f8512u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    d.a f8513v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f8514w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f8515x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f8516y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f8517z;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            l.this.f8495d.scrollTo(0, 0);
            View viewD = l.this.d();
            if (viewD instanceof com.secret.prettyhezi.View.t) {
                ((com.secret.prettyhezi.View.t) viewD).C();
                l.this.f8502k.setVisibility(8);
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.s();
        }
    }

    class c implements d.a {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                l.this.w();
            }
        }

        c() {
        }

        @Override // x0.d.a
        public void a(MotionEvent motionEvent) {
            l lVar = l.this;
            float f6 = lVar.B;
            if (f6 == 0.0f || f6 == lVar.f8498g) {
                return;
            }
            lVar.f8504m.computeCurrentVelocity(1000, l.this.f8507p);
            int yVelocity = (int) l.this.f8504m.getYVelocity(l.this.f8508q);
            l.this.f8508q = -1;
            l.this.f8505n.forceFinished(true);
            l lVar2 = l.this;
            lVar2.f8505n.fling(0, (int) lVar2.B, 0, yVelocity, 0, 0, 0, lVar2.f8498g);
            new Handler().post(new a());
        }

        @Override // x0.d.a
        public void b(MotionEvent motionEvent) {
            l lVar = l.this;
            lVar.f8512u = lVar.f8495d.getCurrentScrollY();
            l.this.f8508q = motionEvent.getPointerId(0);
            l.this.f8505n.forceFinished(true);
            if (l.this.f8504m == null) {
                l.this.f8504m = VelocityTracker.obtain();
            } else {
                l.this.f8504m.clear();
            }
            l lVar2 = l.this;
            lVar2.f8506o = lVar2.B;
            MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            motionEventObtainNoHistory.setLocation(0.0f, l.this.f8506o);
            l.this.f8504m.addMovement(motionEventObtainNoHistory);
        }

        @Override // x0.d.a
        public boolean c(MotionEvent motionEvent, boolean z5, float f6, float f7) {
            if (Math.abs(f7) < 4.0f) {
                return false;
            }
            return 0.0f < l.this.f8494c.getY() || (z5 && ((float) l.this.f8495d.getCurrentScrollY()) - f7 < 0.0f);
        }

        @Override // x0.d.a
        public void d(MotionEvent motionEvent, float f6, float f7) {
            float translationY = l.this.f8494c.getTranslationY();
            l lVar = l.this;
            float f8 = (translationY - lVar.f8512u) + f7;
            if (f8 < 0.0f) {
                f8 = 0.0f;
            } else {
                int i6 = lVar.f8498g;
                if (i6 < f8) {
                    f8 = i6;
                }
            }
            lVar.x(f8);
            MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            motionEventObtainNoHistory.setLocation(0.0f, f8);
            l.this.f8504m.addMovement(motionEventObtainNoHistory);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.w();
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.View.t f8523a;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
            }
        }

        e(com.secret.prettyhezi.View.t tVar) {
            this.f8523a = tVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.f8495d.scrollTo(0, this.f8523a.getOldScrollY());
            l.this.f8495d.postDelayed(new a(), 50L);
        }
    }

    public interface f {
        int a();

        String b(int i6);

        String c(int i6);

        View d(int i6);

        View e();
    }

    class g extends LinearLayout {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public TextView f8526b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public TextView f8527c;

        class a extends g4.e {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ l f8529d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f8530e;

            a(l lVar, int i6) {
                this.f8529d = lVar;
                this.f8530e = i6;
            }

            @Override // g4.e
            public void a(View view) {
                l.this.f(this.f8530e);
            }
        }

        public g(Yclh4J3zF yclh4J3zF, String str, String str2, int i6) {
            super(yclh4J3zF);
            setOrientation(1);
            setGravity(17);
            this.f8526b = g4.d.b(yclh4J3zF, 14.0f, -16777216, str);
            TextView textViewB = g4.d.b(yclh4J3zF, 12.0f, Color.parseColor("#333333"), str2);
            this.f8527c = textViewB;
            textViewB.setSingleLine(true);
            addView(this.f8526b, new LinearLayout.LayoutParams(-2, -2));
            addView(this.f8527c, new LinearLayout.LayoutParams(-2, -2));
            int color = Color.parseColor("#e0e0e0");
            setBackground(g4.h.i(0, color, color));
            setOnClickListener(new a(l.this, i6));
        }
    }

    public l(Yclh4J3zF yclh4J3zF, int i6, f fVar) {
        super(yclh4J3zF);
        this.f8499h = g4.h.r(56.0f);
        this.f8502k = null;
        this.f8503l = null;
        this.f8508q = -1;
        this.f8509r = false;
        this.f8510s = 0L;
        this.f8511t = false;
        this.f8513v = new c();
        this.f8514w = 0;
        this.f8515x = -1;
        this.f8516y = false;
        this.f8517z = false;
        this.A = 0L;
        this.B = 0.0f;
        this.f8493b = yclh4J3zF;
        this.f8501j = fVar;
        this.f8498g = fVar.a();
        View viewE = fVar.e();
        this.f8496e = viewE;
        addView(viewE, new FrameLayout.LayoutParams(-1, this.f8498g));
        x0.d dVar = new x0.d(yclh4J3zF);
        this.f8494c = dVar;
        dVar.setScrollInterceptionListener(this.f8513v);
        addView(this.f8494c, new FrameLayout.LayoutParams(-1, -1));
        x0.a aVar = new x0.a(yclh4J3zF);
        this.f8495d = aVar;
        aVar.setScrollViewCallbacks(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = this.f8499h;
        this.f8494c.addView(this.f8495d, layoutParams);
        LinearLayout linearLayout = new LinearLayout(yclh4J3zF);
        this.f8500i = linearLayout;
        linearLayout.setBackgroundColor(-1);
        this.f8500i.setPadding(g4.h.r(2.0f), g4.h.r(4.0f), g4.h.r(2.0f), g4.h.r(4.0f));
        addView(this.f8500i, new LinearLayout.LayoutParams(-1, -2));
        this.f8497f = new g[i6];
        int i7 = 0;
        while (true) {
            g[] gVarArr = this.f8497f;
            if (i7 >= gVarArr.length) {
                x(this.f8498g);
                this.f8505n = new OverScroller(yclh4J3zF);
                this.f8507p = ViewConfiguration.get(yclh4J3zF).getScaledMaximumFlingVelocity();
                return;
            } else {
                gVarArr[i7] = new g(yclh4J3zF, fVar.c(i7), fVar.b(i7), i7);
                this.f8500i.addView(this.f8497f[i7], new LinearLayout.LayoutParams(0, g4.h.r(48.0f), 1.0f));
                i7++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        boolean z5 = false;
        float f6 = 0.0f;
        if (this.f8505n.computeScrollOffset()) {
            float currY = this.f8505n.getCurrY();
            int i6 = this.f8498g;
            if (i6 >= currY && currY >= 0.0f) {
                f6 = currY;
            } else if (currY > i6) {
                f6 = i6;
            } else if (0.0f <= currY) {
                f6 = currY;
            }
            z5 = true;
        }
        if (z5) {
            x((int) f6);
            new Handler().post(new d());
        }
    }

    @Override // x0.b
    public void a(x0.c cVar) {
        if (cVar == null || !this.f8509r) {
            return;
        }
        if (this.f8495d.getScrollY() == 0) {
            cVar = x0.c.DOWN;
        }
        boolean z5 = false;
        if (cVar == x0.c.DOWN) {
            View viewD = d();
            if ((viewD instanceof com.secret.prettyhezi.View.t) && ((com.secret.prettyhezi.View.t) viewD).f8130c > 5) {
                z5 = true;
            }
        }
        v(z5);
    }

    @Override // x0.b
    public void b() {
    }

    @Override // x0.b
    public void c(int i6, boolean z5, boolean z6) {
        if (this.f8514w == i6) {
            return;
        }
        this.f8514w = i6;
        if (this.f8495d.getChildCount() > 0) {
            View childAt = this.f8495d.getChildAt(0);
            if (childAt instanceof com.secret.prettyhezi.View.t) {
                ((com.secret.prettyhezi.View.t) childAt).D(i6);
            }
        }
    }

    public View d() {
        return this.f8495d.getChildAt(0);
    }

    public int e() {
        return this.f8515x;
    }

    public void f(int i6) {
        if (this.f8515x == i6) {
            this.f8495d.scrollTo(0, 0);
            return;
        }
        this.f8515x = i6;
        int i7 = 0;
        while (true) {
            g[] gVarArr = this.f8497f;
            if (i7 >= gVarArr.length) {
                break;
            }
            gVarArr[i7].setSelected(i7 == this.f8515x);
            i7++;
        }
        if (this.f8495d.getChildCount() > 0) {
            View childAt = this.f8495d.getChildAt(0);
            if (childAt instanceof com.secret.prettyhezi.View.t) {
                ((com.secret.prettyhezi.View.t) childAt).B();
            }
        }
        this.f8495d.removeAllViews();
        View viewD = this.f8501j.d(i6);
        if (viewD.getParent() != null) {
            ((ViewGroup) viewD.getParent()).removeView(viewD);
        }
        this.f8495d.addView(viewD, new FrameLayout.LayoutParams(-1, -2));
        boolean z5 = viewD instanceof com.secret.prettyhezi.View.t;
        if (z5) {
            this.f8495d.postDelayed(new e((com.secret.prettyhezi.View.t) viewD), 50L);
        }
        v(false);
        if (z5) {
            com.secret.prettyhezi.View.t tVar = (com.secret.prettyhezi.View.t) viewD;
            tVar.J(this.f8516y);
            tVar.K(this.f8517z);
            com.secret.prettyhezi.View.q qVar = this.f8503l;
            if (qVar != null) {
                tVar.e(qVar, this.f8502k);
            }
        }
    }

    public void g(boolean z5) {
        this.f8516y = z5;
        View viewD = d();
        if (viewD instanceof com.secret.prettyhezi.View.t) {
            ((com.secret.prettyhezi.View.t) viewD).J(this.f8516y);
        }
    }

    public void h(boolean z5) {
        this.f8517z = z5;
        View viewD = d();
        if (viewD instanceof com.secret.prettyhezi.View.t) {
            ((com.secret.prettyhezi.View.t) viewD).K(this.f8517z);
        }
    }

    public View r() {
        Yclh4J3zF yclh4J3zF = this.f8493b;
        TextView textViewB = g4.d.b(yclh4J3zF, 18.0f, -16777216, yclh4J3zF.t0(R.string.no_data));
        textViewB.setGravity(17);
        textViewB.setBackgroundColor(-1);
        textViewB.setMinHeight((this.f8493b.o().y - this.f8499h) - g4.h.r(20.0f));
        return textViewB;
    }

    void s() {
        if (System.currentTimeMillis() - this.f8510s > 2900) {
            this.f8502k.setVisibility(8);
            this.f8503l.setVisibility(4);
        }
    }

    public void t() {
        if (this.f8495d.getChildCount() > 0) {
            View childAt = this.f8495d.getChildAt(0);
            if (childAt instanceof com.secret.prettyhezi.View.t) {
                ((com.secret.prettyhezi.View.t) childAt).B();
            }
        }
    }

    public void u() {
        if (this.f8495d.getChildCount() > 0) {
            boolean z5 = this.f8495d.getChildAt(0) instanceof com.secret.prettyhezi.View.t;
        }
    }

    void v(boolean z5) {
        if (this.f8511t == z5) {
            return;
        }
        this.f8511t = z5;
        if (!z5) {
            TextView textView = this.f8502k;
            if (textView != null) {
                textView.setVisibility(8);
                this.f8503l.setVisibility(8);
                return;
            }
            return;
        }
        if (this.f8502k == null) {
            this.f8502k = com.secret.prettyhezi.View.q.e(this.f8493b);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, g4.h.r(42.0f));
            layoutParams.topMargin = getHeight() - layoutParams.height;
            layoutParams.rightMargin = g4.h.r(60.0f);
            addView(this.f8502k, layoutParams);
            this.f8502k.setOnClickListener(new a());
            this.f8503l = new com.secret.prettyhezi.View.q(this.f8493b);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(g4.h.r(60.0f), -1);
            layoutParams2.leftMargin = getWidth() - layoutParams2.width;
            layoutParams2.topMargin = this.f8499h;
            addView(this.f8503l, layoutParams2);
            View childAt = this.f8495d.getChildAt(0);
            if (childAt instanceof com.secret.prettyhezi.View.t) {
                ((com.secret.prettyhezi.View.t) childAt).e(this.f8503l, this.f8502k);
            }
        }
        this.f8502k.setVisibility(0);
        this.f8503l.setVisibility(0);
        this.f8510s = System.currentTimeMillis();
        postDelayed(new b(), 3000L);
    }

    protected void x(float f6) {
        if (this.B == f6) {
            return;
        }
        this.B = f6;
        this.A = System.currentTimeMillis();
        this.f8494c.setTranslationY(f6);
        this.f8496e.setTranslationY(f6 - this.f8498g);
        this.f8500i.setTranslationY(Math.max(0.0f, f6));
        com.secret.prettyhezi.View.q qVar = this.f8503l;
        if (qVar != null) {
            ((FrameLayout.LayoutParams) qVar.getLayoutParams()).topMargin = this.f8499h + ((int) Math.max(0.0f, f6));
            this.f8503l.requestLayout();
        }
    }
}
