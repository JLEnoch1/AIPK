package defpackage;

import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j0<T> extends r34<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @CheckForNull
    private T f22910a;

    protected j0(@CheckForNull T t) {
        this.f22910a = t;
    }

    @CheckForNull
    protected abstract T a(T t);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f22910a != null;
    }

    @Override // java.util.Iterator
    public final T next() {
        T t = this.f22910a;
        if (t == null) {
            throw new NoSuchElementException();
        }
        this.f22910a = a(t);
        return t;
    }
}
