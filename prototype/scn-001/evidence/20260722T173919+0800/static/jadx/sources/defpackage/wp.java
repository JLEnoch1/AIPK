package defpackage;

import android.util.SparseArray;
import com.facebook.infer.annotation.ThreadSafe;
import java.util.LinkedList;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class wp<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final SparseArray<b<T>> f27517a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    b<T> f27518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    b<T> f27519c;

    static class b<I> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        b<I> f27520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f27521b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        LinkedList<I> f27522c;

        @Nullable
        b<I> d;

        public String toString() {
            return "LinkedEntry(key: " + this.f27521b + ")";
        }

        private b(@Nullable b<I> bVar, int i, LinkedList<I> linkedList, @Nullable b<I> bVar2) {
            this.f27520a = bVar;
            this.f27521b = i;
            this.f27522c = linkedList;
            this.d = bVar2;
        }
    }

    private void b(b<T> bVar) {
        if (bVar == null || !bVar.f27522c.isEmpty()) {
            return;
        }
        d(bVar);
        this.f27517a.remove(bVar.f27521b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c(b<T> bVar) {
        if (this.f27518b == bVar) {
            return;
        }
        d(bVar);
        b<T> bVar2 = this.f27518b;
        if (bVar2 == 0) {
            this.f27518b = bVar;
            this.f27519c = bVar;
        } else {
            bVar.d = bVar2;
            bVar2.f27520a = bVar;
            this.f27518b = bVar;
        }
    }

    private synchronized void d(b<T> bVar) {
        b bVar2 = (b<T>) bVar.f27520a;
        b bVar3 = (b<T>) bVar.d;
        if (bVar2 != null) {
            bVar2.d = bVar3;
        }
        if (bVar3 != null) {
            bVar3.f27520a = bVar2;
        }
        bVar.f27520a = null;
        bVar.d = null;
        if (bVar == this.f27518b) {
            this.f27518b = bVar3;
        }
        if (bVar == this.f27519c) {
            this.f27519c = bVar2;
        }
    }

    @Nullable
    public synchronized T a(int i) {
        b<T> bVar = this.f27517a.get(i);
        if (bVar == null) {
            return null;
        }
        T tPollFirst = bVar.f27522c.pollFirst();
        c(bVar);
        return tPollFirst;
    }

    public synchronized void e(int i, T t) {
        b<T> bVar = this.f27517a.get(i);
        if (bVar == null) {
            bVar = new b<>(null, i, new LinkedList(), null);
            this.f27517a.put(i, bVar);
        }
        bVar.f27522c.addLast(t);
        c(bVar);
    }

    @Nullable
    public synchronized T f() {
        b<T> bVar = this.f27519c;
        if (bVar == null) {
            return null;
        }
        T tPollLast = bVar.f27522c.pollLast();
        b(bVar);
        return tPollLast;
    }
}
