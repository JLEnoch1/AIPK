package com.google.common.collect;

import com.google.common.collect.v0;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
abstract class b extends e implements Serializable {
    private static final long serialVersionUID = 0;
    transient b1 backingMap;
    transient long size;

    class a extends c {
        a() {
            super();
        }

        @Override // com.google.common.collect.b.c
        Object b(int i6) {
            return b.this.backingMap.i(i6);
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.b$b, reason: collision with other inner class name */
    class C0055b extends c {
        C0055b() {
            super();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.b.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public v0.a b(int i6) {
            return b.this.backingMap.g(i6);
        }
    }

    abstract class c implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f5738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5739b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5740c;

        c() {
            this.f5738a = b.this.backingMap.e();
            this.f5740c = b.this.backingMap.f5745d;
        }

        private void a() {
            if (b.this.backingMap.f5745d != this.f5740c) {
                throw new ConcurrentModificationException();
            }
        }

        abstract Object b(int i6);

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f5738a >= 0;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Object objB = b(this.f5738a);
            int i6 = this.f5738a;
            this.f5739b = i6;
            this.f5738a = b.this.backingMap.s(i6);
            return objB;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            i.d(this.f5739b != -1);
            b bVar = b.this;
            bVar.size -= (long) bVar.backingMap.x(this.f5739b);
            this.f5738a = b.this.backingMap.t(this.f5738a, this.f5739b);
            this.f5739b = -1;
            this.f5740c = b.this.backingMap.f5745d;
        }
    }

    b(int i6) {
        init(i6);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int iC = l1.c(objectInputStream);
        init(3);
        l1.b(this, objectInputStream, iC);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        l1.e(this, objectOutputStream);
    }

    @Override // com.google.common.collect.e, com.google.common.collect.v0
    @CanIgnoreReturnValue
    public final int add(@NullableDecl Object obj, int i6) {
        if (i6 == 0) {
            return count(obj);
        }
        com.google.common.base.j.f(i6 > 0, "occurrences cannot be negative: %s", i6);
        int iM = this.backingMap.m(obj);
        if (iM == -1) {
            this.backingMap.u(obj, i6);
            this.size += (long) i6;
            return 0;
        }
        int iK = this.backingMap.k(iM);
        long j6 = i6;
        long j7 = ((long) iK) + j6;
        com.google.common.base.j.g(j7 <= 2147483647L, "too many occurrences: %s", j7);
        this.backingMap.B(iM, (int) j7);
        this.size += j6;
        return iK;
    }

    void addTo(v0 v0Var) {
        com.google.common.base.j.j(v0Var);
        int iE = this.backingMap.e();
        while (iE >= 0) {
            v0Var.add(this.backingMap.i(iE), this.backingMap.k(iE));
            iE = this.backingMap.s(iE);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.backingMap.a();
        this.size = 0L;
    }

    @Override // com.google.common.collect.v0
    public final int count(@NullableDecl Object obj) {
        return this.backingMap.f(obj);
    }

    @Override // com.google.common.collect.e
    final int distinctElements() {
        return this.backingMap.C();
    }

    @Override // com.google.common.collect.e
    final Iterator<Object> elementIterator() {
        return new a();
    }

    @Override // com.google.common.collect.e
    final Iterator<v0.a> entryIterator() {
        return new C0055b();
    }

    abstract void init(int i6);

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<Object> iterator() {
        return w0.h(this);
    }

    @Override // com.google.common.collect.e, com.google.common.collect.v0
    @CanIgnoreReturnValue
    public final int remove(@NullableDecl Object obj, int i6) {
        if (i6 == 0) {
            return count(obj);
        }
        com.google.common.base.j.f(i6 > 0, "occurrences cannot be negative: %s", i6);
        int iM = this.backingMap.m(obj);
        if (iM == -1) {
            return 0;
        }
        int iK = this.backingMap.k(iM);
        if (iK > i6) {
            this.backingMap.B(iM, iK - i6);
        } else {
            this.backingMap.x(iM);
            i6 = iK;
        }
        this.size -= (long) i6;
        return iK;
    }

    @CanIgnoreReturnValue
    public final int setCount(@NullableDecl Object obj, int i6) {
        i.b(i6, "count");
        b1 b1Var = this.backingMap;
        int iV = i6 == 0 ? b1Var.v(obj) : b1Var.u(obj, i6);
        this.size += (long) (i6 - iV);
        return iV;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.v0
    public final int size() {
        return com.google.common.primitives.b.g(this.size);
    }

    @Override // com.google.common.collect.v0
    public final boolean setCount(@NullableDecl Object obj, int i6, int i7) {
        long j6;
        i.b(i6, "oldCount");
        i.b(i7, "newCount");
        int iM = this.backingMap.m(obj);
        if (iM == -1) {
            if (i6 != 0) {
                return false;
            }
            if (i7 > 0) {
                this.backingMap.u(obj, i7);
                this.size += (long) i7;
            }
            return true;
        }
        if (this.backingMap.k(iM) != i6) {
            return false;
        }
        b1 b1Var = this.backingMap;
        if (i7 == 0) {
            b1Var.x(iM);
            j6 = this.size - ((long) i6);
        } else {
            b1Var.B(iM, i7);
            j6 = this.size + ((long) (i7 - i6));
        }
        this.size = j6;
        return true;
    }
}
