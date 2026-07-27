package freemarker.ext.dom;

import com.xiaomi.mipush.sdk.Constants;
import defpackage.iq3;
import freemarker.core.BugException;
import freemarker.core.Environment;
import java.util.LinkedHashMap;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentType;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes5.dex */
class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Element f21290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Environment f21291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f21292c;
    private boolean d;
    private boolean e;
    private String g;
    private LinkedHashMap<String, String> f = new LinkedHashMap<>();
    int h = 1;

    i(Node node) {
        if (node instanceof Element) {
            i((Element) node);
        } else if (node instanceof Attr) {
            i(((Attr) node).getOwnerElement());
        } else if (node instanceof Document) {
            i(((Document) node).getDocumentElement());
        }
    }

    private void a(Node node) {
        String namespaceURI = node.getNamespaceURI();
        if (namespaceURI != null && namespaceURI.length() > 0) {
            String strL2 = this.f21291b.L2(namespaceURI);
            if (strL2 == null && (strL2 = this.f.get(namespaceURI)) == null) {
                do {
                    int i = this.h;
                    this.h = i + 1;
                    strL2 = iq3.c0(i);
                } while (this.f21291b.F2(strL2) != null);
            }
            this.f.put(namespaceURI, strL2);
        } else if (this.d && node.getNodeType() == 1) {
            this.f.put(this.f21292c, "D");
            this.e = true;
        } else if (node.getNodeType() == 2 && this.d && this.f21292c.equals(namespaceURI)) {
            this.f.put(this.f21292c, "D");
            this.e = true;
        }
        NodeList childNodes = node.getChildNodes();
        for (int i2 = 0; i2 < childNodes.getLength(); i2++) {
            a(childNodes.item(i2));
        }
    }

    private void b() {
        StringBuilder sb = new StringBuilder();
        if (this.e) {
            sb.append(" xmlns=\"");
            sb.append(this.f21292c);
            sb.append("\"");
        }
        for (String str : this.f.keySet()) {
            if (str != null && str.length() != 0) {
                String str2 = this.f.get(str);
                if (str2 == null) {
                    throw new BugException("No xmlns prefix was associated to URI: " + str);
                }
                sb.append(" xmlns");
                if (str2.length() > 0) {
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(str2);
                }
                sb.append("=\"");
                sb.append(str);
                sb.append("\"");
            }
        }
        this.g = sb.toString();
    }

    private void h(Node node, StringBuilder sb) {
        String namespaceURI = node.getNamespaceURI();
        if (namespaceURI == null || namespaceURI.length() == 0) {
            sb.append(node.getNodeName());
            return;
        }
        String str = this.f.get(namespaceURI);
        if (str == null) {
            sb.append(node.getNodeName());
            return;
        }
        if (str.length() > 0) {
            sb.append(str);
            sb.append(':');
        }
        sb.append(node.getLocalName());
    }

    private void i(Element element) {
        this.f21290a = element;
        Environment environmentF2 = Environment.f2();
        this.f21291b = environmentF2;
        String strN2 = environmentF2.n2();
        this.f21292c = strN2;
        this.d = strN2 != null && strN2.length() > 0;
        this.f.put(null, "");
        this.f.put("", "");
        a(element);
        if (!this.e && this.d) {
            this.f.put(this.f21292c, "");
        }
        b();
    }

    String c(Element element) {
        StringBuilder sb = new StringBuilder();
        sb.append("</");
        h(element, sb);
        sb.append('>');
        return sb.toString();
    }

    String d(Element element) {
        StringBuilder sb = new StringBuilder();
        sb.append('<');
        h(element, sb);
        sb.append(this.g);
        e(element.getAttributes(), sb);
        sb.append('>');
        return sb.toString();
    }

    void e(NamedNodeMap namedNodeMap, StringBuilder sb) {
        for (int i = 0; i < namedNodeMap.getLength(); i++) {
            Node nodeItem = namedNodeMap.item(i);
            if (nodeItem.getNodeType() != 2 || (!nodeItem.getNodeName().startsWith("xmlns:") && !nodeItem.getNodeName().equals("xmlns"))) {
                f(nodeItem, sb);
            }
        }
    }

    void f(Node node, StringBuilder sb) {
        switch (node.getNodeType()) {
            case 1:
                sb.append('<');
                h(node, sb);
                if (node == this.f21290a) {
                    sb.append(this.g);
                }
                e(node.getAttributes(), sb);
                if (node.getChildNodes().getLength() != 0) {
                    sb.append('>');
                    g(node.getChildNodes(), sb);
                    sb.append("</");
                    h(node, sb);
                    sb.append('>');
                } else {
                    sb.append(" />");
                }
                break;
            case 2:
                if (((Attr) node).getSpecified()) {
                    sb.append(' ');
                    h(node, sb);
                    sb.append("=\"");
                    sb.append(iq3.p(node.getNodeValue()));
                    sb.append('\"');
                }
                break;
            case 3:
            case 4:
                sb.append(iq3.o(node.getNodeValue()));
                break;
            case 5:
                sb.append('&');
                sb.append(node.getNodeName());
                sb.append(';');
                break;
            case 6:
                g(node.getChildNodes(), sb);
                break;
            case 7:
                sb.append("<?");
                sb.append(node.getNodeName());
                sb.append(' ');
                sb.append(node.getNodeValue());
                sb.append("?>");
                break;
            case 8:
                sb.append("<!--");
                sb.append(node.getNodeValue());
                sb.append("-->");
                break;
            case 9:
                g(node.getChildNodes(), sb);
                break;
            case 10:
                sb.append("<!DOCTYPE ");
                sb.append(node.getNodeName());
                DocumentType documentType = (DocumentType) node;
                if (documentType.getPublicId() != null) {
                    sb.append(" PUBLIC \"");
                    sb.append(documentType.getPublicId());
                    sb.append('\"');
                }
                if (documentType.getSystemId() != null) {
                    sb.append(" \"");
                    sb.append(documentType.getSystemId());
                    sb.append('\"');
                }
                if (documentType.getInternalSubset() != null) {
                    sb.append(" [");
                    sb.append(documentType.getInternalSubset());
                    sb.append(']');
                }
                sb.append('>');
                break;
        }
    }

    void g(NodeList nodeList, StringBuilder sb) {
        for (int i = 0; i < nodeList.getLength(); i++) {
            f(nodeList.item(i), sb);
        }
    }
}
