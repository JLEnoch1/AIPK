package defpackage;

import defpackage.tw3;
import java.lang.Comparable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class sw3<T extends tw3 & Comparable<? super T>> {
    private volatile /* synthetic */ int _size = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private T[] f26329a;

    private final T[] f() {
        T[] tArr = this.f26329a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new tw3[4];
            this.f26329a = tArr2;
            return tArr2;
        }
        if (c() < tArr.length) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, c() * 2);
        pn1.e(objArrCopyOf, "copyOf(this, newSize)");
        T[] tArr3 = (T[]) ((tw3[]) objArrCopyOf);
        this.f26329a = tArr3;
        return tArr3;
    }

    private final void j(int i) {
        this._size = i;
    }

    private final void k(int i) {
        while (true) {
            int i2 = (i * 2) + 1;
            if (i2 >= c()) {
                return;
            }
            T[] tArr = this.f26329a;
            pn1.c(tArr);
            int i3 = i2 + 1;
            if (i3 < c()) {
                T t = tArr[i3];
                pn1.c(t);
                T t2 = tArr[i2];
                pn1.c(t2);
                if (((Comparable) t).compareTo(t2) < 0) {
                    i2 = i3;
                }
            }
            T t3 = tArr[i];
            pn1.c(t3);
            T t4 = tArr[i2];
            pn1.c(t4);
            if (((Comparable) t3).compareTo(t4) <= 0) {
                return;
            }
            m(i, i2);
            i = i2;
        }
    }

    private final void l(int i) {
        while (i > 0) {
            T[] tArr = this.f26329a;
            pn1.c(tArr);
            int i2 = (i - 1) / 2;
            T t = tArr[i2];
            pn1.c(t);
            T t2 = tArr[i];
            pn1.c(t2);
            if (((Comparable) t).compareTo(t2) <= 0) {
                return;
            }
            m(i, i2);
            i = i2;
        }
    }

    private final void m(int i, int i2) {
        T[] tArr = this.f26329a;
        pn1.c(tArr);
        T t = tArr[i2];
        pn1.c(t);
        T t2 = tArr[i];
        pn1.c(t2);
        tArr[i] = t;
        tArr[i2] = t2;
        t.setIndex(i);
        t2.setIndex(i2);
    }

    public final void a(T t) {
        t.c(this);
        tw3[] tw3VarArrF = f();
        int iC = c();
        j(iC + 1);
        tw3VarArrF[iC] = t;
        t.setIndex(iC);
        l(iC);
    }

    public final T b() {
        T[] tArr = this.f26329a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    public final int c() {
        return this._size;
    }

    public final boolean d() {
        return c() == 0;
    }

    public final T e() {
        T t;
        synchronized (this) {
            t = (T) b();
        }
        return t;
    }

    public final boolean g(T t) {
        boolean z;
        synchronized (this) {
            if (t.a() == null) {
                z = false;
            } else {
                h(t.getIndex());
                z = true;
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final T h(int r6) {
        /*
            r5 = this;
            T extends tw3 & java.lang.Comparable<? super T>[] r0 = r5.f26329a
            defpackage.pn1.c(r0)
            int r1 = r5.c()
            r2 = -1
            int r1 = r1 + r2
            r5.j(r1)
            int r1 = r5.c()
            if (r6 >= r1) goto L3d
            int r1 = r5.c()
            r5.m(r6, r1)
            int r1 = r6 + (-1)
            int r1 = r1 / 2
            if (r6 <= 0) goto L3a
            r3 = r0[r6]
            defpackage.pn1.c(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r0[r1]
            defpackage.pn1.c(r4)
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L3a
            r5.m(r6, r1)
            r5.l(r1)
            goto L3d
        L3a:
            r5.k(r6)
        L3d:
            int r6 = r5.c()
            r6 = r0[r6]
            defpackage.pn1.c(r6)
            r1 = 0
            r6.c(r1)
            r6.setIndex(r2)
            int r2 = r5.c()
            r0[r2] = r1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sw3.h(int):tw3");
    }

    public final T i() {
        T t;
        synchronized (this) {
            t = c() > 0 ? (T) h(0) : null;
        }
        return t;
    }
}
