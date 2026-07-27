package defpackage;

import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;

/* JADX INFO: loaded from: classes3.dex */
public final class td3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final td3 f26467c;
    public static final td3 d;
    public static final td3 e;
    public static final td3 f;
    public static final td3 g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f26468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f26469b;

    static {
        td3 td3Var = new td3(0L, 0L);
        f26467c = td3Var;
        d = new td3(LocationRequestCompat.PASSIVE_INTERVAL, LocationRequestCompat.PASSIVE_INTERVAL);
        e = new td3(LocationRequestCompat.PASSIVE_INTERVAL, 0L);
        f = new td3(0L, LocationRequestCompat.PASSIVE_INTERVAL);
        g = td3Var;
    }

    public td3(long j, long j2) {
        mf.a(j >= 0);
        mf.a(j2 >= 0);
        this.f26468a = j;
        this.f26469b = j2;
    }

    public long a(long j, long j2, long j3) {
        long j4 = this.f26468a;
        if (j4 == 0 && this.f26469b == 0) {
            return j;
        }
        long jA1 = p54.a1(j, j4, Long.MIN_VALUE);
        long jB = p54.b(j, this.f26469b, LocationRequestCompat.PASSIVE_INTERVAL);
        boolean z = jA1 <= j2 && j2 <= jB;
        boolean z2 = jA1 <= j3 && j3 <= jB;
        return (z && z2) ? Math.abs(j2 - j) <= Math.abs(j3 - j) ? j2 : j3 : z ? j2 : z2 ? j3 : jA1;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || td3.class != obj.getClass()) {
            return false;
        }
        td3 td3Var = (td3) obj;
        return this.f26468a == td3Var.f26468a && this.f26469b == td3Var.f26469b;
    }

    public int hashCode() {
        return (((int) this.f26468a) * 31) + ((int) this.f26469b);
    }
}
