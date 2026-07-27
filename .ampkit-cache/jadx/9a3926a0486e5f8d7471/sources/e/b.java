package e;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.appcompat.widget.t1;
import java.util.WeakHashMap;
import u.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f9438a = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final WeakHashMap f9439b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f9440c = new Object();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ColorStateList f9441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Configuration f9442b;

        a(ColorStateList colorStateList, Configuration configuration) {
            this.f9441a = colorStateList;
            this.f9442b = configuration;
        }
    }

    private static void a(Context context, int i6, ColorStateList colorStateList) {
        synchronized (f9440c) {
            WeakHashMap weakHashMap = f9439b;
            SparseArray sparseArray = (SparseArray) weakHashMap.get(context);
            if (sparseArray == null) {
                sparseArray = new SparseArray();
                weakHashMap.put(context, sparseArray);
            }
            sparseArray.append(i6, new a(colorStateList, context.getResources().getConfiguration()));
        }
    }

    private static ColorStateList b(Context context, int i6) {
        a aVar;
        synchronized (f9440c) {
            SparseArray sparseArray = (SparseArray) f9439b.get(context);
            if (sparseArray != null && sparseArray.size() > 0 && (aVar = (a) sparseArray.get(i6)) != null) {
                if (aVar.f9442b.equals(context.getResources().getConfiguration())) {
                    return aVar.f9441a;
                }
                sparseArray.remove(i6);
            }
            return null;
        }
    }

    public static ColorStateList c(Context context, int i6) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i6);
        }
        ColorStateList colorStateListB = b(context, i6);
        if (colorStateListB != null) {
            return colorStateListB;
        }
        ColorStateList colorStateListF = f(context, i6);
        if (colorStateListF == null) {
            return c.b(context, i6);
        }
        a(context, i6, colorStateListF);
        return colorStateListF;
    }

    public static Drawable d(Context context, int i6) {
        return t1.h().j(context, i6);
    }

    private static TypedValue e() {
        ThreadLocal threadLocal = f9438a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    private static ColorStateList f(Context context, int i6) {
        if (g(context, i6)) {
            return null;
        }
        Resources resources = context.getResources();
        try {
            return v.a.a(resources, resources.getXml(i6), context.getTheme());
        } catch (Exception e6) {
            Log.e("AppCompatResources", "Failed to inflate ColorStateList, leaving it to the framework", e6);
            return null;
        }
    }

    private static boolean g(Context context, int i6) {
        Resources resources = context.getResources();
        TypedValue typedValueE = e();
        resources.getValue(i6, typedValueE, true);
        int i7 = typedValueE.type;
        return i7 >= 28 && i7 <= 31;
    }
}
