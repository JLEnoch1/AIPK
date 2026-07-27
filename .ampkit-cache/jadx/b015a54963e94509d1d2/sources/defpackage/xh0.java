package defpackage;

import android.annotation.TargetApi;
import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class xh0 implements wh0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f27758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f27759b;

    public xh0(Activity activity, View view) {
        pn1.f(activity, "activity");
        pn1.f(view, "keyboardView");
        this.f27758a = activity;
        this.f27759b = view;
    }

    @Override // defpackage.wh0
    public int a() throws IllegalAccessException, InvocationTargetException {
        Rect rect = new Rect();
        this.f27759b.getWindowVisibleDisplayFrame(rect);
        int iC = c();
        return (iC - rect.bottom) - b();
    }

    @TargetApi(17)
    public int b() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.f27758a.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.heightPixels;
        this.f27758a.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels - i;
    }

    public int c() throws IllegalAccessException, InvocationTargetException {
        Point point = new Point();
        Display.class.getMethod("getRealSize", Point.class).invoke(this.f27758a.getWindowManager().getDefaultDisplay(), point);
        return point.y;
    }
}
