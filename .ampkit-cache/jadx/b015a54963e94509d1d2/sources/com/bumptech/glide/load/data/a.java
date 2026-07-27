package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public interface a<T> {

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.a$a, reason: collision with other inner class name */
    public interface InterfaceC0169a<T> {
        @NonNull
        Class<T> a();

        @NonNull
        a<T> b(@NonNull T t);
    }

    @NonNull
    T a() throws IOException;

    void b();
}
