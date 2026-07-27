package androidx.core.animation;

import android.animation.Animator;
import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
public final class AnimatorKt$addListener$listener$1 implements Animator.AnimatorListener {
    final /* synthetic */ e31<Animator, k34> $onCancel;
    final /* synthetic */ e31<Animator, k34> $onEnd;
    final /* synthetic */ e31<Animator, k34> $onRepeat;
    final /* synthetic */ e31<Animator, k34> $onStart;

    /* JADX WARN: Multi-variable type inference failed */
    public AnimatorKt$addListener$listener$1(e31<? super Animator, k34> e31Var, e31<? super Animator, k34> e31Var2, e31<? super Animator, k34> e31Var3, e31<? super Animator, k34> e31Var4) {
        this.$onRepeat = e31Var;
        this.$onEnd = e31Var2;
        this.$onCancel = e31Var3;
        this.$onStart = e31Var4;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        pn1.f(animator, "animator");
        this.$onCancel.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        pn1.f(animator, "animator");
        this.$onEnd.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        pn1.f(animator, "animator");
        this.$onRepeat.invoke(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        pn1.f(animator, "animator");
        this.$onStart.invoke(animator);
    }
}
