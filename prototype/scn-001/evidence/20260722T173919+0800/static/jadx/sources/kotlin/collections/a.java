package kotlin.collections;

import defpackage.os1;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a<T> implements Iterator<T>, os1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private State f23431a = State.NotReady;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private T f23432b;

    /* JADX INFO: renamed from: kotlin.collections.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0697a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23433a;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.Done.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.Ready.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f23433a = iArr;
        }
    }

    private final boolean d() {
        this.f23431a = State.Failed;
        a();
        return this.f23431a == State.Ready;
    }

    protected abstract void a();

    protected final void b() {
        this.f23431a = State.Done;
    }

    protected final void c(T t) {
        this.f23432b = t;
        this.f23431a = State.Ready;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        State state = this.f23431a;
        if (!(state != State.Failed)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i = C0697a.f23433a[state.ordinal()];
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            return d();
        }
        return true;
    }

    @Override // java.util.Iterator
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f23431a = State.NotReady;
        return this.f23432b;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
