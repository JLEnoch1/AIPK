package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class j14 implements uq3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f14 f22921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f22922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, i14> f22923c;
    private final Map<String, g14> d;
    private final Map<String, String> e;

    public j14(f14 f14Var, Map<String, i14> map, Map<String, g14> map2, Map<String, String> map3) {
        this.f22921a = f14Var;
        this.d = map2;
        this.e = map3;
        this.f22923c = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f22922b = f14Var.j();
    }

    @Override // defpackage.uq3
    public int a(long j) {
        int iE = p54.e(this.f22922b, j, false, false);
        if (iE < this.f22922b.length) {
            return iE;
        }
        return -1;
    }

    @Override // defpackage.uq3
    public List<h60> c(long j) {
        return this.f22921a.h(j, this.f22923c, this.d, this.e);
    }

    @Override // defpackage.uq3
    public long d(int i) {
        return this.f22922b[i];
    }

    @Override // defpackage.uq3
    public int e() {
        return this.f22922b.length;
    }
}
