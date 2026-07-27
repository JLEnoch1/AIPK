package defpackage;

import androidx.annotation.Nullable;
import com.google.android.datatransport.Priority;

/* JADX INFO: loaded from: classes3.dex */
public abstract class kp0<T> {
    public static <T> kp0<T> d(T t) {
        return new zi(null, t, Priority.DEFAULT);
    }

    public static <T> kp0<T> e(T t) {
        return new zi(null, t, Priority.VERY_LOW);
    }

    @Nullable
    public abstract Integer a();

    public abstract T b();

    public abstract Priority c();
}
