package freemarker.ext.beans;

import defpackage.fj4;
import defpackage.ut3;
import freemarker.core._TemplateModelException;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.ClassUtil;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
abstract class l implements ut3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f21237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f21238b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f21239c = new HashSet();

    protected l(f fVar) {
        this.f21237a = fVar;
    }

    private freemarker.template.l e(String str) throws TemplateModelException, ClassNotFoundException {
        freemarker.template.l lVar = (freemarker.template.l) this.f21238b.get(str);
        if (lVar != null) {
            return lVar;
        }
        Object objV = this.f21237a.v();
        synchronized (objV) {
            freemarker.template.l lVar2 = (freemarker.template.l) this.f21238b.get(str);
            if (lVar2 != null) {
                return lVar2;
            }
            while (lVar2 == null && this.f21239c.contains(str)) {
                try {
                    objV.wait();
                    lVar2 = (freemarker.template.l) this.f21238b.get(str);
                } catch (InterruptedException e) {
                    throw new RuntimeException("Class inrospection data lookup aborded: " + e);
                }
            }
            if (lVar2 != null) {
                return lVar2;
            }
            this.f21239c.add(str);
            n nVarN = this.f21237a.n();
            int iN = nVarN.n();
            try {
                Class<?> clsD = ClassUtil.d(str);
                nVarN.k(clsD);
                freemarker.template.l lVarD = d(clsD);
                if (lVarD != null) {
                    synchronized (objV) {
                        if (nVarN == this.f21237a.n() && iN == nVarN.n()) {
                            this.f21238b.put(str, lVarD);
                        }
                    }
                }
                synchronized (objV) {
                    this.f21239c.remove(str);
                    objV.notifyAll();
                }
                return lVarD;
            } catch (Throwable th) {
                synchronized (objV) {
                    this.f21239c.remove(str);
                    objV.notifyAll();
                    throw th;
                }
            }
        }
    }

    void b() {
        synchronized (this.f21237a.v()) {
            this.f21238b.clear();
        }
    }

    protected abstract freemarker.template.l d(Class cls) throws TemplateModelException;

    protected f g() {
        return this.f21237a;
    }

    @Override // defpackage.ut3
    public freemarker.template.l get(String str) throws TemplateModelException {
        try {
            return e(str);
        } catch (Exception e) {
            if (e instanceof TemplateModelException) {
                throw ((TemplateModelException) e);
            }
            throw new _TemplateModelException(e, "Failed to get value for key ", new fj4(str), "; see cause exception.");
        }
    }

    @Override // defpackage.ut3
    public boolean isEmpty() {
        return false;
    }
}
