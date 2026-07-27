package e;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: e.j$p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0242j$p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C0242j$p f9517c = new C0242j$p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f9518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9519b;

    private C0242j$p() {
        this.f9518a = false;
        this.f9519b = 0L;
    }

    private C0242j$p(long j6) {
        this.f9518a = true;
        this.f9519b = j6;
    }

    public static C0242j$p a() {
        return f9517c;
    }

    public static C0242j$p d(long j6) {
        return new C0242j$p(j6);
    }

    public final long b() {
        if (this.f9518a) {
            return this.f9519b;
        }
        throw new NoSuchElementException("No value present");
    }

    public final boolean c() {
        return this.f9518a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0242j$p)) {
            return false;
        }
        C0242j$p c0242j$p = (C0242j$p) obj;
        boolean z5 = this.f9518a;
        if (z5 && c0242j$p.f9518a) {
            if (this.f9519b == c0242j$p.f9519b) {
                return true;
            }
        } else if (z5 == c0242j$p.f9518a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (!this.f9518a) {
            return 0;
        }
        long j6 = this.f9519b;
        return (int) (j6 ^ (j6 >>> 32));
    }

    public final String toString() {
        return this.f9518a ? String.format("OptionalLong[%s]", Long.valueOf(this.f9519b)) : "OptionalLong.empty";
    }
}
