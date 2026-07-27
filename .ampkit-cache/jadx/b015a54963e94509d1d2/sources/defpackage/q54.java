package defpackage;

import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public class q54 {
    public static void a() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("Must be called from the main thread.");
        }
    }
}
