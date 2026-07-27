package defpackage;

import com.google.common.collect.u;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c21<T> extends u implements Iterator<T> {
    protected c21() {
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return i().hasNext();
    }

    protected abstract Iterator<T> i();

    @Override // java.util.Iterator
    @CanIgnoreReturnValue
    public T next() {
        return i().next();
    }
}
