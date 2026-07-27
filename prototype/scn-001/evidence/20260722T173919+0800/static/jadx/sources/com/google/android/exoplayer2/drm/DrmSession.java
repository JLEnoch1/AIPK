package com.google.android.exoplayer2.drm;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.h;
import defpackage.s50;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public interface DrmSession {

    public static class DrmSessionException extends IOException {
        public final int errorCode;

        public DrmSessionException(Throwable th, int i) {
            super(th);
            this.errorCode = i;
        }
    }

    void a(@Nullable h.a aVar);

    void b(@Nullable h.a aVar);

    UUID c();

    boolean d();

    @Nullable
    s50 e();

    @Nullable
    Map<String, String> f();

    boolean g(String str);

    @Nullable
    DrmSessionException getError();

    int getState();
}
