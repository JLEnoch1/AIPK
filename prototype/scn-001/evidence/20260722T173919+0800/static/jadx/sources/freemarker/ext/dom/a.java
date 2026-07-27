package freemarker.ext.dom;

import com.xiaomi.mipush.sdk.Constants;
import defpackage.nu3;
import freemarker.core.Environment;
import org.w3c.dom.Attr;

/* JADX INFO: loaded from: classes5.dex */
class a extends h implements nu3 {
    public a(Attr attr) {
        super(attr);
    }

    @Override // freemarker.ext.dom.h
    String b() {
        String namespaceURI = this.f21287a.getNamespaceURI();
        if (namespaceURI == null || namespaceURI.equals("")) {
            return this.f21287a.getNodeName();
        }
        Environment environmentF2 = Environment.f2();
        String strL2 = namespaceURI.equals(environmentF2.n2()) ? "D" : environmentF2.L2(namespaceURI);
        if (strL2 == null) {
            return null;
        }
        return strL2 + Constants.COLON_SEPARATOR + this.f21287a.getLocalName();
    }

    @Override // defpackage.nu3
    public String getAsString() {
        return ((Attr) this.f21287a).getValue();
    }

    @Override // defpackage.hu3
    public String getNodeName() {
        String localName = this.f21287a.getLocalName();
        return (localName == null || localName.equals("")) ? this.f21287a.getNodeName() : localName;
    }

    @Override // defpackage.ut3
    public boolean isEmpty() {
        return true;
    }
}
