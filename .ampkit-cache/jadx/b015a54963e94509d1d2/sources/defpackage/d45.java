package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class d45 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static float f20021a;

    public static int a(float f, Context context) {
        if (f20021a == 0.0f) {
            f20021a = context.getResources().getDisplayMetrics().density;
        }
        return (int) (f * f20021a);
    }
}
