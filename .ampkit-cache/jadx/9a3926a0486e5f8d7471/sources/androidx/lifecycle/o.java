package androidx.lifecycle;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f2004a = new HashMap();

    public final void a() {
        Iterator it = this.f2004a.values().iterator();
        while (it.hasNext()) {
            ((m) it.next()).a();
        }
        this.f2004a.clear();
    }

    final m b(String str) {
        return (m) this.f2004a.get(str);
    }

    final void c(String str, m mVar) {
        m mVar2 = (m) this.f2004a.put(str, mVar);
        if (mVar2 != null) {
            mVar2.c();
        }
    }
}
