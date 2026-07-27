package defpackage;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class xa1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f27692b;

    public xa1(@NonNull String str, @Nullable String str2) {
        mz2.l(str, "log tag cannot be null");
        mz2.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f27691a = str;
        this.f27692b = (str2 == null || str2.length() <= 0) ? null : str2;
    }

    private final String g(String str) {
        String str2 = this.f27692b;
        return str2 == null ? str : str2.concat(str);
    }

    public boolean a(int i) {
        return Log.isLoggable(this.f27691a, i);
    }

    public void b(@NonNull String str, @NonNull String str2) {
        if (a(3)) {
            Log.d(str, g(str2));
        }
    }

    public void c(@NonNull String str, @NonNull String str2) {
        if (a(6)) {
            Log.e(str, g(str2));
        }
    }

    public void d(@NonNull String str, @NonNull String str2, @NonNull Throwable th) {
        if (a(6)) {
            Log.e(str, g(str2), th);
        }
    }

    public void e(@NonNull String str, @NonNull String str2) {
        if (a(2)) {
            Log.v(str, g(str2));
        }
    }

    public void f(@NonNull String str, @NonNull String str2) {
        if (a(5)) {
            Log.w(str, g(str2));
        }
    }
}
