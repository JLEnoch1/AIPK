package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class oq3 implements uq3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h60[] f24905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f24906b;

    public oq3(h60[] h60VarArr, long[] jArr) {
        this.f24905a = h60VarArr;
        this.f24906b = jArr;
    }

    @Override // defpackage.uq3
    public int a(long j) {
        int iE = p54.e(this.f24906b, j, false, false);
        if (iE < this.f24906b.length) {
            return iE;
        }
        return -1;
    }

    @Override // defpackage.uq3
    public List<h60> c(long j) {
        h60 h60Var;
        int i = p54.i(this.f24906b, j, true, false);
        return (i == -1 || (h60Var = this.f24905a[i]) == h60.r) ? Collections.emptyList() : Collections.singletonList(h60Var);
    }

    @Override // defpackage.uq3
    public long d(int i) {
        mf.a(i >= 0);
        mf.a(i < this.f24906b.length);
        return this.f24906b[i];
    }

    @Override // defpackage.uq3
    public int e() {
        return this.f24906b.length;
    }
}
