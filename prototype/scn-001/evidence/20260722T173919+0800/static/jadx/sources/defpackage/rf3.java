package defpackage;

import io.sentry.exception.ExceptionMechanismException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class rf3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gh3 f25908a;

    public rf3(gh3 gh3Var) {
        this.f25908a = (gh3) tl2.c(gh3Var, "The SentryStackTraceFactory is required.");
    }

    private qf3 b(Throwable th, z12 z12Var, Long l, List<eh3> list, boolean z) {
        Package r0 = th.getClass().getPackage();
        String name = th.getClass().getName();
        qf3 qf3Var = new qf3();
        String message = th.getMessage();
        if (r0 != null) {
            name = name.replace(r0.getName() + ".", "");
        }
        String name2 = r0 != null ? r0.getName() : null;
        if (list != null && !list.isEmpty()) {
            fh3 fh3Var = new fh3(list);
            if (z) {
                fh3Var.e(Boolean.TRUE);
            }
            qf3Var.m(fh3Var);
        }
        qf3Var.n(l);
        qf3Var.o(name);
        qf3Var.k(z12Var);
        qf3Var.l(name2);
        qf3Var.q(message);
        return qf3Var;
    }

    private List<qf3> d(Deque<qf3> deque) {
        return new ArrayList(deque);
    }

    Deque<qf3> a(Throwable th) {
        Thread threadCurrentThread;
        z12 z12Var;
        boolean zIsSnapshot;
        ArrayDeque arrayDeque = new ArrayDeque();
        HashSet hashSet = new HashSet();
        while (th != null && hashSet.add(th)) {
            boolean z = false;
            if (th instanceof ExceptionMechanismException) {
                ExceptionMechanismException exceptionMechanismException = (ExceptionMechanismException) th;
                z12 exceptionMechanism = exceptionMechanismException.getExceptionMechanism();
                Throwable throwable = exceptionMechanismException.getThrowable();
                threadCurrentThread = exceptionMechanismException.getThread();
                zIsSnapshot = exceptionMechanismException.isSnapshot();
                z12Var = exceptionMechanism;
                th = throwable;
            } else {
                threadCurrentThread = Thread.currentThread();
                z12Var = null;
                zIsSnapshot = false;
            }
            if (z12Var != null && Boolean.FALSE.equals(z12Var.h())) {
                z = true;
            }
            arrayDeque.addFirst(b(th, z12Var, Long.valueOf(threadCurrentThread.getId()), this.f25908a.a(th.getStackTrace(), z), zIsSnapshot));
            th = th.getCause();
        }
        return arrayDeque;
    }

    public List<qf3> c(Throwable th) {
        return d(a(th));
    }

    public List<qf3> e(hh3 hh3Var, z12 z12Var, Throwable th) {
        fh3 fh3VarN = hh3Var.n();
        if (fh3VarN == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(b(th, z12Var, hh3Var.l(), fh3VarN.d(), true));
        return arrayList;
    }
}
