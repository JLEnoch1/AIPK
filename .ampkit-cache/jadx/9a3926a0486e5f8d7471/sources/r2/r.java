package r2;

import java.util.Comparator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public final class r implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f13240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TreeSet f13241b = new TreeSet(new Comparator() { // from class: r2.q
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return r.h((j) obj, (j) obj2);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f13242c;

    public r(long j6) {
        this.f13240a = j6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(j jVar, j jVar2) {
        long j6 = jVar.f13209f;
        long j7 = jVar2.f13209f;
        return j6 - j7 == 0 ? jVar.compareTo(jVar2) : j6 < j7 ? -1 : 1;
    }

    private void i(a aVar, long j6) {
        while (this.f13242c + j6 > this.f13240a && !this.f13241b.isEmpty()) {
            aVar.f((j) this.f13241b.first());
        }
    }

    @Override // r2.a.b
    public void a(a aVar, j jVar) {
        this.f13241b.add(jVar);
        this.f13242c += jVar.f13206c;
        i(aVar, 0L);
    }

    @Override // r2.a.b
    public void b(a aVar, j jVar) {
        this.f13241b.remove(jVar);
        this.f13242c -= jVar.f13206c;
    }

    @Override // r2.d
    public void c() {
    }

    @Override // r2.d
    public boolean d() {
        return true;
    }

    @Override // r2.a.b
    public void e(a aVar, j jVar, j jVar2) {
        b(aVar, jVar);
        a(aVar, jVar2);
    }

    @Override // r2.d
    public void f(a aVar, String str, long j6, long j7) {
        if (j7 != -1) {
            i(aVar, j7);
        }
    }
}
