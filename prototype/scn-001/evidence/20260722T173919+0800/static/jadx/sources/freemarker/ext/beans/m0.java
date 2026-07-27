package freemarker.ext.beans;

import defpackage.bu3;
import defpackage.fj4;
import defpackage.nb2;
import freemarker.core._TemplateModelException;
import freemarker.template.TemplateModelException;
import java.text.MessageFormat;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class m0 extends d implements bu3 {
    static final nb2 h = new a();
    private Hashtable g;

    static class a implements nb2 {
        a() {
        }

        @Override // defpackage.nb2
        public freemarker.template.l a(Object obj, freemarker.template.h hVar) {
            return new m0((ResourceBundle) obj, (f) hVar);
        }
    }

    public m0(ResourceBundle resourceBundle, f fVar) {
        super(resourceBundle, fVar);
        this.g = null;
    }

    @Override // freemarker.ext.beans.d
    protected freemarker.template.l d(Map map, Class cls, String str) throws TemplateModelException {
        try {
            return m(((ResourceBundle) this.f21211a).getObject(str));
        } catch (MissingResourceException e) {
            throw new _TemplateModelException(e, "No ", new fj4(str), " key in the ResourceBundle. Note that conforming to the ResourceBundle Java API, this is an error and not just a missing sub-variable (a null).");
        }
    }

    @Override // defpackage.bu3, defpackage.au3
    public Object exec(List list) throws TemplateModelException {
        if (list.size() < 1) {
            throw new TemplateModelException("No message key was specified");
        }
        Iterator it = list.iterator();
        String string = j((freemarker.template.l) it.next()).toString();
        try {
            if (!it.hasNext()) {
                return m(((ResourceBundle) this.f21211a).getObject(string));
            }
            int size = list.size() - 1;
            Object[] objArr = new Object[size];
            for (int i = 0; i < size; i++) {
                objArr[i] = j((freemarker.template.l) it.next());
            }
            return new u0(n(string, objArr), this.f21212b);
        } catch (MissingResourceException unused) {
            throw new TemplateModelException("No such key: " + string);
        } catch (Exception e) {
            throw new TemplateModelException(e.getMessage());
        }
    }

    @Override // freemarker.ext.beans.d
    protected Set g() {
        Set setG = super.g();
        Enumeration<String> keys = ((ResourceBundle) this.f21211a).getKeys();
        while (keys.hasMoreElements()) {
            setG.add(keys.nextElement());
        }
        return setG;
    }

    @Override // freemarker.ext.beans.d, defpackage.ut3
    public boolean isEmpty() {
        return !((ResourceBundle) this.f21211a).getKeys().hasMoreElements() && super.isEmpty();
    }

    public String n(String str, Object[] objArr) throws MissingResourceException {
        String str2;
        if (this.g == null) {
            this.g = new Hashtable();
        }
        MessageFormat messageFormat = (MessageFormat) this.g.get(str);
        if (messageFormat == null) {
            messageFormat = new MessageFormat(((ResourceBundle) this.f21211a).getString(str));
            messageFormat.setLocale(o().getLocale());
            this.g.put(str, messageFormat);
        }
        synchronized (messageFormat) {
            str2 = messageFormat.format(objArr);
        }
        return str2;
    }

    public ResourceBundle o() {
        return (ResourceBundle) this.f21211a;
    }

    @Override // freemarker.ext.beans.d, defpackage.vt3
    public int size() {
        return g().size();
    }
}
