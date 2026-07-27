package r3;

/* JADX INFO: loaded from: classes.dex */
final class e extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final short f13274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final short f13275d;

    e(g gVar, int i6, int i7) {
        super(gVar);
        this.f13274c = (short) i6;
        this.f13275d = (short) i7;
    }

    @Override // r3.g
    void c(s3.a aVar, byte[] bArr) {
        aVar.c(this.f13274c, this.f13275d);
    }

    public String toString() {
        short s5 = this.f13274c;
        short s6 = this.f13275d;
        return "<" + Integer.toBinaryString((s5 & ((1 << s6) - 1)) | (1 << s6) | (1 << this.f13275d)).substring(1) + '>';
    }
}
