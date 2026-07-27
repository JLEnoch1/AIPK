package j$.util.concurrent;

/* JADX INFO: loaded from: classes2.dex */
final class r extends l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    r f11315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    r f11316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    r f11317g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    r f11318h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f11319i;

    r(int i6, Object obj, Object obj2, r rVar, r rVar2) {
        super(i6, obj, obj2, rVar);
        this.f11315e = rVar2;
    }

    @Override // j$.util.concurrent.l
    final l a(int i6, Object obj) {
        return b(i6, obj, null);
    }

    final r b(int i6, Object obj, Class cls) {
        int iD;
        if (obj == null) {
            return null;
        }
        r rVar = this;
        do {
            r rVar2 = rVar.f11316f;
            r rVar3 = rVar.f11317g;
            int i7 = rVar.f11294a;
            if (i7 <= i6) {
                if (i7 >= i6) {
                    Object obj2 = rVar.f11295b;
                    if (obj2 == obj || (obj2 != null && obj.equals(obj2))) {
                        return rVar;
                    }
                    if (rVar2 != null) {
                        if (rVar3 != null) {
                            if ((cls == null && (cls = ConcurrentHashMap.c(obj)) == null) || (iD = ConcurrentHashMap.d(cls, obj, obj2)) == 0) {
                                r rVarB = rVar3.b(i6, obj, cls);
                                if (rVarB != null) {
                                    return rVarB;
                                }
                            } else if (iD >= 0) {
                                rVar2 = rVar3;
                            }
                        }
                        rVar = rVar2;
                    }
                }
                rVar = rVar3;
            } else {
                rVar = rVar2;
            }
        } while (rVar != null);
        return null;
    }
}
