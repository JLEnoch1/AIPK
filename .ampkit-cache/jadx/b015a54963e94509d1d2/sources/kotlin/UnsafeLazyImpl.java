package kotlin;

import defpackage.c31;
import defpackage.pn1;
import defpackage.u24;
import defpackage.ut1;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public final class UnsafeLazyImpl<T> implements ut1<T>, Serializable {
    private Object _value;
    private c31<? extends T> initializer;

    public UnsafeLazyImpl(c31<? extends T> c31Var) {
        pn1.f(c31Var, "initializer");
        this.initializer = c31Var;
        this._value = u24.f26701a;
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    @Override // defpackage.ut1
    public T getValue() {
        if (this._value == u24.f26701a) {
            c31<? extends T> c31Var = this.initializer;
            pn1.c(c31Var);
            this._value = c31Var.invoke();
            this.initializer = null;
        }
        return (T) this._value;
    }

    public boolean isInitialized() {
        return this._value != u24.f26701a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
