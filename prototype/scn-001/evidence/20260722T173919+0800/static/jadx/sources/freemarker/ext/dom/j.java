package freemarker.ext.dom;

import defpackage.nu3;
import org.w3c.dom.ProcessingInstruction;

/* JADX INFO: loaded from: classes5.dex */
class j extends h implements nu3 {
    public j(ProcessingInstruction processingInstruction) {
        super(processingInstruction);
    }

    @Override // defpackage.nu3
    public String getAsString() {
        return ((ProcessingInstruction) this.f21287a).getData();
    }

    @Override // defpackage.hu3
    public String getNodeName() {
        return "@pi$" + ((ProcessingInstruction) this.f21287a).getTarget();
    }

    @Override // defpackage.ut3
    public boolean isEmpty() {
        return true;
    }
}
