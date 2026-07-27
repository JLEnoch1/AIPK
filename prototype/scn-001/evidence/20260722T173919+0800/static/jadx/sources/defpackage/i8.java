package defpackage;

import android.os.Looper;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class i8 implements of1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final i8 f22126a = new i8();

    private i8() {
    }

    public static i8 b() {
        return f22126a;
    }

    @Override // defpackage.of1
    public boolean a() {
        return e(Thread.currentThread());
    }

    public boolean c(long j) {
        return Looper.getMainLooper().getThread().getId() == j;
    }

    public boolean d(hh3 hh3Var) {
        Long l = hh3Var.l();
        return l != null && c(l.longValue());
    }

    public boolean e(Thread thread) {
        return c(thread.getId());
    }
}
