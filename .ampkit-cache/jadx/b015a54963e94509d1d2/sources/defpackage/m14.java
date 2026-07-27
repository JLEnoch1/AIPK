package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class m14 implements uq3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m14 f24076b = new m14();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<h60> f24077a;

    public m14(h60 h60Var) {
        this.f24077a = Collections.singletonList(h60Var);
    }

    @Override // defpackage.uq3
    public int a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // defpackage.uq3
    public List<h60> c(long j) {
        return j >= 0 ? this.f24077a : Collections.emptyList();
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

    private m14() {
        this.f24077a = Collections.emptyList();
    }
}
