package defpackage;

import kotlinx.coroutines.internal.OnUndeliveredElementKt;

/* JADX INFO: loaded from: classes5.dex */
public final class se3<E> extends re3<E> {
    public final e31<E, k34> f;

    /* JADX WARN: Multi-variable type inference failed */
    public se3(E e, lu<? super k34> luVar, e31<? super E, k34> e31Var) {
        super(e, luVar);
        this.f = e31Var;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public boolean K() {
        if (!super.K()) {
            return false;
        }
        T();
        return true;
    }

    @Override // defpackage.me3
    public void T() {
        OnUndeliveredElementKt.b(this.f, Q(), this.e.getContext());
    }
}
