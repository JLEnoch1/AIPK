package w;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import b0.f;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.InputStream;
import v.c;

/* JADX INFO: loaded from: classes.dex */
abstract class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap f14123a = new ConcurrentHashMap();

    class a implements b {
        a() {
        }

        @Override // w.n0.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int a(f.b bVar) {
            return bVar.e();
        }

        @Override // w.n0.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(f.b bVar) {
            return bVar.f();
        }
    }

    private interface b {
        int a(Object obj);

        boolean b(Object obj);
    }

    n0() {
    }

    private static Object e(Object[] objArr, int i6, b bVar) {
        int i7 = (i6 & 1) == 0 ? 400 : 700;
        boolean z5 = (i6 & 2) != 0;
        Object obj = null;
        int i8 = Integer.MAX_VALUE;
        for (Object obj2 : objArr) {
            int iAbs = (Math.abs(bVar.a(obj2) - i7) * 2) + (bVar.b(obj2) == z5 ? 0 : 1);
            if (obj == null || i8 > iAbs) {
                obj = obj2;
                i8 = iAbs;
            }
        }
        return obj;
    }

    public abstract Typeface a(Context context, c.b bVar, Resources resources, int i6);

    public abstract Typeface b(Context context, CancellationSignal cancellationSignal, f.b[] bVarArr, int i6);

    protected Typeface c(Context context, InputStream inputStream) {
        File fileE = o0.e(context);
        if (fileE == null) {
            return null;
        }
        try {
            if (o0.d(fileE, inputStream)) {
                return Typeface.createFromFile(fileE.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileE.delete();
        }
    }

    public Typeface d(Context context, Resources resources, int i6, String str, int i7) {
        File fileE = o0.e(context);
        if (fileE == null) {
            return null;
        }
        try {
            if (o0.c(fileE, resources, i6)) {
                return Typeface.createFromFile(fileE.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileE.delete();
        }
    }

    protected f.b f(f.b[] bVarArr, int i6) {
        return (f.b) e(bVarArr, i6, new a());
    }
}
