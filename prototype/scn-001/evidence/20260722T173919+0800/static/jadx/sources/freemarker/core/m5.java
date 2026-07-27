package freemarker.core;

import defpackage.du3;
import defpackage.jt3;
import freemarker.core.f5;
import freemarker.template.SimpleSequence;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import freemarker.template.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes5.dex */
final class m5 extends f5 {
    private final ArrayList g;
    private final ArrayList h;
    private final int i;

    private class a implements freemarker.template.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private HashMap f21123a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private jt3 f21124b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private jt3 f21125c;

        /* JADX INFO: renamed from: freemarker.core.m5$a$a, reason: collision with other inner class name */
        class C0672a implements k.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final du3 f21126a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final du3 f21127b;

            /* JADX INFO: renamed from: freemarker.core.m5$a$a$a, reason: collision with other inner class name */
            class C0673a implements k.a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final freemarker.template.l f21129a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final freemarker.template.l f21130b;

                C0673a() throws TemplateModelException {
                    this.f21129a = C0672a.this.f21126a.next();
                    this.f21130b = C0672a.this.f21127b.next();
                }

                @Override // freemarker.template.k.a
                public freemarker.template.l getKey() throws TemplateModelException {
                    return this.f21129a;
                }

                @Override // freemarker.template.k.a
                public freemarker.template.l getValue() throws TemplateModelException {
                    return this.f21130b;
                }
            }

            C0672a() throws TemplateModelException {
                this.f21126a = a.this.keys().iterator();
                this.f21127b = a.this.values().iterator();
            }

            @Override // freemarker.template.k.b
            public boolean hasNext() throws TemplateModelException {
                return this.f21126a.hasNext();
            }

            @Override // freemarker.template.k.b
            public k.a next() throws TemplateModelException {
                return new C0673a();
            }
        }

        a(Environment environment) throws TemplateException {
            int i = 0;
            if (freemarker.template.n.j(m5.this) >= freemarker.template.n.d) {
                this.f21123a = new LinkedHashMap();
                while (i < m5.this.i) {
                    f5 f5Var = (f5) m5.this.g.get(i);
                    f5 f5Var2 = (f5) m5.this.h.get(i);
                    String strL = f5Var.L(environment);
                    freemarker.template.l lVarK = f5Var2.K(environment);
                    if (environment == null || !environment.z0()) {
                        f5Var2.G(lVarK, environment);
                    }
                    this.f21123a.put(strL, lVarK);
                    i++;
                }
                return;
            }
            this.f21123a = new HashMap();
            ArrayList arrayList = new ArrayList(m5.this.i);
            ArrayList arrayList2 = new ArrayList(m5.this.i);
            while (i < m5.this.i) {
                f5 f5Var3 = (f5) m5.this.g.get(i);
                f5 f5Var4 = (f5) m5.this.h.get(i);
                String strL2 = f5Var3.L(environment);
                freemarker.template.l lVarK2 = f5Var4.K(environment);
                if (environment == null || !environment.z0()) {
                    f5Var4.G(lVarK2, environment);
                }
                this.f21123a.put(strL2, lVarK2);
                arrayList.add(strL2);
                arrayList2.add(lVarK2);
                i++;
            }
            this.f21124b = new CollectionAndSequence(new SimpleSequence(arrayList));
            this.f21125c = new CollectionAndSequence(new SimpleSequence(arrayList2));
        }

        @Override // defpackage.ut3
        public freemarker.template.l get(String str) {
            return (freemarker.template.l) this.f21123a.get(str);
        }

        @Override // defpackage.ut3
        public boolean isEmpty() {
            return m5.this.i == 0;
        }

        @Override // freemarker.template.k
        public k.b keyValuePairIterator() throws TemplateModelException {
            return new C0672a();
        }

        @Override // defpackage.vt3
        public jt3 keys() {
            if (this.f21124b == null) {
                this.f21124b = new CollectionAndSequence(new SimpleSequence(this.f21123a.keySet()));
            }
            return this.f21124b;
        }

        @Override // defpackage.vt3
        public int size() {
            return m5.this.i;
        }

        public String toString() {
            return m5.this.n();
        }

        @Override // defpackage.vt3
        public jt3 values() {
            if (this.f21125c == null) {
                this.f21125c = new CollectionAndSequence(new SimpleSequence(this.f21123a.values()));
            }
            return this.f21125c;
        }
    }

    m5(ArrayList arrayList, ArrayList arrayList2) {
        this.g = arrayList;
        this.h = arrayList2;
        this.i = arrayList.size();
        arrayList.trimToSize();
        arrayList2.trimToSize();
    }

    private void g0(int i) {
        if (i >= this.i * 2) {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        return new a(environment);
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        ArrayList arrayList = (ArrayList) this.g.clone();
        ListIterator listIterator = arrayList.listIterator();
        while (listIterator.hasNext()) {
            listIterator.set(((f5) listIterator.next()).H(str, f5Var, aVar));
        }
        ArrayList arrayList2 = (ArrayList) this.h.clone();
        ListIterator listIterator2 = arrayList2.listIterator();
        while (listIterator2.hasNext()) {
            listIterator2.set(((f5) listIterator2.next()).H(str, f5Var, aVar));
        }
        return new m5(arrayList, arrayList2);
    }

    @Override // freemarker.core.f5
    boolean Y() {
        if (this.f != null) {
            return true;
        }
        for (int i = 0; i < this.i; i++) {
            f5 f5Var = (f5) this.g.get(i);
            f5 f5Var2 = (f5) this.h.get(i);
            if (!f5Var.Y() || !f5Var2.Y()) {
                return false;
            }
        }
        return true;
    }

    @Override // freemarker.core.z7
    public String n() {
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < this.i; i++) {
            f5 f5Var = (f5) this.g.get(i);
            f5 f5Var2 = (f5) this.h.get(i);
            sb.append(f5Var.n());
            sb.append(": ");
            sb.append(f5Var2.n());
            if (i != this.i - 1) {
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // freemarker.core.z7
    String q() {
        return "{...}";
    }

    @Override // freemarker.core.z7
    int s() {
        return this.i * 2;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        g0(i);
        return i % 2 == 0 ? h7.g : h7.f;
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        g0(i);
        return (i % 2 == 0 ? this.g : this.h).get(i / 2);
    }
}
