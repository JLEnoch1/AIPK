package com.google.common.collect;

import com.google.common.base.Optional;
import defpackage.nz2;
import defpackage.xz2;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o<E> implements Iterable<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Optional<Iterable<E>> f11436a;

    class a extends o<E> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable f11437b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Iterable iterable, Iterable iterable2) {
            super(iterable);
            this.f11437b = iterable2;
        }

        @Override // java.lang.Iterable
        public Iterator<E> iterator() {
            return this.f11437b.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> extends o<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Iterable[] f11438b;

        class a extends com.google.common.collect.a<Iterator<? extends T>> {
            a(int i) {
                super(i);
            }

            @Override // com.google.common.collect.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Iterator<? extends T> a(int i) {
                return b.this.f11438b[i].iterator();
            }
        }

        b(Iterable[] iterableArr) {
            this.f11438b = iterableArr;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.f(new a(this.f11438b.length));
        }
    }

    protected o() {
        this.f11436a = Optional.absent();
    }

    public static <T> o<T> a(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        return c(iterable, iterable2);
    }

    private static <T> o<T> c(Iterable<? extends T>... iterableArr) {
        for (Iterable<? extends T> iterable : iterableArr) {
            nz2.p(iterable);
        }
        return new b(iterableArr);
    }

    public static <E> o<E> f(Iterable<E> iterable) {
        return iterable instanceof o ? (o) iterable : new a(iterable, iterable);
    }

    private Iterable<E> i() {
        return this.f11436a.or(this);
    }

    public final o<E> e(xz2<? super E> xz2Var) {
        return f(b0.e(i(), xz2Var));
    }

    public final ImmutableSet<E> j() {
        return ImmutableSet.copyOf(i());
    }

    public String toString() {
        return b0.r(i());
    }

    o(Iterable<E> iterable) {
        this.f11436a = Optional.of(iterable);
    }
}
