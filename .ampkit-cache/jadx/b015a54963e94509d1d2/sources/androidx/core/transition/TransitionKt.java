package androidx.core.transition;

import android.annotation.SuppressLint;
import android.transition.Transition;
import androidx.annotation.RequiresApi;
import com.umeng.ccg.a;
import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ClassVerificationFailure"})
public final class TransitionKt {
    @RequiresApi(19)
    public static final Transition.TransitionListener addListener(Transition transition, e31<? super Transition, k34> e31Var, e31<? super Transition, k34> e31Var2, e31<? super Transition, k34> e31Var3, e31<? super Transition, k34> e31Var4, e31<? super Transition, k34> e31Var5) {
        pn1.f(transition, "<this>");
        pn1.f(e31Var, "onEnd");
        pn1.f(e31Var2, "onStart");
        pn1.f(e31Var3, "onCancel");
        pn1.f(e31Var4, "onResume");
        pn1.f(e31Var5, "onPause");
        TransitionKt$addListener$listener$1 transitionKt$addListener$listener$1 = new TransitionKt$addListener$listener$1(e31Var, e31Var4, e31Var5, e31Var3, e31Var2);
        transition.addListener(transitionKt$addListener$listener$1);
        return transitionKt$addListener$listener$1;
    }

    public static /* synthetic */ Transition.TransitionListener addListener$default(Transition transition, e31 e31Var, e31 e31Var2, e31 e31Var3, e31 e31Var4, e31 e31Var5, int i, Object obj) {
        if ((i & 1) != 0) {
            e31Var = new e31<Transition, k34>() { // from class: androidx.core.transition.TransitionKt.addListener.1
                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(Transition transition2) {
                    invoke2(transition2);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Transition transition2) {
                    pn1.f(transition2, "it");
                }
            };
        }
        if ((i & 2) != 0) {
            e31Var2 = new e31<Transition, k34>() { // from class: androidx.core.transition.TransitionKt.addListener.2
                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(Transition transition2) {
                    invoke2(transition2);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Transition transition2) {
                    pn1.f(transition2, "it");
                }
            };
        }
        e31 e31Var6 = e31Var2;
        if ((i & 4) != 0) {
            e31Var3 = new e31<Transition, k34>() { // from class: androidx.core.transition.TransitionKt.addListener.3
                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(Transition transition2) {
                    invoke2(transition2);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Transition transition2) {
                    pn1.f(transition2, "it");
                }
            };
        }
        e31 e31Var7 = e31Var3;
        if ((i & 8) != 0) {
            e31Var4 = new e31<Transition, k34>() { // from class: androidx.core.transition.TransitionKt.addListener.4
                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(Transition transition2) {
                    invoke2(transition2);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Transition transition2) {
                    pn1.f(transition2, "it");
                }
            };
        }
        if ((i & 16) != 0) {
            e31Var5 = new e31<Transition, k34>() { // from class: androidx.core.transition.TransitionKt.addListener.5
                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(Transition transition2) {
                    invoke2(transition2);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Transition transition2) {
                    pn1.f(transition2, "it");
                }
            };
        }
        pn1.f(transition, "<this>");
        pn1.f(e31Var, "onEnd");
        pn1.f(e31Var6, "onStart");
        pn1.f(e31Var7, "onCancel");
        pn1.f(e31Var4, "onResume");
        pn1.f(e31Var5, "onPause");
        TransitionKt$addListener$listener$1 transitionKt$addListener$listener$1 = new TransitionKt$addListener$listener$1(e31Var, e31Var4, e31Var5, e31Var7, e31Var6);
        transition.addListener(transitionKt$addListener$listener$1);
        return transitionKt$addListener$listener$1;
    }

    @RequiresApi(19)
    public static final Transition.TransitionListener doOnCancel(Transition transition, final e31<? super Transition, k34> e31Var) {
        pn1.f(transition, "<this>");
        pn1.f(e31Var, a.z);
        Transition.TransitionListener transitionListener = new Transition.TransitionListener() { // from class: androidx.core.transition.TransitionKt$doOnCancel$$inlined$addListener$default$1
            @Override // android.transition.Transition.TransitionListener
            public void onTransitionCancel(Transition transition2) {
                pn1.f(transition2, "transition");
                e31Var.invoke(transition2);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition2) {
                pn1.f(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionPause(Transition transition2) {
                pn1.f(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionResume(Transition transition2) {
                pn1.f(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition2) {
                pn1.f(transition2, "transition");
            }
        };
        transition.addListener(transitionListener);
        return transitionListener;
    }

    @RequiresApi(19)
    public static final Transition.TransitionListener doOnEnd(Transition transition, final e31<? super Transition, k34> e31Var) {
        pn1.f(transition, "<this>");
        pn1.f(e31Var, a.z);
        Transition.TransitionListener transitionListener = new Transition.TransitionListener() { // from class: androidx.core.transition.TransitionKt$doOnEnd$$inlined$addListener$default$1
            @Override // android.transition.Transition.TransitionListener
            public void onTransitionCancel(Transition transition2) {
                pn1.f(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition2) {
                pn1.f(transition2, "transition");
                e31Var.invoke(transition2);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionPause(Transition transition2) {
                pn1.f(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionResume(Transition transition2) {
                pn1.f(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition2) {
                pn1.f(transition2, "transition");
            }
        };
        transition.addListener(transitionListener);
        return transitionListener;
    }

    @RequiresApi(19)
    public static final Transition.TransitionListener doOnPause(Transition transition, final e31<? super Transition, k34> e31Var) {
        pn1.f(transition, "<this>");
        pn1.f(e31Var, a.z);
        Transition.TransitionListener transitionListener = new Transition.TransitionListener() { // from class: androidx.core.transition.TransitionKt$doOnPause$$inlined$addListener$default$1
            @Override // android.transition.Transition.TransitionListener
            public void onTransitionCancel(Transition transition2) {
                pn1.f(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition2) {
                pn1.f(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionPause(Transition transition2) {
                pn1.f(transition2, "transition");
                e31Var.invoke(transition2);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionResume(Transition transition2) {
                pn1.f(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition2) {
                pn1.f(transition2, "transition");
            }
        };
        transition.addListener(transitionListener);
        return transitionListener;
    }

    @RequiresApi(19)
    public static final Transition.TransitionListener doOnResume(Transition transition, final e31<? super Transition, k34> e31Var) {
        pn1.f(transition, "<this>");
        pn1.f(e31Var, a.z);
        Transition.TransitionListener transitionListener = new Transition.TransitionListener() { // from class: androidx.core.transition.TransitionKt$doOnResume$$inlined$addListener$default$1
            @Override // android.transition.Transition.TransitionListener
            public void onTransitionCancel(Transition transition2) {
                pn1.f(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition2) {
                pn1.f(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionPause(Transition transition2) {
                pn1.f(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionResume(Transition transition2) {
                pn1.f(transition2, "transition");
                e31Var.invoke(transition2);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition2) {
                pn1.f(transition2, "transition");
            }
        };
        transition.addListener(transitionListener);
        return transitionListener;
    }

    @RequiresApi(19)
    public static final Transition.TransitionListener doOnStart(Transition transition, final e31<? super Transition, k34> e31Var) {
        pn1.f(transition, "<this>");
        pn1.f(e31Var, a.z);
        Transition.TransitionListener transitionListener = new Transition.TransitionListener() { // from class: androidx.core.transition.TransitionKt$doOnStart$$inlined$addListener$default$1
            @Override // android.transition.Transition.TransitionListener
            public void onTransitionCancel(Transition transition2) {
                pn1.f(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition2) {
                pn1.f(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionPause(Transition transition2) {
                pn1.f(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionResume(Transition transition2) {
                pn1.f(transition2, "transition");
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition2) {
                pn1.f(transition2, "transition");
                e31Var.invoke(transition2);
            }
        };
        transition.addListener(transitionListener);
        return transitionListener;
    }
}
