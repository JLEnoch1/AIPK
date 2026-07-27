package androidx.activity;

import androidx.lifecycle.c;
import androidx.lifecycle.d;
import androidx.lifecycle.f;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayDeque f229b = new ArrayDeque();

    private class LifecycleOnBackPressedCancellable implements d, androidx.activity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.lifecycle.c f230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f231b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.activity.a f232c;

        LifecycleOnBackPressedCancellable(androidx.lifecycle.c cVar, b bVar) {
            this.f230a = cVar;
            this.f231b = bVar;
            cVar.a(this);
        }

        @Override // androidx.lifecycle.d
        public void a(f fVar, c.a aVar) {
            if (aVar == c.a.ON_START) {
                this.f232c = OnBackPressedDispatcher.this.b(this.f231b);
                return;
            }
            if (aVar != c.a.ON_STOP) {
                if (aVar == c.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                androidx.activity.a aVar2 = this.f232c;
                if (aVar2 != null) {
                    aVar2.cancel();
                }
            }
        }

        @Override // androidx.activity.a
        public void cancel() {
            this.f230a.c(this);
            this.f231b.e(this);
            androidx.activity.a aVar = this.f232c;
            if (aVar != null) {
                aVar.cancel();
                this.f232c = null;
            }
        }
    }

    private class a implements androidx.activity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f234a;

        a(b bVar) {
            this.f234a = bVar;
        }

        @Override // androidx.activity.a
        public void cancel() {
            OnBackPressedDispatcher.this.f229b.remove(this.f234a);
            this.f234a.e(this);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f228a = runnable;
    }

    public void a(f fVar, b bVar) {
        androidx.lifecycle.c cVarH = fVar.h();
        if (cVarH.b() == c.b.DESTROYED) {
            return;
        }
        bVar.a(new LifecycleOnBackPressedCancellable(cVarH, bVar));
    }

    androidx.activity.a b(b bVar) {
        this.f229b.add(bVar);
        a aVar = new a(bVar);
        bVar.a(aVar);
        return aVar;
    }

    public void c() {
        Iterator itDescendingIterator = this.f229b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            b bVar = (b) itDescendingIterator.next();
            if (bVar.c()) {
                bVar.b();
                return;
            }
        }
        Runnable runnable = this.f228a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
