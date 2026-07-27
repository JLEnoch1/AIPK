package defpackage;

import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* JADX INFO: loaded from: classes5.dex */
final class u53 extends ql {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LockFreeLinkedListNode f26710a;

    public u53(LockFreeLinkedListNode lockFreeLinkedListNode) {
        this.f26710a = lockFreeLinkedListNode;
    }

    @Override // defpackage.ku
    public void a(Throwable th) {
        this.f26710a.K();
    }

    @Override // defpackage.e31
    public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
        a(th);
        return k34.f23233a;
    }

    public String toString() {
        return "RemoveOnCancel[" + this.f26710a + ']';
    }
}
