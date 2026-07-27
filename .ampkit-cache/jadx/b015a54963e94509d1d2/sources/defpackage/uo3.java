package defpackage;

import com.facebook.common.memory.PooledByteBuffer;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public class uo3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f26854b = uo3.class;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy
    private Map<xr, io0> f26855a = new HashMap();

    private uo3() {
    }

    public static uo3 b() {
        return new uo3();
    }

    private synchronized void c() {
        su0.n(f26854b, "Count = %d", Integer.valueOf(this.f26855a.size()));
    }

    public synchronized io0 a(xr xrVar) {
        kz2.g(xrVar);
        io0 io0VarM = this.f26855a.get(xrVar);
        if (io0VarM != null) {
            synchronized (io0VarM) {
                if (!io0.U(io0VarM)) {
                    this.f26855a.remove(xrVar);
                    su0.u(f26854b, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(io0VarM)), xrVar.a(), Integer.valueOf(System.identityHashCode(xrVar)));
                    return null;
                }
                io0VarM = io0.m(io0VarM);
            }
        }
        return io0VarM;
    }

    public synchronized void d(xr xrVar, io0 io0Var) {
        kz2.g(xrVar);
        kz2.b(io0.U(io0Var));
        io0.q(this.f26855a.put(xrVar, io0.m(io0Var)));
        c();
    }

    public boolean e(xr xrVar) {
        io0 io0VarRemove;
        kz2.g(xrVar);
        synchronized (this) {
            io0VarRemove = this.f26855a.remove(xrVar);
        }
        if (io0VarRemove == null) {
            return false;
        }
        try {
            return io0VarRemove.T();
        } finally {
            io0VarRemove.close();
        }
    }

    public synchronized boolean f(xr xrVar, io0 io0Var) {
        kz2.g(xrVar);
        kz2.g(io0Var);
        kz2.b(io0.U(io0Var));
        io0 io0Var2 = this.f26855a.get(xrVar);
        if (io0Var2 == null) {
            return false;
        }
        yx<PooledByteBuffer> yxVarW = io0Var2.w();
        yx<PooledByteBuffer> yxVarW2 = io0Var.w();
        if (yxVarW != null && yxVarW2 != null) {
            try {
                if (yxVarW.A() == yxVarW2.A()) {
                    this.f26855a.remove(xrVar);
                    yx.w(yxVarW2);
                    yx.w(yxVarW);
                    io0.q(io0Var2);
                    c();
                    return true;
                }
            } finally {
                yx.w(yxVarW2);
                yx.w(yxVarW);
                io0.q(io0Var2);
            }
        }
        return false;
    }
}
