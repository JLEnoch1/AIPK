package com.google.common.base;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.nz2;
import java.util.Iterator;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractIterator<T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private State f11012a = State.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @CheckForNull
    private T f11013b;

    private enum State {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11014a;

        static {
            int[] iArr = new int[State.values().length];
            f11014a = iArr;
            try {
                iArr[State.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11014a[State.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    protected AbstractIterator() {
    }

    private boolean c() {
        this.f11012a = State.FAILED;
        this.f11013b = a();
        if (this.f11012a == State.DONE) {
            return false;
        }
        this.f11012a = State.READY;
        return true;
    }

    @CheckForNull
    protected abstract T a();

    @CanIgnoreReturnValue
    @CheckForNull
    protected final T b() {
        this.f11012a = State.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        nz2.v(this.f11012a != State.FAILED);
        int i = a.f11014a[this.f11012a.ordinal()];
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            return c();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f11012a = State.NOT_READY;
        T t = (T) e.a(this.f11013b);
        this.f11013b = null;
        return t;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
