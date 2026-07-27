package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes.dex */
public final class s1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s1 f4223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s1 f4224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final s1 f4225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final s1 f4226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final s1 f4227g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4229b;

    static {
        s1 s1Var = new s1(0L, 0L);
        f4223c = s1Var;
        f4224d = new s1(Long.MAX_VALUE, Long.MAX_VALUE);
        f4225e = new s1(Long.MAX_VALUE, 0L);
        f4226f = new s1(0L, Long.MAX_VALUE);
        f4227g = s1Var;
    }

    public s1(long j6, long j7) {
        com.google.android.exoplayer2.util.a.a(j6 >= 0);
        com.google.android.exoplayer2.util.a.a(j7 >= 0);
        this.f4228a = j6;
        this.f4229b = j7;
    }

    public long a(long j6, long j7, long j8) {
        long j9 = this.f4228a;
        if (j9 == 0 && this.f4229b == 0) {
            return j6;
        }
        long jO0 = com.google.android.exoplayer2.util.s0.O0(j6, j9, Long.MIN_VALUE);
        long jB = com.google.android.exoplayer2.util.s0.b(j6, this.f4229b, Long.MAX_VALUE);
        boolean z5 = jO0 <= j7 && j7 <= jB;
        boolean z6 = jO0 <= j8 && j8 <= jB;
        return (z5 && z6) ? Math.abs(j7 - j6) <= Math.abs(j8 - j6) ? j7 : j8 : z5 ? j7 : z6 ? j8 : jO0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s1.class != obj.getClass()) {
            return false;
        }
        s1 s1Var = (s1) obj;
        return this.f4228a == s1Var.f4228a && this.f4229b == s1Var.f4229b;
    }

    public int hashCode() {
        return (((int) this.f4228a) * 31) + ((int) this.f4229b);
    }
}
