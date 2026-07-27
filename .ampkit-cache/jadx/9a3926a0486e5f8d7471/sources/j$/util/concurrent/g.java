package j$.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
final class g extends l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final l[] f11287e;

    g(l[] lVarArr) {
        super(-1, null, null, null);
        this.f11287e = lVarArr;
    }

    @Override // j$.util.concurrent.l
    final l a(int i6, Object obj) {
        int length;
        l lVarM;
        Object obj2;
        l[] lVarArr = this.f11287e;
        loop0: while (obj != null && lVarArr != null && (length = lVarArr.length) != 0 && (lVarM = ConcurrentHashMap.m(lVarArr, (length - 1) & i6)) != null) {
            do {
                int i7 = lVarM.f11294a;
                if (i7 == i6 && ((obj2 = lVarM.f11295b) == obj || (obj2 != null && obj.equals(obj2)))) {
                    return lVarM;
                }
                if (i7 >= 0) {
                    lVarM = lVarM.f11297d;
                } else {
                    if (!(lVarM instanceof g)) {
                        return lVarM.a(i6, obj);
                    }
                    lVarArr = ((g) lVarM).f11287e;
                }
            } while (lVarM != null);
        }
        return null;
    }
}
