package freemarker.ext.beans;

import defpackage.nl2;
import freemarker.template.TemplateModelException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class f0 extends i0 {
    f0(boolean z) {
        super(z);
    }

    @Override // freemarker.ext.beans.i0
    void b(Class[] clsArr, int[] iArr) {
    }

    @Override // freemarker.ext.beans.i0
    z e(List list, f fVar) throws TemplateModelException {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        int size = list.size();
        Class<?>[][] clsArrI = i();
        if (clsArrI.length <= size) {
            return t.d;
        }
        Class<?>[] clsArr = clsArrI[size];
        if (clsArr == null) {
            return t.d;
        }
        Object[] objArr = new Object[size];
        int[] iArrH = h(size);
        if (iArrH == i0.f) {
            iArrH = null;
        }
        Iterator it = list.iterator();
        for (int i = 0; i < size; i++) {
            Object objM = fVar.M((freemarker.template.l) it.next(), clsArr[i], iArrH != null ? iArrH[i] : 0);
            if (objM == nl2.f24598a) {
                return t.f(i + 1);
            }
            objArr[i] = objM;
        }
        y yVarF = f(objArr, false);
        if (!(yVarF instanceof j)) {
            return t.b((s) yVarF, objArr);
        }
        j jVar = (j) yVarF;
        if (!this.e) {
            f.j(jVar.b(), objArr);
        } else if (iArrH != null) {
            c(objArr, jVar.b(), iArrH);
        }
        return new a0(jVar, objArr);
    }

    @Override // freemarker.ext.beans.i0
    Class[] k(j jVar) {
        return jVar.b();
    }
}
