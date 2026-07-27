package com.facebook.imagepipeline.memory;

import android.annotation.SuppressLint;
import android.util.SparseArray;
import android.util.SparseIntArray;
import defpackage.ay2;
import defpackage.c72;
import defpackage.ei3;
import defpackage.kz2;
import defpackage.su0;
import defpackage.vx2;
import defpackage.zw3;
import defpackage.zx2;
import java.util.Set;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BasePool<V> implements vx2<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f9071a = getClass();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final c72 f9072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final zx2 f9073c;
    final SparseArray<com.facebook.imagepipeline.memory.a<V>> d;
    final Set<V> e;
    private boolean f;

    @GuardedBy
    final a g;

    @GuardedBy
    final a h;
    private final ay2 i;

    public static class InvalidSizeException extends RuntimeException {
        public InvalidSizeException(Object obj) {
            super("Invalid size: " + obj.toString());
        }
    }

    public static class InvalidValueException extends RuntimeException {
        public InvalidValueException(Object obj) {
            super("Invalid value: " + obj.toString());
        }
    }

    public static class PoolSizeViolationException extends RuntimeException {
        public PoolSizeViolationException(int i, int i2, int i3, int i4) {
            super("Pool hard cap violation? Hard cap = " + i + " Used size = " + i2 + " Free size = " + i3 + " Request size = " + i4);
        }
    }

    public static class SizeTooLargeException extends InvalidSizeException {
        public SizeTooLargeException(Object obj) {
            super(obj);
        }
    }

    @NotThreadSafe
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f9075b;

        a() {
        }

        public void a(int i) {
            int i2;
            int i3 = this.f9075b;
            if (i3 < i || (i2 = this.f9074a) <= 0) {
                su0.y("com.facebook.imagepipeline.memory.BasePool.Counter", "Unexpected decrement of %d. Current numBytes = %d, count = %d", Integer.valueOf(i), Integer.valueOf(this.f9075b), Integer.valueOf(this.f9074a));
            } else {
                this.f9074a = i2 - 1;
                this.f9075b = i3 - i;
            }
        }

        public void b(int i) {
            this.f9074a++;
            this.f9075b += i;
        }
    }

    public BasePool(c72 c72Var, zx2 zx2Var, ay2 ay2Var) {
        this.f9072b = (c72) kz2.g(c72Var);
        zx2 zx2Var2 = (zx2) kz2.g(zx2Var);
        this.f9073c = zx2Var2;
        this.i = (ay2) kz2.g(ay2Var);
        this.d = new SparseArray<>();
        if (zx2Var2.f) {
            l();
        } else {
            p(new SparseIntArray(0));
        }
        this.e = ei3.b();
        this.h = new a();
        this.g = new a();
    }

    private synchronized void c() {
        kz2.i(!n() || this.h.f9075b == 0);
    }

    private void d(SparseIntArray sparseIntArray) {
        this.d.clear();
        for (int i = 0; i < sparseIntArray.size(); i++) {
            int iKeyAt = sparseIntArray.keyAt(i);
            this.d.put(iKeyAt, new com.facebook.imagepipeline.memory.a<>(j(iKeyAt), sparseIntArray.valueAt(i), 0, this.f9073c.f));
        }
    }

    private synchronized com.facebook.imagepipeline.memory.a<V> g(int i) {
        return this.d.get(i);
    }

    private synchronized void l() {
        SparseIntArray sparseIntArray = this.f9073c.f28809c;
        if (sparseIntArray != null) {
            d(sparseIntArray);
            this.f = false;
        } else {
            this.f = true;
        }
    }

    private synchronized void p(SparseIntArray sparseIntArray) {
        kz2.g(sparseIntArray);
        this.d.clear();
        SparseIntArray sparseIntArray2 = this.f9073c.f28809c;
        if (sparseIntArray2 != null) {
            for (int i = 0; i < sparseIntArray2.size(); i++) {
                int iKeyAt = sparseIntArray2.keyAt(i);
                this.d.put(iKeyAt, new com.facebook.imagepipeline.memory.a<>(j(iKeyAt), sparseIntArray2.valueAt(i), sparseIntArray.get(iKeyAt, 0), this.f9073c.f));
            }
            this.f = false;
        } else {
            this.f = true;
        }
    }

    @SuppressLint({"InvalidAccessToGuardedField"})
    private void q() {
        if (su0.l(2)) {
            su0.q(this.f9071a, "Used = (%d, %d); Free = (%d, %d)", Integer.valueOf(this.g.f9074a), Integer.valueOf(this.g.f9075b), Integer.valueOf(this.h.f9074a), Integer.valueOf(this.h.f9075b));
        }
    }

    protected abstract V a(int i);

    synchronized boolean b(int i) {
        zx2 zx2Var = this.f9073c;
        int i2 = zx2Var.f28807a;
        int i3 = this.g.f9075b;
        if (i > i2 - i3) {
            this.i.g();
            return false;
        }
        int i4 = zx2Var.f28808b;
        if (i > i4 - (i3 + this.h.f9075b)) {
            s(i4 - i);
        }
        if (i <= i2 - (this.g.f9075b + this.h.f9075b)) {
            return true;
        }
        this.i.g();
        return false;
    }

    protected abstract void e(V v);

    synchronized com.facebook.imagepipeline.memory.a<V> f(int i) {
        com.facebook.imagepipeline.memory.a<V> aVar = this.d.get(i);
        if (aVar == null && this.f) {
            if (su0.l(2)) {
                su0.n(this.f9071a, "creating new bucket %s", Integer.valueOf(i));
            }
            com.facebook.imagepipeline.memory.a<V> aVarR = r(i);
            this.d.put(i, aVarR);
            return aVarR;
        }
        return aVar;
    }

    @Override // defpackage.vx2
    public V get(int i) throws Throwable {
        V vA;
        V vK;
        c();
        int iH = h(i);
        synchronized (this) {
            com.facebook.imagepipeline.memory.a<V> aVarF = f(iH);
            if (aVarF != null && (vK = k(aVarF)) != null) {
                kz2.i(this.e.add(vK));
                int i2 = i(vK);
                int iJ = j(i2);
                this.g.b(iJ);
                this.h.a(iJ);
                this.i.e(iJ);
                q();
                if (su0.l(2)) {
                    su0.o(this.f9071a, "get (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(vK)), Integer.valueOf(i2));
                }
                return vK;
            }
            int iJ2 = j(iH);
            if (!b(iJ2)) {
                throw new PoolSizeViolationException(this.f9073c.f28807a, this.g.f9075b, this.h.f9075b, iJ2);
            }
            this.g.b(iJ2);
            if (aVarF != null) {
                aVarF.e();
            }
            try {
                vA = a(iH);
            } catch (Throwable th) {
                synchronized (this) {
                    this.g.a(iJ2);
                    com.facebook.imagepipeline.memory.a<V> aVarF2 = f(iH);
                    if (aVarF2 != null) {
                        aVarF2.b();
                    }
                    zw3.c(th);
                    vA = null;
                }
            }
            synchronized (this) {
                kz2.i(this.e.add(vA));
                t();
                this.i.d(iJ2);
                q();
                if (su0.l(2)) {
                    su0.o(this.f9071a, "get (alloc) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(vA)), Integer.valueOf(iH));
                }
            }
            return vA;
        }
    }

    protected abstract int h(int i);

    protected abstract int i(V v);

    protected abstract int j(int i);

    @Nullable
    protected synchronized V k(com.facebook.imagepipeline.memory.a<V> aVar) {
        return aVar.c();
    }

    protected void m() {
        this.f9072b.a(this);
        this.i.f(this);
    }

    synchronized boolean n() {
        boolean z;
        z = this.g.f9075b + this.h.f9075b > this.f9073c.f28808b;
        if (z) {
            this.i.a();
        }
        return z;
    }

    protected boolean o(V v) {
        kz2.g(v);
        return true;
    }

    com.facebook.imagepipeline.memory.a<V> r(int i) {
        return new com.facebook.imagepipeline.memory.a<>(j(i), Integer.MAX_VALUE, 0, this.f9073c.f);
    }

    @Override // defpackage.vx2, defpackage.p73
    public void release(V v) {
        kz2.g(v);
        int i = i(v);
        int iJ = j(i);
        synchronized (this) {
            com.facebook.imagepipeline.memory.a<V> aVarG = g(i);
            if (!this.e.remove(v)) {
                su0.f(this.f9071a, "release (free, value unrecognized) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(v)), Integer.valueOf(i));
                e(v);
                this.i.b(iJ);
            } else if (aVarG == null || aVarG.f() || n() || !o(v)) {
                if (aVarG != null) {
                    aVarG.b();
                }
                if (su0.l(2)) {
                    su0.o(this.f9071a, "release (free) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(v)), Integer.valueOf(i));
                }
                e(v);
                this.g.a(iJ);
                this.i.b(iJ);
            } else {
                aVarG.h(v);
                this.h.b(iJ);
                this.g.a(iJ);
                this.i.c(iJ);
                if (su0.l(2)) {
                    su0.o(this.f9071a, "release (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(v)), Integer.valueOf(i));
                }
            }
            q();
        }
    }

    synchronized void s(int i) {
        int i2 = this.g.f9075b;
        int i3 = this.h.f9075b;
        int iMin = Math.min((i2 + i3) - i, i3);
        if (iMin <= 0) {
            return;
        }
        if (su0.l(2)) {
            su0.p(this.f9071a, "trimToSize: TargetSize = %d; Initial Size = %d; Bytes to free = %d", Integer.valueOf(i), Integer.valueOf(this.g.f9075b + this.h.f9075b), Integer.valueOf(iMin));
        }
        q();
        for (int i4 = 0; i4 < this.d.size() && iMin > 0; i4++) {
            com.facebook.imagepipeline.memory.a<V> aVarValueAt = this.d.valueAt(i4);
            while (iMin > 0) {
                V vG = aVarValueAt.g();
                if (vG == null) {
                    break;
                }
                e(vG);
                int i5 = aVarValueAt.f9082a;
                iMin -= i5;
                this.h.a(i5);
            }
        }
        q();
        if (su0.l(2)) {
            su0.o(this.f9071a, "trimToSize: TargetSize = %d; Final Size = %d", Integer.valueOf(i), Integer.valueOf(this.g.f9075b + this.h.f9075b));
        }
    }

    synchronized void t() {
        if (n()) {
            s(this.f9073c.f28808b);
        }
    }
}
