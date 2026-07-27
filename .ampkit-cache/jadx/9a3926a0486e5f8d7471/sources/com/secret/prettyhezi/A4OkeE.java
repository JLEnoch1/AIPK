package com.secret.prettyhezi;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.secret.prettyhezi.controls.d0;

/* JADX INFO: loaded from: classes.dex */
public abstract class A4OkeE extends QxCkV implements x0.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LinearLayout f6105r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public x0.a f6106s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public RelativeLayout f6107t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f6108u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    boolean f6109v = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    ValueAnimator f6110w = null;

    class a extends g4.e {
        a() {
        }

        @Override // g4.e
        public void a(View view) {
            A4OkeE.this.f6106s.scrollTo(0, 0);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f6112a;

        b(int i6) {
            this.f6112a = i6;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) A4OkeE.this.f6107t.getLayoutParams();
            marginLayoutParams.topMargin = iIntValue - this.f6112a;
            A4OkeE.this.f6107t.setLayoutParams(marginLayoutParams);
        }
    }

    class c extends d0 {
        c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            A4OkeE.this.f6110w = null;
        }
    }

    public abstract RelativeLayout T0();

    public void U0(boolean z5) {
        this.f6109v = z5;
        ValueAnimator valueAnimator = this.f6110w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int height = this.f6107t.getHeight();
        int i6 = ((LinearLayout.LayoutParams) this.f6107t.getLayoutParams()).topMargin + height;
        ValueAnimator valueAnimatorOfInt = z5 ? ValueAnimator.ofInt(i6, height) : ValueAnimator.ofInt(i6, 0);
        this.f6110w = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(300L);
        this.f6110w.setInterpolator(new DecelerateInterpolator());
        this.f6110w.addUpdateListener(new b(height));
        this.f6110w.addListener(new c());
        this.f6110w.start();
    }

    public abstract View V0();

    public void W0(int i6) {
    }

    protected void X0() {
    }

    @Override // x0.b
    public void a(x0.c cVar) {
        if (cVar == null) {
            return;
        }
        if (this.f6106s.getScrollY() == 0) {
            cVar = x0.c.DOWN;
        }
        if (cVar != x0.c.DOWN) {
            if (this.f6109v) {
                U0(false);
            }
        } else {
            if (this.f6109v) {
                return;
            }
            this.f6107t.setVisibility(0);
            U0(true);
        }
    }

    @Override // x0.b
    public void b() {
    }

    @Override // x0.b
    public void c(int i6, boolean z5, boolean z6) {
        if (this.f6108u == i6) {
            return;
        }
        this.f6108u = i6;
        W0(i6);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        X0();
        this.f6105r = C0(3, 4);
        RelativeLayout relativeLayoutT0 = T0();
        this.f6107t = relativeLayoutT0;
        relativeLayoutT0.setOnClickListener(new a());
        x0.a aVar = new x0.a(this);
        this.f6106s = aVar;
        aVar.setScrollViewCallbacks(this);
        this.f6105r.addView(this.f6106s, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        this.f6106s.addView(V0());
    }
}
