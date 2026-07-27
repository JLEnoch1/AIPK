package freemarker.core;

import defpackage.du3;
import defpackage.jt3;
import defpackage.kt3;
import defpackage.ou3;
import freemarker.template.TemplateModelException;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class CollectionAndSequence implements jt3, ou3, Serializable {
    private jt3 collection;
    private ArrayList<freemarker.template.l> data;
    private ou3 sequence;

    public CollectionAndSequence(jt3 jt3Var) {
        this.collection = jt3Var;
    }

    private void initSequence() throws TemplateModelException {
        if (this.data == null) {
            this.data = new ArrayList<>();
            du3 it = this.collection.iterator();
            while (it.hasNext()) {
                this.data.add(it.next());
            }
        }
    }

    @Override // defpackage.ou3
    public freemarker.template.l get(int i) throws TemplateModelException {
        ou3 ou3Var = this.sequence;
        if (ou3Var != null) {
            return ou3Var.get(i);
        }
        initSequence();
        return this.data.get(i);
    }

    @Override // defpackage.jt3
    public du3 iterator() throws TemplateModelException {
        jt3 jt3Var = this.collection;
        return jt3Var != null ? jt3Var.iterator() : new p7(this.sequence);
    }

    @Override // defpackage.ou3
    public int size() throws TemplateModelException {
        ou3 ou3Var = this.sequence;
        if (ou3Var != null) {
            return ou3Var.size();
        }
        jt3 jt3Var = this.collection;
        if (jt3Var instanceof kt3) {
            return ((kt3) jt3Var).size();
        }
        initSequence();
        return this.data.size();
    }

    public CollectionAndSequence(ou3 ou3Var) {
        this.sequence = ou3Var;
    }
}
