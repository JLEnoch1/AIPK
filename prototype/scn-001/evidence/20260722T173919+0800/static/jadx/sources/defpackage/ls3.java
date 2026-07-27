package defpackage;

import bolts.ExecutorException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class ls3<TResult> {
    public static final ExecutorService i = op.a();
    private static final Executor j = op.b();
    public static final Executor k = f8.c();
    private static ls3<?> l = new ls3<>((Object) null);
    private static ls3<Boolean> m = new ls3<>(Boolean.TRUE);
    private static ls3<Boolean> n = new ls3<>(Boolean.FALSE);
    private static ls3<?> o = new ls3<>(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f24010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f24011c;
    private TResult d;
    private Exception e;
    private boolean f;
    private u34 g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f24009a = new Object();
    private List<p40<TResult, Void>> h = new ArrayList();

    class a implements p40<TResult, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ os3 f24012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p40 f24013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Executor f24014c;

        a(os3 os3Var, p40 p40Var, Executor executor, ru ruVar) {
            this.f24012a = os3Var;
            this.f24013b = p40Var;
            this.f24014c = executor;
        }

        @Override // defpackage.p40
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(ls3<TResult> ls3Var) {
            ls3.b(this.f24012a, this.f24013b, ls3Var, this.f24014c, null);
            return null;
        }
    }

    static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ os3 f24015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p40 f24016b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ls3 f24017c;

        b(ru ruVar, os3 os3Var, p40 p40Var, ls3 ls3Var) {
            this.f24015a = os3Var;
            this.f24016b = p40Var;
            this.f24017c = ls3Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f24015a.setResult(this.f24016b.a(this.f24017c));
            } catch (CancellationException unused) {
                this.f24015a.b();
            } catch (Exception e) {
                this.f24015a.c(e);
            }
        }
    }

    static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ os3 f24018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Callable f24019b;

        c(ru ruVar, os3 os3Var, Callable callable) {
            this.f24018a = os3Var;
            this.f24019b = callable;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f24018a.setResult(this.f24019b.call());
            } catch (CancellationException unused) {
                this.f24018a.b();
            } catch (Exception e) {
                this.f24018a.c(e);
            }
        }
    }

    public interface d {
    }

    ls3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <TContinuationResult, TResult> void b(os3<TContinuationResult> os3Var, p40<TResult, TContinuationResult> p40Var, ls3<TResult> ls3Var, Executor executor, ru ruVar) {
        try {
            executor.execute(new b(ruVar, os3Var, p40Var, ls3Var));
        } catch (Exception e) {
            os3Var.c(new ExecutorException(e));
        }
    }

    public static <TResult> ls3<TResult> call(Callable<TResult> callable, Executor executor) {
        return call(callable, executor, null);
    }

    public static <TResult> ls3<TResult> e(Exception exc) {
        os3 os3Var = new os3();
        os3Var.c(exc);
        return os3Var.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <TResult> ls3<TResult> f(TResult tresult) {
        if (tresult == 0) {
            return (ls3<TResult>) l;
        }
        if (tresult instanceof Boolean) {
            return ((Boolean) tresult).booleanValue() ? (ls3<TResult>) m : (ls3<TResult>) n;
        }
        os3 os3Var = new os3();
        os3Var.setResult(tresult);
        return os3Var.a();
    }

    public static d i() {
        return null;
    }

    private void m() {
        synchronized (this.f24009a) {
            Iterator<p40<TResult, Void>> it = this.h.iterator();
            while (it.hasNext()) {
                try {
                    it.next().a(this);
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            this.h = null;
        }
    }

    public <TContinuationResult> ls3<TContinuationResult> c(p40<TResult, TContinuationResult> p40Var) {
        return d(p40Var, j, null);
    }

    public <TContinuationResult> ls3<TContinuationResult> d(p40<TResult, TContinuationResult> p40Var, Executor executor, ru ruVar) {
        boolean zK;
        os3 os3Var = new os3();
        synchronized (this.f24009a) {
            zK = k();
            if (!zK) {
                this.h.add(new a(os3Var, p40Var, executor, ruVar));
            }
        }
        if (zK) {
            b(os3Var, p40Var, this, executor, ruVar);
        }
        return os3Var.a();
    }

    public Exception g() {
        Exception exc;
        synchronized (this.f24009a) {
            if (this.e != null) {
                this.f = true;
                u34 u34Var = this.g;
                if (u34Var != null) {
                    u34Var.a();
                    this.g = null;
                }
            }
            exc = this.e;
        }
        return exc;
    }

    public TResult h() {
        TResult tresult;
        synchronized (this.f24009a) {
            tresult = this.d;
        }
        return tresult;
    }

    public boolean j() {
        boolean z;
        synchronized (this.f24009a) {
            z = this.f24011c;
        }
        return z;
    }

    public boolean k() {
        boolean z;
        synchronized (this.f24009a) {
            z = this.f24010b;
        }
        return z;
    }

    public boolean l() {
        boolean z;
        synchronized (this.f24009a) {
            z = g() != null;
        }
        return z;
    }

    boolean n() {
        synchronized (this.f24009a) {
            if (this.f24010b) {
                return false;
            }
            this.f24010b = true;
            this.f24011c = true;
            this.f24009a.notifyAll();
            m();
            return true;
        }
    }

    boolean o(Exception exc) {
        synchronized (this.f24009a) {
            if (this.f24010b) {
                return false;
            }
            this.f24010b = true;
            this.e = exc;
            this.f = false;
            this.f24009a.notifyAll();
            m();
            if (!this.f) {
                i();
            }
            return true;
        }
    }

    boolean p(TResult tresult) {
        synchronized (this.f24009a) {
            if (this.f24010b) {
                return false;
            }
            this.f24010b = true;
            this.d = tresult;
            this.f24009a.notifyAll();
            m();
            return true;
        }
    }

    public static <TResult> ls3<TResult> call(Callable<TResult> callable, Executor executor, ru ruVar) {
        os3 os3Var = new os3();
        try {
            executor.execute(new c(ruVar, os3Var, callable));
        } catch (Exception e) {
            os3Var.c(new ExecutorException(e));
        }
        return os3Var.a();
    }

    private ls3(TResult tresult) {
        p(tresult);
    }

    public static <TResult> ls3<TResult> call(Callable<TResult> callable) {
        return call(callable, j, null);
    }

    public static <TResult> ls3<TResult> call(Callable<TResult> callable, ru ruVar) {
        return call(callable, j, ruVar);
    }

    private ls3(boolean z) {
        if (z) {
            n();
        } else {
            p(null);
        }
    }
}
