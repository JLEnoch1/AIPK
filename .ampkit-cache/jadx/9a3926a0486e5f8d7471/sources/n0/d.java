package n0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class d extends n0 {

    class a extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f12293a;

        a(View view) {
            this.f12293a = view;
        }

        @Override // n0.l.f
        public void b(l lVar) {
            a0.g(this.f12293a, 1.0f);
            a0.a(this.f12293a);
            lVar.O(this);
        }
    }

    private static class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f12295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f12296b = false;

        b(View view) {
            this.f12295a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a0.g(this.f12295a, 1.0f);
            if (this.f12296b) {
                this.f12295a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (e0.b0.N(this.f12295a) && this.f12295a.getLayerType() == 0) {
                this.f12296b = true;
                this.f12295a.setLayerType(2, null);
            }
        }
    }

    public d(int i6) {
        h0(i6);
    }

    private Animator i0(View view, float f6, float f7) {
        if (f6 == f7) {
            return null;
        }
        a0.g(view, f6);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) a0.f12265b, f7);
        objectAnimatorOfFloat.addListener(new b(view));
        a(new a(view));
        return objectAnimatorOfFloat;
    }

    private static float j0(s sVar, float f6) {
        Float f7;
        return (sVar == null || (f7 = (Float) sVar.f12385a.get("android:fade:transitionAlpha")) == null) ? f6 : f7.floatValue();
    }

    @Override // n0.n0
    public Animator d0(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        float fJ0 = j0(sVar, 0.0f);
        return i0(view, fJ0 != 1.0f ? fJ0 : 0.0f, 1.0f);
    }

    @Override // n0.n0
    public Animator f0(ViewGroup viewGroup, View view, s sVar, s sVar2) {
        a0.e(view);
        return i0(view, j0(sVar, 1.0f), 0.0f);
    }

    @Override // n0.n0, n0.l
    public void i(s sVar) {
        super.i(sVar);
        sVar.f12385a.put("android:fade:transitionAlpha", Float.valueOf(a0.c(sVar.f12386b)));
    }
}
