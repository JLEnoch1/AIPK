package com.bytedance.embedapplog;

import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface up {

    public static final class j {
        public final long cw;

        @Nullable
        public final String j;
        public final boolean xt;

        public j(@Nullable String str, boolean z, long j) {
            this.j = str;
            this.xt = z;
            this.cw = j;
        }
    }

    @AnyThread
    void j(@NonNull j jVar);
}
