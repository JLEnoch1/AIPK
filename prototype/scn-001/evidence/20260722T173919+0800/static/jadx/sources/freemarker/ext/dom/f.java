package freemarker.ext.dom;

import androidx.webkit.ProxyConfig;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.nu3;
import defpackage.ou3;
import freemarker.core.Environment;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.util.Collections;
import org.w3c.dom.Attr;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes5.dex */
class f extends h implements nu3 {
    public f(Element element) {
        super(element);
    }

    private Attr o(String str) {
        int iIndexOf;
        Element element = (Element) this.f21287a;
        Attr attributeNode = element.getAttributeNode(str);
        if (attributeNode != null || (iIndexOf = str.indexOf(58)) <= 0) {
            return attributeNode;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strN2 = strSubstring.equals("D") ? Environment.f2().n2() : Environment.f2().F2(strSubstring);
        return strN2 != null ? element.getAttributeNodeNS(strN2, str.substring(iIndexOf + 1)) : attributeNode;
    }

    private boolean p(String str) {
        if (str == null) {
            return true;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!r(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private boolean q(Node node) throws TemplateModelException {
        if (node.getNodeType() == 3 || node.getNodeType() == 4) {
            if (!p(node.getTextContent())) {
                return true;
            }
        } else if (node.getNodeType() != 7 && node.getNodeType() != 8) {
            return true;
        }
        return false;
    }

    private boolean r(char c2) {
        if (c2 == ' ' || c2 == '\t') {
            return true;
        }
        return (c2 == '\r') | (c2 == '\n');
    }

    @Override // freemarker.ext.dom.h
    String b() {
        String nodeName = getNodeName();
        String strL = l();
        if (strL == null || strL.length() == 0) {
            return nodeName;
        }
        Environment environmentF2 = Environment.f2();
        String strN2 = environmentF2.n2();
        String strL2 = (strN2 == null || !strN2.equals(strL)) ? environmentF2.L2(strL) : "";
        if (strL2 == null) {
            return null;
        }
        if (strL2.length() > 0) {
            strL2 = strL2 + Constants.COLON_SEPARATOR;
        }
        return strL2 + nodeName;
    }

    @Override // freemarker.ext.dom.h, defpackage.ut3
    public freemarker.template.l get(String str) throws TemplateModelException {
        if (str.equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
            NodeListModel nodeListModel = new NodeListModel(this);
            ou3 childNodes = getChildNodes();
            int size = childNodes.size();
            for (int i = 0; i < size; i++) {
                h hVar = (h) childNodes.get(i);
                if (hVar.f21287a.getNodeType() == 1) {
                    nodeListModel.add(hVar);
                }
            }
            return nodeListModel;
        }
        if (str.equals("**")) {
            return new NodeListModel(((Element) this.f21287a).getElementsByTagName(ProxyConfig.MATCH_ALL_SCHEMES), this);
        }
        if (!str.startsWith("@")) {
            if (!e.a(str)) {
                return super.get(str);
            }
            NodeListModel nodeListModelFilterByName = ((NodeListModel) getChildNodes()).filterByName(str);
            return nodeListModelFilterByName.size() != 1 ? nodeListModelFilterByName : nodeListModelFilterByName.get(0);
        }
        if (!str.startsWith("@@")) {
            if (!e.b(str, 1)) {
                return str.equals("@*") ? new NodeListModel(this.f21287a.getAttributes(), this) : super.get(str);
            }
            Attr attrO = o(str.substring(1));
            return attrO == null ? new NodeListModel(this) : h.n(attrO);
        }
        if (str.equals(AtAtKey.ATTRIBUTES.getKey())) {
            return new NodeListModel(this.f21287a.getAttributes(), this);
        }
        if (str.equals(AtAtKey.START_TAG.getKey())) {
            return new SimpleScalar(new i(this.f21287a).d((Element) this.f21287a));
        }
        if (str.equals(AtAtKey.END_TAG.getKey())) {
            return new SimpleScalar(new i(this.f21287a).c((Element) this.f21287a));
        }
        if (str.equals(AtAtKey.ATTRIBUTES_MARKUP.getKey())) {
            StringBuilder sb = new StringBuilder();
            new i(this.f21287a).e(this.f21287a.getAttributes(), sb);
            return new SimpleScalar(sb.toString().trim());
        }
        if (str.equals(AtAtKey.PREVIOUS_SIBLING_ELEMENT.getKey())) {
            Node previousSibling = this.f21287a.getPreviousSibling();
            while (previousSibling != null && !q(previousSibling)) {
                previousSibling = previousSibling.getPreviousSibling();
            }
            return (previousSibling == null || previousSibling.getNodeType() != 1) ? new NodeListModel(Collections.emptyList(), (h) null) : h.n(previousSibling);
        }
        if (!str.equals(AtAtKey.NEXT_SIBLING_ELEMENT.getKey())) {
            return super.get(str);
        }
        Node nextSibling = this.f21287a.getNextSibling();
        while (nextSibling != null && !q(nextSibling)) {
            nextSibling = nextSibling.getNextSibling();
        }
        return (nextSibling == null || nextSibling.getNodeType() != 1) ? new NodeListModel(Collections.emptyList(), (h) null) : h.n(nextSibling);
    }

    @Override // defpackage.nu3
    public String getAsString() throws TemplateModelException {
        NodeList childNodes = this.f21287a.getChildNodes();
        String str = "";
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            short nodeType = nodeItem.getNodeType();
            if (nodeType == 1) {
                throw new TemplateModelException("Only elements with no child elements can be processed as text.\nThis element with name \"" + this.f21287a.getNodeName() + "\" has a child element named: " + nodeItem.getNodeName());
            }
            if (nodeType == 3 || nodeType == 4) {
                str = str + nodeItem.getNodeValue();
            }
        }
        return str;
    }

    @Override // defpackage.hu3
    public String getNodeName() {
        String localName = this.f21287a.getLocalName();
        return (localName == null || localName.equals("")) ? this.f21287a.getNodeName() : localName;
    }

    @Override // defpackage.ut3
    public boolean isEmpty() {
        return false;
    }

    boolean s(String str, Environment environment) {
        return e.c(str, getNodeName(), l(), environment);
    }
}
