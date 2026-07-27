package w;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import b0.f;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;
import v.c;

/* JADX INFO: loaded from: classes.dex */
public class r extends j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final Class f14125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final Constructor f14126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final Method f14127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final Method f14128j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final Method f14129k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final Method f14130l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final Method f14131m;

    public r() {
        Class clsU;
        Constructor constructorV;
        Method methodR;
        Method methodS;
        Method methodW;
        Method methodQ;
        Method methodT;
        try {
            clsU = u();
            constructorV = v(clsU);
            methodR = r(clsU);
            methodS = s(clsU);
            methodW = w(clsU);
            methodQ = q(clsU);
            methodT = t(clsU);
        } catch (ClassNotFoundException | NoSuchMethodException e6) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e6.getClass().getName(), e6);
            clsU = null;
            constructorV = null;
            methodR = null;
            methodS = null;
            methodW = null;
            methodQ = null;
            methodT = null;
        }
        this.f14125g = clsU;
        this.f14126h = constructorV;
        this.f14127i = methodR;
        this.f14128j = methodS;
        this.f14129k = methodW;
        this.f14130l = methodQ;
        this.f14131m = methodT;
    }

    private Object k() {
        try {
            return this.f14126h.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    private void l(Object obj) {
        try {
            this.f14130l.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    private boolean m(Context context, Object obj, String str, int i6, int i7, int i8, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f14127i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean n(Object obj, ByteBuffer byteBuffer, int i6, int i7, int i8) {
        try {
            return ((Boolean) this.f14128j.invoke(obj, byteBuffer, Integer.valueOf(i6), null, Integer.valueOf(i7), Integer.valueOf(i8))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean o(Object obj) {
        try {
            return ((Boolean) this.f14129k.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    private boolean p() {
        if (this.f14127i == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f14127i != null;
    }

    @Override // w.j, w.n0
    public Typeface a(Context context, c.b bVar, Resources resources, int i6) {
        if (!p()) {
            return super.a(context, bVar, resources, i6);
        }
        Object objK = k();
        if (objK == null) {
            return null;
        }
        for (c.C0218c c0218c : bVar.a()) {
            if (!m(context, objK, c0218c.a(), c0218c.c(), c0218c.e(), c0218c.f() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c0218c.d()))) {
                l(objK);
                return null;
            }
        }
        if (o(objK)) {
            return h(objK);
        }
        return null;
    }

    @Override // w.j, w.n0
    public Typeface b(Context context, CancellationSignal cancellationSignal, f.b[] bVarArr, int i6) {
        Typeface typefaceH;
        if (bVarArr.length < 1) {
            return null;
        }
        if (!p()) {
            f.b bVarF = f(bVarArr, i6);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(bVarF.d(), "r", cancellationSignal);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    q.a();
                    Typeface typefaceBuild = p.a(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(bVarF.e()).setItalic(bVarF.f()).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } finally {
                }
            } catch (IOException unused) {
                return null;
            }
        }
        Map mapH = o0.h(context, bVarArr, cancellationSignal);
        Object objK = k();
        if (objK == null) {
            return null;
        }
        boolean z5 = false;
        for (f.b bVar : bVarArr) {
            ByteBuffer byteBuffer = (ByteBuffer) mapH.get(bVar.d());
            if (byteBuffer != null) {
                if (!n(objK, byteBuffer, bVar.c(), bVar.e(), bVar.f() ? 1 : 0)) {
                    l(objK);
                    return null;
                }
                z5 = true;
            }
        }
        if (!z5) {
            l(objK);
            return null;
        }
        if (o(objK) && (typefaceH = h(objK)) != null) {
            return Typeface.create(typefaceH, i6);
        }
        return null;
    }

    @Override // w.n0
    public Typeface d(Context context, Resources resources, int i6, String str, int i7) {
        if (!p()) {
            return super.d(context, resources, i6, str, i7);
        }
        Object objK = k();
        if (objK == null) {
            return null;
        }
        if (!m(context, objK, str, 0, -1, -1, null)) {
            l(objK);
            return null;
        }
        if (o(objK)) {
            return h(objK);
        }
        return null;
    }

    protected Typeface h(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f14125g, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f14131m.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    protected Method q(Class cls) {
        return cls.getMethod("abortCreation", new Class[0]);
    }

    protected Method r(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    protected Method s(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    protected Method t(Class cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance((Class<?>) cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    protected Class u() {
        return Class.forName("android.graphics.FontFamily");
    }

    protected Constructor v(Class cls) {
        return cls.getConstructor(new Class[0]);
    }

    protected Method w(Class cls) {
        return cls.getMethod("freeze", new Class[0]);
    }
}
