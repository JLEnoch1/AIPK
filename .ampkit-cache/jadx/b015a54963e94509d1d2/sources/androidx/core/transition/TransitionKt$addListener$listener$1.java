package androidx.core.transition;

import android.transition.Transition;
import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
public final class TransitionKt$addListener$listener$1 implements Transition.TransitionListener {
    final /* synthetic */ e31<Transition, k34> $onCancel;
    final /* synthetic */ e31<Transition, k34> $onEnd;
    final /* synthetic */ e31<Transition, k34> $onPause;
    final /* synthetic */ e31<Transition, k34> $onResume;
    final /* synthetic */ e31<Transition, k34> $onStart;

    /* JADX WARN: Multi-variable type inference failed */
    public TransitionKt$addListener$listener$1(e31<? super Transition, k34> e31Var, e31<? super Transition, k34> e31Var2, e31<? super Transition, k34> e31Var3, e31<? super Transition, k34> e31Var4, e31<? super Transition, k34> e31Var5) {
        this.$onEnd = e31Var;
        this.$onResume = e31Var2;
        this.$onPause = e31Var3;
        this.$onCancel = e31Var4;
        this.$onStart = e31Var5;
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionCancel(Transition transition) {
        pn1.f(transition, "transition");
        this.$onCancel.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionEnd(Transition transition) {
        pn1.f(transition, "transition");
        this.$onEnd.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionPause(Transition transition) {
        pn1.f(transition, "transition");
        this.$onPause.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionResume(Transition transition) {
        pn1.f(transition, "transition");
        this.$onResume.invoke(transition);
    }

    @Override // android.transition.Transition.TransitionListener
    public void onTransitionStart(Transition transition) {
        pn1.f(transition, "transition");
        this.$onStart.invoke(transition);
    }
}
