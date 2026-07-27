package defpackage;

import android.annotation.TargetApi;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
class e00 {
    public static void a(View view, Runnable runnable) {
        b(view, runnable);
    }

    @TargetApi(16)
    private static void b(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }
}
