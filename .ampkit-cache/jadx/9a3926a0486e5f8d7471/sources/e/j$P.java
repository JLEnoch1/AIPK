package e;

import f.InterfaceC0257j$e;
import f.InterfaceC0261j$i;
import java.util.Comparator;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes2.dex */
final class j$P implements j$B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double[] f9464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9467d;

    public j$P(double[] dArr, int i6, int i7, int i8) {
        this.f9464a = dArr;
        this.f9465b = i6;
        this.f9466c = i7;
        this.f9467d = i8 | 64 | Http2.INITIAL_MAX_FRAME_SIZE;
    }

    @Override // e.j$J
    public final /* synthetic */ void b(InterfaceC0257j$e interfaceC0257j$e) {
        AbstractC0227j$a.d(this, interfaceC0257j$e);
    }

    @Override // e.j$J
    public final int characteristics() {
        return this.f9467d;
    }

    @Override // e.j$J
    public final long estimateSize() {
        return this.f9466c - this.f9465b;
    }

    @Override // e.j$J
    public final Comparator getComparator() {
        if (AbstractC0227j$a.i(this, 4)) {
            return null;
        }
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
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final void l(InterfaceC0261j$i interfaceC0261j$i) {
        int i6;
        interfaceC0261j$i.getClass();
        double[] dArr = this.f9464a;
        int length = dArr.length;
        int i7 = this.f9466c;
        if (length < i7 || (i6 = this.f9465b) < 0) {
            return;
        }
        this.f9465b = i7;
        if (i6 < i7) {
            do {
                interfaceC0261j$i.d(dArr[i6]);
                i6++;
            } while (i6 < i7);
        }
    }

    @Override // e.j$H
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final boolean p(InterfaceC0261j$i interfaceC0261j$i) {
        interfaceC0261j$i.getClass();
        int i6 = this.f9465b;
        if (i6 < 0 || i6 >= this.f9466c) {
            return false;
        }
        this.f9465b = i6 + 1;
        interfaceC0261j$i.d(this.f9464a[i6]);
        return true;
    }

    @Override // e.j$J
    public final /* synthetic */ boolean r(InterfaceC0257j$e interfaceC0257j$e) {
        return AbstractC0227j$a.o(this, interfaceC0257j$e);
    }

    @Override // e.j$J
    public final j$B trySplit() {
        int i6 = this.f9465b;
        int i7 = (this.f9466c + i6) >>> 1;
        if (i6 >= i7) {
            return null;
        }
        this.f9465b = i7;
        return new j$P(this.f9464a, i6, i7, this.f9467d);
    }
}
