package defpackage;

import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class sx3<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f26338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V[] f26339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f26340c;
    private int d;

    public sx3() {
        this(10);
    }

    private void b(long j, V v) {
        int i = this.f26340c;
        int i2 = this.d;
        V[] vArr = this.f26339b;
        int length = (i + i2) % vArr.length;
        this.f26338a[length] = j;
        vArr[length] = v;
        this.d = i2 + 1;
    }

    private void d(long j) {
        if (this.d > 0) {
            if (j <= this.f26338a[((this.f26340c + r0) - 1) % this.f26339b.length]) {
                c();
            }
        }
    }

    private void e() {
        int length = this.f26339b.length;
        if (this.d < length) {
            return;
        }
        int i = length * 2;
        long[] jArr = new long[i];
        V[] vArr = (V[]) f(i);
        int i2 = this.f26340c;
        int i3 = length - i2;
        System.arraycopy(this.f26338a, i2, jArr, 0, i3);
        System.arraycopy(this.f26339b, this.f26340c, vArr, 0, i3);
        int i4 = this.f26340c;
        if (i4 > 0) {
            System.arraycopy(this.f26338a, 0, jArr, i3, i4);
            System.arraycopy(this.f26339b, 0, vArr, i3, this.f26340c);
        }
        this.f26338a = jArr;
        this.f26339b = vArr;
        this.f26340c = 0;
    }

    private static <V> V[] f(int i) {
        return (V[]) new Object[i];
    }

    @Nullable
    private V h(long j, boolean z) {
        V vK = null;
        long j2 = LocationRequestCompat.PASSIVE_INTERVAL;
        while (this.d > 0) {
            long j3 = j - this.f26338a[this.f26340c];
            if (j3 < 0 && (z || (-j3) >= j2)) {
                break;
            }
            vK = k();
            j2 = j3;
        }
        return vK;
    }

    @Nullable
    private V k() {
        mf.g(this.d > 0);
        V[] vArr = this.f26339b;
        int i = this.f26340c;
        V v = vArr[i];
        vArr[i] = null;
        this.f26340c = (i + 1) % vArr.length;
        this.d--;
        return v;
    }

    public synchronized void a(long j, V v) {
        d(j);
        e();
        b(j, v);
    }

    public synchronized void c() {
        this.f26340c = 0;
        this.d = 0;
        Arrays.fill(this.f26339b, (Object) null);
    }

    @Nullable
    public synchronized V g(long j) {
        return h(j, false);
    }

    @Nullable
    public synchronized V i() {
        return this.d == 0 ? null : k();
    }

    @Nullable
    public synchronized V j(long j) {
        return h(j, true);
    }

    public synchronized int l() {
        return this.d;
    }

    public sx3(int i) {
        this.f26338a = new long[i];
        this.f26339b = (V[]) f(i);
    }
}
