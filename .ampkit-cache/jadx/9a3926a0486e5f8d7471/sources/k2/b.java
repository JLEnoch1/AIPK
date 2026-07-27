package k2;

import com.google.android.exoplayer2.util.s0;
import e2.f;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e2.b[] f11483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f11484b;

    public b(e2.b[] bVarArr, long[] jArr) {
        this.f11483a = bVarArr;
        this.f11484b = jArr;
    }

    @Override // e2.f
    public int a(long j6) {
        int iE = s0.e(this.f11484b, j6, false, false);
        if (iE < this.f11484b.length) {
            return iE;
        }
        return -1;
    }

    @Override // e2.f
    public long b(int i6) {
        com.google.android.exoplayer2.util.a.a(i6 >= 0);
        com.google.android.exoplayer2.util.a.a(i6 < this.f11484b.length);
        return this.f11484b[i6];
    }

    @Override // e2.f
    public List c(long j6) {
        e2.b bVar;
        int i6 = s0.i(this.f11484b, j6, true, false);
        return (i6 == -1 || (bVar = this.f11483a[i6]) == e2.b.f9640p) ? Collections.emptyList() : Collections.singletonList(bVar);
    }

    @Override // e2.f
    public int d() {
        return this.f11484b.length;
    }
}
