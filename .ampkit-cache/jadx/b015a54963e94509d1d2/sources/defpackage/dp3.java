package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final class dp3 extends a21 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f20232b;

    public dp3(os0 os0Var, long j) {
        super(os0Var);
        mf.a(os0Var.getPosition() >= j);
        this.f20232b = j;
    }

    @Override // defpackage.a21, defpackage.os0
    public long getLength() {
        return super.getLength() - this.f20232b;
    }

    @Override // defpackage.a21, defpackage.os0
    public long getPosition() {
        return super.getPosition() - this.f20232b;
    }

    @Override // defpackage.a21, defpackage.os0
    public long i() {
        return super.i() - this.f20232b;
    }
}
