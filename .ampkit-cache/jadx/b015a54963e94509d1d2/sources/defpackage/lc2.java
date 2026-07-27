package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class lc2 implements uq3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<h60> f23875a;

    public lc2(List<h60> list) {
        this.f23875a = Collections.unmodifiableList(list);
    }

    @Override // defpackage.uq3
    public int a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // defpackage.uq3
    public List<h60> c(long j) {
        return j >= 0 ? this.f23875a : Collections.emptyList();
    }

    @Override // defpackage.uq3
    public long d(int i) {
        mf.a(i == 0);
        return 0L;
    }

    @Override // defpackage.uq3
    public int e() {
        return 1;
    }
}
