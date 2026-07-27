package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public class e90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f20413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final af1 f20414b;
    private final int d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f20415c = new AtomicInteger(0);
    private final AtomicLong e = new AtomicLong(0);

    public e90(af1 af1Var, long j, int i) {
        this.f20414b = af1Var;
        this.f20413a = j;
        this.d = i <= 0 ? 1 : i;
    }

    public boolean a() {
        long jA = this.f20414b.a();
        if (this.e.get() == 0 || this.e.get() + this.f20413a <= jA) {
            this.f20415c.set(0);
            this.e.set(jA);
            return false;
        }
        if (this.f20415c.incrementAndGet() < this.d) {
            return false;
        }
        this.f20415c.set(0);
        return true;
    }
}
