package defpackage;

import kotlin.Result;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* JADX INFO: loaded from: classes5.dex */
public class re3<E> extends me3 {
    private final E d;
    public final lu<k34> e;

    /* JADX WARN: Multi-variable type inference failed */
    public re3(E e, lu<? super k34> luVar) {
        this.d = e;
        this.e = luVar;
    }

    @Override // defpackage.me3
    public void P() {
        this.e.v(nu.f24645a);
    }

    @Override // defpackage.me3
    public E Q() {
        return this.d;
    }

    @Override // defpackage.me3
    public void R(cy<?> cyVar) {
        lu<k34> luVar = this.e;
        Result.a aVar = Result.Companion;
        luVar.resumeWith(Result.m788constructorimpl(p83.a(cyVar.X())));
    }

    @Override // defpackage.me3
    public sr3 S(LockFreeLinkedListNode.c cVar) {
        if (this.e.c(k34.f23233a, cVar != null ? cVar.f23653c : null) == null) {
            return null;
        }
        if (cVar != null) {
            cVar.d();
        }
        return nu.f24645a;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public String toString() {
        return n90.a(this) + '@' + n90.b(this) + '(' + Q() + ')';
    }
}
