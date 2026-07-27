package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class b21 implements cj1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<cj1> f1992a;

    public b21(cj1... cj1VarArr) {
        ArrayList arrayList = new ArrayList(cj1VarArr.length);
        this.f1992a = arrayList;
        Collections.addAll(arrayList, cj1VarArr);
    }

    @Override // defpackage.cj1
    public synchronized void a(String str, int i, boolean z) {
        int size = this.f1992a.size();
        for (int i2 = 0; i2 < size; i2++) {
            cj1 cj1Var = this.f1992a.get(i2);
            if (cj1Var != null) {
                try {
                    cj1Var.a(str, i, z);
                } catch (Exception e) {
                    su0.h("ForwardingImageOriginListener", "InternalListener exception in onImageLoaded", e);
                }
            }
        }
    }

    public synchronized void b(cj1 cj1Var) {
        this.f1992a.add(cj1Var);
    }

    public synchronized void c(cj1 cj1Var) {
        this.f1992a.remove(cj1Var);
    }
}
