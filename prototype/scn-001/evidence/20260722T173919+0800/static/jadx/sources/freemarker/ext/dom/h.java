package freemarker.ext.dom;

import defpackage.e5;
import defpackage.hu3;
import defpackage.iu3;
import defpackage.lu3;
import defpackage.ou3;
import defpackage.pt3;
import defpackage.rg4;
import defpackage.rz1;
import defpackage.ut3;
import defpackage.vj4;
import defpackage.xg4;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import org.w3c.dom.Attr;
import org.w3c.dom.CDATASection;
import org.w3c.dom.CharacterData;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentType;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.ProcessingInstruction;
import org.w3c.dom.Text;

/* JADX INFO: loaded from: classes5.dex */
public abstract class h implements iu3, ut3, ou3, e5, rg4, vj4 {
    private static final rz1 d = rz1.j("freemarker.dom");
    private static final Object e = new Object();
    private static final Map f = Collections.synchronizedMap(new WeakHashMap());
    private static xg4 g;
    static Class h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Node f21287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ou3 f21288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f21289c;

    static {
        try {
            g();
        } catch (Exception unused) {
        }
        if (h == null) {
            rz1 rz1Var = d;
            if (rz1Var.s()) {
                rz1Var.y("No XPath support is available. If you need it, add Apache Xalan or Jaxen as dependency.");
            }
        }
    }

    protected h(Node node) {
        this.f21287a = node;
    }

    private static String d(Node node) {
        if ((node instanceof Text) || (node instanceof CDATASection)) {
            return ((CharacterData) node).getData();
        }
        String str = "";
        if (!(node instanceof Element)) {
            return node instanceof Document ? d(((Document) node).getDocumentElement()) : "";
        }
        NodeList childNodes = node.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            str = str + d(childNodes.item(i));
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004f A[Catch: all -> 0x0051, DONT_GENERATE, TryCatch #1 {, blocks: (B:5:0x0004, B:6:0x0008, B:9:0x000d, B:11:0x0016, B:12:0x001d, B:14:0x0021, B:20:0x0036, B:22:0x003a, B:28:0x004f, B:25:0x003f, B:27:0x0048, B:17:0x0026, B:19:0x002f), top: B:35:0x0004, inners: #4, #5, #6, #7, #9, #8, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void g() {
        /*
            java.lang.Object r0 = freemarker.ext.dom.h.e
            monitor-enter(r0)
            r1 = 0
            freemarker.ext.dom.h.h = r1     // Catch: java.lang.Throwable -> L51
            freemarker.ext.dom.h.g = r1     // Catch: java.lang.Throwable -> L51
            m()     // Catch: java.lang.IllegalAccessError -> Lc java.lang.Exception -> L15 java.lang.ClassNotFoundException -> L1d java.lang.Throwable -> L51
            goto L1d
        Lc:
            r1 = move-exception
            rz1 r2 = freemarker.ext.dom.h.d     // Catch: java.lang.Throwable -> L51
            java.lang.String r3 = "Failed to use Xalan internal XPath support."
            r2.d(r3, r1)     // Catch: java.lang.Throwable -> L51
            goto L1d
        L15:
            r1 = move-exception
            rz1 r2 = freemarker.ext.dom.h.d     // Catch: java.lang.Throwable -> L51
            java.lang.String r3 = "Failed to use Xalan XPath support."
            r2.d(r3, r1)     // Catch: java.lang.Throwable -> L51
        L1d:
            java.lang.Class r1 = freemarker.ext.dom.h.h     // Catch: java.lang.Throwable -> L51
            if (r1 != 0) goto L36
            j()     // Catch: java.lang.IllegalAccessError -> L25 java.lang.Exception -> L2e java.lang.Throwable -> L51
            goto L36
        L25:
            r1 = move-exception
            rz1 r2 = freemarker.ext.dom.h.d     // Catch: java.lang.Throwable -> L51
            java.lang.String r3 = "Failed to use Sun internal XPath support. Tip: On Java 9+, you may need Xalan or Jaxen+Saxpath."
            r2.d(r3, r1)     // Catch: java.lang.Throwable -> L51
            goto L36
        L2e:
            r1 = move-exception
            rz1 r2 = freemarker.ext.dom.h.d     // Catch: java.lang.Throwable -> L51
            java.lang.String r3 = "Failed to use Sun internal XPath support."
            r2.d(r3, r1)     // Catch: java.lang.Throwable -> L51
        L36:
            java.lang.Class r1 = freemarker.ext.dom.h.h     // Catch: java.lang.Throwable -> L51
            if (r1 != 0) goto L4f
            h()     // Catch: java.lang.IllegalAccessError -> L3e java.lang.Exception -> L47 java.lang.ClassNotFoundException -> L4f java.lang.Throwable -> L51
            goto L4f
        L3e:
            r1 = move-exception
            rz1 r2 = freemarker.ext.dom.h.d     // Catch: java.lang.Throwable -> L51
            java.lang.String r3 = "Failed to use Jaxen XPath support."
            r2.d(r3, r1)     // Catch: java.lang.Throwable -> L51
            goto L4f
        L47:
            r1 = move-exception
            rz1 r2 = freemarker.ext.dom.h.d     // Catch: java.lang.Throwable -> L51
            java.lang.String r3 = "Failed to use Jaxen XPath support."
            r2.d(r3, r1)     // Catch: java.lang.Throwable -> L51
        L4f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L51
            return
        L51:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L51
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.ext.dom.h.g():void");
    }

    public static void h() throws Exception {
        Class.forName("org.jaxen.dom.DOMXPath");
        int i = g.h;
        g = (xg4) g.class.newInstance();
        synchronized (e) {
            h = g.class;
        }
        d.c("Using Jaxen classes for XPath support");
    }

    public static void j() throws Exception {
        Class.forName("com.sun.org.apache.xpath.internal.XPath");
        int i = k.f21294c;
        synchronized (e) {
            h = k.class;
        }
        d.c("Using Sun's internal Xalan classes for XPath support");
    }

    public static void m() throws Exception {
        Class.forName("org.apache.xpath.XPath");
        int i = l.f21297c;
        synchronized (e) {
            h = l.class;
        }
        d.c("Using Xalan classes for XPath support");
    }

    public static h n(Node node) {
        if (node == null) {
            return null;
        }
        switch (node.getNodeType()) {
            case 1:
                return new f((Element) node);
            case 2:
                return new a((Attr) node);
            case 3:
            case 4:
            case 8:
                return new b((CharacterData) node);
            case 5:
            case 6:
            default:
                return null;
            case 7:
                return new j((ProcessingInstruction) node);
            case 9:
                return new c((Document) node);
            case 10:
                return new d((DocumentType) node);
        }
    }

    String b() throws TemplateModelException {
        return getNodeName();
    }

    xg4 e() {
        xg4 xg4Var;
        Class cls;
        xg4 xg4Var2;
        xg4 xg4Var3 = g;
        if (xg4Var3 != null) {
            return xg4Var3;
        }
        Document ownerDocument = this.f21287a.getOwnerDocument();
        if (ownerDocument == null) {
            ownerDocument = (Document) this.f21287a;
        }
        synchronized (ownerDocument) {
            Map map = f;
            WeakReference weakReference = (WeakReference) map.get(ownerDocument);
            xg4Var = weakReference != null ? (xg4) weakReference.get() : null;
            if (xg4Var == null && (cls = h) != null) {
                try {
                    xg4Var2 = (xg4) cls.newInstance();
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    map.put(ownerDocument, new WeakReference(xg4Var2));
                    xg4Var = xg4Var2;
                } catch (Exception e3) {
                    e = e3;
                    xg4Var = xg4Var2;
                    d.g("Error instantiating xpathSupport class", e);
                }
            }
        }
        return xg4Var;
    }

    public boolean equals(Object obj) {
        return obj != null && obj.getClass() == getClass() && ((h) obj).f21287a.equals(this.f21287a);
    }

    @Override // defpackage.vj4
    public Object[] explainTypeError(Class[] clsArr) {
        for (Class cls : clsArr) {
            if (pt3.class.isAssignableFrom(cls) || lu3.class.isAssignableFrom(cls) || freemarker.template.j.class.isAssignableFrom(cls)) {
                return new Object[]{"XML node values are always strings (text), that is, they can't be used as number, date/time/datetime or boolean without explicit conversion (such as someNode?number, someNode?datetime.xs, someNode?date.xs, someNode?time.xs, someNode?boolean)."};
            }
        }
        return null;
    }

    @Override // defpackage.ou3
    public final freemarker.template.l get(int i) {
        if (i == 0) {
            return this;
        }
        return null;
    }

    public freemarker.template.l get(String str) throws TemplateModelException {
        if (!str.startsWith("@@")) {
            xg4 xg4VarE = e();
            if (xg4VarE != null) {
                return xg4VarE.a(this.f21287a, str);
            }
            throw new TemplateModelException("No XPath support is available (add Apache Xalan or Jaxen as dependency). This is either malformed, or an XPath expression: " + str);
        }
        if (str.equals(AtAtKey.TEXT.getKey())) {
            return new SimpleScalar(d(this.f21287a));
        }
        if (str.equals(AtAtKey.NAMESPACE.getKey())) {
            String namespaceURI = this.f21287a.getNamespaceURI();
            if (namespaceURI == null) {
                return null;
            }
            return new SimpleScalar(namespaceURI);
        }
        if (str.equals(AtAtKey.LOCAL_NAME.getKey())) {
            String localName = this.f21287a.getLocalName();
            if (localName == null) {
                localName = getNodeName();
            }
            return new SimpleScalar(localName);
        }
        if (str.equals(AtAtKey.MARKUP.getKey())) {
            StringBuilder sb = new StringBuilder();
            new i(this.f21287a).f(this.f21287a, sb);
            return new SimpleScalar(sb.toString());
        }
        if (str.equals(AtAtKey.NESTED_MARKUP.getKey())) {
            StringBuilder sb2 = new StringBuilder();
            new i(this.f21287a).g(this.f21287a.getChildNodes(), sb2);
            return new SimpleScalar(sb2.toString());
        }
        if (str.equals(AtAtKey.QNAME.getKey())) {
            String strB = b();
            if (strB != null) {
                return new SimpleScalar(strB);
            }
            return null;
        }
        if (!AtAtKey.containsKey(str)) {
            throw new TemplateModelException("Unsupported @@ key: " + str);
        }
        throw new TemplateModelException("\"" + str + "\" is not supported for an XML node of type \"" + getNodeType() + "\".");
    }

    @Override // defpackage.e5
    public Object getAdaptedObject(Class cls) {
        return this.f21287a;
    }

    @Override // defpackage.hu3
    public ou3 getChildNodes() {
        if (this.f21288b == null) {
            this.f21288b = new NodeListModel(this.f21287a.getChildNodes(), this);
        }
        return this.f21288b;
    }

    @Override // defpackage.iu3
    public iu3 getNextSibling() throws TemplateModelException {
        return n(this.f21287a.getNextSibling());
    }

    @Override // defpackage.hu3
    public final String getNodeType() throws TemplateModelException {
        short nodeType = this.f21287a.getNodeType();
        switch (nodeType) {
            case 1:
                return "element";
            case 2:
                return "attribute";
            case 3:
            case 4:
                return "text";
            case 5:
                return "entity_reference";
            case 6:
                return "entity";
            case 7:
                return "pi";
            case 8:
                return "comment";
            case 9:
                return "document";
            case 10:
                return "document_type";
            case 11:
                return "document_fragment";
            case 12:
                return "notation";
            default:
                throw new TemplateModelException("Unknown node type: " + ((int) nodeType) + ". This should be impossible!");
        }
    }

    @Override // defpackage.hu3
    public hu3 getParentNode() {
        if (this.f21289c == null) {
            Node parentNode = this.f21287a.getParentNode();
            if (parentNode == null) {
                Node node = this.f21287a;
                if (node instanceof Attr) {
                    parentNode = ((Attr) node).getOwnerElement();
                }
            }
            this.f21289c = n(parentNode);
        }
        return this.f21289c;
    }

    @Override // defpackage.iu3
    public iu3 getPreviousSibling() throws TemplateModelException {
        return n(this.f21287a.getPreviousSibling());
    }

    @Override // defpackage.rg4
    public Object getWrappedObject() {
        return this.f21287a;
    }

    public final int hashCode() {
        return this.f21287a.hashCode();
    }

    @Override // defpackage.hu3
    public String l() {
        short nodeType = this.f21287a.getNodeType();
        if (nodeType != 2 && nodeType != 1) {
            return null;
        }
        String namespaceURI = this.f21287a.getNamespaceURI();
        if (namespaceURI == null && nodeType == 1) {
            return "";
        }
        if ("".equals(namespaceURI) && nodeType == 2) {
            return null;
        }
        return namespaceURI;
    }

    @Override // defpackage.ou3
    public final int size() {
        return 1;
    }
}
