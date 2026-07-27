package freemarker.ext.dom;

import freemarker.template.TemplateModelException;
import org.w3c.dom.DocumentType;

/* JADX INFO: loaded from: classes5.dex */
class d extends h {
    public d(DocumentType documentType) {
        super(documentType);
    }

    @Override // freemarker.ext.dom.h, defpackage.ut3
    public freemarker.template.l get(String str) throws TemplateModelException {
        throw new TemplateModelException("accessing properties of a DTD is not currently supported");
    }

    @Override // defpackage.hu3
    public String getNodeName() {
        return "@document_type$" + ((DocumentType) this.f21287a).getNodeName();
    }

    @Override // defpackage.ut3
    public boolean isEmpty() {
        return true;
    }
}
