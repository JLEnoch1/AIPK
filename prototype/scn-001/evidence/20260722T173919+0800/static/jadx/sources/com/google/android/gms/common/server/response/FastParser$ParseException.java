package com.google.android.gms.common.server.response;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class FastParser$ParseException extends Exception {
    public FastParser$ParseException(@NonNull String str) {
        super(str);
    }

    public FastParser$ParseException(@NonNull String str, @NonNull Throwable th) {
        super("Error instantiating inner object", th);
    }

    public FastParser$ParseException(@NonNull Throwable th) {
        super(th);
    }
}
