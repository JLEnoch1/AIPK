package kotlin;

import defpackage.c31;
import defpackage.ce0;
import defpackage.pn1;
import defpackage.u24;
import defpackage.ut1;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
final class SynchronizedLazyImpl<T> implements ut1<T>, Serializable {
    private volatile Object _value;
    private c31<? extends T> initializer;
    private final Object lock;

    public SynchronizedLazyImpl(c31<? extends T> c31Var, Object obj) {
        pn1.f(c31Var, "initializer");
        this.initializer = c31Var;
        this._value = u24.f26701a;
        this.lock = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    @Override // defpackage.ut1
    public T getValue() {
        T tInvoke;
        T t = (T) this._value;
        u24 u24Var = u24.f26701a;
        if (t != u24Var) {
            return t;
        }
        synchronized (this.lock) {
            tInvoke = (T) this._value;
            if (tInvoke == u24Var) {
                c31<? extends T> c31Var = this.initializer;
                pn1.c(c31Var);
                tInvoke = c31Var.invoke();
                this._value = tInvoke;
                this.initializer = null;
            }
        }
        return tInvoke;
    }

    public boolean isInitialized() {
        return this._value != u24.f26701a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ SynchronizedLazyImpl(c31 c31Var, Object obj, int i, ce0 ce0Var) {
        this(c31Var, (i & 2) != 0 ? null : obj);
    }
}
