package j2;

import com.google.android.exoplayer2.util.s0;
import e2.f;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f11444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f11445b;

    public d(List list, List list2) {
        this.f11444a = list;
        this.f11445b = list2;
    }

    @Override // e2.f
    public int a(long j6) {
        int iD = s0.d(this.f11445b, Long.valueOf(j6), false, false);
        if (iD < this.f11445b.size()) {
            return iD;
        }
        return -1;
    }

    @Override // e2.f
    public long b(int i6) {
        com.google.android.exoplayer2.util.a.a(i6 >= 0);
        com.google.android.exoplayer2.util.a.a(i6 < this.f11445b.size());
        return ((Long) this.f11445b.get(i6)).longValue();
    }

    @Override // e2.f
    public List c(long j6) {
        int iG = s0.g(this.f11445b, Long.valueOf(j6), true, false);
        return iG == -1 ? Collections.emptyList() : (List) this.f11444a.get(iG);
    }

    @Override // e2.f
    public int d() {
        return this.f11445b.size();
    }
}
