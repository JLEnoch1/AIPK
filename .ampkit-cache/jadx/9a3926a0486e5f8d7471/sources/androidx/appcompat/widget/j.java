package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.widget.t1;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f960b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static j f961c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private t1 f962a;

    class a implements t1.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f963a = {b.e.S, b.e.Q, b.e.f2752a};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f964b = {b.e.f2766o, b.e.B, b.e.f2771t, b.e.f2767p, b.e.f2768q, b.e.f2770s, b.e.f2769r};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f965c = {b.e.P, b.e.R, b.e.f2762k, b.e.I, b.e.J, b.e.L, b.e.N, b.e.K, b.e.M, b.e.O};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f966d = {b.e.f2774w, b.e.f2760i, b.e.f2773v};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f967e = {b.e.H, b.e.T};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f968f = {b.e.f2754c, b.e.f2758g, b.e.f2755d, b.e.f2759h};

        a() {
        }

        private boolean f(int[] iArr, int i6) {
            for (int i7 : iArr) {
                if (i7 == i6) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i6) {
            int iC = y1.c(context, b.a.f2725s);
            return new ColorStateList(new int[][]{y1.f1137b, y1.f1140e, y1.f1138c, y1.f1144i}, new int[]{y1.b(context, b.a.f2723q), w.a.e(iC, i6), w.a.e(iC, i6), i6});
        }

        private ColorStateList i(Context context) {
            return h(context, y1.c(context, b.a.f2722p));
        }

        private ColorStateList j(Context context) {
            return h(context, y1.c(context, b.a.f2723q));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            int i6 = b.a.f2727u;
            ColorStateList colorStateListE = y1.e(context, i6);
            if (colorStateListE == null || !colorStateListE.isStateful()) {
                iArr[0] = y1.f1137b;
                iArr2[0] = y1.b(context, i6);
                iArr[1] = y1.f1141f;
                iArr2[1] = y1.c(context, b.a.f2724r);
                iArr[2] = y1.f1144i;
                iArr2[2] = y1.c(context, i6);
            } else {
                int[] iArr3 = y1.f1137b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListE.getColorForState(iArr3, 0);
                iArr[1] = y1.f1141f;
                iArr2[1] = y1.c(context, b.a.f2724r);
                iArr[2] = y1.f1144i;
                iArr2[2] = colorStateListE.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private void l(Drawable drawable, int i6, PorterDuff.Mode mode) {
            if (f1.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = j.f960b;
            }
            drawable.setColorFilter(j.e(i6, mode));
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x006d A[RETURN] */
        @Override // androidx.appcompat.widget.t1.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean a(Context context, int i6, Drawable drawable) {
            PorterDuff.Mode mode;
            int i7;
            int iRound;
            boolean z5;
            PorterDuff.Mode mode2 = j.f960b;
            if (f(this.f963a, i6)) {
                i7 = b.a.f2726t;
            } else if (f(this.f965c, i6)) {
                i7 = b.a.f2724r;
            } else {
                if (!f(this.f966d, i6)) {
                    if (i6 == b.e.f2772u) {
                        mode = mode2;
                        z5 = true;
                        iRound = Math.round(40.8f);
                        i7 = R.attr.colorForeground;
                    } else if (i6 != b.e.f2763l) {
                        mode = mode2;
                        i7 = 0;
                        iRound = -1;
                        z5 = false;
                    }
                    if (!z5) {
                        return false;
                    }
                    if (f1.a(drawable)) {
                        drawable = drawable.mutate();
                    }
                    drawable.setColorFilter(j.e(y1.c(context, i7), mode));
                    if (iRound != -1) {
                        drawable.setAlpha(iRound);
                    }
                    return true;
                }
                mode2 = PorterDuff.Mode.MULTIPLY;
                mode = mode2;
                i7 = R.attr.colorBackground;
                iRound = -1;
                z5 = true;
                if (!z5) {
                }
            }
            mode = mode2;
            iRound = -1;
            z5 = true;
            if (!z5) {
            }
        }

        @Override // androidx.appcompat.widget.t1.e
        public PorterDuff.Mode b(int i6) {
            if (i6 == b.e.F) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.t1.e
        public Drawable c(t1 t1Var, Context context, int i6) {
            if (i6 == b.e.f2761j) {
                return new LayerDrawable(new Drawable[]{t1Var.j(context, b.e.f2760i), t1Var.j(context, b.e.f2762k)});
            }
            return null;
        }

        @Override // androidx.appcompat.widget.t1.e
        public ColorStateList d(Context context, int i6) {
            if (i6 == b.e.f2764m) {
                return e.b.c(context, b.c.f2738e);
            }
            if (i6 == b.e.G) {
                return e.b.c(context, b.c.f2741h);
            }
            if (i6 == b.e.F) {
                return k(context);
            }
            if (i6 == b.e.f2757f) {
                return j(context);
            }
            if (i6 == b.e.f2753b) {
                return g(context);
            }
            if (i6 == b.e.f2756e) {
                return i(context);
            }
            if (i6 == b.e.D || i6 == b.e.E) {
                return e.b.c(context, b.c.f2740g);
            }
            if (f(this.f964b, i6)) {
                return y1.e(context, b.a.f2726t);
            }
            if (f(this.f967e, i6)) {
                return e.b.c(context, b.c.f2737d);
            }
            if (f(this.f968f, i6)) {
                return e.b.c(context, b.c.f2736c);
            }
            if (i6 == b.e.A) {
                return e.b.c(context, b.c.f2739f);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.t1.e
        public boolean e(Context context, int i6, Drawable drawable) {
            Drawable drawableFindDrawableByLayerId;
            int iC;
            if (i6 == b.e.C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(R.id.background);
                int i7 = b.a.f2726t;
                l(drawableFindDrawableByLayerId2, y1.c(context, i7), j.f960b);
                l(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), y1.c(context, i7), j.f960b);
                drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.progress);
                iC = y1.c(context, b.a.f2724r);
            } else {
                if (i6 != b.e.f2776y && i6 != b.e.f2775x && i6 != b.e.f2777z) {
                    return false;
                }
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                l(layerDrawable2.findDrawableByLayerId(R.id.background), y1.b(context, b.a.f2726t), j.f960b);
                Drawable drawableFindDrawableByLayerId3 = layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress);
                int i8 = b.a.f2724r;
                l(drawableFindDrawableByLayerId3, y1.c(context, i8), j.f960b);
                drawableFindDrawableByLayerId = layerDrawable2.findDrawableByLayerId(R.id.progress);
                iC = y1.c(context, i8);
            }
            l(drawableFindDrawableByLayerId, iC, j.f960b);
            return true;
        }
    }

    public static synchronized j b() {
        if (f961c == null) {
            h();
        }
        return f961c;
    }

    public static synchronized PorterDuffColorFilter e(int i6, PorterDuff.Mode mode) {
        return t1.l(i6, mode);
    }

    public static synchronized void h() {
        if (f961c == null) {
            j jVar = new j();
            f961c = jVar;
            jVar.f962a = t1.h();
            f961c.f962a.u(new a());
        }
    }

    static void i(Drawable drawable, a2 a2Var, int[] iArr) {
        t1.w(drawable, a2Var, iArr);
    }

    public synchronized Drawable c(Context context, int i6) {
        return this.f962a.j(context, i6);
    }

    synchronized Drawable d(Context context, int i6, boolean z5) {
        return this.f962a.k(context, i6, z5);
    }

    synchronized ColorStateList f(Context context, int i6) {
        return this.f962a.m(context, i6);
    }

    public synchronized void g(Context context) {
        this.f962a.s(context);
    }
}
