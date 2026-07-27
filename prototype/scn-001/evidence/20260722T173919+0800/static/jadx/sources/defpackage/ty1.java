package defpackage;

import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* JADX INFO: loaded from: classes5.dex */
public class ty1 extends LockFreeLinkedListNode {
    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public boolean J() {
        return false;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public /* bridge */ /* synthetic */ boolean K() {
        return ((Boolean) Q()).booleanValue();
    }

    public final boolean P() {
        return E() == this;
    }

    public final Void Q() {
        throw new IllegalStateException("head cannot be removed".toString());
    }
}
