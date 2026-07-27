package w;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import b0.f;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import v.c;

/* JADX INFO: loaded from: classes.dex */
class j extends n0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Class f14114b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Constructor f14115c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Method f14116d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Method f14117e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f14118f = false;

    j() {
    }

    private static boolean g(Object obj, String str, int i6, boolean z5) {
        j();
        try {
            return ((Boolean) f14116d.invoke(obj, str, Integer.valueOf(i6), Boolean.valueOf(z5))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e6) {
            throw new RuntimeException(e6);
        }
    }

    private static Typeface h(Object obj) {
        j();
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f14114b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f14117e.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException e6) {
            throw new RuntimeException(e6);
        }
    }

    private File i(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptor.getFd());
            if (OsConstants.S_ISREG(Os.stat(str).st_mode)) {
                return new File(str);
            }
        } catch (ErrnoException unused) {
        }
        return null;
    }

    private static void j() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        if (f14118f) {
            return;
        }
        f14118f = true;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException e6) {
            Log.e("TypefaceCompatApi21Impl", e6.getClass().getName(), e6);
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f14115c = constructor;
        f14114b = cls;
        f14116d = method2;
        f14117e = method;
    }

    private static Object k() {
        j();
        try {
            return f14115c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // w.n0
    public Typeface a(Context context, c.b bVar, Resources resources, int i6) {
        Object objK = k();
        for (c.C0218c c0218c : bVar.a()) {
            File fileE = o0.e(context);
            if (fileE == null) {
                return null;
            }
            try {
                if (!o0.c(fileE, resources, c0218c.b())) {
                    return null;
                }
                if (!g(objK, fileE.getPath(), c0218c.e(), c0218c.f())) {
                    return null;
                }
            } catch (RuntimeException unused) {
                return null;
            } finally {
                fileE.delete();
            }
        }
        return h(objK);
    }

    @Override // w.n0
    public Typeface b(Context context, CancellationSignal cancellationSignal, f.b[] bVarArr, int i6) {
        if (bVarArr.length < 1) {
            return null;
        }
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
                File fileI = i(parcelFileDescriptorOpenFileDescriptor);
                if (fileI != null && fileI.canRead()) {
                    Typeface typefaceCreateFromFile = Typeface.createFromFile(fileI);
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceCreateFromFile;
                }
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    Typeface typefaceC = super.c(context, fileInputStream);
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceC;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }
}
