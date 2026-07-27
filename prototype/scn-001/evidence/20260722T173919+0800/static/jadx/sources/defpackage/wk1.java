package defpackage;

import java.util.Iterator;
import kotlin.collections.o;

/* JADX INFO: loaded from: classes5.dex */
public final class wk1<T> implements Iterator<uk1<? extends T>>, os1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<T> f27446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27447b;

    /* JADX WARN: Multi-variable type inference failed */
    public wk1(Iterator<? extends T> it) {
        pn1.f(it, "iterator");
        this.f27446a = it;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final uk1<T> next() {
        int i = this.f27447b;
        this.f27447b = i + 1;
        if (i < 0) {
            o.r();
        }
        return new uk1<>(i, this.f27446a.next());
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f27446a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
