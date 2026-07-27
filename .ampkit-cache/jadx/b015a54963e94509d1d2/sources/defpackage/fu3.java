package defpackage;

import freemarker.core.k8;
import freemarker.template.TemplateModelException;
import freemarker.template.k;
import freemarker.template.l;

/* JADX INFO: loaded from: classes5.dex */
public final class fu3 {

    private static class b implements k.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final vt3 f21369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final du3 f21370b;

        class a implements k.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ l f21371a;

            a(l lVar) {
                this.f21371a = lVar;
            }

            @Override // freemarker.template.k.a
            public l getKey() throws TemplateModelException {
                return this.f21371a;
            }

            @Override // freemarker.template.k.a
            public l getValue() throws TemplateModelException {
                return b.this.f21369a.get(((nu3) this.f21371a).getAsString());
            }
        }

        @Override // freemarker.template.k.b
        public boolean hasNext() throws TemplateModelException {
            return this.f21370b.hasNext();
        }

        @Override // freemarker.template.k.b
        public k.a next() throws TemplateModelException {
            l next = this.f21370b.next();
            if (next instanceof nu3) {
                return new a(next);
            }
            throw k8.p(next, this.f21369a);
        }

        private b(vt3 vt3Var) throws TemplateModelException {
            this.f21369a = vt3Var;
            this.f21370b = vt3Var.keys().iterator();
        }
    }

    public static final k.b a(vt3 vt3Var) throws TemplateModelException {
        return vt3Var instanceof k ? ((k) vt3Var).keyValuePairIterator() : new b(vt3Var);
    }
}
