package freemarker.ext.beans;

import defpackage.bu3;
import defpackage.nb2;
import freemarker.template.TemplateModelException;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class x extends u0 implements bu3 {
    static final nb2 h = new a();

    static class a implements nb2 {
        a() {
        }

        @Override // defpackage.nb2
        public freemarker.template.l a(Object obj, freemarker.template.h hVar) {
            return new x((Map) obj, (f) hVar);
        }
    }

    public x(Map map, f fVar) {
        super(map, fVar);
    }

    @Override // freemarker.ext.beans.d
    protected freemarker.template.l d(Map map, Class cls, String str) throws TemplateModelException {
        Map map2 = (Map) this.f21211a;
        Object obj = map2.get(str);
        if (obj == null) {
            if (str.length() == 1) {
                Character chValueOf = Character.valueOf(str.charAt(0));
                Object obj2 = map2.get(chValueOf);
                if (obj2 == null && !map2.containsKey(str) && !map2.containsKey(chValueOf)) {
                    return d.e;
                }
                obj = obj2;
            } else if (!map2.containsKey(str)) {
                return d.e;
            }
        }
        return m(obj);
    }

    @Override // defpackage.bu3, defpackage.au3
    public Object exec(List list) throws TemplateModelException {
        return m(((Map) this.f21211a).get(j((freemarker.template.l) list.get(0))));
    }

    @Override // freemarker.ext.beans.d
    protected Set g() {
        Set setG = super.g();
        setG.addAll(((Map) this.f21211a).keySet());
        return setG;
    }

    @Override // freemarker.ext.beans.d, defpackage.ut3
    public boolean isEmpty() {
        return ((Map) this.f21211a).isEmpty() && super.isEmpty();
    }

    @Override // freemarker.ext.beans.d, defpackage.vt3
    public int size() {
        return g().size();
    }
}
