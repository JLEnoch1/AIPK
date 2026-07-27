package defpackage;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.v0;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class jl implements bs0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final xy3 f23107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f23108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int[] f23109c;
    private final int d;
    private final v0[] e;
    private final long[] f;
    private int g;

    public jl(xy3 xy3Var, int... iArr) {
        this(xy3Var, iArr, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int w(v0 v0Var, v0 v0Var2) {
        return v0Var2.h - v0Var.h;
    }

    @Override // defpackage.ez3
    public final v0 a(int i) {
        return this.e[i];
    }

    @Override // defpackage.ez3
    public final int b(int i) {
        return this.f23109c[i];
    }

    @Override // defpackage.ez3
    public final int c(int i) {
        for (int i2 = 0; i2 < this.f23108b; i2++) {
            if (this.f23109c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.ez3
    public final xy3 d() {
        return this.f23107a;
    }

    @Override // defpackage.bs0
    public void e() {
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        jl jlVar = (jl) obj;
        return this.f23107a == jlVar.f23107a && Arrays.equals(this.f23109c, jlVar.f23109c);
    }

    @Override // defpackage.bs0
    public /* synthetic */ boolean g(long j, qw qwVar, List list) {
        return as0.d(this, j, qwVar, list);
    }

    @Override // defpackage.bs0, defpackage.ez3
    public final int getType() {
        return this.d;
    }

    @Override // defpackage.bs0
    public boolean h(int i, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zI = i(i, jElapsedRealtime);
        int i2 = 0;
        while (i2 < this.f23108b && !zI) {
            zI = (i2 == i || i(i2, jElapsedRealtime)) ? false : true;
            i2++;
        }
        if (!zI) {
            return false;
        }
        long[] jArr = this.f;
        jArr[i] = Math.max(jArr[i], p54.b(jElapsedRealtime, j, LocationRequestCompat.PASSIVE_INTERVAL));
        return true;
    }

    public int hashCode() {
        if (this.g == 0) {
            this.g = (System.identityHashCode(this.f23107a) * 31) + Arrays.hashCode(this.f23109c);
        }
        return this.g;
    }

    @Override // defpackage.bs0
    public boolean i(int i, long j) {
        return this.f[i] > j;
    }

    @Override // defpackage.bs0
    public void j(float f) {
    }

    @Override // defpackage.bs0
    public /* synthetic */ void l() {
        as0.a(this);
    }

    @Override // defpackage.ez3
    public final int length() {
        return this.f23109c.length;
    }

    @Override // defpackage.bs0
    public /* synthetic */ void n(boolean z) {
        as0.b(this, z);
    }

    @Override // defpackage.bs0
    public void o() {
    }

    @Override // defpackage.bs0
    public int p(long j, List<? extends g22> list) {
        return list.size();
    }

    @Override // defpackage.ez3
    public final int q(v0 v0Var) {
        for (int i = 0; i < this.f23108b; i++) {
            if (this.e[i] == v0Var) {
                return i;
            }
        }
        return -1;
    }

    @Override // defpackage.bs0
    public final int r() {
        return this.f23109c[f()];
    }

    @Override // defpackage.bs0
    public final v0 s() {
        return this.e[f()];
    }

    @Override // defpackage.bs0
    public /* synthetic */ void u() {
        as0.c(this);
    }

    public jl(xy3 xy3Var, int[] iArr, int i) {
        int i2 = 0;
        mf.g(iArr.length > 0);
        this.d = i;
        this.f23107a = (xy3) mf.e(xy3Var);
        int length = iArr.length;
        this.f23108b = length;
        this.e = new v0[length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            this.e[i3] = xy3Var.c(iArr[i3]);
        }
        Arrays.sort(this.e, new Comparator() { // from class: il
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return jl.w((v0) obj, (v0) obj2);
            }
        });
        this.f23109c = new int[this.f23108b];
        while (true) {
            int i4 = this.f23108b;
            if (i2 >= i4) {
                this.f = new long[i4];
                return;
            } else {
                this.f23109c[i2] = xy3Var.d(this.e[i2]);
                i2++;
            }
        }
    }
}
