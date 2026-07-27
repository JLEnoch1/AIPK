package defpackage;

import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* JADX INFO: loaded from: classes5.dex */
public final class cy<E> extends me3 implements p43<E> {
    public final Throwable d;

    public cy(Throwable th) {
        this.d = th;
    }

    @Override // defpackage.me3
    public void P() {
    }

    @Override // defpackage.me3
    public void R(cy<?> cyVar) {
    }

    @Override // defpackage.me3
    public sr3 S(LockFreeLinkedListNode.c cVar) {
        sr3 sr3Var = nu.f24645a;
        if (cVar != null) {
            cVar.d();
        }
        return sr3Var;
    }

    @Override // defpackage.p43
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public cy<E> b() {
        return this;
    }

    @Override // defpackage.me3
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public cy<E> Q() {
        return this;
    }

    public final Throwable W() {
        Throwable th = this.d;
        return th == null ? new ClosedReceiveChannelException("Channel was closed") : th;
    }

    public final Throwable X() {
        Throwable th = this.d;
        return th == null ? new ClosedSendChannelException("Channel was closed") : th;
    }

    @Override // defpackage.p43
    public void i(E e) {
    }

    @Override // defpackage.p43
    public sr3 t(E e, LockFreeLinkedListNode.c cVar) {
        sr3 sr3Var = nu.f24645a;
        if (cVar != null) {
            cVar.d();
        }
        return sr3Var;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public String toString() {
        return "Closed@" + n90.b(this) + '[' + this.d + ']';
    }
}
