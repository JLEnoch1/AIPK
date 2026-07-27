package defpackage;

import com.google.errorprone.annotations.DoNotCall;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r34<E> implements Iterator<E> {
    protected r34() {
    }

    @Override // java.util.Iterator
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
