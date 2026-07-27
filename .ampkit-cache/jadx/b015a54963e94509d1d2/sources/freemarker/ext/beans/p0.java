package freemarker.ext.beans;

import defpackage.bu3;
import defpackage.e5;
import defpackage.gu3;
import defpackage.jt3;
import defpackage.nb2;
import defpackage.rg4;
import defpackage.y83;
import freemarker.core.CollectionAndSequence;
import freemarker.template.SimpleSequence;
import freemarker.template.TemplateModelException;
import freemarker.template.k;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class p0 extends freemarker.template.m implements freemarker.template.k, bu3, e5, rg4, gu3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final nb2 f21259b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f21260a;

    static class a implements nb2 {
        a() {
        }

        @Override // defpackage.nb2
        public freemarker.template.l a(Object obj, freemarker.template.h hVar) {
            return new p0((Map) obj, (f) hVar);
        }
    }

    public p0(Map map, f fVar) {
        super(fVar);
        this.f21260a = map;
    }

    @Override // defpackage.bu3, defpackage.au3
    public Object exec(List list) throws TemplateModelException {
        Object objC = ((f) getObjectWrapper()).c((freemarker.template.l) list.get(0));
        Object obj = this.f21260a.get(objC);
        if (obj != null || this.f21260a.containsKey(objC)) {
            return wrap(obj);
        }
        return null;
    }

    @Override // defpackage.ut3
    public freemarker.template.l get(String str) throws TemplateModelException {
        Object obj = this.f21260a.get(str);
        if (obj == null) {
            if (str.length() == 1) {
                Character chValueOf = Character.valueOf(str.charAt(0));
                Object obj2 = this.f21260a.get(chValueOf);
                if (obj2 == null && !this.f21260a.containsKey(str) && !this.f21260a.containsKey(chValueOf)) {
                    return null;
                }
                obj = obj2;
            } else if (!this.f21260a.containsKey(str)) {
                return null;
            }
        }
        return wrap(obj);
    }

    @Override // defpackage.gu3
    public freemarker.template.l getAPI() throws TemplateModelException {
        return ((y83) getObjectWrapper()).a(this.f21260a);
    }

    @Override // defpackage.e5
    public Object getAdaptedObject(Class cls) {
        return this.f21260a;
    }

    @Override // defpackage.rg4
    public Object getWrappedObject() {
        return this.f21260a;
    }

    @Override // defpackage.ut3
    public boolean isEmpty() {
        return this.f21260a.isEmpty();
    }

    @Override // freemarker.template.k
    public k.b keyValuePairIterator() {
        return new freemarker.template.g(this.f21260a, getObjectWrapper());
    }

    @Override // defpackage.vt3
    public jt3 keys() {
        return new CollectionAndSequence(new SimpleSequence(this.f21260a.keySet(), getObjectWrapper()));
    }

    @Override // defpackage.vt3
    public int size() {
        return this.f21260a.size();
    }

    @Override // defpackage.vt3
    public jt3 values() {
        return new CollectionAndSequence(new SimpleSequence(this.f21260a.values(), getObjectWrapper()));
    }
}
