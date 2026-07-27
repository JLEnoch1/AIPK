package freemarker.ext.beans;

import freemarker.template.Version;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class o implements Cloneable {
    private static final Map f = new HashMap();
    private static final ReferenceQueue g = new ReferenceQueue();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f21252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21253b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f21254c;
    private boolean d;
    private b0 e;

    o(Version version) {
        this.f21252a = f.y(version);
        this.d = version.intValue() >= freemarker.template.n.i;
    }

    private static void h() {
        while (true) {
            Reference referencePoll = g.poll();
            if (referencePoll == null) {
                return;
            }
            Map map = f;
            synchronized (map) {
                Iterator it = map.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (it.next() == referencePoll) {
                        it.remove();
                        break;
                    }
                }
            }
        }
    }

    n a() {
        n nVar;
        if (this.e != null) {
            return new n(this, new Object(), true, false);
        }
        Map map = f;
        synchronized (map) {
            Reference reference = (Reference) map.get(this);
            nVar = reference != null ? (n) reference.get() : null;
            if (nVar == null) {
                o oVar = (o) clone();
                n nVar2 = new n(oVar, new Object(), true, true);
                map.put(oVar, new WeakReference(nVar2, g));
                nVar = nVar2;
            }
        }
        h();
        return nVar;
    }

    public boolean b() {
        return this.f21254c;
    }

    public int c() {
        return this.f21253b;
    }

    protected Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Failed to clone ClassIntrospectorBuilder", e);
        }
    }

    public b0 d() {
        return this.e;
    }

    public c0 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        return this.f21252a == oVar.f21252a && this.f21254c == oVar.f21254c && this.d == oVar.d && this.f21253b == oVar.f21253b && this.e == oVar.e;
    }

    public boolean f() {
        return this.d;
    }

    public boolean g() {
        return this.f21252a;
    }

    public int hashCode() {
        return (((((((((((this.f21252a ? 1231 : 1237) + 31) * 31) + (this.f21254c ? 1231 : 1237)) * 31) + (this.d ? 1231 : 1237)) * 31) + this.f21253b) * 31) + System.identityHashCode(this.e)) * 31) + System.identityHashCode(null);
    }

    public void i(b0 b0Var) {
        this.e = b0Var;
    }
}
