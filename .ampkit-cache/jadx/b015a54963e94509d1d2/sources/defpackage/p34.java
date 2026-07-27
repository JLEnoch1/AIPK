package defpackage;

import android.content.Context;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public final class p34<T> implements b04<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b04<?> f25114b = new p34();

    private p34() {
    }

    @NonNull
    public static <T> p34<T> c() {
        return (p34) f25114b;
    }

    @Override // defpackage.b04
    @NonNull
    public g73<T> a(@NonNull Context context, @NonNull g73<T> g73Var, int i, int i2) {
        return g73Var;
    }

    @Override // defpackage.ct1
    public void b(@NonNull MessageDigest messageDigest) {
    }
}
