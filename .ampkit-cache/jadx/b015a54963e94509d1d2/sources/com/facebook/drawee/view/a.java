package com.facebook.drawee.view;

import android.view.View;
import android.view.ViewGroup;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: com.facebook.drawee.view.a$a, reason: collision with other inner class name */
    public static class C0412a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f9070b;
    }

    private static boolean a(int i) {
        return i == 0 || i == -2;
    }

    public static void b(C0412a c0412a, float f, @Nullable ViewGroup.LayoutParams layoutParams, int i, int i2) {
        if (f <= 0.0f || layoutParams == null) {
            return;
        }
        if (a(layoutParams.height)) {
            c0412a.f9070b = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(c0412a.f9069a) - i) / f) + i2), c0412a.f9070b), 1073741824);
        } else if (a(layoutParams.width)) {
            c0412a.f9069a = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(c0412a.f9070b) - i2) * f) + i), c0412a.f9069a), 1073741824);
        }
    }
}
