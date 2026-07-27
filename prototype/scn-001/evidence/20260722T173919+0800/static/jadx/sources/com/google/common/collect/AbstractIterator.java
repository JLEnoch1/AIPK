package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.nz2;
import defpackage.r34;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractIterator<T> extends r34<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private State f11106a = State.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @CheckForNull
    private T f11107b;

    private enum State {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11108a;

        static {
            int[] iArr = new int[State.values().length];
            f11108a = iArr;
            try {
                iArr[State.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11108a[State.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    protected AbstractIterator() {
    }

    private boolean c() {
        this.f11106a = State.FAILED;
        this.f11107b = a();
        if (this.f11106a == State.DONE) {
            return false;
        }
        this.f11106a = State.READY;
        return true;
    }

    @CheckForNull
    protected abstract T a();

    @CanIgnoreReturnValue
    @CheckForNull
    protected final T b() {
        this.f11106a = State.DONE;
        return null;
    }

    @Override // java.util.Iterator
    @CanIgnoreReturnValue
    public final boolean hasNext() {
        nz2.v(this.f11106a != State.FAILED);
        int i = a.f11108a[this.f11106a.ordinal()];
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            return c();
        }
        return true;
    }

    @Override // java.util.Iterator
    @CanIgnoreReturnValue
    public final T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f11106a = State.NOT_READY;
        T t = (T) d0.a(this.f11107b);
        this.f11107b = null;
        return t;
    }
}
