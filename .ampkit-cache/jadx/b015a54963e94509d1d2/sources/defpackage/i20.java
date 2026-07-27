package defpackage;

import java.util.concurrent.locks.ReentrantLock;
import kotlinx.coroutines.channels.AbstractChannel;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;

/* JADX INFO: loaded from: classes5.dex */
public class i20<E> extends AbstractChannel<E> {
    private final ReentrantLock d;
    private Object e;

    public i20(e31<? super E, k34> e31Var) {
        super(e31Var);
        this.d = new ReentrantLock();
        this.e = q.f25393a;
    }

    private final UndeliveredElementException d0(Object obj) {
        e31<E, k34> e31Var;
        Object obj2 = this.e;
        UndeliveredElementException undeliveredElementExceptionD = null;
        if (obj2 != q.f25393a && (e31Var = this.f23528a) != null) {
            undeliveredElementExceptionD = OnUndeliveredElementKt.d(e31Var, obj2, null, 2, null);
        }
        this.e = obj;
        return undeliveredElementExceptionD;
    }

    @Override // kotlinx.coroutines.channels.a
    protected Object B(E e) {
        p43<E> p43VarF;
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            cy<?> cyVarP = p();
            if (cyVarP != null) {
                return cyVarP;
            }
            if (this.e == q.f25393a) {
                do {
                    p43VarF = F();
                    if (p43VarF != null) {
                        if (p43VarF instanceof cy) {
                            return p43VarF;
                        }
                        pn1.c(p43VarF);
                    }
                } while (p43VarF.t(e, null) == null);
                k34 k34Var = k34.f23233a;
                reentrantLock.unlock();
                p43VarF.i(e);
                return p43VarF.b();
            }
            UndeliveredElementException undeliveredElementExceptionD0 = d0(e);
            if (undeliveredElementExceptionD0 == null) {
                return q.f25394b;
            }
            throw undeliveredElementExceptionD0;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected boolean N(o43<? super E> o43Var) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            return super.N(o43Var);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected final boolean P() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected final boolean Q() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            return this.e == q.f25393a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected void T(boolean z) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            UndeliveredElementException undeliveredElementExceptionD0 = d0(q.f25393a);
            k34 k34Var = k34.f23233a;
            reentrantLock.unlock();
            super.T(z);
            if (undeliveredElementExceptionD0 != null) {
                throw undeliveredElementExceptionD0;
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected Object X() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            Object obj = this.e;
            sr3 sr3Var = q.f25393a;
            if (obj != sr3Var) {
                this.e = sr3Var;
                k34 k34Var = k34.f23233a;
                return obj;
            }
            Object objP = p();
            if (objP == null) {
                objP = q.d;
            }
            return objP;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected Object Y(je3<?> je3Var) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            Object obj = this.e;
            sr3 sr3Var = q.f25393a;
            if (obj == sr3Var) {
                Object objP = p();
                if (objP == null) {
                    objP = q.d;
                }
                return objP;
            }
            if (!je3Var.n()) {
                return ke3.d();
            }
            Object obj2 = this.e;
            this.e = sr3Var;
            k34 k34Var = k34.f23233a;
            return obj2;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.a
    protected String l() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            return "(value=" + this.e + ')';
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.a
    protected final boolean y() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.a
    protected final boolean z() {
        return false;
    }
}
