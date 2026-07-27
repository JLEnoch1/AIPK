package freemarker.ext.beans;

import defpackage.du3;
import defpackage.jt3;
import defpackage.nb2;
import defpackage.ou3;
import freemarker.template.TemplateModelException;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes5.dex */
public class c extends d implements jt3, ou3 {
    static final nb2 h = new a();
    private final int g;

    static class a implements nb2 {
        a() {
        }

        @Override // defpackage.nb2
        public freemarker.template.l a(Object obj, freemarker.template.h hVar) {
            return new c(obj, (f) hVar);
        }
    }

    public c(Object obj, f fVar) {
        super(obj, fVar);
        if (obj.getClass().isArray()) {
            this.g = Array.getLength(obj);
            return;
        }
        throw new IllegalArgumentException("Object is not an array, it's " + obj.getClass().getName());
    }

    @Override // defpackage.ou3
    public freemarker.template.l get(int i) throws TemplateModelException {
        try {
            return m(Array.get(this.f21211a, i));
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    @Override // freemarker.ext.beans.d, defpackage.ut3
    public boolean isEmpty() {
        return this.g == 0;
    }

    @Override // defpackage.jt3
    public du3 iterator() {
        return new b(this, null);
    }

    @Override // freemarker.ext.beans.d, defpackage.vt3
    public int size() {
        return this.g;
    }

    private class b implements ou3, du3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f21209a;

        private b() {
            this.f21209a = 0;
        }

        @Override // defpackage.ou3
        public freemarker.template.l get(int i) throws TemplateModelException {
            return c.this.get(i);
        }

        @Override // defpackage.du3
        public boolean hasNext() {
            return this.f21209a < c.this.g;
        }

        @Override // defpackage.du3
        public freemarker.template.l next() throws TemplateModelException {
            if (this.f21209a >= c.this.g) {
                return null;
            }
            int i = this.f21209a;
            this.f21209a = i + 1;
            return get(i);
        }

        @Override // defpackage.ou3
        public int size() {
            return c.this.size();
        }

        /* synthetic */ b(c cVar, a aVar) {
            this();
        }
    }
}
