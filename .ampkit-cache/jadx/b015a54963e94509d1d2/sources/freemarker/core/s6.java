package freemarker.core;

import defpackage.aw1;
import defpackage.du3;
import defpackage.fj4;
import defpackage.nu3;
import defpackage.yi4;
import freemarker.core.Environment;
import freemarker.core.Environment.Namespace;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class s6 extends w7 implements freemarker.template.l {
    static final s6 o = new s6(".pass", Collections.EMPTY_LIST, Collections.EMPTY_MAP, null, false, x7.f21191c);
    private final String j;
    private final String[] k;
    private final Map l;
    private final String m;
    private final boolean n;

    class a implements aw1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Environment.Namespace f21160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final z7 f21161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Environment.Namespace f21162c;
        final List d;
        final q6 e;
        final a f;

        a(Environment environment, z7 z7Var, List list) {
            environment.getClass();
            this.f21160a = environment.new Namespace();
            this.f21161b = z7Var;
            this.f21162c = environment.h2();
            this.d = list;
            this.e = environment.A2();
            this.f = environment.g2();
        }

        @Override // defpackage.aw1
        public Collection a() throws TemplateModelException {
            HashSet hashSet = new HashSet();
            du3 it = this.f21160a.keys().iterator();
            while (it.hasNext()) {
                hashSet.add(((nu3) it.next()).getAsString());
            }
            return hashSet;
        }

        @Override // defpackage.aw1
        public freemarker.template.l b(String str) throws TemplateModelException {
            return this.f21160a.get(str);
        }

        Environment.Namespace c() {
            return this.f21160a;
        }

        s6 d() {
            return s6.this;
        }

        void e(Environment environment) throws TemplateException {
            InvalidReferenceException invalidReferenceException;
            f5 f5Var;
            boolean z;
            freemarker.template.l lVarK;
            do {
                invalidReferenceException = null;
                f5Var = null;
                boolean z2 = false;
                z = false;
                for (int i = 0; i < s6.this.k.length; i++) {
                    String str = s6.this.k[i];
                    if (this.f21160a.get(str) == null) {
                        f5 f5Var2 = (f5) s6.this.l.get(str);
                        if (f5Var2 != null) {
                            try {
                                lVarK = f5Var2.K(environment);
                            } catch (InvalidReferenceException e) {
                                if (!z) {
                                    invalidReferenceException = e;
                                    z = true;
                                }
                            }
                            if (lVarK != null) {
                                this.f21160a.put(str, lVarK);
                                z2 = true;
                            } else if (!z) {
                                f5Var = f5Var2;
                                z = true;
                            }
                        } else if (!environment.z0()) {
                            boolean zContainsKey = this.f21160a.containsKey(str);
                            Object[] objArr = new Object[10];
                            objArr[0] = "When calling ";
                            objArr[1] = s6.this.w0() ? "function" : "macro";
                            objArr[2] = " ";
                            objArr[3] = new fj4(s6.this.j);
                            objArr[4] = ", required parameter ";
                            objArr[5] = new fj4(str);
                            objArr[6] = " (parameter #";
                            objArr[7] = Integer.valueOf(i + 1);
                            objArr[8] = ") was ";
                            objArr[9] = zContainsKey ? "specified, but had null/missing value." : "not specified.";
                            throw new _MiscTemplateException(environment, new j8(objArr).i(zContainsKey ? new Object[]{"If the parameter value expression on the caller side is known to be legally null/missing, you may want to specify a default value for it with the \"!\" operator, like paramValue!defaultValue."} : new Object[]{"If the omission was deliberate, you may consider making the parameter optional in the macro by specifying a default value for it, like ", "<#macro macroName paramName=defaultExpr>", ")"}));
                        }
                    }
                }
                if (!z2) {
                    break;
                }
            } while (z);
            if (z) {
                if (invalidReferenceException != null) {
                    throw invalidReferenceException;
                }
                if (!environment.z0()) {
                    throw InvalidReferenceException.getInstance(f5Var, environment);
                }
            }
        }

        void f(String str, freemarker.template.l lVar) {
            this.f21160a.put(str, lVar);
        }
    }

    s6(String str, List list, Map map, String str2, boolean z, x7 x7Var) {
        this.j = str;
        this.k = (String[]) list.toArray(new String[list.size()]);
        this.l = map;
        this.n = z;
        this.m = str2;
        n0(x7Var);
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) {
        environment.d4(this);
        return null;
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('<');
        }
        sb.append(q());
        sb.append(' ');
        sb.append(yi4.f(this.j));
        if (this.n) {
            sb.append('(');
        }
        int length = this.k.length;
        for (int i = 0; i < length; i++) {
            if (!this.n) {
                sb.append(' ');
            } else if (i != 0) {
                sb.append(", ");
            }
            String str = this.k[i];
            sb.append(yi4.e(str));
            Map map = this.l;
            if (map != null && map.get(str) != null) {
                sb.append('=');
                f5 f5Var = (f5) this.l.get(str);
                if (this.n) {
                    sb.append(f5Var.n());
                } else {
                    k8.a(sb, f5Var);
                }
            }
        }
        if (this.m != null) {
            if (!this.n) {
                sb.append(' ');
            } else if (length != 0) {
                sb.append(", ");
            }
            sb.append(this.m);
            sb.append("...");
        }
        if (this.n) {
            sb.append(')');
        }
        if (z) {
            sb.append('>');
            sb.append(N());
            sb.append("</");
            sb.append(q());
            sb.append('>');
        }
        return sb.toString();
    }

    @Override // freemarker.core.z7
    String q() {
        return this.n ? "#function" : "#macro";
    }

    @Override // freemarker.core.z7
    int s() {
        return (this.k.length * 2) + 1 + 1 + 1;
    }

    String[] s0() {
        return this.k;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.h;
        }
        int length = (this.k.length * 2) + 1;
        if (i < length) {
            return i % 2 != 0 ? h7.z : h7.A;
        }
        if (i == length) {
            return h7.B;
        }
        if (i == length + 1) {
            return h7.q;
        }
        throw new IndexOutOfBoundsException();
    }

    public String t0() {
        return this.m;
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return this.j;
        }
        String[] strArr = this.k;
        int length = (strArr.length * 2) + 1;
        if (i < length) {
            String str = strArr[(i - 1) / 2];
            return i % 2 != 0 ? str : this.l.get(str);
        }
        if (i == length) {
            return this.m;
        }
        if (i == length + 1) {
            return Integer.valueOf(this.n ? 1 : 0);
        }
        throw new IndexOutOfBoundsException();
    }

    public String u0() {
        return this.j;
    }

    boolean v0(String str) {
        return this.l.containsKey(str);
    }

    public boolean w0() {
        return this.n;
    }
}
