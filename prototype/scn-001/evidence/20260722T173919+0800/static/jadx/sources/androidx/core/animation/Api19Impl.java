package androidx.core.animation;

import android.animation.Animator;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(19)
final class Api19Impl {
    public static final Api19Impl INSTANCE = new Api19Impl();

    private Api19Impl() {
    }

    @DoNotInline
    public static final void addPauseListener(Animator animator, Animator.AnimatorPauseListener animatorPauseListener) {
        pn1.f(animator, "animator");
        pn1.f(animatorPauseListener, "listener");
        animator.addPauseListener(animatorPauseListener);
    }
}
