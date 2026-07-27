package w;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import b0.f;
import v.c;
import v.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final n0 f14111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l.e f14112b;

    public static class a extends f.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f.a f14113a;

        public a(f.a aVar) {
            this.f14113a = aVar;
        }

        @Override // b0.f.c
        public void a(int i6) {
            f.a aVar = this.f14113a;
            if (aVar != null) {
                aVar.d(i6);
            }
        }

        @Override // b0.f.c
        public void b(Typeface typeface) {
            f.a aVar = this.f14113a;
            if (aVar != null) {
                aVar.e(typeface);
            }
        }
    }

    static {
        int i6 = Build.VERSION.SDK_INT;
        f14111a = i6 >= 29 ? new m0() : i6 >= 28 ? new s() : i6 >= 26 ? new r() : (i6 < 24 || !k.i()) ? new j() : new k();
        f14112b = new l.e(16);
    }

    public static Typeface a(Context context, Typeface typeface, int i6) {
        if (context != null) {
            return Typeface.create(typeface, i6);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, f.b[] bVarArr, int i6) {
        return f14111a.b(context, cancellationSignal, bVarArr, i6);
    }

    public static Typeface c(Context context, c.a aVar, Resources resources, int i6, int i7, f.a aVar2, Handler handler, boolean z5) {
        Typeface typefaceA;
        if (aVar instanceof c.d) {
            c.d dVar = (c.d) aVar;
            Typeface typefaceG = g(dVar.c());
            if (typefaceG != null) {
                if (aVar2 != null) {
                    aVar2.b(typefaceG, handler);
                }
                return typefaceG;
            }
            typefaceA = b0.f.a(context, dVar.b(), i7, !z5 ? aVar2 != null : dVar.a() != 0, z5 ? dVar.d() : -1, f.a.c(handler), new a(aVar2));
        } else {
            typefaceA = f14111a.a(context, (c.b) aVar, resources, i7);
            if (aVar2 != null) {
                if (typefaceA != null) {
                    aVar2.b(typefaceA, handler);
                } else {
                    aVar2.a(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            f14112b.d(e(resources, i6, i7), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface d(Context context, Resources resources, int i6, String str, int i7) {
        Typeface typefaceD = f14111a.d(context, resources, i6, str, i7);
        if (typefaceD != null) {
            f14112b.d(e(resources, i6, i7), typefaceD);
        }
        return typefaceD;
    }

    private static String e(Resources resources, int i6, int i7) {
        return resources.getResourcePackageName(i6) + "-" + i6 + "-" + i7;
    }

    public static Typeface f(Resources resources, int i6, int i7) {
        return (Typeface) f14112b.c(e(resources, i6, i7));
    }

    private static Typeface g(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface typefaceCreate = Typeface.create(str, 0);
        Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
        if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
            return null;
        }
        return typefaceCreate;
    }
}
