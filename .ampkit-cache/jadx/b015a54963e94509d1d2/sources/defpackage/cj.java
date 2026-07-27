package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final class cj extends mz1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f2506a;

    cj(long j) {
        this.f2506a = j;
    }

    @Override // defpackage.mz1
    public long c() {
        return this.f2506a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof mz1) && this.f2506a == ((mz1) obj).c();
    }

    public int hashCode() {
        long j = this.f2506a;
        return 1000003 ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f2506a + "}";
    }
}
