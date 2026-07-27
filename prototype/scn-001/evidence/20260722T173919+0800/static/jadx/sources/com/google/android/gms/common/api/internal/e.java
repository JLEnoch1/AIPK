package com.google.android.gms.common.api.internal;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.internal.d;
import defpackage.mz2;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class e {
    @NonNull
    public static <L> d<L> a(@NonNull L l, @NonNull Looper looper, @NonNull String str) {
        mz2.l(l, "Listener must not be null");
        mz2.l(looper, "Looper must not be null");
        mz2.l(str, "Listener type must not be null");
        return new d<>(looper, l, str);
    }

    @NonNull
    public static <L> d<L> b(@NonNull L l, @NonNull Executor executor, @NonNull String str) {
        mz2.l(l, "Listener must not be null");
        mz2.l(executor, "Executor must not be null");
        mz2.l(str, "Listener type must not be null");
        return new d<>(executor, l, str);
    }

    @NonNull
    public static <L> d.a<L> c(@NonNull L l, @NonNull String str) {
        mz2.l(l, "Listener must not be null");
        mz2.l(str, "Listener type must not be null");
        mz2.f(str, "Listener type must not be empty");
        return new d.a<>(l, str);
    }
}
