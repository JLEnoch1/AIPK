package defpackage;

import android.app.Activity;

/* JADX INFO: loaded from: classes3.dex */
public class y4 {
    public static boolean a(Activity activity) {
        return (activity == null || activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }
}
