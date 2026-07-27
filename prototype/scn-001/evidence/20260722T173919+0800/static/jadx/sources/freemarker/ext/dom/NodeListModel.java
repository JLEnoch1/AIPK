package freemarker.ext.dom;

import androidx.webkit.ProxyConfig;
import defpackage.hu3;
import defpackage.lu3;
import defpackage.nu3;
import defpackage.ou3;
import defpackage.pt3;
import defpackage.ut3;
import defpackage.vj4;
import defpackage.xg4;
import freemarker.core.Environment;
import freemarker.template.SimpleScalar;
import freemarker.template.SimpleSequence;
import freemarker.template.TemplateModelException;
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes5.dex */
class NodeListModel extends SimpleSequence implements ut3, vj4 {
    private static final freemarker.template.h NODE_WRAPPER = new a();
    h contextNode;
    xg4 xpathSupport;

    static class a implements freemarker.template.h {
        a() {
        }

        @Override // freemarker.template.h
        public freemarker.template.l b(Object obj) {
            return obj instanceof h ? (h) obj : h.n((Node) obj);
        }
    }

    NodeListModel(Node node) {
        this(h.n(node));
    }

    private Object[] newTypeErrorExplanation(String str) {
        int size = size();
        Object[] objArr = new Object[6];
        objArr[0] = "This XML query result can't be used as ";
        objArr[1] = str;
        objArr[2] = " because for that it had to contain exactly 1 XML node, but it contains ";
        objArr[3] = Integer.valueOf(size);
        objArr[4] = " nodes. That is, the constructing XML query has found ";
        objArr[5] = size == 0 ? "no matches." : "multiple matches.";
        return objArr;
    }

    private List rawNodeList() throws TemplateModelException {
        int size = size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(((h) get(i)).f21287a);
        }
        return arrayList;
    }

    @Override // defpackage.vj4
    public Object[] explainTypeError(Class[] clsArr) {
        for (Class cls : clsArr) {
            if (nu3.class.isAssignableFrom(cls) || pt3.class.isAssignableFrom(cls) || lu3.class.isAssignableFrom(cls) || freemarker.template.j.class.isAssignableFrom(cls)) {
                return newTypeErrorExplanation(ResIdentify.RES_TYPE_STRING);
            }
            if (hu3.class.isAssignableFrom(cls)) {
                return newTypeErrorExplanation("node");
            }
        }
        return null;
    }

    NodeListModel filterByName(String str) throws TemplateModelException {
        NodeListModel nodeListModel = new NodeListModel(this.contextNode);
        int size = size();
        if (size == 0) {
            return nodeListModel;
        }
        Environment environmentF2 = Environment.f2();
        for (int i = 0; i < size; i++) {
            h hVar = (h) get(i);
            if ((hVar instanceof f) && ((f) hVar).s(str, environmentF2)) {
                nodeListModel.add(hVar);
            }
        }
        return nodeListModel;
    }

    @Override // defpackage.ut3
    public freemarker.template.l get(String str) throws TemplateModelException {
        ou3 ou3Var;
        int size = size();
        if (size == 1) {
            return ((h) get(0)).get(str);
        }
        if (str.startsWith("@@")) {
            if (str.equals(AtAtKey.MARKUP.getKey()) || str.equals(AtAtKey.NESTED_MARKUP.getKey()) || str.equals(AtAtKey.TEXT.getKey())) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < size; i++) {
                    sb.append(((nu3) ((h) get(i)).get(str)).getAsString());
                }
                return new SimpleScalar(sb.toString());
            }
            if (str.length() != 2) {
                if (!AtAtKey.containsKey(str)) {
                    throw new TemplateModelException("Unsupported @@ key: " + str);
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("\"");
                sb2.append(str);
                sb2.append("\" is only applicable to a single XML node, but it was applied on ");
                sb2.append(size != 0 ? size + " XML nodes (multiple matches)." : "an empty list of XML nodes (no matches).");
                throw new TemplateModelException(sb2.toString());
            }
        }
        if (!e.a(str) && ((!str.startsWith("@") || (!e.b(str, 1) && !str.equals("@@") && !str.equals("@*"))) && !str.equals(ProxyConfig.MATCH_ALL_SCHEMES) && !str.equals("**"))) {
            xg4 xPathSupport = getXPathSupport();
            if (xPathSupport != null) {
                return xPathSupport.a(size == 0 ? null : rawNodeList(), str);
            }
            throw new TemplateModelException("No XPath support is available (add Apache Xalan or Jaxen as dependency). This is either malformed, or an XPath expression: " + str);
        }
        NodeListModel nodeListModel = new NodeListModel(this.contextNode);
        for (int i2 = 0; i2 < size; i2++) {
            h hVar = (h) get(i2);
            if ((hVar instanceof f) && (ou3Var = (ou3) ((f) hVar).get(str)) != null) {
                int size2 = ou3Var.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    nodeListModel.add(ou3Var.get(i3));
                }
            }
        }
        return nodeListModel.size() == 1 ? nodeListModel.get(0) : nodeListModel;
    }

    xg4 getXPathSupport() throws TemplateModelException {
        if (this.xpathSupport == null) {
            h hVar = this.contextNode;
            if (hVar != null) {
                this.xpathSupport = hVar.e();
            } else if (size() > 0) {
                this.xpathSupport = ((h) get(0)).e();
            }
        }
        return this.xpathSupport;
    }

    @Override // defpackage.ut3
    public boolean isEmpty() {
        return size() == 0;
    }

    NodeListModel(h hVar) {
        super(NODE_WRAPPER);
        this.contextNode = hVar;
    }

    NodeListModel(NodeList nodeList, h hVar) {
        super(NODE_WRAPPER);
        for (int i = 0; i < nodeList.getLength(); i++) {
            this.list.add(nodeList.item(i));
        }
        this.contextNode = hVar;
    }

    NodeListModel(NamedNodeMap namedNodeMap, h hVar) {
        super(NODE_WRAPPER);
        for (int i = 0; i < namedNodeMap.getLength(); i++) {
            this.list.add(namedNodeMap.item(i));
        }
        this.contextNode = hVar;
    }

    NodeListModel(List list, h hVar) {
        super(list, NODE_WRAPPER);
        this.contextNode = hVar;
    }
}
