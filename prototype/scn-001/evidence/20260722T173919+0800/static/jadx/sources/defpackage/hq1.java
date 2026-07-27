package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public abstract class hq1 extends o00 implements zj0, qk1 {
    public iq1 d;

    public final iq1 Q() {
        iq1 iq1Var = this.d;
        if (iq1Var != null) {
            return iq1Var;
        }
        pn1.x("job");
        return null;
    }

    public final void R(iq1 iq1Var) {
        this.d = iq1Var;
    }

    @Override // defpackage.zj0
    public void dispose() {
        Q().t0(this);
    }

    @Override // defpackage.qk1
    public of2 e() {
        return null;
    }

    @Override // defpackage.qk1
    public boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public String toString() {
        return n90.a(this) + '@' + n90.b(this) + "[job@" + n90.b(Q()) + ']';
    }
}
