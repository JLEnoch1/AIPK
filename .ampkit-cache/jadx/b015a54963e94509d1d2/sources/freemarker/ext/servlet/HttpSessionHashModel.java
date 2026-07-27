package freemarker.ext.servlet;

import defpackage.ut3;
import freemarker.template.TemplateModelException;
import freemarker.template.h;
import freemarker.template.l;
import java.io.Serializable;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/* JADX INFO: loaded from: classes5.dex */
public final class HttpSessionHashModel implements ut3, Serializable {
    private static final long serialVersionUID = 1;
    private final transient HttpServletRequest request;
    private final transient HttpServletResponse response;
    private final transient FreemarkerServlet servlet;
    private transient HttpSession session;
    private final transient h wrapper;

    public HttpSessionHashModel(HttpSession httpSession, h hVar) {
        this.session = httpSession;
        this.wrapper = hVar;
        this.request = null;
        this.response = null;
    }

    private void checkSessionExistence() throws TemplateModelException {
        HttpServletRequest httpServletRequest;
        if (this.session != null || (httpServletRequest = this.request) == null) {
            return;
        }
        this.session = httpServletRequest.getSession(false);
    }

    @Override // defpackage.ut3
    public l get(String str) throws TemplateModelException {
        checkSessionExistence();
        h hVar = this.wrapper;
        HttpSession httpSession = this.session;
        return hVar.b(httpSession != null ? httpSession.getAttribute(str) : null);
    }

    @Override // defpackage.ut3
    public boolean isEmpty() throws TemplateModelException {
        checkSessionExistence();
        HttpSession httpSession = this.session;
        return httpSession == null || !httpSession.getAttributeNames().hasMoreElements();
    }

    boolean isOrphaned(HttpSession httpSession) {
        HttpSession httpSession2 = this.session;
        return !(httpSession2 == null || httpSession2 == httpSession) || (httpSession2 == null && this.request == null);
    }

    public HttpSessionHashModel(FreemarkerServlet freemarkerServlet, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, h hVar) {
        this.wrapper = hVar;
        this.request = httpServletRequest;
        this.response = httpServletResponse;
    }
}
