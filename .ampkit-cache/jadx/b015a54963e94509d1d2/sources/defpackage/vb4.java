package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class vb4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static vb4 f27046b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, String> f27047a = new HashMap();

    private vb4() {
    }

    static vb4 a() {
        vb4 vb4Var = f27046b;
        if (vb4Var != null) {
            return vb4Var;
        }
        synchronized (vb4.class) {
            if (f27046b == null) {
                f27046b = new vb4();
            }
        }
        return f27046b;
    }

    void b(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        this.f27047a.clear();
        Log.i("resources", map.toString());
        this.f27047a.putAll(map);
    }
}
