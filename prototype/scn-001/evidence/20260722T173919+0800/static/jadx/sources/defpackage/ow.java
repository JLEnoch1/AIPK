package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class ow extends xp1 implements nw {
    public final pw e;

    public ow(pw pwVar) {
        this.e = pwVar;
    }

    @Override // defpackage.o00
    public void P(Throwable th) {
        this.e.F(Q());
    }

    @Override // defpackage.nw
    public boolean d(Throwable th) {
        return Q().O(th);
    }

    @Override // defpackage.nw
    public wp1 getParent() {
        return Q();
    }

    @Override // defpackage.e31
    public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
        P(th);
        return k34.f23233a;
    }
}
