package com.secret.prettyhezi;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.View.a0;
import com.secret.prettyhezi.controls.d0;

/* JADX INFO: loaded from: classes.dex */
public class DPn7B extends QxCkV implements x0.b {
    static final String[] J = {"匹配度", "最新", "收藏量", "关注量"};
    static final String[] K = {"匹配度", "最新", "收藏量", "解锁量"};
    static final String[] L = {"匹配度", "最新", "收藏量"};
    TextView A;
    com.secret.prettyhezi.View.q B;
    int E;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LinearLayout f6147r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public x0.a f6148s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public RelativeLayout f6149t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    RelativeLayout f6150u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    String f6151v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    String f6152w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    String f6153x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f6154y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    com.secret.prettyhezi.View.t f6155z;
    LinearLayout C = null;
    a0[] D = null;
    boolean F = true;
    ValueAnimator G = null;
    boolean H = false;
    long I = 0;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            DPn7B.this.f6148s.scrollTo(0, 0);
        }
    }

    class b extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a0 f6157d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f6158e;

        b(a0 a0Var, int i6) {
            this.f6157d = a0Var;
            this.f6158e = i6;
        }

        @Override // g4.e
        public void a(View view) {
            if (this.f6157d.f7969f) {
                DPn7B.this.f6148s.scrollTo(0, 0);
            } else {
                DPn7B.this.c1(this.f6158e);
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Yclh4J3zF yclh4J3zFJ = g4.h.j();
            DPn7B dPn7B = DPn7B.this;
            if (yclh4J3zFJ != dPn7B) {
                dPn7B.f6155z.B();
            }
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f6161a;

        d(int i6) {
            this.f6161a = i6;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) DPn7B.this.f6149t.getLayoutParams();
            marginLayoutParams.topMargin = iIntValue - this.f6161a;
            DPn7B.this.f6149t.setLayoutParams(marginLayoutParams);
        }
    }

    class e extends d0 {
        e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            DPn7B.this.G = null;
        }
    }

    class f extends g4.e {
        f() {
        }

        @Override // g4.e
        public void a(View view) {
            DPn7B.this.f6148s.scrollTo(0, 0);
            DPn7B.this.f6155z.C();
            DPn7B.this.A.setVisibility(8);
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DPn7B.this.Z0();
        }
    }

    public static void T0(Context context, String str, String str2, int i6) {
        Intent intent = new Intent(context, (Class<?>) DPn7B.class);
        Bundle bundle = new Bundle();
        bundle.putString("title", str);
        bundle.putString("page", str2);
        bundle.putInt("type", i6);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    void U0(int i6, String str) {
        a0 a0Var = new a0(this, str);
        this.D[i6 - 1] = a0Var;
        this.C.addView(a0Var, new LinearLayout.LayoutParams(0, -1, 1.0f));
        a0Var.setOnClickListener(new b(a0Var, i6));
        a0Var.b(false);
    }

    void V0() {
        String[] strArrY0 = Y0();
        if (strArrY0 != null) {
            this.f6153x = this.f6152w;
            int i6 = 0;
            if (this.f6154y == 100) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.f6153x.substring(0, r2.length() - 8));
                sb.append("desc=");
                sb.append(3);
                sb.append("&page=999");
                this.f6152w = sb.toString();
            }
            LinearLayout linearLayout = new LinearLayout(this);
            this.C = linearLayout;
            linearLayout.setBackgroundColor(Color.parseColor("#fcfcfc"));
            this.C.setOrientation(0);
            this.f6147r.addView(this.C, new LinearLayout.LayoutParams(-1, g4.h.r(36.0f)));
            this.D = new a0[strArrY0.length];
            while (i6 < strArrY0.length) {
                int i7 = i6 + 1;
                U0(i7, strArrY0[i6] + "↓");
                i6 = i7;
            }
        }
    }

    public void W0(boolean z5) {
        this.F = z5;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int height = this.f6149t.getHeight();
        int i6 = ((LinearLayout.LayoutParams) this.f6149t.getLayoutParams()).topMargin + height;
        ValueAnimator valueAnimatorOfInt = z5 ? ValueAnimator.ofInt(i6, height) : ValueAnimator.ofInt(i6, 0);
        this.G = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(300L);
        this.G.setInterpolator(new DecelerateInterpolator());
        this.G.addUpdateListener(new d(height));
        this.G.addListener(new e());
        this.G.start();
    }

    com.secret.prettyhezi.View.t X0(Yclh4J3zF yclh4J3zF) {
        int i6 = this.f6154y;
        if (i6 == 3) {
            return new com.secret.prettyhezi.View.k(yclh4J3zF, 3);
        }
        if (i6 == 7) {
            return new com.secret.prettyhezi.View.k(yclh4J3zF, 7);
        }
        if (i6 == 4) {
            return new com.secret.prettyhezi.View.j(yclh4J3zF, 4);
        }
        if (i6 == 100) {
            return new com.secret.prettyhezi.View.f(yclh4J3zF);
        }
        if (i6 == 5) {
            com.secret.prettyhezi.View.j jVar = new com.secret.prettyhezi.View.j(yclh4J3zF, 5);
            jVar.R = 2;
            return jVar;
        }
        if (i6 == 2) {
            return new com.secret.prettyhezi.View.j(yclh4J3zF, 2);
        }
        if (i6 == 1) {
            return new com.secret.prettyhezi.View.j(yclh4J3zF, 1);
        }
        if (i6 != 6) {
            return null;
        }
        com.secret.prettyhezi.View.j jVar2 = new com.secret.prettyhezi.View.j(yclh4J3zF, this.f6154y);
        jVar2.R = 2;
        return jVar2;
    }

    String[] Y0() {
        int i6 = this.f6154y;
        if (i6 == 2 || i6 == 1 || i6 == 3 || i6 == 4) {
            return L;
        }
        if (i6 == 5 || i6 == 6 || i6 == 7) {
            return K;
        }
        if (i6 == 100) {
            return J;
        }
        return null;
    }

    void Z0() {
        if (System.currentTimeMillis() - this.I > 2900) {
            this.A.setVisibility(8);
            this.B.setVisibility(4);
        }
    }

    @Override // x0.b
    public void a(x0.c cVar) {
        if (cVar == null) {
            return;
        }
        if (this.f6148s.getScrollY() == 0) {
            cVar = x0.c.DOWN;
        }
        boolean z5 = false;
        if (cVar == x0.c.DOWN) {
            if (!this.F) {
                this.f6149t.setVisibility(0);
                W0(true);
            }
            if (this.f6155z.f8130c > 5) {
                z5 = true;
            }
        } else if (this.F) {
            W0(false);
        }
        b1(z5);
    }

    public void a1(int i6) {
        com.secret.prettyhezi.View.t tVar = this.f6155z;
        if (tVar != null) {
            tVar.D(i6);
        }
    }

    @Override // x0.b
    public void b() {
    }

    void b1(boolean z5) {
        if (this.H == z5) {
            return;
        }
        this.H = z5;
        if (!z5) {
            TextView textView = this.A;
            if (textView != null) {
                textView.setVisibility(8);
                this.B.setVisibility(8);
                return;
            }
            return;
        }
        if (this.A == null) {
            this.A = com.secret.prettyhezi.View.q.e(this);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, g4.h.r(42.0f));
            layoutParams.addRule(12, -1);
            this.f6150u.addView(this.A, layoutParams);
            this.A.setOnClickListener(new f());
            this.B = new com.secret.prettyhezi.View.q(this);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(g4.h.r(60.0f), -1);
            layoutParams2.addRule(11, -1);
            this.f6150u.addView(this.B, layoutParams2);
            this.f6155z.e(this.B, this.A);
        }
        this.A.setVisibility(0);
        this.B.setVisibility(0);
        this.I = System.currentTimeMillis();
        this.f6150u.postDelayed(new g(), 3000L);
    }

    @Override // x0.b
    public void c(int i6, boolean z5, boolean z6) {
        if (this.E == i6) {
            return;
        }
        this.E = i6;
        a1(i6);
    }

    void c1(int i6) {
        int i7 = 0;
        while (true) {
            a0[] a0VarArr = this.D;
            if (i7 >= a0VarArr.length) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.f6153x.substring(0, r2.length() - 8));
                sb.append("desc=");
                sb.append(i6);
                sb.append("&page=999");
                this.f6155z.g(sb.toString());
                this.f6155z.o(0);
                return;
            }
            a0VarArr[i7].b(i6 + (-1) == i7);
            i7++;
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f6151v = extras.getString("title");
            this.f6152w = extras.getString("page");
            this.f6154y = extras.getInt("type");
        }
        LinearLayout linearLayoutC0 = C0(3, 4);
        this.f6147r = linearLayoutC0;
        RelativeLayout relativeLayoutN = N(linearLayoutC0, this.f6151v);
        this.f6149t = relativeLayoutN;
        relativeLayoutN.setOnClickListener(new a());
        V0();
        RelativeLayout relativeLayout = new RelativeLayout(this);
        this.f6150u = relativeLayout;
        this.f6147r.addView(relativeLayout, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        x0.a aVar = new x0.a(this);
        this.f6148s = aVar;
        aVar.setScrollViewCallbacks(this);
        this.f6150u.addView(this.f6148s, new RelativeLayout.LayoutParams(-1, -1));
        com.secret.prettyhezi.View.t tVarX0 = X0(this);
        this.f6155z = tVarX0;
        this.f6148s.addView(tVarX0);
        c1(this.f6154y != 100 ? 1 : 3);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.secret.prettyhezi.View.t tVar = this.f6155z;
        if (tVar != null) {
            tVar.b();
        }
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onPause() {
        super.onPause();
        com.secret.prettyhezi.View.t tVar = this.f6155z;
        if (tVar != null) {
            tVar.postDelayed(new c(), 1000L);
        }
    }
}
