package defpackage;

import com.google.errorprone.annotations.DoNotCall;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class t34<E> extends r34<E> implements ListIterator<E> {
    protected t34() {
    }

    @Override // java.util.ListIterator
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final void add(E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final void set(E e) {
        throw new UnsupportedOperationException();
    }
}
