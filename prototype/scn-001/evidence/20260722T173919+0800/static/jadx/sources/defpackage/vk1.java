package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class vk1<T> implements Iterable<uk1<? extends T>>, os1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c31<Iterator<T>> f27141a;

    /* JADX WARN: Multi-variable type inference failed */
    public vk1(c31<? extends Iterator<? extends T>> c31Var) {
        pn1.f(c31Var, "iteratorFactory");
        this.f27141a = c31Var;
    }

    @Override // java.lang.Iterable
    public Iterator<uk1<T>> iterator() {
        return new wk1(this.f27141a.invoke());
    }
}
