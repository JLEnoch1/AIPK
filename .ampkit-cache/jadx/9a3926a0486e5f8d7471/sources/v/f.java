package v;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import d0.i;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParserException;
import v.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    public static abstract class a {

        /* JADX INFO: renamed from: v.f$a$a, reason: collision with other inner class name */
        class RunnableC0219a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Typeface f14054a;

            RunnableC0219a(Typeface typeface) {
                this.f14054a = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.e(this.f14054a);
            }
        }

        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f14056a;

            b(int i6) {
                this.f14056a = i6;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.d(this.f14056a);
            }
        }

        public static Handler c(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        public final void a(int i6, Handler handler) {
            c(handler).post(new b(i6));
        }

        public final void b(Typeface typeface, Handler handler) {
            c(handler).post(new RunnableC0219a(typeface));
        }

        public abstract void d(int i6);

        public abstract void e(Typeface typeface);
    }

    public static final class b {

        static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final Object f14058a = new Object();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static Method f14059b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private static boolean f14060c;

            /* JADX WARN: Removed duplicated region for block: B:30:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            static void a(Resources.Theme theme) {
                Method method;
                synchronized (f14058a) {
                    if (f14060c) {
                        method = f14059b;
                        if (method != null) {
                        }
                    } else {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                            f14059b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException e6) {
                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e6);
                        }
                        f14060c = true;
                        method = f14059b;
                        if (method != null) {
                            try {
                                method.invoke(theme, new Object[0]);
                            } catch (IllegalAccessException | InvocationTargetException e7) {
                                Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e7);
                                f14059b = null;
                            }
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: v.f$b$b, reason: collision with other inner class name */
        static class C0220b {
            static void a(Resources.Theme theme) {
                theme.rebase();
            }
        }

        public static void a(Resources.Theme theme) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 29) {
                C0220b.a(theme);
            } else if (i6 >= 23) {
                a.a(theme);
            }
        }
    }

    public static Typeface a(Context context, int i6) {
        if (context.isRestricted()) {
            return null;
        }
        return f(context, i6, new TypedValue(), 0, null, null, false, true);
    }

    public static Drawable b(Resources resources, int i6, Resources.Theme theme) {
        return resources.getDrawable(i6, theme);
    }

    public static Typeface c(Context context, int i6) {
        if (context.isRestricted()) {
            return null;
        }
        return f(context, i6, new TypedValue(), 0, null, null, false, false);
    }

    public static Typeface d(Context context, int i6, TypedValue typedValue, int i7, a aVar) {
        if (context.isRestricted()) {
            return null;
        }
        return f(context, i6, typedValue, i7, aVar, null, true, false);
    }

    public static void e(Context context, int i6, a aVar, Handler handler) {
        i.c(aVar);
        if (context.isRestricted()) {
            aVar.a(-4, handler);
        } else {
            f(context, i6, new TypedValue(), 0, aVar, handler, false, false);
        }
    }

    private static Typeface f(Context context, int i6, TypedValue typedValue, int i7, a aVar, Handler handler, boolean z5, boolean z6) {
        Resources resources = context.getResources();
        resources.getValue(i6, typedValue, true);
        Typeface typefaceG = g(context, resources, typedValue, i6, i7, aVar, handler, z5, z6);
        if (typefaceG != null || aVar != null || z6) {
            return typefaceG;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i6) + " could not be retrieved.");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Typeface g(Context context, Resources resources, TypedValue typedValue, int i6, int i7, a aVar, Handler handler, boolean z5, boolean z6) {
        StringBuilder sb;
        String str;
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i6) + "\" (" + Integer.toHexString(i6) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        if (!string.startsWith("res/")) {
            if (aVar != null) {
                aVar.a(-3, handler);
            }
            return null;
        }
        Typeface typefaceF = w.i.f(resources, i6, i7);
        if (typefaceF != null) {
            if (aVar != null) {
                aVar.b(typefaceF, handler);
            }
            return typefaceF;
        }
        if (z6) {
            return null;
        }
        try {
            if (!string.toLowerCase().endsWith(".xml")) {
                Typeface typefaceD = w.i.d(context, resources, i6, string, i7);
                if (aVar != null) {
                    if (typefaceD != null) {
                        aVar.b(typefaceD, handler);
                    } else {
                        aVar.a(-3, handler);
                    }
                }
                return typefaceD;
            }
            c.a aVarB = c.b(resources.getXml(i6), resources);
            if (aVarB != null) {
                return w.i.c(context, aVarB, resources, i6, i7, aVar, handler, z5);
            }
            Log.e("ResourcesCompat", "Failed to find font-family tag");
            if (aVar != null) {
                aVar.a(-3, handler);
            }
            return null;
        } catch (IOException e6) {
            e = e6;
            sb = new StringBuilder();
            str = "Failed to read xml resource ";
            sb.append(str);
            sb.append(string);
            Log.e("ResourcesCompat", sb.toString(), e);
            if (aVar != null) {
                aVar.a(-3, handler);
            }
            return null;
        } catch (XmlPullParserException e7) {
            e = e7;
            sb = new StringBuilder();
            str = "Failed to parse xml resource ";
            sb.append(str);
            sb.append(string);
            Log.e("ResourcesCompat", sb.toString(), e);
            if (aVar != null) {
            }
            return null;
        }
    }
}
