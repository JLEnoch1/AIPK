package com.bytedance.sdk.component.widget.recycler.j.cw;

import android.R;
import android.content.Context;
import android.os.Build;
import android.util.TypedValue;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.bytedance.sdk.component.utils.vl;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class ae {
    private static boolean cw;
    private static Field j;
    private static Field r;
    private static boolean up;
    private static Method xt;

    static {
        if (Build.VERSION.SDK_INT == 25) {
            try {
                xt = ViewConfiguration.class.getDeclaredMethod("getScaledScrollFactor", new Class[0]);
            } catch (Exception unused) {
                vl.j("ViewConfigCompat", "Could not find method getScaledScrollFactor() on ViewConfiguration");
            }
        }
    }

    public static Display ae(View view) {
        return view.getDisplay();
    }

    private static float cw(ViewConfiguration viewConfiguration, Context context) {
        Method method;
        if (Build.VERSION.SDK_INT >= 25 && (method = xt) != null) {
            try {
                return ((Integer) method.invoke(viewConfiguration, new Object[0])).intValue();
            } catch (Exception unused) {
                vl.j("ViewConfigCompat", "Could not find method getScaledScrollFactor() on ViewConfiguration");
            }
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
            return typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return 0.0f;
    }

    public static int g(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.getImportantForAutofill();
        }
        return 0;
    }

    public static int j(View view) {
        return view.getLayoutDirection();
    }

    public static boolean m(View view) {
        return view.hasTransientState();
    }

    public static void oq(View view) {
        view.stopNestedScroll();
    }

    public static int r(View view) {
        return view.getMinimumWidth();
    }

    public static boolean tl(View view) {
        return view.isAttachedToWindow();
    }

    public static int up(View view) {
        return view.getMinimumHeight();
    }

    public static float xt(ViewConfiguration viewConfiguration, Context context) {
        return Build.VERSION.SDK_INT >= 26 ? viewConfiguration.getScaledVerticalScrollFactor() : cw(viewConfiguration, context);
    }

    public static void j(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    public static int xt(View view) {
        return view.getImportantForAccessibility();
    }

    public static void j(View view, Runnable runnable, long j2) {
        view.postOnAnimationDelayed(runnable, j2);
    }

    public static void xt(View view, int i) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setImportantForAutofill(i);
        }
    }

    public static float j(ViewConfiguration viewConfiguration, Context context) {
        return Build.VERSION.SDK_INT >= 26 ? viewConfiguration.getScaledHorizontalScrollFactor() : cw(viewConfiguration, context);
    }

    public static void j(View view, int i) {
        view.setImportantForAccessibility(i);
    }

    public static void cw(View view) {
        view.postInvalidateOnAnimation();
    }

    public static boolean j(MotionEvent motionEvent, int i) {
        return (motionEvent.getSource() & i) == i;
    }
}
