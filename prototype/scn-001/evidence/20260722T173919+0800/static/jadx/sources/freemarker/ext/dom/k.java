package freemarker.ext.dom;

import com.sun.org.apache.xml.internal.utils.PrefixResolver;
import com.sun.org.apache.xpath.internal.XPath;
import com.sun.org.apache.xpath.internal.XPathContext;
import com.sun.org.apache.xpath.internal.objects.XBoolean;
import com.sun.org.apache.xpath.internal.objects.XNodeSet;
import com.sun.org.apache.xpath.internal.objects.XNull;
import com.sun.org.apache.xpath.internal.objects.XNumber;
import com.sun.org.apache.xpath.internal.objects.XString;
import defpackage.xg4;
import freemarker.template.SimpleNumber;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.util.List;
import javax.xml.transform.ErrorListener;
import javax.xml.transform.SourceLocator;
import javax.xml.transform.TransformerException;
import org.w3c.dom.Node;
import org.w3c.dom.traversal.NodeIterator;

/* JADX INFO: loaded from: classes5.dex */
class k implements xg4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PrefixResolver f21293b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f21294c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private XPathContext f21295a = new XPathContext();

    static class a implements PrefixResolver {
        a() {
        }
    }

    k() {
    }

    private static boolean b(Object obj) {
        if (!(obj instanceof List)) {
            return false;
        }
        List list = (List) obj;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!(list.get(i) instanceof Node)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.xg4
    public synchronized freemarker.template.l a(Object obj, String str) throws TemplateModelException {
        Node nodeNextNode;
        String str2;
        if (!(obj instanceof Node)) {
            if (obj != null && !b(obj)) {
                throw new TemplateModelException("Can't perform an XPath query against a " + obj.getClass().getName() + ". Expecting a single org.w3c.dom.Node.");
            }
            int size = obj != null ? ((List) obj).size() : 0;
            StringBuilder sb = new StringBuilder();
            if (size != 0) {
                str2 = "Xalan can't perform an XPath query against a Node Set (contains " + size + " node(s)). Expecting a single Node.";
            } else {
                str2 = "Xalan can't perform an XPath query against an empty Node Set.";
            }
            sb.append(str2);
            sb.append(" (There's no such restriction if you configure FreeMarker to use Jaxen for XPath.)");
            throw new TemplateModelException(sb.toString());
        }
        Node node = (Node) obj;
        try {
            PrefixResolver prefixResolver = f21293b;
            XBoolean xBooleanExecute = new XPath(str, (SourceLocator) null, prefixResolver, 0, (ErrorListener) null).execute(this.f21295a, this.f21295a.getDTMHandleFromNode(node), prefixResolver);
            if (xBooleanExecute instanceof XNodeSet) {
                NodeListModel nodeListModel = new NodeListModel(node);
                nodeListModel.xpathSupport = this;
                NodeIterator nodeIteratorNodeset = xBooleanExecute.nodeset();
                do {
                    nodeNextNode = nodeIteratorNodeset.nextNode();
                    if (nodeNextNode != null) {
                        nodeListModel.add(nodeNextNode);
                    }
                } while (nodeNextNode != null);
                int size2 = nodeListModel.size();
                NodeListModel nodeListModel2 = nodeListModel;
                if (size2 == 1) {
                    nodeListModel2 = nodeListModel.get(0);
                }
                return nodeListModel2;
            }
            if (xBooleanExecute instanceof XBoolean) {
                return xBooleanExecute.bool() ? freemarker.template.j.l0 : freemarker.template.j.j0;
            }
            if (xBooleanExecute instanceof XNull) {
                return null;
            }
            if (xBooleanExecute instanceof XString) {
                return new SimpleScalar(xBooleanExecute.toString());
            }
            if (xBooleanExecute instanceof XNumber) {
                return new SimpleNumber(Double.valueOf(((XNumber) xBooleanExecute).num()));
            }
            throw new TemplateModelException("Cannot deal with type: " + xBooleanExecute.getClass().getName());
        } catch (TransformerException e) {
            throw new TemplateModelException((Exception) e);
        }
    }
}
