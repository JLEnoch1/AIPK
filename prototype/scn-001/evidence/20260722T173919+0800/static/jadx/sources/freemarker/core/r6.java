package freemarker.core;

import freemarker.core.f5;
import freemarker.template.TemplateException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class r6 extends f5 {
    private final a g;
    private final f5 h;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Token f21157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Token f21158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<s5> f21159c;

        public a(Token token, List<s5> list, Token token2) {
            this.f21157a = token;
            this.f21158b = token2;
            this.f21159c = list;
        }

        public String a() {
            if (this.f21159c.size() == 1) {
                return this.f21159c.get(0).n();
            }
            StringBuilder sb = new StringBuilder();
            sb.append('(');
            for (int i = 0; i < this.f21159c.size(); i++) {
                if (i != 0) {
                    sb.append(", ");
                }
                sb.append(this.f21159c.get(i).n());
            }
            sb.append(')');
            return sb.toString();
        }

        public Token b() {
            return this.f21157a;
        }

        public List<s5> c() {
            return this.f21159c;
        }
    }

    r6(a aVar, f5 f5Var) {
        this.g = aVar;
        this.h = f5Var;
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        throw new TemplateException("Can't get lambda expression as a value: Lambdas currently can only be used on a few special places.", environment);
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        return new r6(this.g, this.h.H(str, f5Var, aVar));
    }

    @Override // freemarker.core.f5
    boolean Y() {
        return false;
    }

    a d0() {
        return this.g;
    }

    freemarker.template.l e0(freemarker.template.l lVar, Environment environment) throws TemplateException {
        f5 f5Var = this.h;
        String strD0 = this.g.c().get(0).d0();
        if (lVar == null) {
            lVar = b7.f21031a;
        }
        return environment.S1(f5Var, strD0, lVar);
    }

    @Override // freemarker.core.z7
    public String n() {
        return this.g.a() + " -> " + this.h.n();
    }

    @Override // freemarker.core.z7
    String q() {
        return "->";
    }

    @Override // freemarker.core.z7
    int s() {
        return 2;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        return h7.a(i);
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return this.g;
        }
        if (i == 1) {
            return this.h;
        }
        throw new IndexOutOfBoundsException();
    }
}
