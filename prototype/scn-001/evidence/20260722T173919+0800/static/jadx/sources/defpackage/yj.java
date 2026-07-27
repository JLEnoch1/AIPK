package defpackage;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;

/* JADX INFO: loaded from: classes5.dex */
class yj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f28426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f28427c;
    private final int d;
    private final int e;
    private final boolean f;
    private final float g;

    yj(Activity activity) {
        this.f = activity.getResources().getConfiguration().orientation == 1;
        this.g = h(activity);
        this.f28425a = c("status_bar_height");
        this.f28426b = b(activity);
        int iE = e(activity);
        this.d = iE;
        this.e = g(activity);
        this.f28427c = iE > 0;
    }

    private int b(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
        return TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
    }

    private int c(String str) {
        try {
            int identifier = Resources.getSystem().getIdentifier(str, "dimen", "android");
            if (identifier > 0) {
                return Resources.getSystem().getDimensionPixelSize(identifier);
            }
            return 0;
        } catch (Resources.NotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    private int e(Context context) {
        if (j((Activity) context)) {
            return c(this.f ? "navigation_bar_height" : "navigation_bar_height_landscape");
        }
        return 0;
    }

    @TargetApi(14)
    private int g(Context context) {
        if (j((Activity) context)) {
            return c("navigation_bar_width");
        }
        return 0;
    }

    private float h(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        float f = displayMetrics.widthPixels;
        float f2 = displayMetrics.density;
        return Math.min(f / f2, displayMetrics.heightPixels / f2);
    }

    private boolean j(Activity activity) {
        if (Settings.Global.getInt(activity.getContentResolver(), "force_fsg_nav_bar", 0) != 0) {
            return false;
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        int i = displayMetrics.heightPixels;
        int i2 = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics2);
        return i2 - displayMetrics2.widthPixels > 0 || i - displayMetrics2.heightPixels > 0;
    }

    int a() {
        return this.f28426b;
    }

    int d() {
        return this.d;
    }

    int f() {
        return this.e;
    }

    int i() {
        return this.f28425a;
    }

    boolean k() {
        return this.f28427c;
    }

    boolean l() {
        return this.g >= 600.0f || this.f;
    }
}
