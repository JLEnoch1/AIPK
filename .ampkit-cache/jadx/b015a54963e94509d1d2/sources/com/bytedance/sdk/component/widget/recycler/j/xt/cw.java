package com.bytedance.sdk.component.widget.recycler.j.xt;

/* JADX INFO: loaded from: classes2.dex */
public class cw<E> implements Cloneable {
    private static final Object j = new Object();
    private long[] cw;
    private Object[] r;
    private int up;
    private boolean xt;

    public cw() {
        this(10);
    }

    private void r() {
        int i = this.up;
        long[] jArr = this.cw;
        Object[] objArr = this.r;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != j) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.xt = false;
        this.up = i2;
    }

    public E cw(int i) {
        if (this.xt) {
            r();
        }
        return (E) this.r[i];
    }

    public void delete(long j2) {
        int iJ = xt.j(this.cw, this.up, j2);
        if (iJ >= 0) {
            Object[] objArr = this.r;
            Object obj = objArr[iJ];
            Object obj2 = j;
            if (obj != obj2) {
                objArr[iJ] = obj2;
                this.xt = true;
            }
        }
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public cw<E> clone() {
        try {
            cw<E> cwVar = (cw) super.clone();
            cwVar.cw = (long[]) this.cw.clone();
            cwVar.r = (Object[]) this.r.clone();
            return cwVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public String toString() {
        if (xt() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.up * 28);
        sb.append('{');
        for (int i = 0; i < this.up; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(xt(i));
            sb.append('=');
            E eCw = cw(i);
            if (eCw != this) {
                sb.append(eCw);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public void xt(long j2, E e) {
        int iJ = xt.j(this.cw, this.up, j2);
        if (iJ >= 0) {
            this.r[iJ] = e;
            return;
        }
        int i = ~iJ;
        int i2 = this.up;
        if (i < i2) {
            Object[] objArr = this.r;
            if (objArr[i] == j) {
                this.cw[i] = j2;
                objArr[i] = e;
                return;
            }
        }
        if (this.xt && i2 >= this.cw.length) {
            r();
            i = ~xt.j(this.cw, this.up, j2);
        }
        int i3 = this.up;
        if (i3 >= this.cw.length) {
            int iJ2 = xt.j(i3 + 1);
            long[] jArr = new long[iJ2];
            Object[] objArr2 = new Object[iJ2];
            long[] jArr2 = this.cw;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.r;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.cw = jArr;
            this.r = objArr2;
        }
        int i4 = this.up;
        if (i4 - i != 0) {
            long[] jArr3 = this.cw;
            int i5 = i + 1;
            System.arraycopy(jArr3, i, jArr3, i5, i4 - i);
            Object[] objArr4 = this.r;
            System.arraycopy(objArr4, i, objArr4, i5, this.up - i);
        }
        this.cw[i] = j2;
        this.r[i] = e;
        this.up++;
    }

    public cw(int i) {
        this.xt = false;
        if (i == 0) {
            this.cw = xt.xt;
            this.r = xt.cw;
        } else {
            int iJ = xt.j(i);
            this.cw = new long[iJ];
            this.r = new Object[iJ];
        }
        this.up = 0;
    }

    public void cw() {
        int i = this.up;
        Object[] objArr = this.r;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.up = 0;
        this.xt = false;
    }

    public E j(long j2) {
        return j(j2, null);
    }

    public E j(long j2, E e) {
        E e2;
        int iJ = xt.j(this.cw, this.up, j2);
        return (iJ < 0 || (e2 = (E) this.r[iJ]) == j) ? e : e2;
    }

    public void j(int i) {
        Object[] objArr = this.r;
        Object obj = objArr[i];
        Object obj2 = j;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.xt = true;
        }
    }

    public int xt() {
        if (this.xt) {
            r();
        }
        return this.up;
    }

    public long xt(int i) {
        if (this.xt) {
            r();
        }
        return this.cw[i];
    }
}
