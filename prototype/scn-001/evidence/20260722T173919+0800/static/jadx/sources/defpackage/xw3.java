package defpackage;

import android.util.Pair;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public class xw3<T> implements b13<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b13<T> f27881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f27882b;
    private final Executor e;

    @GuardedBy
    private final ConcurrentLinkedQueue<Pair<w20<T>, c13>> d = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy
    private int f27883c = 0;

    private class b extends oh0<T, T> {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Pair f27885a;

            a(Pair pair) {
                this.f27885a = pair;
            }

            @Override // java.lang.Runnable
            public void run() {
                xw3 xw3Var = xw3.this;
                Pair pair = this.f27885a;
                xw3Var.e((w20) pair.first, (c13) pair.second);
            }
        }

        private void p() {
            Pair pair;
            synchronized (xw3.this) {
                pair = (Pair) xw3.this.d.poll();
                if (pair == null) {
                    xw3.c(xw3.this);
                }
            }
            if (pair != null) {
                xw3.this.e.execute(new a(pair));
            }
        }

        @Override // defpackage.oh0, defpackage.pk
        protected void f() {
            o().a();
            p();
        }

        @Override // defpackage.oh0, defpackage.pk
        protected void g(Throwable th) {
            o().onFailure(th);
            p();
        }

        @Override // defpackage.pk
        protected void h(T t, int i) {
            o().b(t, i);
            if (pk.d(i)) {
                p();
            }
        }

        private b(w20<T> w20Var) {
            super(w20Var);
        }
    }

    public xw3(int i, Executor executor, b13<T> b13Var) {
        this.f27882b = i;
        this.e = (Executor) kz2.g(executor);
        this.f27881a = (b13) kz2.g(b13Var);
    }

    static /* synthetic */ int c(xw3 xw3Var) {
        int i = xw3Var.f27883c;
        xw3Var.f27883c = i - 1;
        return i;
    }

    @Override // defpackage.b13
    public void a(w20<T> w20Var, c13 c13Var) {
        boolean z;
        c13Var.e().b(c13Var.getId(), "ThrottlingProducer");
        synchronized (this) {
            int i = this.f27883c;
            z = true;
            if (i >= this.f27882b) {
                this.d.add(Pair.create(w20Var, c13Var));
            } else {
                this.f27883c = i + 1;
                z = false;
            }
        }
        if (z) {
            return;
        }
        e(w20Var, c13Var);
    }

    void e(w20<T> w20Var, c13 c13Var) {
        c13Var.e().e(c13Var.getId(), "ThrottlingProducer", null);
        this.f27881a.a(new b(w20Var), c13Var);
    }
}
