package e0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference f9565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Runnable f9566b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Runnable f9567c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f9568d = -1;

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s0 f9569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f9570b;

        a(s0 s0Var, View view) {
            this.f9569a = s0Var;
            this.f9570b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f9569a.a(this.f9570b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f9569a.b(this.f9570b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f9569a.c(this.f9570b);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u0 f9572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f9573b;

        b(u0 u0Var, View view) {
            this.f9572a = u0Var;
            this.f9573b = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f9572a.a(this.f9573b);
        }
    }

    r0(View view) {
        this.f9565a = new WeakReference(view);
    }

    private void g(View view, s0 s0Var) {
        if (s0Var != null) {
            view.animate().setListener(new a(s0Var, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public r0 a(float f6) {
        View view = (View) this.f9565a.get();
        if (view != null) {
            view.animate().alpha(f6);
        }
        return this;
    }

    public void b() {
        View view = (View) this.f9565a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long c() {
        View view = (View) this.f9565a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public r0 d(long j6) {
        View view = (View) this.f9565a.get();
        if (view != null) {
            view.animate().setDuration(j6);
        }
        return this;
    }

    public r0 e(Interpolator interpolator) {
        View view = (View) this.f9565a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public r0 f(s0 s0Var) {
        View view = (View) this.f9565a.get();
        if (view != null) {
            g(view, s0Var);
        }
        return this;
    }

    public r0 h(long j6) {
        View view = (View) this.f9565a.get();
        if (view != null) {
            view.animate().setStartDelay(j6);
        }
        return this;
    }

    public r0 i(u0 u0Var) {
        View view = (View) this.f9565a.get();
        if (view != null) {
            view.animate().setUpdateListener(u0Var != null ? new b(u0Var, view) : null);
        }
        return this;
    }

    public void j() {
        View view = (View) this.f9565a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public r0 k(float f6) {
        View view = (View) this.f9565a.get();
        if (view != null) {
            view.animate().translationY(f6);
        }
        return this;
    }
}
