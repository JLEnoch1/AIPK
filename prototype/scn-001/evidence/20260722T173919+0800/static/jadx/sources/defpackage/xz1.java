package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class xz1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f28244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f28245b;

    public xz1() {
        this(32);
    }

    public void a(long j) {
        int i = this.f28244a;
        long[] jArr = this.f28245b;
        if (i == jArr.length) {
            this.f28245b = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.f28245b;
        int i2 = this.f28244a;
        this.f28244a = i2 + 1;
        jArr2[i2] = j;
    }

    public long b(int i) {
        if (i >= 0 && i < this.f28244a) {
            return this.f28245b[i];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i + ", size is " + this.f28244a);
    }

    public int c() {
        return this.f28244a;
    }

    public long[] d() {
        return Arrays.copyOf(this.f28245b, this.f28244a);
    }

    public xz1(int i) {
        this.f28245b = new long[i];
    }
}
