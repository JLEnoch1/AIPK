package l2;

import com.google.android.exoplayer2.util.s0;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class g implements e2.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f12041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f12042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f12043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f12044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f12045e;

    public g(c cVar, Map map, Map map2, Map map3) {
        this.f12041a = cVar;
        this.f12044d = map2;
        this.f12045e = map3;
        this.f12043c = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f12042b = cVar.j();
    }

    @Override // e2.f
    public int a(long j6) {
        int iE = s0.e(this.f12042b, j6, false, false);
        if (iE < this.f12042b.length) {
            return iE;
        }
        return -1;
    }

    @Override // e2.f
    public long b(int i6) {
        return this.f12042b[i6];
    }

    @Override // e2.f
    public List c(long j6) {
        return this.f12041a.h(j6, this.f12043c, this.f12044d, this.f12045e);
    }

    @Override // e2.f
    public int d() {
        return this.f12042b.length;
    }
}
