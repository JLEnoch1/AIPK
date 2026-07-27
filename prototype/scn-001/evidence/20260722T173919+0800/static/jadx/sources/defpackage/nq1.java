package defpackage;

import android.graphics.Matrix;
import com.facebook.common.internal.ImmutableList;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class nq1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ImmutableList<Integer> f24626a = ImmutableList.of((Object[]) new Integer[]{2, 7, 4, 5});

    public static int a(int i) {
        return Math.max(1, 8 / i);
    }

    private static int b(io0 io0Var) {
        int I = io0Var.I();
        if (I == 90 || I == 180 || I == 270) {
            return io0Var.I();
        }
        return 0;
    }

    public static int c(n93 n93Var, io0 io0Var) {
        int iE = io0Var.E();
        ImmutableList<Integer> immutableList = f24626a;
        int iIndexOf = immutableList.indexOf(Integer.valueOf(iE));
        if (iIndexOf >= 0) {
            return immutableList.get((iIndexOf + ((!n93Var.f() ? n93Var.d() : 0) / 90)) % immutableList.size()).intValue();
        }
        throw new IllegalArgumentException("Only accepts inverted exif orientations");
    }

    public static int d(n93 n93Var, io0 io0Var) {
        if (!n93Var.e()) {
            return 0;
        }
        int iB = b(io0Var);
        return n93Var.f() ? iB : (iB + n93Var.d()) % 360;
    }

    public static int e(n93 n93Var, @Nullable b73 b73Var, io0 io0Var, boolean z) {
        return 8;
    }

    @Nullable
    public static Matrix f(io0 io0Var, n93 n93Var) {
        if (f24626a.contains(Integer.valueOf(io0Var.E()))) {
            return g(c(n93Var, io0Var));
        }
        int iD = d(n93Var, io0Var);
        if (iD == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(iD);
        return matrix;
    }

    @Nullable
    private static Matrix g(int i) {
        Matrix matrix = new Matrix();
        if (i == 2) {
            matrix.setScale(-1.0f, 1.0f);
        } else if (i == 7) {
            matrix.setRotate(-90.0f);
            matrix.postScale(-1.0f, 1.0f);
        } else if (i == 4) {
            matrix.setRotate(180.0f);
            matrix.postScale(-1.0f, 1.0f);
        } else {
            if (i != 5) {
                return null;
            }
            matrix.setRotate(90.0f);
            matrix.postScale(-1.0f, 1.0f);
        }
        return matrix;
    }

    public static boolean h(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    public static boolean i(int i) {
        return i >= 0 && i <= 270 && i % 90 == 0;
    }
}
