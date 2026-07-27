package g;

import f.C0256j$d;
import f.InterfaceC0257j$e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
class j$K2 extends AbstractC0293j$e implements InterfaceC0257j$e, Iterable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Object[] f10222e = new Object[1 << 4];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Object[][] f10223f;

    j$K2() {
    }

    public void b(InterfaceC0257j$e interfaceC0257j$e) {
        for (int i6 = 0; i6 < this.f10349c; i6++) {
            for (Object obj : this.f10223f[i6]) {
                interfaceC0257j$e.s(obj);
            }
        }
        for (int i7 = 0; i7 < this.f10348b; i7++) {
            interfaceC0257j$e.s(this.f10222e[i7]);
        }
    }

    @Override // g.AbstractC0293j$e
    public final void clear() {
        Object[][] objArr = this.f10223f;
        if (objArr != null) {
            this.f10222e = objArr[0];
            int i6 = 0;
            while (true) {
                Object[] objArr2 = this.f10222e;
                if (i6 >= objArr2.length) {
                    break;
                }
                objArr2[i6] = null;
                i6++;
            }
            this.f10223f = null;
            this.f10350d = null;
        } else {
            for (int i7 = 0; i7 < this.f10348b; i7++) {
                this.f10222e[i7] = null;
            }
        }
        this.f10348b = 0;
        this.f10349c = 0;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ void forEach(Consumer consumer) {
        b(C0256j$d.b(consumer));
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return e.j$X.i(spliterator());
    }

    @Override // f.InterfaceC0257j$e
    /* JADX INFO: renamed from: j */
    public void s(Object obj) {
        long length;
        int i6 = this.f10348b;
        Object[] objArr = this.f10222e;
        if (i6 == objArr.length) {
            if (this.f10223f == null) {
                Object[][] objArr2 = new Object[8][];
                this.f10223f = objArr2;
                this.f10350d = new long[8];
                objArr2[0] = objArr;
            }
            int i7 = this.f10349c;
            int i8 = i7 + 1;
            Object[][] objArr3 = this.f10223f;
            if (i8 >= objArr3.length || objArr3[i8] == null) {
                if (i7 == 0) {
                    length = objArr.length;
                } else {
                    length = ((long) objArr3[i7].length) + this.f10350d[i7];
                }
                w(length + 1);
            }
            this.f10348b = 0;
            int i9 = this.f10349c + 1;
            this.f10349c = i9;
            this.f10222e = this.f10223f[i9];
        }
        Object[] objArr4 = this.f10222e;
        int i10 = this.f10348b;
        this.f10348b = i10 + 1;
        objArr4[i10] = obj;
    }

    @Override // java.lang.Iterable
    public e.j$J spliterator() {
        return new j$B2(this, 0, this.f10349c, 0, this.f10348b);
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return e.j$I.a(spliterator());
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        b(new C0276j$a(8, arrayList));
        return "SpinedBuffer:" + arrayList.toString();
    }

    protected final void w(long j6) {
        long length;
        int i6 = this.f10349c;
        if (i6 == 0) {
            length = this.f10222e.length;
        } else {
            length = ((long) this.f10223f[i6].length) + this.f10350d[i6];
        }
        if (j6 <= length) {
            return;
        }
        if (this.f10223f == null) {
            Object[][] objArr = new Object[8][];
            this.f10223f = objArr;
            this.f10350d = new long[8];
            objArr[0] = this.f10222e;
        }
        while (true) {
            i6++;
            if (j6 <= length) {
                return;
            }
            Object[][] objArr2 = this.f10223f;
            if (i6 >= objArr2.length) {
                int length2 = objArr2.length * 2;
                this.f10223f = (Object[][]) Arrays.copyOf(objArr2, length2);
                this.f10350d = Arrays.copyOf(this.f10350d, length2);
            }
            int iMin = this.f10347a;
            if (i6 != 0 && i6 != 1) {
                iMin = Math.min((iMin + i6) - 1, 30);
            }
            int i7 = 1 << iMin;
            Object[][] objArr3 = this.f10223f;
            objArr3[i6] = new Object[i7];
            long[] jArr = this.f10350d;
            int i8 = i6 - 1;
            jArr[i6] = jArr[i8] + ((long) objArr3[i8].length);
            length += (long) i7;
        }
    }
}
