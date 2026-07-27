package freemarker.core;

import defpackage.bo0;
import defpackage.fj4;
import defpackage.qu3;
import defpackage.rt3;
import defpackage.yi4;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class e8 extends w7 {
    private f5 j;
    private Map k;
    private List l;
    private List m;
    boolean n;
    private volatile transient SoftReference o;

    e8(f5 f5Var, Map map, x7 x7Var, List list) {
        this.j = f5Var;
        this.k = map;
        n0(x7Var);
        this.m = list;
    }

    private List p0() {
        List list;
        SoftReference softReference = this.o;
        if (softReference != null && (list = (List) softReference.get()) != null) {
            return list;
        }
        List listB = v6.b(this.k);
        this.o = new SoftReference(listB);
        return listB;
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws Throwable {
        Map map;
        freemarker.template.l lVarK = this.j.K(environment);
        if (lVarK == s6.o) {
            return null;
        }
        if (lVarK instanceof s6) {
            s6 s6Var = (s6) lVarK;
            if (s6Var.w0() && !this.n) {
                throw new _MiscTemplateException(environment, "Routine ", new fj4(s6Var.u0()), " is a function, not a directive. Functions can only be called from expressions, like in ${f()}, ${x + f()} or ", "<@someDirective someParam=f() />", ".");
            }
            environment.s3(s6Var, this.k, this.l, this.m, this);
        } else {
            boolean z = lVarK instanceof rt3;
            if (!z && !(lVarK instanceof qu3)) {
                if (lVarK == null) {
                    throw InvalidReferenceException.getInstance(this.j, environment);
                }
                throw new NonUserDefinedDirectiveLikeException(this.j, lVarK, environment);
            }
            Map map2 = this.k;
            if (map2 == null || map2.isEmpty()) {
                map = bo0.f2195a;
            } else {
                map = new HashMap();
                for (Map.Entry entry : this.k.entrySet()) {
                    map.put((String) entry.getKey(), ((f5) entry.getValue()).K(environment));
                }
            }
            if (z) {
                environment.Y3(L(), (rt3) lVarK, map, this.m);
            } else {
                environment.a4(L(), (qu3) lVarK, map);
            }
        }
        return null;
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('<');
        }
        sb.append('@');
        k8.a(sb, this.j);
        boolean z2 = sb.charAt(sb.length() - 1) == ')';
        if (this.l != null) {
            for (int i = 0; i < this.l.size(); i++) {
                f5 f5Var = (f5) this.l.get(i);
                if (i != 0) {
                    sb.append(',');
                }
                sb.append(' ');
                sb.append(f5Var.n());
            }
        } else {
            List listP0 = p0();
            for (int i2 = 0; i2 < listP0.size(); i2++) {
                Map.Entry entry = (Map.Entry) listP0.get(i2);
                f5 f5Var2 = (f5) entry.getValue();
                sb.append(' ');
                sb.append(yi4.e((String) entry.getKey()));
                sb.append('=');
                k8.a(sb, f5Var2);
            }
        }
        List list = this.m;
        if (list != null && !list.isEmpty()) {
            sb.append("; ");
            for (int i3 = 0; i3 < this.m.size(); i3++) {
                if (i3 != 0) {
                    sb.append(", ");
                }
                sb.append(yi4.e((String) this.m.get(i3)));
            }
        }
        if (z) {
            if (M() == 0) {
                sb.append("/>");
            } else {
                sb.append('>');
                sb.append(N());
                sb.append("</@");
                if (!z2) {
                    f5 f5Var3 = this.j;
                    if ((f5Var3 instanceof s5) || ((f5Var3 instanceof z4) && ((z4) f5Var3).e0())) {
                        sb.append(this.j.n());
                    }
                }
                sb.append('>');
            }
        }
        return sb.toString();
    }

    @Override // freemarker.core.w7
    boolean f0() {
        return true;
    }

    @Override // freemarker.core.z7
    String q() {
        return "@";
    }

    @Override // freemarker.core.z7
    int s() {
        List list = this.l;
        int size = (list != null ? list.size() : 0) + 1;
        Map map = this.k;
        int size2 = size + (map != null ? map.size() * 2 : 0);
        List list2 = this.m;
        return size2 + (list2 != null ? list2.size() : 0);
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.K;
        }
        List list = this.l;
        int size = list != null ? list.size() : 0;
        if (i - 1 < size) {
            return h7.D;
        }
        int i2 = size + 1;
        Map map = this.k;
        int i3 = i - i2;
        int size2 = (map != null ? map.size() : 0) * 2;
        if (i3 < size2) {
            return i3 % 2 == 0 ? h7.C : h7.D;
        }
        int i4 = i2 + size2;
        List list2 = this.m;
        if (i - i4 < (list2 != null ? list2.size() : 0)) {
            return h7.u;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return this.j;
        }
        List list = this.l;
        int size = list != null ? list.size() : 0;
        int i2 = i - 1;
        if (i2 < size) {
            return this.l.get(i2);
        }
        int i3 = size + 1;
        Map map = this.k;
        int i4 = i - i3;
        int size2 = (map != null ? map.size() : 0) * 2;
        if (i4 < size2) {
            Map.Entry entry = (Map.Entry) p0().get(i4 / 2);
            return i4 % 2 == 0 ? entry.getKey() : entry.getValue();
        }
        int i5 = i3 + size2;
        List list2 = this.m;
        int i6 = i - i5;
        if (i6 < (list2 != null ? list2.size() : 0)) {
            return this.m.get(i6);
        }
        throw new IndexOutOfBoundsException();
    }

    e8(f5 f5Var, List list, x7 x7Var, List list2) {
        this.j = f5Var;
        this.l = list;
        n0(x7Var);
        this.m = list2;
    }
}
