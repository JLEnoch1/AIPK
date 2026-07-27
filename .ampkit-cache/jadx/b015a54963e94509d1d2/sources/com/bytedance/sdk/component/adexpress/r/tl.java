package com.bytedance.sdk.component.adexpress.r;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.sdk.component.utils.kt;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class tl {
    private static boolean j;

    public static float cw(Context context, float f) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.j.j.j.j().cw().getContext();
        }
        return f * up(context);
    }

    public static float j(Context context, float f) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.j.j.j.j().cw().getContext();
        }
        return (f * up(context)) + 0.5f;
    }

    public static int j(float f, float f2, float f3, float f4) {
        return (((int) ((f * 255.0f) + 0.5f)) << 24) | (((int) ((f2 * 255.0f) + 0.5f)) << 16) | (((int) ((f3 * 255.0f) + 0.5f)) << 8) | ((int) ((f4 * 255.0f) + 0.5f));
    }

    public static String r(Context context) {
        String language;
        try {
            Locale locale = Build.VERSION.SDK_INT >= 24 ? kt.j(context).getConfiguration().getLocales().get(0) : Locale.getDefault();
            language = locale.getLanguage();
            try {
                if (locale.getCountry().equals("TW")) {
                    language = "zhHant";
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            language = "";
        }
        return j(language);
    }

    private static float up(Context context) {
        try {
            if (j) {
                context.getClassLoader().loadClass("android.util.DisplayMetrics").getDeclaredMethod("getDeviceDensity", new Class[0]).setAccessible(true);
                return ((Integer) r1.invoke(r0, new Object[0])).intValue() / 160.0f;
            }
        } catch (Exception unused) {
        }
        return context.getResources().getDisplayMetrics().density;
    }

    public static int xt(Context context, float f) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.j.j.j.j().cw().getContext();
        }
        float fUp = up(context);
        if (fUp <= 0.0f) {
            fUp = 1.0f;
        }
        return (int) ((f / fUp) + 0.5f);
    }

    public static int cw(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.j.j.j.j().cw().getContext();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static int j(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.j.j.j.j().cw().getContext();
        }
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static int xt(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.j.j.j.j().cw().getContext();
        }
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    private static String j(String str) {
        str.hashCode();
        switch (str) {
            case "ar":
                return "aa";
            case "ja":
                return "japan";
            case "ko":
                return "korea";
            case "ms":
                return "my";
            case "zh":
                return "cn";
            default:
                return str;
        }
    }
}
