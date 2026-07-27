package defpackage;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.j;
import kotlinx.coroutines.channels.AbstractChannel;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;

/* JADX INFO: loaded from: classes5.dex */
public class ue<E> extends AbstractChannel<E> {
    private final int d;
    private final BufferOverflow e;
    private final ReentrantLock f;
    private Object[] g;
    private int h;
    private volatile /* synthetic */ int size;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26772a;

        static {
            int[] iArr = new int[BufferOverflow.values().length];
            iArr[BufferOverflow.SUSPEND.ordinal()] = 1;
            iArr[BufferOverflow.DROP_LATEST.ordinal()] = 2;
            iArr[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
            f26772a = iArr;
        }
    }

    public ue(int i, BufferOverflow bufferOverflow, e31<? super E, k34> e31Var) {
        super(e31Var);
        this.d = i;
        this.e = bufferOverflow;
        if (!(i >= 1)) {
            throw new IllegalArgumentException(("ArrayChannel capacity must be at least 1, but " + i + " was specified").toString());
        }
        this.f = new ReentrantLock();
        Object[] objArr = new Object[Math.min(i, 8)];
        j.m(objArr, q.f25393a, 0, 0, 6, null);
        this.g = objArr;
        this.size = 0;
    }

    private final void d0(int i, E e) {
        if (i < this.d) {
            e0(i);
            Object[] objArr = this.g;
            objArr[(this.h + i) % objArr.length] = e;
        } else {
            Object[] objArr2 = this.g;
            int i2 = this.h;
            objArr2[i2 % objArr2.length] = null;
            objArr2[(i + i2) % objArr2.length] = e;
            this.h = (i2 + 1) % objArr2.length;
        }
    }

    private final void e0(int i) {
        Object[] objArr = this.g;
        if (i >= objArr.length) {
            int iMin = Math.min(objArr.length * 2, this.d);
            Object[] objArr2 = new Object[iMin];
            for (int i2 = 0; i2 < i; i2++) {
                Object[] objArr3 = this.g;
                objArr2[i2] = objArr3[(this.h + i2) % objArr3.length];
            }
            j.l(objArr2, q.f25393a, i, iMin);
            this.g = objArr2;
            this.h = 0;
        }
    }

    private final sr3 f0(int i) {
        if (i < this.d) {
            this.size = i + 1;
            return null;
        }
        int i2 = a.f26772a[this.e.ordinal()];
        if (i2 == 1) {
            return q.f25395c;
        }
        if (i2 == 2) {
            return q.f25394b;
        }
        if (i2 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // kotlinx.coroutines.channels.a
    protected Object B(E e) {
        p43<E> p43VarF;
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            int i = this.size;
            cy<?> cyVarP = p();
            if (cyVarP != null) {
                return cyVarP;
            }
            sr3 sr3VarF0 = f0(i);
            if (sr3VarF0 != null) {
                return sr3VarF0;
            }
            if (i == 0) {
                do {
                    p43VarF = F();
                    if (p43VarF != null) {
                        if (p43VarF instanceof cy) {
                            this.size = i;
                            return p43VarF;
                        }
                        pn1.c(p43VarF);
                    }
                } while (p43VarF.t(e, null) == null);
                this.size = i;
                k34 k34Var = k34.f23233a;
                reentrantLock.unlock();
                p43VarF.i(e);
                return p43VarF.b();
            }
            d0(i, e);
            return q.f25394b;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected boolean N(o43<? super E> o43Var) {
        ReentrantLock reentrantLock = this.f;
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
        return this.size == 0;
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    public boolean R() {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            return super.R();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected void T(boolean z) {
        e31<E, k34> e31Var = this.f23528a;
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            int i = this.size;
            UndeliveredElementException undeliveredElementExceptionC = null;
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = this.g[this.h];
                if (e31Var != null && obj != q.f25393a) {
                    undeliveredElementExceptionC = OnUndeliveredElementKt.c(e31Var, obj, undeliveredElementExceptionC);
                }
                Object[] objArr = this.g;
                int i3 = this.h;
                objArr[i3] = q.f25393a;
                this.h = (i3 + 1) % objArr.length;
            }
            this.size = 0;
            k34 k34Var = k34.f23233a;
            reentrantLock.unlock();
            super.T(z);
            if (undeliveredElementExceptionC != null) {
                throw undeliveredElementExceptionC;
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected Object X() {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            int i = this.size;
            if (i == 0) {
                Object objP = p();
                if (objP == null) {
                    objP = q.d;
                }
                return objP;
            }
            Object[] objArr = this.g;
            int i2 = this.h;
            Object obj = objArr[i2];
            me3 me3Var = null;
            objArr[i2] = null;
            this.size = i - 1;
            Object objQ = q.d;
            boolean z = false;
            if (i == this.d) {
                me3 me3Var2 = null;
                while (true) {
                    me3 me3VarG = G();
                    if (me3VarG == null) {
                        me3Var = me3Var2;
                        break;
                    }
                    pn1.c(me3VarG);
                    if (me3VarG.S(null) != null) {
                        objQ = me3VarG.Q();
                        me3Var = me3VarG;
                        z = true;
                        break;
                    }
                    me3VarG.T();
                    me3Var2 = me3VarG;
                }
            }
            if (objQ != q.d && !(objQ instanceof cy)) {
                this.size = i;
                Object[] objArr2 = this.g;
                objArr2[(this.h + i) % objArr2.length] = objQ;
            }
            this.h = (this.h + 1) % this.g.length;
            k34 k34Var = k34.f23233a;
            if (z) {
                pn1.c(me3Var);
                me3Var.P();
            }
            return obj;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected Object Y(je3<?> je3Var) {
        boolean z;
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            int i = this.size;
            if (i == 0) {
                Object objP = p();
                if (objP == null) {
                    objP = q.d;
                }
                return objP;
            }
            Object[] objArr = this.g;
            int i2 = this.h;
            Object obj = objArr[i2];
            Object objO = null;
            objArr[i2] = null;
            this.size = i - 1;
            Object objQ = q.d;
            if (i == this.d) {
                while (true) {
                    AbstractChannel.g<E> gVarL = L();
                    Object objK = je3Var.k(gVarL);
                    if (objK != null) {
                        if (objK == q.d) {
                            break;
                        }
                        if (objK != vg.f27086b) {
                            if (objK == ke3.d()) {
                                this.size = i;
                                this.g[this.h] = obj;
                                return objK;
                            }
                            if (!(objK instanceof cy)) {
                                throw new IllegalStateException(("performAtomicTrySelect(describeTryOffer) returned " + objK).toString());
                            }
                            objQ = objK;
                            objO = objQ;
                        }
                    } else {
                        objO = gVarL.o();
                        pn1.c(objO);
                        objQ = ((me3) objO).Q();
                        break;
                    }
                }
                z = true;
            } else {
                z = false;
            }
            if (objQ != q.d && !(objQ instanceof cy)) {
                this.size = i;
                Object[] objArr2 = this.g;
                objArr2[(this.h + i) % objArr2.length] = objQ;
            } else if (!je3Var.n()) {
                this.size = i;
                this.g[this.h] = obj;
                return ke3.d();
            }
            this.h = (this.h + 1) % this.g.length;
            k34 k34Var = k34.f23233a;
            if (z) {
                pn1.c(objO);
                ((me3) objO).P();
            }
            return obj;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.a
    protected Object h(me3 me3Var) {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            return super.h(me3Var);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.a
    protected String l() {
        return "(buffer:capacity=" + this.d + ",size=" + this.size + ')';
    }

    @Override // kotlinx.coroutines.channels.a
    protected final boolean y() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.a
    protected final boolean z() {
        return this.size == this.d && this.e == BufferOverflow.SUSPEND;
    }
}
