package j$.util.concurrent;

/* JADX INFO: renamed from: j$.util.concurrent.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC0381a extends p {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final ConcurrentHashMap f11282i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    l f11283j;

    AbstractC0381a(l[] lVarArr, int i6, int i7, ConcurrentHashMap concurrentHashMap) {
        super(lVarArr, i6, 0, i7);
        this.f11282i = concurrentHashMap;
        a();
    }

    public final boolean hasMoreElements() {
        return this.f11303b != null;
    }

    public final boolean hasNext() {
        return this.f11303b != null;
    }

    public final void remove() {
        l lVar = this.f11283j;
        if (lVar == null) {
            throw new IllegalStateException();
        }
        this.f11283j = null;
        this.f11282i.i(lVar.f11295b, null, null);
    }
}
