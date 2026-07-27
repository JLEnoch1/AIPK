package j$.util.concurrent;

import e.AbstractC0227j$a;
import e.j$J;
import f.InterfaceC0257j$e;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
final class j extends p implements j$J {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f11289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    long f11290j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(l[] lVarArr, int i6, int i7, int i8, long j6, int i9) {
        super(lVarArr, i6, i7, i8);
        this.f11289i = i9;
        this.f11290j = j6;
    }

    @Override // e.j$J
    public final void b(InterfaceC0257j$e interfaceC0257j$e) {
        switch (this.f11289i) {
            case 0:
                interfaceC0257j$e.getClass();
                while (true) {
                    l lVarA = a();
                    if (lVarA != null) {
                        interfaceC0257j$e.s(lVarA.f11295b);
                    }
                    break;
                }
                break;
            default:
                interfaceC0257j$e.getClass();
                while (true) {
                    l lVarA2 = a();
                    if (lVarA2 != null) {
                        interfaceC0257j$e.s(lVarA2.f11296c);
                    }
                    break;
                }
                break;
        }
    }

    @Override // e.j$J
    public final int characteristics() {
        switch (this.f11289i) {
            case 0:
                return 4353;
            default:
                return 4352;
        }
    }

    @Override // e.j$J
    public final long estimateSize() {
        switch (this.f11289i) {
        }
        return this.f11290j;
    }

    @Override // e.j$J
    public final Comparator getComparator() {
        switch (this.f11289i) {
            case 0:
                throw new IllegalStateException();
            default:
                throw new IllegalStateException();
        }
    }

    @Override // e.j$J
    public final /* synthetic */ long getExactSizeIfKnown() {
        switch (this.f11289i) {
        }
        return AbstractC0227j$a.h(this);
    }

    @Override // e.j$J
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        switch (this.f11289i) {
        }
        return AbstractC0227j$a.i(this, i6);
    }

    @Override // e.j$J
    public final boolean r(InterfaceC0257j$e interfaceC0257j$e) {
        switch (this.f11289i) {
            case 0:
                interfaceC0257j$e.getClass();
                l lVarA = a();
                if (lVarA != null) {
                    interfaceC0257j$e.s(lVarA.f11295b);
                    break;
                }
                break;
            default:
                interfaceC0257j$e.getClass();
                l lVarA2 = a();
                if (lVarA2 != null) {
                    interfaceC0257j$e.s(lVarA2.f11296c);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // e.j$J
    public final j$J trySplit() {
        switch (this.f11289i) {
            case 0:
                int i6 = this.f11307f;
                int i7 = this.f11308g;
                int i8 = (i6 + i7) >>> 1;
                if (i8 <= i6) {
                    return null;
                }
                l[] lVarArr = this.f11302a;
                int i9 = this.f11309h;
                this.f11308g = i8;
                long j6 = this.f11290j >>> 1;
                this.f11290j = j6;
                return new j(lVarArr, i9, i8, i7, j6, 0);
            default:
                int i10 = this.f11307f;
                int i11 = this.f11308g;
                int i12 = (i10 + i11) >>> 1;
                if (i12 <= i10) {
                    return null;
                }
                l[] lVarArr2 = this.f11302a;
                int i13 = this.f11309h;
                this.f11308g = i12;
                long j7 = this.f11290j >>> 1;
                this.f11290j = j7;
                return new j(lVarArr2, i13, i12, i11, j7, 1);
        }
    }
}
