package freemarker.ext.servlet;

import freemarker.template.SimpleHash;
import freemarker.template.TemplateModelException;
import freemarker.template.h;
import freemarker.template.l;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/* JADX INFO: loaded from: classes5.dex */
public class AllHttpScopesHashModel extends SimpleHash {
    private final ServletContext context;
    private final HttpServletRequest request;
    private final Map unlistedModels = new HashMap();

    public AllHttpScopesHashModel(h hVar, ServletContext servletContext, HttpServletRequest httpServletRequest) {
        setObjectWrapper(hVar);
        this.context = servletContext;
        this.request = httpServletRequest;
    }

    @Override // freemarker.template.SimpleHash, defpackage.ut3
    public l get(String str) throws TemplateModelException {
        Object attribute;
        l lVar = super.get(str);
        if (lVar != null) {
            return lVar;
        }
        l lVar2 = (l) this.unlistedModels.get(str);
        if (lVar2 != null) {
            return lVar2;
        }
        Object attribute2 = this.request.getAttribute(str);
        if (attribute2 != null) {
            return wrap(attribute2);
        }
        HttpSession session = this.request.getSession(false);
        if (session != null && (attribute = session.getAttribute(str)) != null) {
            return wrap(attribute);
        }
        Object attribute3 = this.context.getAttribute(str);
        return attribute3 != null ? wrap(attribute3) : wrap(null);
    }

    public void putUnlistedModel(String str, l lVar) {
        this.unlistedModels.put(str, lVar);
    }
}
