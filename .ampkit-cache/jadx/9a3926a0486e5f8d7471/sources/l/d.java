package l;

/* JADX INFO: loaded from: classes.dex */
public class d implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f11573e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f11574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f11575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f11576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11577d;

    public d() {
        this(10);
    }

    private void d() {
        int i6 = this.f11577d;
        long[] jArr = this.f11575b;
        Object[] objArr = this.f11576c;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            Object obj = objArr[i8];
            if (obj != f11573e) {
                if (i8 != i7) {
                    jArr[i7] = jArr[i8];
                    objArr[i7] = obj;
                    objArr[i8] = null;
                }
                i7++;
            }
        }
        this.f11574a = false;
        this.f11577d = i7;
    }

    public void a(long j6, Object obj) {
        int i6 = this.f11577d;
        if (i6 != 0 && j6 <= this.f11575b[i6 - 1]) {
            i(j6, obj);
            return;
        }
        if (this.f11574a && i6 >= this.f11575b.length) {
            d();
        }
        int i7 = this.f11577d;
        if (i7 >= this.f11575b.length) {
            int iF = c.f(i7 + 1);
            long[] jArr = new long[iF];
            Object[] objArr = new Object[iF];
            long[] jArr2 = this.f11575b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f11576c;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f11575b = jArr;
            this.f11576c = objArr;
        }
        this.f11575b[i7] = j6;
        this.f11576c[i7] = obj;
        this.f11577d = i7 + 1;
    }

    public void b() {
        int i6 = this.f11577d;
        Object[] objArr = this.f11576c;
        for (int i7 = 0; i7 < i6; i7++) {
            objArr[i7] = null;
        }
        this.f11577d = 0;
        this.f11574a = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public d clone() {
        try {
            d dVar = (d) super.clone();
            dVar.f11575b = (long[]) this.f11575b.clone();
            dVar.f11576c = (Object[]) this.f11576c.clone();
            return dVar;
        } catch (CloneNotSupportedException e6) {
            throw new AssertionError(e6);
        }
    }

    public Object e(long j6) {
        return f(j6, null);
    }

    public Object f(long j6, Object obj) {
        Object obj2;
        int iB = c.b(this.f11575b, this.f11577d, j6);
        return (iB < 0 || (obj2 = this.f11576c[iB]) == f11573e) ? obj : obj2;
    }

    public int g(long j6) {
        if (this.f11574a) {
            d();
        }
        return c.b(this.f11575b, this.f11577d, j6);
    }

    public long h(int i6) {
        if (this.f11574a) {
            d();
        }
        return this.f11575b[i6];
    }

    public void i(long j6, Object obj) {
        int iB = c.b(this.f11575b, this.f11577d, j6);
        if (iB >= 0) {
            this.f11576c[iB] = obj;
            return;
        }
        int i6 = ~iB;
        int i7 = this.f11577d;
        if (i6 < i7) {
            Object[] objArr = this.f11576c;
            if (objArr[i6] == f11573e) {
                this.f11575b[i6] = j6;
                objArr[i6] = obj;
                return;
            }
        }
        if (this.f11574a && i7 >= this.f11575b.length) {
            d();
            i6 = ~c.b(this.f11575b, this.f11577d, j6);
        }
        int i8 = this.f11577d;
        if (i8 >= this.f11575b.length) {
            int iF = c.f(i8 + 1);
            long[] jArr = new long[iF];
            Object[] objArr2 = new Object[iF];
            long[] jArr2 = this.f11575b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f11576c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f11575b = jArr;
            this.f11576c = objArr2;
        }
        int i9 = this.f11577d;
        if (i9 - i6 != 0) {
            long[] jArr3 = this.f11575b;
            int i10 = i6 + 1;
            System.arraycopy(jArr3, i6, jArr3, i10, i9 - i6);
            Object[] objArr4 = this.f11576c;
            System.arraycopy(objArr4, i6, objArr4, i10, this.f11577d - i6);
        }
        this.f11575b[i6] = j6;
        this.f11576c[i6] = obj;
        this.f11577d++;
    }

    public void j(long j6) {
        int iB = c.b(this.f11575b, this.f11577d, j6);
        if (iB >= 0) {
            Object[] objArr = this.f11576c;
            Object obj = objArr[iB];
            Object obj2 = f11573e;
            if (obj != obj2) {
                objArr[iB] = obj2;
                this.f11574a = true;
            }
        }
    }

    public void k(int i6) {
        Object[] objArr = this.f11576c;
        Object obj = objArr[i6];
        Object obj2 = f11573e;
        if (obj != obj2) {
            objArr[i6] = obj2;
            this.f11574a = true;
        }
    }

    public int l() {
        if (this.f11574a) {
            d();
        }
        return this.f11577d;
    }

    public Object m(int i6) {
        if (this.f11574a) {
            d();
        }
        return this.f11576c[i6];
    }

    public String toString() {
        if (l() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f11577d * 28);
        sb.append('{');
        for (int i6 = 0; i6 < this.f11577d; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(h(i6));
            sb.append('=');
            Object objM = m(i6);
            if (objM != this) {
                sb.append(objM);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public d(int i6) {
        this.f11574a = false;
        if (i6 == 0) {
            this.f11575b = c.f11571b;
            this.f11576c = c.f11572c;
        } else {
            int iF = c.f(i6);
            this.f11575b = new long[iF];
            this.f11576c = new Object[iF];
        }
    }
}
