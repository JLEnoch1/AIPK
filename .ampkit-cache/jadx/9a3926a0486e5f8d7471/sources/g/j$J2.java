package g;

import java.util.Arrays;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes2.dex */
abstract class j$J2 extends AbstractC0293j$e implements Iterable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Object f10219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Object[] f10220f;

    j$J2() {
        this.f10219e = g(16);
    }

    j$J2(int i6) {
        super(i6);
        this.f10219e = g(1 << this.f10347a);
    }

    protected abstract Object[] A();

    protected final void B() {
        long jX;
        if (this.f10348b == x(this.f10219e)) {
            if (this.f10220f == null) {
                Object[] objArrA = A();
                this.f10220f = objArrA;
                this.f10350d = new long[8];
                objArrA[0] = this.f10219e;
            }
            int i6 = this.f10349c;
            int i7 = i6 + 1;
            Object[] objArr = this.f10220f;
            if (i7 >= objArr.length || objArr[i7] == null) {
                if (i6 == 0) {
                    jX = x(this.f10219e);
                } else {
                    jX = ((long) x(objArr[i6])) + this.f10350d[i6];
                }
                z(jX + 1);
            }
            this.f10348b = 0;
            int i8 = this.f10349c + 1;
            this.f10349c = i8;
            this.f10219e = this.f10220f[i8];
        }
    }

    @Override // g.AbstractC0293j$e
    public final void clear() {
        Object[] objArr = this.f10220f;
        if (objArr != null) {
            this.f10219e = objArr[0];
            this.f10220f = null;
            this.f10350d = null;
        }
        this.f10348b = 0;
        this.f10349c = 0;
    }

    public abstract Object g(int i6);

    public Object k() {
        long jCount = count();
        if (jCount >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        Object objG = g((int) jCount);
        u(0, objG);
        return objG;
    }

    public void l(Object obj) {
        for (int i6 = 0; i6 < this.f10349c; i6++) {
            Object obj2 = this.f10220f[i6];
            w(obj2, 0, x(obj2), obj);
        }
        w(this.f10219e, 0, this.f10348b, obj);
    }

    public abstract e.j$J spliterator();

    @Override // java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return e.j$I.a(spliterator());
    }

    public void u(int i6, Object obj) {
        long j6 = i6;
        long jCount = count() + j6;
        if (jCount > x(obj) || jCount < j6) {
            throw new IndexOutOfBoundsException("does not fit");
        }
        if (this.f10349c == 0) {
            System.arraycopy(this.f10219e, 0, obj, i6, this.f10348b);
            return;
        }
        for (int i7 = 0; i7 < this.f10349c; i7++) {
            Object obj2 = this.f10220f[i7];
            System.arraycopy(obj2, 0, obj, i6, x(obj2));
            i6 += x(this.f10220f[i7]);
        }
        int i8 = this.f10348b;
        if (i8 > 0) {
            System.arraycopy(this.f10219e, 0, obj, i6, i8);
        }
    }

    protected abstract void w(Object obj, int i6, int i7, Object obj2);

    protected abstract int x(Object obj);

    protected final int y(long j6) {
        if (this.f10349c == 0) {
            if (j6 < this.f10348b) {
                return 0;
            }
            throw new IndexOutOfBoundsException(Long.toString(j6));
        }
        if (j6 >= count()) {
            throw new IndexOutOfBoundsException(Long.toString(j6));
        }
        for (int i6 = 0; i6 <= this.f10349c; i6++) {
            if (j6 < this.f10350d[i6] + ((long) x(this.f10220f[i6]))) {
                return i6;
            }
        }
        throw new IndexOutOfBoundsException(Long.toString(j6));
    }

    protected final void z(long j6) {
        long jX;
        int i6 = this.f10349c;
        if (i6 == 0) {
            jX = x(this.f10219e);
        } else {
            jX = ((long) x(this.f10220f[i6])) + this.f10350d[i6];
        }
        if (j6 <= jX) {
            return;
        }
        if (this.f10220f == null) {
            Object[] objArrA = A();
            this.f10220f = objArrA;
            this.f10350d = new long[8];
            objArrA[0] = this.f10219e;
        }
        int i7 = this.f10349c;
        while (true) {
            i7++;
            if (j6 <= jX) {
                return;
            }
            Object[] objArr = this.f10220f;
            if (i7 >= objArr.length) {
                int length = objArr.length * 2;
                this.f10220f = Arrays.copyOf(objArr, length);
                this.f10350d = Arrays.copyOf(this.f10350d, length);
            }
            int iMin = this.f10347a;
            if (i7 != 0 && i7 != 1) {
                iMin = Math.min((iMin + i7) - 1, 30);
            }
            int i8 = 1 << iMin;
            this.f10220f[i7] = g(i8);
            long[] jArr = this.f10350d;
            int i9 = i7 - 1;
            jArr[i7] = jArr[i9] + ((long) x(this.f10220f[i9]));
            jX += (long) i8;
        }
    }
}
