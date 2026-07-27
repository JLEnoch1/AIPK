package g;

import e.AbstractC0227j$a;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
abstract class j$I2 implements e.j$H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f10209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f10210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f10211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f10212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Object f10213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ j$J2 f10214f;

    j$I2(j$J2 j_j2, int i6, int i7, int i8, int i9) {
        this.f10214f = j_j2;
        this.f10209a = i6;
        this.f10210b = i7;
        this.f10211c = i8;
        this.f10212d = i9;
        Object[] objArr = j_j2.f10220f;
        this.f10213e = objArr == null ? j_j2.f10219e : objArr[i6];
    }

    abstract void a(int i6, Object obj, Object obj2);

    @Override // e.j$J
    public final int characteristics() {
        return 16464;
    }

    abstract e.j$H d(Object obj, int i6, int i7);

    abstract e.j$H e(int i6, int i7, int i8, int i9);

    @Override // e.j$J
    public final long estimateSize() {
        int i6 = this.f10209a;
        int i7 = this.f10212d;
        int i8 = this.f10210b;
        if (i6 == i8) {
            return ((long) i7) - ((long) this.f10211c);
        }
        long[] jArr = this.f10214f.f10350d;
        return ((jArr[i8] + ((long) i7)) - jArr[i6]) - ((long) this.f10211c);
    }

    @Override // e.j$H
    /* JADX INFO: renamed from: forEachRemaining, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void l(Object obj) {
        j$J2 j_j2;
        obj.getClass();
        int i6 = this.f10209a;
        int i7 = this.f10212d;
        int i8 = this.f10210b;
        if (i6 < i8 || (i6 == i8 && this.f10211c < i7)) {
            int i9 = this.f10211c;
            while (true) {
                j_j2 = this.f10214f;
                if (i6 >= i8) {
                    break;
                }
                Object obj2 = j_j2.f10220f[i6];
                j_j2.w(obj2, i9, j_j2.x(obj2), obj);
                i6++;
                i9 = 0;
            }
            j_j2.w(this.f10209a == i8 ? this.f10213e : j_j2.f10220f[i8], i9, i7, obj);
            this.f10209a = i8;
            this.f10211c = i7;
        }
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

    @Override // e.j$H
    /* JADX INFO: renamed from: tryAdvance, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final boolean p(Object obj) {
        obj.getClass();
        int i6 = this.f10209a;
        int i7 = this.f10210b;
        if (i6 >= i7 && (i6 != i7 || this.f10211c >= this.f10212d)) {
            return false;
        }
        Object obj2 = this.f10213e;
        int i8 = this.f10211c;
        this.f10211c = i8 + 1;
        a(i8, obj2, obj);
        int i9 = this.f10211c;
        Object obj3 = this.f10213e;
        j$J2 j_j2 = this.f10214f;
        if (i9 == j_j2.x(obj3)) {
            this.f10211c = 0;
            int i10 = this.f10209a + 1;
            this.f10209a = i10;
            Object[] objArr = j_j2.f10220f;
            if (objArr != null && i10 <= i7) {
                this.f10213e = objArr[i10];
            }
        }
        return true;
    }

    @Override // e.j$H, e.j$J
    public /* bridge */ /* synthetic */ e.j$B trySplit() {
        return (e.j$B) trySplit();
    }

    @Override // e.j$H, e.j$J
    public /* bridge */ /* synthetic */ e.j$D trySplit() {
        return (e.j$D) trySplit();
    }

    @Override // e.j$H, e.j$J
    public /* bridge */ /* synthetic */ e.j$F trySplit() {
        return (e.j$F) trySplit();
    }

    @Override // e.j$J
    public final e.j$H trySplit() {
        int i6 = this.f10209a;
        int i7 = this.f10210b;
        if (i6 < i7) {
            int i8 = this.f10211c;
            j$J2 j_j2 = this.f10214f;
            e.j$H j_hE = e(i6, i7 - 1, i8, j_j2.x(j_j2.f10220f[i7 - 1]));
            this.f10209a = i7;
            this.f10211c = 0;
            this.f10213e = j_j2.f10220f[i7];
            return j_hE;
        }
        if (i6 != i7) {
            return null;
        }
        int i9 = this.f10211c;
        int i10 = (this.f10212d - i9) / 2;
        if (i10 == 0) {
            return null;
        }
        e.j$H j_hD = d(this.f10213e, i9, i10);
        this.f10211c += i10;
        return j_hD;
    }
}
