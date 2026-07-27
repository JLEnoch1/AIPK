package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes.dex */
public final class h1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h1 f3905d = new h1(1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3908c;

    public h1(float f6) {
        this(f6, 1.0f);
    }

    public long a(long j6) {
        return j6 * ((long) this.f3908c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h1.class != obj.getClass()) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return this.f3906a == h1Var.f3906a && this.f3907b == h1Var.f3907b;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.f3906a)) * 31) + Float.floatToRawIntBits(this.f3907b);
    }

    public String toString() {
        return com.google.android.exoplayer2.util.s0.D("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f3906a), Float.valueOf(this.f3907b));
    }

    public h1(float f6, float f7) {
        com.google.android.exoplayer2.util.a.a(f6 > 0.0f);
        com.google.android.exoplayer2.util.a.a(f7 > 0.0f);
        this.f3906a = f6;
        this.f3907b = f7;
        this.f3908c = Math.round(f6 * 1000.0f);
    }
}
