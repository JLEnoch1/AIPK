package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
abstract class r implements w00 {
    r() {
    }

    @Override // defpackage.w00
    public <T> Set<T> b(Class<T> cls) {
        return a(cls).get();
    }

    @Override // defpackage.w00
    public <T> T get(Class<T> cls) {
        g23<T> g23VarC = c(cls);
        if (g23VarC == null) {
            return null;
        }
        return g23VarC.get();
    }
}
