package kotlinx.coroutines.internal;

import defpackage.sr3;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f23659a = new sr3("CONDITION_FALSE");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f23660b = new sr3("LIST_EMPTY");

    public static final Object a() {
        return f23659a;
    }

    public static final Object b() {
        return f23660b;
    }

    public static final LockFreeLinkedListNode c(Object obj) {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        b bVar = obj instanceof b ? (b) obj : null;
        return (bVar == null || (lockFreeLinkedListNode = bVar.f23661a) == null) ? (LockFreeLinkedListNode) obj : lockFreeLinkedListNode;
    }
}
