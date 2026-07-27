package kotlin;

import defpackage.ut1;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public final class InitializedLazyImpl<T> implements ut1<T>, Serializable {
    private final T value;

    public InitializedLazyImpl(T t) {
        this.value = t;
    }

    @Override // defpackage.ut1
    public T getValue() {
        return this.value;
    }

    public boolean isInitialized() {
        return true;
    }

    public String toString() {
        return String.valueOf(getValue());
    }
}
