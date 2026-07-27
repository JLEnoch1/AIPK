package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CopyOnWriteArrayList f237b = new CopyOnWriteArrayList();

    public b(boolean z5) {
        this.f236a = z5;
    }

    void a(a aVar) {
        this.f237b.add(aVar);
    }

    public abstract void b();

    public final boolean c() {
        return this.f236a;
    }

    public final void d() {
        Iterator it = this.f237b.iterator();
        while (it.hasNext()) {
            ((a) it.next()).cancel();
        }
    }

    void e(a aVar) {
        this.f237b.remove(aVar);
    }

    public final void f(boolean z5) {
        this.f236a = z5;
    }
}
