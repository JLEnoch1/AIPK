package r3;

/* JADX INFO: loaded from: classes.dex */
abstract class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final g f13281b = new e(null, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f13282a;

    g(g gVar) {
        this.f13282a = gVar;
    }

    final g a(int i6, int i7) {
        return new e(this, i6, i7);
    }

    final g b(int i6, int i7) {
        return new b(this, i6, i7);
    }

    abstract void c(s3.a aVar, byte[] bArr);

    final g d() {
        return this.f13282a;
    }
}
