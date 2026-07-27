package freemarker.template;

import freemarker.template.k;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class g implements k.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<Map.Entry<?, ?>> f21324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f21325b;

    class a implements k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map.Entry f21326a;

        a(Map.Entry entry) {
            this.f21326a = entry;
        }

        @Override // freemarker.template.k.a
        public l getKey() throws TemplateModelException {
            return g.this.b(this.f21326a.getKey());
        }

        @Override // freemarker.template.k.a
        public l getValue() throws TemplateModelException {
            return g.this.b(this.f21326a.getValue());
        }
    }

    public <K, V> g(Map<?, ?> map, h hVar) {
        this.f21324a = map.entrySet().iterator();
        this.f21325b = hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l b(Object obj) throws TemplateModelException {
        return obj instanceof l ? (l) obj : this.f21325b.b(obj);
    }

    @Override // freemarker.template.k.b
    public boolean hasNext() {
        return this.f21324a.hasNext();
    }

    @Override // freemarker.template.k.b
    public k.a next() {
        return new a(this.f21324a.next());
    }
}
