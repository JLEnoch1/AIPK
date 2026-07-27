package k;

import java.util.HashMap;
import java.util.Map;
import k.b;

/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HashMap f11457e = new HashMap();

    @Override // k.b
    protected b.c b(Object obj) {
        return (b.c) this.f11457e.get(obj);
    }

    public boolean contains(Object obj) {
        return this.f11457e.containsKey(obj);
    }

    @Override // k.b
    public Object f(Object obj) {
        Object objF = super.f(obj);
        this.f11457e.remove(obj);
        return objF;
    }

    public Map.Entry g(Object obj) {
        if (contains(obj)) {
            return ((b.c) this.f11457e.get(obj)).f11465d;
        }
        return null;
    }

    public Object h(Object obj, Object obj2) {
        b.c cVarB = b(obj);
        if (cVarB != null) {
            return cVarB.f11463b;
        }
        this.f11457e.put(obj, e(obj, obj2));
        return null;
    }
}
