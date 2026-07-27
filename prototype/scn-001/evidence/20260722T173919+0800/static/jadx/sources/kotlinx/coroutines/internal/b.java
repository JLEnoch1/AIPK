package kotlinx.coroutines.internal;

/* JADX INFO: loaded from: classes5.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LockFreeLinkedListNode f23661a;

    public b(LockFreeLinkedListNode lockFreeLinkedListNode) {
        this.f23661a = lockFreeLinkedListNode;
    }

    public String toString() {
        return "Removed[" + this.f23661a + ']';
    }
}
