package j$.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    l[] f11302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    l f11303b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    o f11304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    o f11305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f11306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f11307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f11308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int f11309h;

    p(l[] lVarArr, int i6, int i7, int i8) {
        this.f11302a = lVarArr;
        this.f11309h = i6;
        this.f11306e = i7;
        this.f11307f = i7;
        this.f11308g = i8;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x005f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final l a() {
        l[] lVarArr;
        int length;
        int i6;
        o oVar;
        l lVar = this.f11303b;
        if (lVar != null) {
            lVar = lVar.f11297d;
        }
        while (lVar == null) {
            if (this.f11307f >= this.f11308g || (lVarArr = this.f11302a) == null || (length = lVarArr.length) <= (i6 = this.f11306e) || i6 < 0) {
                this.f11303b = null;
                return null;
            }
            l lVarM = ConcurrentHashMap.m(lVarArr, i6);
            if (lVarM == null || lVarM.f11294a >= 0) {
                lVar = lVarM;
                if (this.f11304c == null) {
                    while (true) {
                        oVar = this.f11304c;
                        if (oVar == null) {
                            break;
                        }
                        int i7 = this.f11306e;
                        int i8 = oVar.f11298a;
                        int i9 = i7 + i8;
                        this.f11306e = i9;
                        if (i9 < length) {
                            break;
                        }
                        this.f11306e = oVar.f11299b;
                        this.f11302a = oVar.f11300c;
                        oVar.f11300c = null;
                        o oVar2 = oVar.f11301d;
                        oVar.f11301d = this.f11305d;
                        this.f11304c = oVar2;
                        this.f11305d = oVar;
                        length = i8;
                    }
                    if (oVar == null) {
                        int i10 = this.f11306e + this.f11309h;
                        this.f11306e = i10;
                        if (i10 >= length) {
                            int i11 = this.f11307f + 1;
                            this.f11307f = i11;
                            this.f11306e = i11;
                        }
                    }
                } else {
                    int i12 = i6 + this.f11309h;
                    this.f11306e = i12;
                    if (i12 >= length) {
                        int i13 = this.f11307f + 1;
                        this.f11307f = i13;
                        this.f11306e = i13;
                    }
                }
            } else if (lVarM instanceof g) {
                this.f11302a = ((g) lVarM).f11287e;
                o oVar3 = this.f11305d;
                if (oVar3 != null) {
                    this.f11305d = oVar3.f11301d;
                } else {
                    oVar3 = new o();
                }
                oVar3.f11300c = lVarArr;
                oVar3.f11298a = length;
                oVar3.f11299b = i6;
                oVar3.f11301d = this.f11304c;
                this.f11304c = oVar3;
                lVar = null;
            } else {
                lVar = lVarM instanceof q ? ((q) lVarM).f11313f : null;
                if (this.f11304c == null) {
                }
            }
        }
        this.f11303b = lVar;
        return lVar;
    }
}
