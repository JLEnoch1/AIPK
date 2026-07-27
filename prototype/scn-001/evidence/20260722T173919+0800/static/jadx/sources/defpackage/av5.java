package defpackage;

import android.os.Looper;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class av5 {
    public static Looper a(@Nullable Looper looper) {
        return looper != null ? looper : b();
    }

    public static Looper b() {
        mz2.o(Looper.myLooper() != null, "Can't create handler inside thread that has not called Looper.prepare()");
        return Looper.myLooper();
    }
}
