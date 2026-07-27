package androidx.core.animation;

import android.animation.Animator;
import androidx.annotation.RequiresApi;
import com.umeng.ccg.a;
import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
public final class AnimatorKt {
    public static final Animator.AnimatorListener addListener(Animator animator, e31<? super Animator, k34> e31Var, e31<? super Animator, k34> e31Var2, e31<? super Animator, k34> e31Var3, e31<? super Animator, k34> e31Var4) {
        pn1.f(animator, "<this>");
        pn1.f(e31Var, "onEnd");
        pn1.f(e31Var2, "onStart");
        pn1.f(e31Var3, "onCancel");
        pn1.f(e31Var4, "onRepeat");
        AnimatorKt$addListener$listener$1 animatorKt$addListener$listener$1 = new AnimatorKt$addListener$listener$1(e31Var4, e31Var, e31Var3, e31Var2);
        animator.addListener(animatorKt$addListener$listener$1);
        return animatorKt$addListener$listener$1;
    }

    public static /* synthetic */ Animator.AnimatorListener addListener$default(Animator animator, e31 e31Var, e31 e31Var2, e31 e31Var3, e31 e31Var4, int i, Object obj) {
        if ((i & 1) != 0) {
            e31Var = new e31<Animator, k34>() { // from class: androidx.core.animation.AnimatorKt.addListener.1
                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(Animator animator2) {
                    invoke2(animator2);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Animator animator2) {
                    pn1.f(animator2, "it");
                }
            };
        }
        if ((i & 2) != 0) {
            e31Var2 = new e31<Animator, k34>() { // from class: androidx.core.animation.AnimatorKt.addListener.2
                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(Animator animator2) {
                    invoke2(animator2);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Animator animator2) {
                    pn1.f(animator2, "it");
                }
            };
        }
        if ((i & 4) != 0) {
            e31Var3 = new e31<Animator, k34>() { // from class: androidx.core.animation.AnimatorKt.addListener.3
                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(Animator animator2) {
                    invoke2(animator2);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Animator animator2) {
                    pn1.f(animator2, "it");
                }
            };
        }
        if ((i & 8) != 0) {
            e31Var4 = new e31<Animator, k34>() { // from class: androidx.core.animation.AnimatorKt.addListener.4
                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(Animator animator2) {
                    invoke2(animator2);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Animator animator2) {
                    pn1.f(animator2, "it");
                }
            };
        }
        pn1.f(animator, "<this>");
        pn1.f(e31Var, "onEnd");
        pn1.f(e31Var2, "onStart");
        pn1.f(e31Var3, "onCancel");
        pn1.f(e31Var4, "onRepeat");
        AnimatorKt$addListener$listener$1 animatorKt$addListener$listener$1 = new AnimatorKt$addListener$listener$1(e31Var4, e31Var, e31Var3, e31Var2);
        animator.addListener(animatorKt$addListener$listener$1);
        return animatorKt$addListener$listener$1;
    }

    @RequiresApi(19)
    public static final Animator.AnimatorPauseListener addPauseListener(Animator animator, final e31<? super Animator, k34> e31Var, final e31<? super Animator, k34> e31Var2) {
        pn1.f(animator, "<this>");
        pn1.f(e31Var, "onResume");
        pn1.f(e31Var2, "onPause");
        Animator.AnimatorPauseListener animatorPauseListener = new Animator.AnimatorPauseListener() { // from class: androidx.core.animation.AnimatorKt$addPauseListener$listener$1
            @Override // android.animation.Animator.AnimatorPauseListener
            public void onAnimationPause(Animator animator2) {
                pn1.f(animator2, "animator");
                e31Var2.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorPauseListener
            public void onAnimationResume(Animator animator2) {
                pn1.f(animator2, "animator");
                e31Var.invoke(animator2);
            }
        };
        Api19Impl.addPauseListener(animator, animatorPauseListener);
        return animatorPauseListener;
    }

    public static /* synthetic */ Animator.AnimatorPauseListener addPauseListener$default(Animator animator, e31 e31Var, e31 e31Var2, int i, Object obj) {
        if ((i & 1) != 0) {
            e31Var = new e31<Animator, k34>() { // from class: androidx.core.animation.AnimatorKt.addPauseListener.1
                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(Animator animator2) {
                    invoke2(animator2);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Animator animator2) {
                    pn1.f(animator2, "it");
                }
            };
        }
        if ((i & 2) != 0) {
            e31Var2 = new e31<Animator, k34>() { // from class: androidx.core.animation.AnimatorKt.addPauseListener.2
                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(Animator animator2) {
                    invoke2(animator2);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Animator animator2) {
                    pn1.f(animator2, "it");
                }
            };
        }
        return addPauseListener(animator, e31Var, e31Var2);
    }

    public static final Animator.AnimatorListener doOnCancel(Animator animator, final e31<? super Animator, k34> e31Var) {
        pn1.f(animator, "<this>");
        pn1.f(e31Var, a.z);
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnCancel$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
                pn1.f(animator2, "animator");
                e31Var.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                pn1.f(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
                pn1.f(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                pn1.f(animator2, "animator");
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }

    public static final Animator.AnimatorListener doOnEnd(Animator animator, final e31<? super Animator, k34> e31Var) {
        pn1.f(animator, "<this>");
        pn1.f(e31Var, a.z);
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnEnd$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
                pn1.f(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                pn1.f(animator2, "animator");
                e31Var.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
                pn1.f(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                pn1.f(animator2, "animator");
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }

    @RequiresApi(19)
    public static final Animator.AnimatorPauseListener doOnPause(Animator animator, e31<? super Animator, k34> e31Var) {
        pn1.f(animator, "<this>");
        pn1.f(e31Var, a.z);
        return addPauseListener$default(animator, null, e31Var, 1, null);
    }

    public static final Animator.AnimatorListener doOnRepeat(Animator animator, final e31<? super Animator, k34> e31Var) {
        pn1.f(animator, "<this>");
        pn1.f(e31Var, a.z);
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnRepeat$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
                pn1.f(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                pn1.f(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
                pn1.f(animator2, "animator");
                e31Var.invoke(animator2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                pn1.f(animator2, "animator");
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }

    @RequiresApi(19)
    public static final Animator.AnimatorPauseListener doOnResume(Animator animator, e31<? super Animator, k34> e31Var) {
        pn1.f(animator, "<this>");
        pn1.f(e31Var, a.z);
        return addPauseListener$default(animator, e31Var, null, 2, null);
    }

    public static final Animator.AnimatorListener doOnStart(Animator animator, final e31<? super Animator, k34> e31Var) {
        pn1.f(animator, "<this>");
        pn1.f(e31Var, a.z);
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: androidx.core.animation.AnimatorKt$doOnStart$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
                pn1.f(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                pn1.f(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
                pn1.f(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                pn1.f(animator2, "animator");
                e31Var.invoke(animator2);
            }
        };
        animator.addListener(animatorListener);
        return animatorListener;
    }
}
