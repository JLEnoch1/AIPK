package xyz.adscope.common.v2.dev.info;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes6.dex */
public class ScreenUtil {

    public static class Calculate {
        public static boolean checkViewVisibilityCoverage(View view, int i) {
            view.getLocationOnScreen(new int[2]);
            if (view.getVisibility() != 0 || view.getParent() == null || !view.hasWindowFocus()) {
                return false;
            }
            Rect rect = new Rect();
            if (!view.getGlobalVisibleRect(rect)) {
                return false;
            }
            int iHeight = rect.height() * rect.width();
            int height = view.getHeight() * view.getWidth();
            return height > 0 && iHeight * 100 >= i * height;
        }

        public static boolean checkViewVisibilityCoverageStrict(View view, double d) {
            if (view == null || view.getVisibility() != 0) {
                return false;
            }
            Rect rect = new Rect();
            return view.getGlobalVisibleRect(rect) && rectAreaOverPercent(rect, view.getMeasuredWidth() * view.getMeasuredHeight(), d) && !coverOverPercent(view, d);
        }

        private static boolean coverOverPercent(View view, double d) {
            View view2 = view;
            while (view2.getParent() != null && (view2.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) view2.getParent();
                if (viewGroup.getVisibility() == 0) {
                    for (int iIndexOfChild = viewGroup.indexOfChild(view2) + 1; iIndexOfChild < viewGroup.getChildCount(); iIndexOfChild++) {
                        View childAt = viewGroup.getChildAt(iIndexOfChild);
                        if (childAt.getVisibility() == 0) {
                            Rect rect = new Rect();
                            view.getGlobalVisibleRect(rect);
                            Rect rect2 = new Rect();
                            childAt.getGlobalVisibleRect(rect2);
                            if (Rect.intersects(rect, rect2) && (((double) ((Math.min(rect.right, rect2.right) - Math.max(rect.left, rect2.left)) * (Math.min(rect.bottom, rect2.bottom) - Math.max(rect.top, rect2.top)))) * 1.0d) / (((double) (view.getMeasuredWidth() * view.getMeasuredHeight())) * 1.0d) > d) {
                                return true;
                            }
                        }
                    }
                    view2 = viewGroup;
                }
            }
            return false;
        }

        public static int dip2px(Context context, float f) {
            float density = ScreenUtil.getDensity(context);
            if (density > 0.0f) {
                return (int) ((f * density) + 0.5f);
            }
            return 0;
        }

        public static int px2dip(Context context, float f) {
            float density = ScreenUtil.getDensity(context);
            if (density > 0.0f) {
                return (int) ((f / density) + 0.5f);
            }
            return 0;
        }

        private static boolean rectAreaOverPercent(Rect rect, int i, double d) {
            return (((double) (rect.width() * rect.height())) * 1.0d) / (((double) i) * 1.0d) > d;
        }
    }

    private ScreenUtil() {
    }

    public static float getDensity(Context context) {
        if (context == null) {
            return 0.0f;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || windowManager.getDefaultDisplay() == null) {
            return 0.0f;
        }
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.density;
    }

    public static int getDensityDpi(Context context) {
        if (context == null) {
            return 0;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || windowManager.getDefaultDisplay() == null) {
            return 0;
        }
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.densityDpi;
    }

    public static int getOrientation(Context context) {
        Configuration configuration;
        if (context == null || context.getResources() == null || (configuration = context.getResources().getConfiguration()) == null) {
            return 0;
        }
        return configuration.orientation;
    }

    public static int getScreenHeight(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || context.getResources() == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.heightPixels;
    }

    public static int getScreenHeightDp(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || context.getResources() == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return Calculate.px2dip(context, displayMetrics.heightPixels);
    }

    public static int getScreenWidth(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || context.getResources() == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return displayMetrics.widthPixels;
    }

    public static int getScreenWidthDp(Context context) {
        DisplayMetrics displayMetrics;
        if (context == null || context.getResources() == null || (displayMetrics = context.getResources().getDisplayMetrics()) == null) {
            return 0;
        }
        return Calculate.px2dip(context, displayMetrics.widthPixels);
    }
}
