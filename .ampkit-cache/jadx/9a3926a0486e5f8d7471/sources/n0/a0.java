package n0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
abstract class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m0 f12264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Property f12265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Property f12266c;

    static class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(a0.c(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f6) {
            a0.g(view, f6.floatValue());
        }
    }

    static class b extends Property {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return e0.b0.u(view);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            e0.b0.r0(view, rect);
        }
    }

    static {
        int i6 = Build.VERSION.SDK_INT;
        f12264a = i6 >= 29 ? new l0() : i6 >= 23 ? new k0() : i6 >= 22 ? new i0() : new g0();
        f12265b = new a(Float.class, "translationAlpha");
        f12266c = new b(Rect.class, "clipBounds");
    }

    static void a(View view) {
        f12264a.a(view);
    }

    static z b(View view) {
        return new y(view);
    }

    static float c(View view) {
        return f12264a.c(view);
    }

    static p0 d(View view) {
        return new o0(view);
    }

    static void e(View view) {
        f12264a.d(view);
    }

    static void f(View view, int i6, int i7, int i8, int i9) {
        f12264a.e(view, i6, i7, i8, i9);
    }

    static void g(View view, float f6) {
        f12264a.f(view, f6);
    }

    static void h(View view, int i6) {
        f12264a.g(view, i6);
    }

    static void i(View view, Matrix matrix) {
        f12264a.h(view, matrix);
    }

    static void j(View view, Matrix matrix) {
        f12264a.i(view, matrix);
    }
}
