package freemarker.core;

import defpackage.aw1;
import defpackage.bj4;
import defpackage.du3;
import defpackage.jt3;
import defpackage.nu3;
import defpackage.ou3;
import defpackage.vt3;
import defpackage.yi4;
import defpackage.zi4;
import freemarker.template.SimpleNumber;
import freemarker.template.TemplateException;
import freemarker.template.k;
import freemarker.template.utility.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
final class z5 extends w7 {
    private final f5 j;
    private final String k;
    private final String l;
    private final boolean m;
    private final boolean n;

    class a implements aw1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f21198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f21199b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private freemarker.template.l f21200c;
        private freemarker.template.l d;
        private int e;
        private boolean f;
        private Collection<String> g = null;
        private String h;
        private String i;
        private String j;
        private final freemarker.template.l k;

        public a(freemarker.template.l lVar, String str, String str2) {
            this.k = lVar;
            this.h = str;
            this.j = str2;
        }

        private boolean d(Environment environment, w7[] w7VarArr) throws TemplateException, IOException {
            return !z5.this.m ? e(environment, w7VarArr) : f(environment, w7VarArr);
        }

        private boolean e(Environment environment, w7[] w7VarArr) throws TemplateException, IOException {
            freemarker.template.l lVar = this.k;
            if (lVar instanceof jt3) {
                jt3 jt3Var = (jt3) lVar;
                Object obj = this.f21198a;
                du3 it = obj == null ? jt3Var.iterator() : (du3) obj;
                boolean zHasNext = it.hasNext();
                if (zHasNext) {
                    if (this.h != null) {
                        while (true) {
                            this.f21200c = it.next();
                            this.f21199b = it.hasNext();
                            try {
                                this.i = this.h;
                                environment.X3(w7VarArr);
                            } catch (BreakOrContinueException e) {
                                if (e == BreakOrContinueException.BREAK_INSTANCE) {
                                    break;
                                }
                                this.f21198a = null;
                                return zHasNext;
                            } finally {
                            }
                            this.e++;
                            if (!this.f21199b) {
                                break;
                            }
                        }
                        this.f21198a = null;
                    } else {
                        this.f21198a = it;
                        environment.X3(w7VarArr);
                    }
                }
                return zHasNext;
            }
            if (!(lVar instanceof ou3)) {
                if (!environment.z0()) {
                    freemarker.template.l lVar2 = this.k;
                    if (!(lVar2 instanceof vt3) || NonSequenceOrCollectionException.isWrappedIterable(lVar2)) {
                        throw new NonSequenceOrCollectionException(z5.this.j, this.k, environment);
                    }
                    throw new NonSequenceOrCollectionException(environment, new j8("The value you try to list is ", new zi4(new bj4(this.k)), ", thus you must specify two loop variables after the \"as\"; one for the key, and another for the value, like ", "<#... as k, v>", ")."));
                }
                String str = this.h;
                if (str != null) {
                    this.f21200c = this.k;
                    this.f21199b = false;
                }
                try {
                    this.i = str;
                    environment.X3(w7VarArr);
                } catch (BreakOrContinueException unused) {
                } catch (Throwable th) {
                    throw th;
                }
                return true;
            }
            ou3 ou3Var = (ou3) lVar;
            int size = ou3Var.size();
            boolean z = size != 0;
            if (z) {
                if (this.h != null) {
                    this.e = 0;
                    while (true) {
                        int i = this.e;
                        if (i >= size) {
                            break;
                        }
                        this.f21200c = ou3Var.get(i);
                        this.f21199b = size > this.e + 1;
                        try {
                            this.i = this.h;
                            environment.X3(w7VarArr);
                        } catch (BreakOrContinueException e2) {
                            if (e2 == BreakOrContinueException.BREAK_INSTANCE) {
                                return z;
                            }
                        } finally {
                        }
                        this.e++;
                    }
                } else {
                    environment.X3(w7VarArr);
                }
            }
            return z;
        }

        private boolean f(Environment environment, w7[] w7VarArr) throws TemplateException, IOException {
            freemarker.template.l lVar = this.k;
            if (!(lVar instanceof vt3)) {
                if ((lVar instanceof jt3) || (lVar instanceof ou3)) {
                    throw new NonSequenceOrCollectionException(environment, new j8("The value you try to list is ", new zi4(new bj4(this.k)), ", thus you must specify only one loop variable after the \"as\" (there's no separate key and value)."));
                }
                throw new NonExtendedHashException(z5.this.j, this.k, environment);
            }
            vt3 vt3Var = (vt3) lVar;
            if (!(vt3Var instanceof freemarker.template.k)) {
                du3 it = vt3Var.keys().iterator();
                boolean zHasNext = it.hasNext();
                if (zHasNext) {
                    if (this.h != null) {
                        while (true) {
                            freemarker.template.l next = it.next();
                            this.f21200c = next;
                            if (!(next instanceof nu3)) {
                                throw k8.p(next, (vt3) this.k);
                            }
                            this.d = vt3Var.get(((nu3) next).getAsString());
                            this.f21199b = it.hasNext();
                            try {
                                this.i = this.h;
                                environment.X3(w7VarArr);
                            } catch (BreakOrContinueException e) {
                                if (e == BreakOrContinueException.BREAK_INSTANCE) {
                                    break;
                                }
                                return zHasNext;
                            } finally {
                            }
                            this.e++;
                            if (!this.f21199b) {
                                break;
                            }
                        }
                    } else {
                        environment.X3(w7VarArr);
                    }
                }
                return zHasNext;
            }
            Object obj = this.f21198a;
            k.b bVarKeyValuePairIterator = obj == null ? ((freemarker.template.k) vt3Var).keyValuePairIterator() : (k.b) obj;
            boolean zHasNext2 = bVarKeyValuePairIterator.hasNext();
            if (!zHasNext2) {
                return zHasNext2;
            }
            if (this.h == null) {
                this.f21198a = bVarKeyValuePairIterator;
                environment.X3(w7VarArr);
                return zHasNext2;
            }
            while (true) {
                k.a next2 = bVarKeyValuePairIterator.next();
                this.f21200c = next2.getKey();
                this.d = next2.getValue();
                this.f21199b = bVarKeyValuePairIterator.hasNext();
                try {
                    this.i = this.h;
                    environment.X3(w7VarArr);
                } catch (BreakOrContinueException e2) {
                    if (e2 == BreakOrContinueException.BREAK_INSTANCE) {
                        break;
                    }
                    this.f21198a = null;
                    return zHasNext2;
                } finally {
                }
                this.e++;
                if (!this.f21199b) {
                    break;
                }
            }
            this.f21198a = null;
            return zHasNext2;
        }

        @Override // defpackage.aw1
        public Collection<String> a() {
            String str = this.i;
            if (str == null) {
                return Collections.emptyList();
            }
            if (this.g == null) {
                ArrayList arrayList = new ArrayList(3);
                this.g = arrayList;
                arrayList.add(str);
                this.g.add(str + "_index");
                this.g.add(str + "_has_next");
            }
            return this.g;
        }

        @Override // defpackage.aw1
        public freemarker.template.l b(String str) {
            String str2 = this.i;
            if (str2 == null) {
                return null;
            }
            if (str.startsWith(str2)) {
                int length = str.length() - str2.length();
                if (length == 0) {
                    freemarker.template.l lVar = this.f21200c;
                    if (lVar != null) {
                        return lVar;
                    }
                    if (z5.this.y().R1().l2()) {
                        return null;
                    }
                    return b7.f21031a;
                }
                if (length != 6) {
                    if (length == 9 && str.endsWith("_has_next")) {
                        return this.f21199b ? freemarker.template.j.l0 : freemarker.template.j.j0;
                    }
                } else if (str.endsWith("_index")) {
                    return new SimpleNumber(this.e);
                }
            }
            if (!str.equals(this.j)) {
                return null;
            }
            freemarker.template.l lVar2 = this.d;
            if (lVar2 != null) {
                return lVar2;
            }
            if (z5.this.y().R1().l2()) {
                return null;
            }
            return b7.f21031a;
        }

        boolean c(Environment environment) throws TemplateException, IOException {
            return d(environment, z5.this.L());
        }

        int g() {
            return this.e;
        }

        boolean h() {
            return this.f21199b;
        }

        boolean i(String str) {
            String str2 = this.i;
            if (str2 == null) {
                return false;
            }
            return str.equals(str2) || str.equals(this.j);
        }

        void j(Environment environment, w7[] w7VarArr, String str, String str2) throws TemplateException, IOException {
            try {
                if (this.f) {
                    throw new _MiscTemplateException(environment, "The #items directive was already entered earlier for this listing.");
                }
                this.f = true;
                this.h = str;
                this.j = str2;
                d(environment, w7VarArr);
            } finally {
                this.h = null;
                this.j = null;
            }
        }
    }

    z5(f5 f5Var, String str, String str2, x7 x7Var, boolean z, boolean z2) {
        this.j = f5Var;
        this.k = str;
        this.l = str2;
        n0(x7Var);
        this.m = z;
        this.n = z2;
        f5Var.J();
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException, IOException {
        p0(environment);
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
        if (this.n) {
            sb.append(yi4.e(this.k));
            sb.append(" in ");
            sb.append(this.j.n());
        } else {
            sb.append(this.j.n());
            if (this.k != null) {
                sb.append(" as ");
                sb.append(yi4.e(this.k));
                if (this.l != null) {
                    sb.append(", ");
                    sb.append(yi4.e(this.l));
                }
            }
        }
        if (z) {
            sb.append(">");
            sb.append(N());
            if (!(Z() instanceof o6)) {
                sb.append("</");
                sb.append(q());
                sb.append('>');
            }
        }
        return sb.toString();
    }

    boolean p0(Environment environment) throws TemplateException, IOException {
        freemarker.template.l lVarK = this.j.K(environment);
        if (lVarK == null) {
            if (environment.z0()) {
                lVarK = Constants.i;
            } else {
                this.j.G(null, environment);
            }
        }
        return environment.c4(new a(lVarK, this.k, this.l));
    }

    @Override // freemarker.core.z7
    String q() {
        return this.n ? "#foreach" : "#list";
    }

    @Override // freemarker.core.z7
    int s() {
        return (this.k != null ? 1 : 0) + 1 + (this.l != null ? 1 : 0);
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.t;
        }
        if (i == 1) {
            if (this.k != null) {
                return h7.u;
            }
            throw new IndexOutOfBoundsException();
        }
        if (i != 2) {
            throw new IndexOutOfBoundsException();
        }
        if (this.l != null) {
            return h7.u;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return this.j;
        }
        if (i == 1) {
            String str = this.k;
            if (str != null) {
                return str;
            }
            throw new IndexOutOfBoundsException();
        }
        if (i != 2) {
            throw new IndexOutOfBoundsException();
        }
        String str2 = this.l;
        if (str2 != null) {
            return str2;
        }
        throw new IndexOutOfBoundsException();
    }
}
