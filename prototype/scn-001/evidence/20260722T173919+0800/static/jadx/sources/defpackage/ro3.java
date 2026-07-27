package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class ro3 implements uq3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<List<h60>> f25967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Long> f25968b;

    public ro3(List<List<h60>> list, List<Long> list2) {
        this.f25967a = list;
        this.f25968b = list2;
    }

    @Override // defpackage.uq3
    public int a(long j) {
        int iD = p54.d(this.f25968b, Long.valueOf(j), false, false);
        if (iD < this.f25968b.size()) {
            return iD;
        }
        return -1;
    }

    @Override // defpackage.uq3
    public List<h60> c(long j) {
        int iG = p54.g(this.f25968b, Long.valueOf(j), true, false);
        return iG == -1 ? Collections.emptyList() : this.f25967a.get(iG);
    }

    @Override // defpackage.uq3
    public long d(int i) {
        mf.a(i >= 0);
        mf.a(i < this.f25968b.size());
        return this.f25968b.get(i).longValue();
    }

    @Override // defpackage.uq3
    public int e() {
        return this.f25968b.size();
    }
}
