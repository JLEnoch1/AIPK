package defpackage;

import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class x02 implements of1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f27613a = Thread.currentThread().getId();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x02 f27614b = new x02();

    private x02() {
    }

    public static x02 b() {
        return f27614b;
    }

    @Override // defpackage.of1
    public boolean a() {
        return d(Thread.currentThread());
    }

    public boolean c(long j) {
        return f27613a == j;
    }

    public boolean d(Thread thread) {
        return c(thread.getId());
    }
}
