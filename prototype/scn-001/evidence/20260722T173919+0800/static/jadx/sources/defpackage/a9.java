package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes3.dex */
public class a9 {
    public static boolean a(ValueAnimator valueAnimator) {
        return valueAnimator != null && valueAnimator.isRunning();
    }

    public static boolean b(vn3... vn3VarArr) {
        for (vn3 vn3Var : vn3VarArr) {
            if (vn3Var.isRunning()) {
                return true;
            }
        }
        return false;
    }

    public static boolean c(ValueAnimator valueAnimator) {
        return valueAnimator != null && valueAnimator.isStarted();
    }

    public static void d(Animator animator) {
        if (animator == null || animator.isStarted()) {
            return;
        }
        animator.start();
    }

    public static void e(vn3... vn3VarArr) {
        for (vn3 vn3Var : vn3VarArr) {
            vn3Var.start();
        }
    }

    public static void f(vn3... vn3VarArr) {
        for (vn3 vn3Var : vn3VarArr) {
            vn3Var.stop();
        }
    }
}
