package kotlin.sequences;

import defpackage.k34;
import defpackage.m90;
import defpackage.o40;
import defpackage.oh3;
import defpackage.os1;
import defpackage.p83;
import defpackage.pn1;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
final class c<T> extends oh3<T> implements Iterator<T>, o40<k34>, os1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f23489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private T f23490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Iterator<? extends T> f23491c;
    private o40<? super k34> d;

    private final Throwable e() {
        int i = this.f23489a;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f23489a);
    }

    private final T g() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // defpackage.oh3
    public Object a(T t, o40<? super k34> o40Var) {
        this.f23490b = t;
        this.f23489a = 3;
        this.d = o40Var;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        if (objD == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objD == kotlin.coroutines.intrinsics.b.d() ? objD : k34.f23233a;
    }

    @Override // defpackage.oh3
    public Object d(Iterator<? extends T> it, o40<? super k34> o40Var) {
        if (!it.hasNext()) {
            return k34.f23233a;
        }
        this.f23491c = it;
        this.f23489a = 2;
        this.d = o40Var;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        if (objD == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objD == kotlin.coroutines.intrinsics.b.d() ? objD : k34.f23233a;
    }

    @Override // defpackage.o40
    public CoroutineContext getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i = this.f23489a;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw e();
                }
                Iterator<? extends T> it = this.f23491c;
                pn1.c(it);
                if (it.hasNext()) {
                    this.f23489a = 2;
                    return true;
                }
                this.f23491c = null;
            }
            this.f23489a = 5;
            o40<? super k34> o40Var = this.d;
            pn1.c(o40Var);
            this.d = null;
            Result.a aVar = Result.Companion;
            o40Var.resumeWith(Result.m788constructorimpl(k34.f23233a));
        }
    }

    public final void i(o40<? super k34> o40Var) {
        this.d = o40Var;
    }

    @Override // java.util.Iterator
    public T next() throws Throwable {
        int i = this.f23489a;
        if (i == 0 || i == 1) {
            return g();
        }
        if (i == 2) {
            this.f23489a = 1;
            Iterator<? extends T> it = this.f23491c;
            pn1.c(it);
            return it.next();
        }
        if (i != 3) {
            throw e();
        }
        this.f23489a = 0;
        T t = this.f23490b;
        this.f23490b = null;
        return t;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // defpackage.o40
    public void resumeWith(Object obj) {
        p83.b(obj);
        this.f23489a = 4;
    }
}
