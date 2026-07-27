package defpackage;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final class ks0 {
    public static final int a(int i, Activity activity) {
        pn1.f(activity, "activity");
        return (int) (i / activity.getResources().getDisplayMetrics().density);
    }
}
