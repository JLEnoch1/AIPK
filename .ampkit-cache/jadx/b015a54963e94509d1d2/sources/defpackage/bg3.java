package defpackage;

import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
final class bg3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f2105c;
    private long d;
    private long e;

    public void a(long j, long j2, boolean z, boolean z2) {
        this.e += j;
        if (z2) {
            this.d += j2;
            this.f2104b++;
        } else if (z) {
            this.f2105c += j2;
            this.f2103a++;
        }
    }

    public int b() {
        return this.f2104b;
    }

    public long c() {
        return this.d;
    }

    public int d() {
        return this.f2103a;
    }

    public long e() {
        return this.f2105c;
    }

    public int f() {
        return this.f2103a + this.f2104b;
    }

    public long g() {
        return this.e;
    }
}
