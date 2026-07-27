package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.CheckResult;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import defpackage.gy0;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes3.dex */
public final class kv1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final px f23729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final rc1 f23730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b<T> f23731c;
    private final CopyOnWriteArraySet<c<T>> d;
    private final ArrayDeque<Runnable> e;
    private final ArrayDeque<Runnable> f;
    private final Object g;

    @GuardedBy("releasedLock")
    private boolean h;
    private boolean i;

    public interface a<T> {
        void invoke(T t);
    }

    public interface b<T> {
        void a(T t, gy0 gy0Var);
    }

    private static final class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f23732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private gy0.b f23733b = new gy0.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f23734c;
        private boolean d;

        public c(T t) {
            this.f23732a = t;
        }

        public void a(int i, a<T> aVar) {
            if (this.d) {
                return;
            }
            if (i != -1) {
                this.f23733b.a(i);
            }
            this.f23734c = true;
            aVar.invoke(this.f23732a);
        }

        public void b(b<T> bVar) {
            if (this.d || !this.f23734c) {
                return;
            }
            gy0 gy0VarE = this.f23733b.e();
            this.f23733b = new gy0.b();
            this.f23734c = false;
            bVar.a(this.f23732a, gy0VarE);
        }

        public void c(b<T> bVar) {
            this.d = true;
            if (this.f23734c) {
                this.f23734c = false;
                bVar.a(this.f23732a, this.f23733b.e());
            }
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.f23732a.equals(((c) obj).f23732a);
        }

        public int hashCode() {
            return this.f23732a.hashCode();
        }
    }

    public kv1(Looper looper, px pxVar, b<T> bVar) {
        this(new CopyOnWriteArraySet(), looper, pxVar, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(Message message) {
        Iterator<c<T>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().b(this.f23731c);
            if (this.f23730b.b(0)) {
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(CopyOnWriteArraySet copyOnWriteArraySet, int i, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a(i, aVar);
        }
    }

    private void m() {
        if (this.i) {
            mf.g(Thread.currentThread() == this.f23730b.f().getThread());
        }
    }

    public void c(T t) {
        mf.e(t);
        synchronized (this.g) {
            if (this.h) {
                return;
            }
            this.d.add(new c<>(t));
        }
    }

    @CheckResult
    public kv1<T> d(Looper looper, px pxVar, b<T> bVar) {
        return new kv1<>(this.d, looper, pxVar, bVar);
    }

    @CheckResult
    public kv1<T> e(Looper looper, b<T> bVar) {
        return d(looper, this.f23729a, bVar);
    }

    public void f() {
        m();
        if (this.f.isEmpty()) {
            return;
        }
        if (!this.f23730b.b(0)) {
            rc1 rc1Var = this.f23730b;
            rc1Var.h(rc1Var.a(0));
        }
        boolean z = !this.e.isEmpty();
        this.e.addAll(this.f);
        this.f.clear();
        if (z) {
            return;
        }
        while (!this.e.isEmpty()) {
            this.e.peekFirst().run();
            this.e.removeFirst();
        }
    }

    public void i(final int i, final a<T> aVar) {
        m();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.d);
        this.f.add(new Runnable() { // from class: jv1
            @Override // java.lang.Runnable
            public final void run() {
                kv1.h(copyOnWriteArraySet, i, aVar);
            }
        });
    }

    public void j() {
        m();
        synchronized (this.g) {
            this.h = true;
        }
        Iterator<c<T>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().c(this.f23731c);
        }
        this.d.clear();
    }

    public void k(T t) {
        m();
        for (c<T> cVar : this.d) {
            if (cVar.f23732a.equals(t)) {
                cVar.c(this.f23731c);
                this.d.remove(cVar);
            }
        }
    }

    public void l(int i, a<T> aVar) {
        i(i, aVar);
        f();
    }

    private kv1(CopyOnWriteArraySet<c<T>> copyOnWriteArraySet, Looper looper, px pxVar, b<T> bVar) {
        this.f23729a = pxVar;
        this.d = copyOnWriteArraySet;
        this.f23731c = bVar;
        this.g = new Object();
        this.e = new ArrayDeque<>();
        this.f = new ArrayDeque<>();
        this.f23730b = pxVar.b(looper, new Handler.Callback() { // from class: iv1
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f22871a.g(message);
            }
        });
        this.i = true;
    }
}
