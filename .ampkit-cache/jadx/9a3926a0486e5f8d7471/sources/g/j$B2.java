package g;

import e.AbstractC0227j$a;
import f.InterfaceC0257j$e;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
final class j$B2 implements e.j$J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f10164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f10165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f10166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f10167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Object[] f10168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ j$K2 f10169f;

    j$B2(j$K2 j_k2, int i6, int i7, int i8, int i9) {
        this.f10169f = j_k2;
        this.f10164a = i6;
        this.f10165b = i7;
        this.f10166c = i8;
        this.f10167d = i9;
        Object[][] objArr = j_k2.f10223f;
        this.f10168e = objArr == null ? j_k2.f10222e : objArr[i6];
    }

    @Override // e.j$J
    public final void b(InterfaceC0257j$e interfaceC0257j$e) {
        j$K2 j_k2;
        interfaceC0257j$e.getClass();
        int i6 = this.f10164a;
        int i7 = this.f10167d;
        int i8 = this.f10165b;
        if (i6 < i8 || (i6 == i8 && this.f10166c < i7)) {
            int i9 = this.f10166c;
            while (true) {
                j_k2 = this.f10169f;
                if (i6 >= i8) {
                    break;
                }
                Object[] objArr = j_k2.f10223f[i6];
                while (i9 < objArr.length) {
                    interfaceC0257j$e.s(objArr[i9]);
                    i9++;
                }
                i6++;
                i9 = 0;
            }
            Object[] objArr2 = this.f10164a == i8 ? this.f10168e : j_k2.f10223f[i8];
            while (i9 < i7) {
                interfaceC0257j$e.s(objArr2[i9]);
                i9++;
            }
            this.f10164a = i8;
            this.f10166c = i7;
        }
    }

    @Override // e.j$J
    public final int characteristics() {
        return 16464;
    }

    @Override // e.j$J
    public final long estimateSize() {
        int i6 = this.f10164a;
        int i7 = this.f10167d;
        int i8 = this.f10165b;
        if (i6 == i8) {
            return ((long) i7) - ((long) this.f10166c);
        }
        long[] jArr = this.f10169f.f10350d;
        return ((jArr[i8] + ((long) i7)) - jArr[i6]) - ((long) this.f10166c);
    }

    @Override // e.j$J
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    @Override // e.j$J
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC0227j$a.h(this);
    }

    @Override // e.j$J
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return AbstractC0227j$a.i(this, i6);
    }

    @Override // e.j$J
    public final boolean r(InterfaceC0257j$e interfaceC0257j$e) {
        interfaceC0257j$e.getClass();
        int i6 = this.f10164a;
        int i7 = this.f10165b;
        if (i6 >= i7 && (i6 != i7 || this.f10166c >= this.f10167d)) {
            return false;
        }
        Object[] objArr = this.f10168e;
        int i8 = this.f10166c;
        this.f10166c = i8 + 1;
        interfaceC0257j$e.s(objArr[i8]);
        if (this.f10166c == this.f10168e.length) {
            this.f10166c = 0;
            int i9 = this.f10164a + 1;
            this.f10164a = i9;
            Object[][] objArr2 = this.f10169f.f10223f;
            if (objArr2 != null && i9 <= i7) {
                this.f10168e = objArr2[i9];
            }
        }
        return true;
    }

    @Override // e.j$J
    public final e.j$J trySplit() {
        int i6 = this.f10164a;
        int i7 = this.f10165b;
        if (i6 < i7) {
            int i8 = i7 - 1;
            int i9 = this.f10166c;
            j$K2 j_k2 = this.f10169f;
            j$B2 j_b2 = new j$B2(j_k2, i6, i8, i9, j_k2.f10223f[i8].length);
            this.f10164a = i7;
            this.f10166c = 0;
            this.f10168e = j_k2.f10223f[i7];
            return j_b2;
        }
        if (i6 != i7) {
            return null;
        }
        int i10 = this.f10166c;
        int i11 = (this.f10167d - i10) / 2;
        if (i11 == 0) {
            return null;
        }
        e.j$J j_jM = e.j$X.m(this.f10168e, i10, i10 + i11);
        this.f10166c += i11;
        return j_jM;
    }
}
