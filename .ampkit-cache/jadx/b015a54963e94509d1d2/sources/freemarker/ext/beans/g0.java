package freemarker.ext.beans;

import defpackage.aj4;
import defpackage.zt3;
import freemarker.core._TemplateModelException;
import freemarker.core.j8;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.ClassUtil;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i0 f21225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i0 f21226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f21227c;

    class a extends aj4 {
        a(Object obj) {
            super(obj);
        }

        @Override // defpackage.aj4
        protected String a(Object obj) {
            Iterator itG = g0.this.f21225a.g();
            Iterator itG2 = g0.this.f21226b != null ? g0.this.f21226b.g() : null;
            if (!(itG.hasNext() || (itG2 != null && itG2.hasNext()))) {
                return "No members";
            }
            StringBuilder sb = new StringBuilder();
            HashSet hashSet = new HashSet();
            while (itG.hasNext()) {
                if (sb.length() != 0) {
                    sb.append(",\n");
                }
                sb.append("    ");
                j jVar = (j) itG.next();
                hashSet.add(jVar);
                sb.append(jVar.a());
            }
            if (itG2 != null) {
                while (itG2.hasNext()) {
                    j jVar2 = (j) itG2.next();
                    if (!hashSet.contains(jVar2)) {
                        if (sb.length() != 0) {
                            sb.append(",\n");
                        }
                        sb.append("    ");
                        sb.append(jVar2.a());
                    }
                }
            }
            return sb.toString();
        }
    }

    class b extends d {
        b(Object[] objArr) {
            super(objArr);
        }

        @Override // freemarker.ext.beans.g0.d
        String b(Object obj) {
            return (String) obj;
        }
    }

    class c extends d {
        c(Object[] objArr) {
            super(objArr);
        }

        @Override // freemarker.ext.beans.g0.d
        String b(Object obj) {
            return obj != null ? ClassUtil.g((Class) obj) : ClassUtil.i(null);
        }
    }

    private abstract class d extends aj4 {
        public d(Object[] objArr) {
            super(objArr);
        }

        @Override // defpackage.aj4
        protected String a(Object obj) {
            Object[] objArr = (Object[]) obj;
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < objArr.length; i++) {
                if (i != 0) {
                    sb.append(", ");
                }
                sb.append(b(objArr[i]));
            }
            return sb.toString();
        }

        abstract String b(Object obj);
    }

    g0(boolean z) {
        this.f21227c = z;
        this.f21225a = new f0(z);
    }

    private void c(l0 l0Var) {
        this.f21225a.a(l0Var);
        if (l0Var.g()) {
            if (this.f21226b == null) {
                this.f21226b = new j0(this.f21227c);
            }
            this.f21226b.a(l0Var);
        }
    }

    private void e(j8 j8Var, List list) {
        Class<?> componentType;
        for (int i = 0; i < list.size(); i++) {
            Object obj = list.get(i);
            if (obj instanceof zt3) {
                Iterator itG = this.f21225a.g();
                while (itG.hasNext()) {
                    j jVar = (j) itG.next();
                    Class<?>[] clsArrB = jVar.b();
                    if (!jVar.g() || i < clsArrB.length - 1) {
                        componentType = null;
                    } else {
                        componentType = clsArrB[clsArrB.length - 1];
                        if (componentType.isArray()) {
                            componentType = componentType.getComponentType();
                        }
                    }
                    if (componentType == null && i < clsArrB.length) {
                        componentType = clsArrB[i];
                    }
                    if (componentType != null && componentType.isAssignableFrom(String.class) && !componentType.isAssignableFrom(obj.getClass())) {
                        j8Var.h("A markup output value can be converted to markup string like value?markup_string. But consider if the Java method whose argument it will be can handle markup strings properly.");
                        return;
                    }
                }
            }
        }
    }

    private aj4 h(List list) {
        String[] strArr = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            strArr[i] = ClassUtil.e((freemarker.template.l) list.get(i));
        }
        return new b(strArr);
    }

    private Object i(Object[] objArr) {
        Class[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            clsArr[i] = obj != null ? obj.getClass() : null;
        }
        return new c(clsArr);
    }

    private aj4 j() {
        return new a(null);
    }

    private Object[] k(t tVar, t tVar2, List list) {
        return tVar2 != null ? (tVar == null || tVar.e()) ? l(tVar2, list) : new Object[]{"When trying to call the non-varargs overloads:\n", l(tVar, list), "\nWhen trying to call the varargs overloads:\n", l(tVar2, null)} : l(tVar, list);
    }

    private Object[] l(t tVar, List list) {
        Object[] objArrD = tVar.d();
        Object[] objArr = new Object[3];
        objArr[0] = tVar.c();
        String str = "";
        objArr[1] = list != null ? new Object[]{"\nThe FTL type of the argument values were: ", h(list), "."} : "";
        Object obj = str;
        if (objArrD != null) {
            obj = new Object[]{"\nThe Java type of the argument values were: ", i(objArrD) + "."};
        }
        objArr[2] = obj;
        return objArr;
    }

    void d(Constructor constructor) {
        c(new l0(constructor, constructor.getParameterTypes()));
    }

    void f(Method method) {
        c(new l0(method, method.getParameterTypes()));
    }

    a0 g(List list, f fVar) throws TemplateModelException {
        z zVarE;
        z zVarE2 = this.f21225a.e(list, fVar);
        if (zVarE2 instanceof a0) {
            return (a0) zVarE2;
        }
        i0 i0Var = this.f21226b;
        if (i0Var != null) {
            zVarE = i0Var.e(list, fVar);
            if (zVarE instanceof a0) {
                return (a0) zVarE;
            }
        } else {
            zVarE = null;
        }
        j8 j8Var = new j8(k((t) zVarE2, (t) zVarE, list), "\nThe matching overload was searched among these members:\n", j());
        if (!this.f21227c) {
            j8Var.h("You seem to use BeansWrapper with incompatibleImprovements set below 2.3.21. If you think this error is unfounded, enabling 2.3.21 fixes may helps. See version history for more.");
        }
        e(j8Var, list);
        throw new _TemplateModelException(j8Var);
    }
}
