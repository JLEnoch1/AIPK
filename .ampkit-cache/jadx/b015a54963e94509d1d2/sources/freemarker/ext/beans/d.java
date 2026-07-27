package freemarker.ext.beans;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import defpackage.bj4;
import defpackage.du3;
import defpackage.e5;
import defpackage.fj4;
import defpackage.gu3;
import defpackage.iq3;
import defpackage.jt3;
import defpackage.nb2;
import defpackage.nu3;
import defpackage.rg4;
import defpackage.rz1;
import defpackage.vt3;
import freemarker.core.CollectionAndSequence;
import freemarker.core._TemplateModelException;
import freemarker.template.SimpleScalar;
import freemarker.template.SimpleSequence;
import freemarker.template.TemplateModelException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class d implements vt3, e5, rg4, gu3 {
    private static final rz1 d = rz1.j("freemarker.beans");
    static final freemarker.template.l e = new SimpleScalar(GrsBaseInfo.CountryCodeSource.UNKNOWN);
    static final nb2 f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Object f21211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final f f21212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap<Object, freemarker.template.l> f21213c;

    static class a implements nb2 {
        a() {
        }

        @Override // defpackage.nb2
        public freemarker.template.l a(Object obj, freemarker.template.h hVar) {
            return new d(obj, (f) hVar);
        }
    }

    public d(Object obj, f fVar) {
        this(obj, fVar, true);
    }

    private freemarker.template.l e(Object obj, Map<Object, Object> map) throws IllegalAccessException, TemplateModelException, InvocationTargetException {
        freemarker.template.l h0Var;
        freemarker.template.l lVarW;
        synchronized (this) {
            HashMap<Object, freemarker.template.l> map2 = this.f21213c;
            h0Var = map2 != null ? map2.get(obj) : null;
        }
        if (h0Var != null) {
            return h0Var;
        }
        freemarker.template.l lVarB = e;
        if (obj instanceof u) {
            u uVar = (u) obj;
            Method methodA = uVar.a();
            if (methodA == null) {
                lVarW = this.f21212b.w(this.f21211a, uVar.b(), null);
            } else if (this.f21212b.u() || uVar.b() == null) {
                h0Var = new r0(this.f21211a, methodA, n.l(map, methodA), this.f21212b);
                lVarB = h0Var;
            } else {
                lVarW = this.f21212b.w(this.f21211a, uVar.b(), null);
            }
            lVarB = lVarW;
        } else if (obj instanceof Field) {
            lVarB = this.f21212b.b(((Field) obj).get(this.f21211a));
        } else {
            if (obj instanceof Method) {
                Method method = (Method) obj;
                h0Var = new r0(this.f21211a, method, n.l(map, method), this.f21212b);
            } else if (obj instanceof g0) {
                h0Var = new h0(this.f21211a, (g0) obj, this.f21212b);
            }
            lVarB = h0Var;
        }
        if (h0Var != null) {
            synchronized (this) {
                if (this.f21213c == null) {
                    this.f21213c = new HashMap<>();
                }
                this.f21213c.put(obj, h0Var);
            }
        }
        return lVarB;
    }

    private void h(String str, Map<?, ?> map) {
        d.c("Key " + iq3.I(str) + " was not found on instance of " + this.f21211a.getClass().getName() + ". Introspection information for the class is: " + map);
    }

    String b() {
        String string;
        Object obj = this.f21211a;
        return (obj == null || (string = obj.toString()) == null) ? "null" : string;
    }

    protected freemarker.template.l d(Map map, Class<?> cls, String str) throws IllegalAccessException, TemplateModelException, InvocationTargetException {
        Method method = (Method) map.get(n.t);
        return method == null ? e : this.f21212b.w(this.f21211a, method, new Object[]{str});
    }

    protected Set g() {
        return this.f21212b.n().z(this.f21211a.getClass());
    }

    @Override // defpackage.ut3
    public freemarker.template.l get(String str) throws TemplateModelException {
        freemarker.template.l lVarE;
        Class<?> cls = this.f21211a.getClass();
        Map<Object, Object> mapK = this.f21212b.n().k(cls);
        try {
            if (this.f21212b.B()) {
                Object obj = mapK.get(str);
                lVarE = obj != null ? e(obj, mapK) : d(mapK, cls, str);
            } else {
                freemarker.template.l lVarD = d(mapK, cls, str);
                freemarker.template.l lVarB = this.f21212b.b(null);
                if (lVarD != lVarB && lVarD != e) {
                    return lVarD;
                }
                Object obj2 = mapK.get(str);
                if (obj2 != null) {
                    freemarker.template.l lVarE2 = e(obj2, mapK);
                    lVarE = (lVarE2 == e && lVarD == lVarB) ? lVarB : lVarE2;
                } else {
                    lVarE = null;
                }
            }
            if (lVarE != e) {
                return lVarE;
            }
            if (!this.f21212b.C()) {
                if (d.p()) {
                    h(str, mapK);
                }
                return this.f21212b.b(null);
            }
            throw new InvalidPropertyException("No such bean property: " + str);
        } catch (TemplateModelException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new _TemplateModelException(e3, "An error has occurred when reading existing sub-variable ", new fj4(str), "; see cause exception! The type of the containing value was: ", new bj4(this));
        }
    }

    @Override // defpackage.gu3
    public freemarker.template.l getAPI() throws TemplateModelException {
        return this.f21212b.a(this.f21211a);
    }

    @Override // defpackage.e5
    public Object getAdaptedObject(Class<?> cls) {
        return this.f21211a;
    }

    @Override // defpackage.rg4
    public Object getWrappedObject() {
        return this.f21211a;
    }

    @Override // defpackage.ut3
    public boolean isEmpty() {
        Object obj = this.f21211a;
        if (obj instanceof String) {
            return ((String) obj).length() == 0;
        }
        if (obj instanceof Collection) {
            return ((Collection) obj).isEmpty();
        }
        if ((obj instanceof Iterator) && this.f21212b.z()) {
            return !((Iterator) this.f21211a).hasNext();
        }
        Object obj2 = this.f21211a;
        return obj2 instanceof Map ? ((Map) obj2).isEmpty() : obj2 == null || Boolean.FALSE.equals(obj2);
    }

    protected Object j(freemarker.template.l lVar) throws TemplateModelException {
        return this.f21212b.c(lVar);
    }

    @Override // defpackage.vt3
    public jt3 keys() {
        return new CollectionAndSequence(new SimpleSequence(g(), this.f21212b));
    }

    protected freemarker.template.l m(Object obj) throws TemplateModelException {
        return this.f21212b.t().b(obj);
    }

    @Override // defpackage.vt3
    public int size() {
        return this.f21212b.n().y(this.f21211a.getClass());
    }

    public String toString() {
        return this.f21211a.toString();
    }

    @Override // defpackage.vt3
    public jt3 values() throws TemplateModelException {
        ArrayList arrayList = new ArrayList(size());
        du3 it = keys().iterator();
        while (it.hasNext()) {
            arrayList.add(get(((nu3) it.next()).getAsString()));
        }
        return new CollectionAndSequence(new SimpleSequence(arrayList, this.f21212b));
    }

    d(Object obj, f fVar, boolean z) {
        this.f21211a = obj;
        this.f21212b = fVar;
        if (!z || obj == null) {
            return;
        }
        fVar.n().k(obj.getClass());
    }
}
