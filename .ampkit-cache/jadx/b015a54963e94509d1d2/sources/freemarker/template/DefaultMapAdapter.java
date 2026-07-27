package freemarker.template;

import defpackage.e5;
import defpackage.fj4;
import defpackage.gu3;
import defpackage.jt3;
import defpackage.ol2;
import defpackage.rg4;
import freemarker.core._TemplateModelException;
import freemarker.template.k;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultMapAdapter extends m implements k, e5, rg4, gu3, Serializable {
    private final Map map;

    private DefaultMapAdapter(Map map, h hVar) {
        super(hVar);
        this.map = map;
    }

    public static DefaultMapAdapter adapt(Map map, ol2 ol2Var) {
        return new DefaultMapAdapter(map, ol2Var);
    }

    @Override // defpackage.ut3
    public l get(String str) throws TemplateModelException {
        try {
            Object obj = this.map.get(str);
            if (obj == null) {
                if (str.length() != 1 || (this.map instanceof SortedMap)) {
                    l lVarWrap = wrap(null);
                    if (lVarWrap == null || !this.map.containsKey(str)) {
                        return null;
                    }
                    return lVarWrap;
                }
                Character chValueOf = Character.valueOf(str.charAt(0));
                try {
                    Object obj2 = this.map.get(chValueOf);
                    if (obj2 == null) {
                        l lVarWrap2 = wrap(null);
                        if (lVarWrap2 != null) {
                            if (!this.map.containsKey(str)) {
                                if (!this.map.containsKey(chValueOf)) {
                                }
                            }
                            return lVarWrap2;
                        }
                        return null;
                    }
                    obj = obj2;
                } catch (ClassCastException e) {
                    throw new _TemplateModelException(e, "Class casting exception while getting Map entry with Character key ", new fj4(chValueOf));
                } catch (NullPointerException e2) {
                    throw new _TemplateModelException(e2, "NullPointerException while getting Map entry with Character key ", new fj4(chValueOf));
                }
            }
            return wrap(obj);
        } catch (ClassCastException e3) {
            throw new _TemplateModelException(e3, "ClassCastException while getting Map entry with String key ", new fj4(str));
        } catch (NullPointerException e4) {
            throw new _TemplateModelException(e4, "NullPointerException while getting Map entry with String key ", new fj4(str));
        }
    }

    @Override // defpackage.gu3
    public l getAPI() throws TemplateModelException {
        return ((ol2) getObjectWrapper()).a(this.map);
    }

    @Override // defpackage.e5
    public Object getAdaptedObject(Class cls) {
        return this.map;
    }

    @Override // defpackage.rg4
    public Object getWrappedObject() {
        return this.map;
    }

    @Override // defpackage.ut3
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // freemarker.template.k
    public k.b keyValuePairIterator() {
        return new g(this.map, getObjectWrapper());
    }

    @Override // defpackage.vt3
    public jt3 keys() {
        return new SimpleCollection((Collection) this.map.keySet(), getObjectWrapper());
    }

    @Override // defpackage.vt3
    public int size() {
        return this.map.size();
    }

    @Override // defpackage.vt3
    public jt3 values() {
        return new SimpleCollection(this.map.values(), getObjectWrapper());
    }
}
