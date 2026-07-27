package xyz.adscope.amps.tool.util;

import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes6.dex */
public class AMPSViewUtils {
    public static <T extends View> T findViewByType(ViewGroup viewGroup, Class<T> cls) {
        T t;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (cls.isInstance(childAt) && isViewVisibleOnScreen(childAt)) {
                return cls.cast(childAt);
            }
            if ((childAt instanceof ViewGroup) && (t = (T) findViewByType((ViewGroup) childAt, cls)) != null) {
                return t;
            }
        }
        return null;
    }

    public static boolean isViewVisibleOnScreen(View view) {
        if (view == null || !view.isShown()) {
            return false;
        }
        Rect rect = new Rect();
        if (!view.getGlobalVisibleRect(rect)) {
            return false;
        }
        DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
        return rect.intersects(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
    }
}
