package e;

import f.InterfaceC0257j$e;
import java.util.Comparator;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes2.dex */
final class j$O implements j$J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f9460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9463d;

    public j$O(Object[] objArr, int i6, int i7, int i8) {
        this.f9460a = objArr;
        this.f9461b = i6;
        this.f9462c = i7;
        this.f9463d = i8 | 64 | Http2.INITIAL_MAX_FRAME_SIZE;
    }

    @Override // e.j$J
    public final void b(InterfaceC0257j$e interfaceC0257j$e) {
        int i6;
        interfaceC0257j$e.getClass();
        Object[] objArr = this.f9460a;
        int length = objArr.length;
        int i7 = this.f9462c;
        if (length < i7 || (i6 = this.f9461b) < 0) {
            return;
        }
        this.f9461b = i7;
        if (i6 < i7) {
            do {
                interfaceC0257j$e.s(objArr[i6]);
                i6++;
            } while (i6 < i7);
        }
    }

    @Override // e.j$J
    public final int characteristics() {
        return this.f9463d;
    }

    @Override // e.j$J
    public final long estimateSize() {
        return this.f9462c - this.f9461b;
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

    @Override // e.j$J
    public final boolean r(InterfaceC0257j$e interfaceC0257j$e) {
        interfaceC0257j$e.getClass();
        int i6 = this.f9461b;
        if (i6 < 0 || i6 >= this.f9462c) {
            return false;
        }
        this.f9461b = i6 + 1;
        interfaceC0257j$e.s(this.f9460a[i6]);
        return true;
    }

    @Override // e.j$J
    public final j$J trySplit() {
        int i6 = this.f9461b;
        int i7 = (this.f9462c + i6) >>> 1;
        if (i6 >= i7) {
            return null;
        }
        this.f9461b = i7;
        return new j$O(this.f9460a, i6, i7, this.f9463d);
    }
}
