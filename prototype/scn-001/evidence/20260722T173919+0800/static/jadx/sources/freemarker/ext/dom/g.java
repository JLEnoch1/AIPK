package freemarker.ext.dom;

import defpackage.xg4;
import freemarker.core.v4;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.UndeclaredThrowableException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jaxen.BaseXPath;
import org.jaxen.FunctionContext;
import org.jaxen.JaxenException;
import org.jaxen.NamespaceContext;
import org.jaxen.Navigator;
import org.jaxen.VariableContext;
import org.jaxen.XPathFunctionContext;
import org.jaxen.dom.DocumentNavigator;

/* JADX INFO: loaded from: classes5.dex */
class g implements xg4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v4 f21284a = new a(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ArrayList f21285b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final NamespaceContext f21286c = new b();
    private static final VariableContext d = new c();
    private static final FunctionContext e = new d();
    private static final v4 f = new v4(1);
    private static final Navigator g = new e();
    public static final /* synthetic */ int h = 0;

    static class a extends v4 {
        a(int i) {
            super(i);
        }

        @Override // freemarker.core.v4
        protected Object a() {
            return new HashMap();
        }
    }

    static class b implements NamespaceContext {
        b() {
        }
    }

    static class c implements VariableContext {
        c() {
        }
    }

    static class d extends XPathFunctionContext {
        d() {
        }
    }

    static class e extends DocumentNavigator {
        e() {
        }
    }

    g() {
    }

    @Override // defpackage.xg4
    public freemarker.template.l a(Object obj, String str) throws TemplateModelException {
        BaseXPath baseXPath;
        try {
            Map map = (Map) f21284a.b();
            synchronized (map) {
                baseXPath = (BaseXPath) map.get(str);
                if (baseXPath == null) {
                    baseXPath = new BaseXPath(str, g);
                    baseXPath.setNamespaceContext(f21286c);
                    baseXPath.setFunctionContext(e);
                    baseXPath.setVariableContext(d);
                    map.put(str, baseXPath);
                }
            }
            if (obj == null) {
                obj = f21285b;
            }
            List listSelectNodes = baseXPath.selectNodes(obj);
            if (listSelectNodes.size() == 1) {
                return freemarker.template.h.f21329c.b(listSelectNodes.get(0));
            }
            NodeListModel nodeListModel = new NodeListModel(listSelectNodes, (h) null);
            nodeListModel.xpathSupport = this;
            return nodeListModel;
        } catch (UndeclaredThrowableException e2) {
            Throwable undeclaredThrowable = e2.getUndeclaredThrowable();
            if (undeclaredThrowable instanceof TemplateModelException) {
                throw ((TemplateModelException) undeclaredThrowable);
            }
            throw e2;
        } catch (JaxenException e3) {
            throw new TemplateModelException((Exception) e3);
        }
    }
}
