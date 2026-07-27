package kotlin;

import defpackage.c31;
import defpackage.ce0;
import defpackage.i0;
import defpackage.pn1;
import defpackage.u24;
import defpackage.ut1;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes5.dex */
final class SafePublicationLazyImpl<T> implements ut1<T>, Serializable {
    public static final a Companion = new a(null);
    private static final AtomicReferenceFieldUpdater<SafePublicationLazyImpl<?>, Object> valueUpdater = AtomicReferenceFieldUpdater.newUpdater(SafePublicationLazyImpl.class, Object.class, "_value");
    private volatile Object _value;

    /* JADX INFO: renamed from: final, reason: not valid java name */
    private final Object f1135final;
    private volatile c31<? extends T> initializer;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public SafePublicationLazyImpl(c31<? extends T> c31Var) {
        pn1.f(c31Var, "initializer");
        this.initializer = c31Var;
        u24 u24Var = u24.f26701a;
        this._value = u24Var;
        this.f1135final = u24Var;
    }

    private final Object writeReplace() {
        return new InitializedLazyImpl(getValue());
    }

    @Override // defpackage.ut1
    public T getValue() {
        T t = (T) this._value;
        u24 u24Var = u24.f26701a;
        if (t != u24Var) {
            return t;
        }
        c31<? extends T> c31Var = this.initializer;
        if (c31Var != null) {
            T tInvoke = c31Var.invoke();
            if (i0.a(valueUpdater, this, u24Var, tInvoke)) {
                this.initializer = null;
                return tInvoke;
            }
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
