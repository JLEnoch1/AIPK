package defpackage;

import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.b;
import java.util.Comparator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
public final class fu1 implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f21363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TreeSet<ds> f21364b = new TreeSet<>(new Comparator() { // from class: eu1
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return fu1.h((ds) obj, (ds) obj2);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f21365c;

    public fu1(long j) {
        this.f21363a = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(ds dsVar, ds dsVar2) {
        long j = dsVar.f;
        long j2 = dsVar2.f;
        return j - j2 == 0 ? dsVar.compareTo(dsVar2) : j < j2 ? -1 : 1;
    }

    private void i(Cache cache, long j) {
        while (this.f21365c + j > this.f21363a && !this.f21364b.isEmpty()) {
            cache.e(this.f21364b.first());
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.a
    public void a(Cache cache, ds dsVar, ds dsVar2) {
        c(cache, dsVar);
        f(cache, dsVar2);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.b
    public boolean b() {
        return true;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.a
    public void c(Cache cache, ds dsVar) {
        this.f21364b.remove(dsVar);
        this.f21365c -= dsVar.f20262c;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.b
    public void d(Cache cache, String str, long j, long j2) {
        if (j2 != -1) {
            i(cache, j2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.b
    public void e() {
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.a
    public void f(Cache cache, ds dsVar) {
        this.f21364b.add(dsVar);
        this.f21365c += dsVar.f20262c;
        i(cache, 0L);
    }
}
