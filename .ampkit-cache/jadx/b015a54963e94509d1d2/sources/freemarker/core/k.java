package freemarker.core;

import defpackage.aw1;
import freemarker.core.Environment;
import freemarker.core.Environment.Namespace;
import freemarker.core.s6;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class k extends w7 {
    private List j;

    class a implements aw1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        s6.a f21099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Environment.Namespace f21100b;

        a(Environment environment) throws TemplateException {
            s6.a aVarG2 = environment.g2();
            this.f21099a = aVarG2;
            List list = aVarG2.d;
            if (k.this.j != null) {
                for (int i = 0; i < k.this.j.size(); i++) {
                    freemarker.template.l lVarK = ((f5) k.this.j.get(i)).K(environment);
                    if (list != null && i < list.size()) {
                        String str = (String) list.get(i);
                        if (this.f21100b == null) {
                            this.f21100b = environment.new Namespace();
                        }
                        this.f21100b.put(str, lVarK == null ? k.this.y().R1().l2() ? null : b7.f21031a : lVarK);
                    }
                }
            }
        }

        @Override // defpackage.aw1
        public Collection a() {
            List list = this.f21099a.d;
            return list == null ? Collections.EMPTY_LIST : list;
        }

        @Override // defpackage.aw1
        public freemarker.template.l b(String str) throws TemplateModelException {
            Environment.Namespace namespace = this.f21100b;
            if (namespace == null) {
                return null;
            }
            return namespace.get(str);
        }
    }

    k(List list) {
        this.j = list;
    }

    private void q0(int i) {
        List list = this.j;
        if (list == null || i >= list.size()) {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException, IOException {
        environment.u3(new a(environment));
        return null;
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('<');
        }
        sb.append(q());
        if (this.j != null) {
            for (int i = 0; i < this.j.size(); i++) {
                sb.append(' ');
                sb.append(((f5) this.j.get(i)).n());
            }
        }
        if (z) {
            sb.append('>');
        }
        return sb.toString();
    }

    @Override // freemarker.core.w7
    boolean f0() {
        return true;
    }

    @Override // freemarker.core.z7
    String q() {
        return "#nested";
    }

    @Override // freemarker.core.z7
    int s() {
        List list = this.j;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        q0(i);
        return h7.n;
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        q0(i);
        return this.j.get(i);
    }
}
