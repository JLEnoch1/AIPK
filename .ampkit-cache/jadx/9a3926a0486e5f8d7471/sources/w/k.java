package w;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import b0.f;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import v.c;

/* JADX INFO: loaded from: classes.dex */
class k extends n0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f14119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Constructor f14120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Method f14121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Method f14122e;

    static {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e6) {
            Log.e("TypefaceCompatApi24Impl", e6.getClass().getName(), e6);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f14120c = constructor;
        f14119b = cls;
        f14121d = method2;
        f14122e = method;
    }

    k() {
    }

    private static boolean g(Object obj, ByteBuffer byteBuffer, int i6, int i7, boolean z5) {
        try {
            return ((Boolean) f14121d.invoke(obj, byteBuffer, Integer.valueOf(i6), null, Integer.valueOf(i7), Boolean.valueOf(z5))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private static Typeface h(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f14119b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f14122e.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean i() {
        Method method = f14121d;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    private static Object j() {
        try {
            return f14120c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // w.n0
    public Typeface a(Context context, c.b bVar, Resources resources, int i6) {
        Object objJ = j();
        if (objJ == null) {
            return null;
        }
        for (c.C0218c c0218c : bVar.a()) {
            ByteBuffer byteBufferB = o0.b(context, resources, c0218c.b());
            if (byteBufferB == null || !g(objJ, byteBufferB, c0218c.c(), c0218c.e(), c0218c.f())) {
                return null;
            }
        }
        return h(objJ);
    }

    @Override // w.n0
    public Typeface b(Context context, CancellationSignal cancellationSignal, f.b[] bVarArr, int i6) {
        Object objJ = j();
        if (objJ == null) {
            return null;
        }
        l.g gVar = new l.g();
        for (f.b bVar : bVarArr) {
            Uri uriD = bVar.d();
            ByteBuffer byteBufferF = (ByteBuffer) gVar.get(uriD);
            if (byteBufferF == null) {
                byteBufferF = o0.f(context, cancellationSignal, uriD);
                gVar.put(uriD, byteBufferF);
            }
            if (byteBufferF == null || !g(objJ, byteBufferF, bVar.c(), bVar.e(), bVar.f())) {
                return null;
            }
        }
        Typeface typefaceH = h(objJ);
        if (typefaceH == null) {
            return null;
        }
        return Typeface.create(typefaceH, i6);
    }
}
