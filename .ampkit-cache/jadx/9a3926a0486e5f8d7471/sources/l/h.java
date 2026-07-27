package l;

/* JADX INFO: loaded from: classes.dex */
public class h implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f11608e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f11609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f11610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f11611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11612d;

    public h() {
        this(10);
    }

    private void d() {
        int i6 = this.f11612d;
        int[] iArr = this.f11610b;
        Object[] objArr = this.f11611c;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            Object obj = objArr[i8];
            if (obj != f11608e) {
                if (i8 != i7) {
                    iArr[i7] = iArr[i8];
                    objArr[i7] = obj;
                    objArr[i8] = null;
                }
                i7++;
            }
        }
        this.f11609a = false;
        this.f11612d = i7;
    }

    public void a(int i6, Object obj) {
        int i7 = this.f11612d;
        if (i7 != 0 && i6 <= this.f11610b[i7 - 1]) {
            i(i6, obj);
            return;
        }
        if (this.f11609a && i7 >= this.f11610b.length) {
            d();
        }
        int i8 = this.f11612d;
        if (i8 >= this.f11610b.length) {
            int iE = c.e(i8 + 1);
            int[] iArr = new int[iE];
            Object[] objArr = new Object[iE];
            int[] iArr2 = this.f11610b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f11611c;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f11610b = iArr;
            this.f11611c = objArr;
        }
        this.f11610b[i8] = i6;
        this.f11611c[i8] = obj;
        this.f11612d = i8 + 1;
    }

    public void b() {
        int i6 = this.f11612d;
        Object[] objArr = this.f11611c;
        for (int i7 = 0; i7 < i6; i7++) {
            objArr[i7] = null;
        }
        this.f11612d = 0;
        this.f11609a = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public h clone() {
        try {
            h hVar = (h) super.clone();
            hVar.f11610b = (int[]) this.f11610b.clone();
            hVar.f11611c = (Object[]) this.f11611c.clone();
            return hVar;
        } catch (CloneNotSupportedException e6) {
            throw new AssertionError(e6);
        }
    }

    public Object e(int i6) {
        return f(i6, null);
    }

    public Object f(int i6, Object obj) {
        Object obj2;
        int iA = c.a(this.f11610b, this.f11612d, i6);
        return (iA < 0 || (obj2 = this.f11611c[iA]) == f11608e) ? obj : obj2;
    }

    public int g(Object obj) {
        if (this.f11609a) {
            d();
        }
        for (int i6 = 0; i6 < this.f11612d; i6++) {
            if (this.f11611c[i6] == obj) {
                return i6;
            }
        }
        return -1;
    }

    public int h(int i6) {
        if (this.f11609a) {
            d();
        }
        return this.f11610b[i6];
    }

    public void i(int i6, Object obj) {
        int iA = c.a(this.f11610b, this.f11612d, i6);
        if (iA >= 0) {
            this.f11611c[iA] = obj;
            return;
        }
        int i7 = ~iA;
        int i8 = this.f11612d;
        if (i7 < i8) {
            Object[] objArr = this.f11611c;
            if (objArr[i7] == f11608e) {
                this.f11610b[i7] = i6;
                objArr[i7] = obj;
                return;
            }
        }
        if (this.f11609a && i8 >= this.f11610b.length) {
            d();
            i7 = ~c.a(this.f11610b, this.f11612d, i6);
        }
        int i9 = this.f11612d;
        if (i9 >= this.f11610b.length) {
            int iE = c.e(i9 + 1);
            int[] iArr = new int[iE];
            Object[] objArr2 = new Object[iE];
            int[] iArr2 = this.f11610b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f11611c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f11610b = iArr;
            this.f11611c = objArr2;
        }
        int i10 = this.f11612d;
        if (i10 - i7 != 0) {
            int[] iArr3 = this.f11610b;
            int i11 = i7 + 1;
            System.arraycopy(iArr3, i7, iArr3, i11, i10 - i7);
            Object[] objArr4 = this.f11611c;
            System.arraycopy(objArr4, i7, objArr4, i11, this.f11612d - i7);
        }
        this.f11610b[i7] = i6;
        this.f11611c[i7] = obj;
        this.f11612d++;
    }

    public void j(int i6) {
        int iA = c.a(this.f11610b, this.f11612d, i6);
        if (iA >= 0) {
            Object[] objArr = this.f11611c;
            Object obj = objArr[iA];
            Object obj2 = f11608e;
            if (obj != obj2) {
                objArr[iA] = obj2;
                this.f11609a = true;
            }
        }
    }

    public int k() {
        if (this.f11609a) {
            d();
        }
        return this.f11612d;
    }

    public Object l(int i6) {
        if (this.f11609a) {
            d();
        }
        return this.f11611c[i6];
    }

    public String toString() {
        if (k() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f11612d * 28);
        sb.append('{');
        for (int i6 = 0; i6 < this.f11612d; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(h(i6));
            sb.append('=');
            Object objL = l(i6);
            if (objL != this) {
                sb.append(objL);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public h(int i6) {
        this.f11609a = false;
        if (i6 == 0) {
            this.f11610b = c.f11570a;
            this.f11611c = c.f11572c;
        } else {
            int iE = c.e(i6);
            this.f11610b = new int[iE];
            this.f11611c = new Object[iE];
        }
    }
}
