package o2;

import android.os.SystemClock;
import com.google.android.exoplayer2.s0;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import w1.x0;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final x0 f12575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f12576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int[] f12577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s0[] f12578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long[] f12579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12580f;

    public c(x0 x0Var, int... iArr) {
        int i6 = 0;
        com.google.android.exoplayer2.util.a.g(iArr.length > 0);
        this.f12575a = (x0) com.google.android.exoplayer2.util.a.e(x0Var);
        int length = iArr.length;
        this.f12576b = length;
        this.f12578d = new s0[length];
        for (int i7 = 0; i7 < iArr.length; i7++) {
            this.f12578d[i7] = x0Var.e(iArr[i7]);
        }
        Arrays.sort(this.f12578d, new Comparator() { // from class: o2.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return c.u((s0) obj, (s0) obj2);
            }
        });
        this.f12577c = new int[this.f12576b];
        while (true) {
            int i8 = this.f12576b;
            if (i6 >= i8) {
                this.f12579e = new long[i8];
                return;
            } else {
                this.f12577c[i6] = x0Var.f(this.f12578d[i6]);
                i6++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int u(s0 s0Var, s0 s0Var2) {
        return s0Var2.f4180h - s0Var.f4180h;
    }

    @Override // o2.j
    public final boolean a(int i6, long j6) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zT = t(i6, jElapsedRealtime);
        int i7 = 0;
        while (i7 < this.f12576b && !zT) {
            zT = (i7 == i6 || t(i7, jElapsedRealtime)) ? false : true;
            i7++;
        }
        if (!zT) {
            return false;
        }
        long[] jArr = this.f12579e;
        jArr[i6] = Math.max(jArr[i6], com.google.android.exoplayer2.util.s0.b(jElapsedRealtime, j6, Long.MAX_VALUE));
        return true;
    }

    @Override // o2.j
    public final s0 c(int i6) {
        return this.f12578d[i6];
    }

    @Override // o2.j
    public void d() {
    }

    @Override // o2.j
    public void e() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.f12575a == cVar.f12575a && Arrays.equals(this.f12577c, cVar.f12577c);
    }

    @Override // o2.j
    public final int f(int i6) {
        return this.f12577c[i6];
    }

    @Override // o2.j
    public int g(long j6, List list) {
        return list.size();
    }

    @Override // o2.j
    public final int h(s0 s0Var) {
        for (int i6 = 0; i6 < this.f12576b; i6++) {
            if (this.f12578d[i6] == s0Var) {
                return i6;
            }
        }
        return -1;
    }

    public int hashCode() {
        if (this.f12580f == 0) {
            this.f12580f = (System.identityHashCode(this.f12575a) * 31) + Arrays.hashCode(this.f12577c);
        }
        return this.f12580f;
    }

    @Override // o2.j
    public /* synthetic */ boolean i(long j6, y1.e eVar, List list) {
        return i.b(this, j6, eVar, list);
    }

    @Override // o2.j
    public final int j() {
        return this.f12577c[n()];
    }

    @Override // o2.j
    public final x0 k() {
        return this.f12575a;
    }

    @Override // o2.j
    public final s0 l() {
        return this.f12578d[n()];
    }

    @Override // o2.j
    public final int length() {
        return this.f12577c.length;
    }

    @Override // o2.j
    public void o(float f6) {
    }

    @Override // o2.j
    public /* synthetic */ void q() {
        i.a(this);
    }

    @Override // o2.j
    public final int r(int i6) {
        for (int i7 = 0; i7 < this.f12576b; i7++) {
            if (this.f12577c[i7] == i6) {
                return i7;
            }
        }
        return -1;
    }

    protected final boolean t(int i6, long j6) {
        return this.f12579e[i6] > j6;
    }
}
