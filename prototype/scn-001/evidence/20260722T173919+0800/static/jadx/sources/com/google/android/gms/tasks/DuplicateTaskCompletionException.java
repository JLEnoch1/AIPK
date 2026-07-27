package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.Task1;

/* JADX INFO: loaded from: classes3.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    private DuplicateTaskCompletionException(String str, @Nullable Throwable th) {
        super(str, th);
    }

    @NonNull
    public static IllegalStateException of(@NonNull Task1<?> task1) {
        if (!task1.m()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excJ = task1.j();
        return new DuplicateTaskCompletionException("Complete with: ".concat(excJ != null ? "failure" : task1.n() ? "result ".concat(String.valueOf(task1.k())) : task1.l() ? "cancellation" : "unknown issue"), excJ);
    }
}
