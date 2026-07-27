package defpackage;

import freemarker.ext.beans.f;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.ClassUtil;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class dl2 implements bu3 {
    @Override // defpackage.bu3, defpackage.au3
    public Object exec(List list) throws TemplateModelException {
        if (list.isEmpty()) {
            throw new TemplateModelException("This method must have at least one argument, the name of the class to instantiate.");
        }
        try {
            Class<?> clsD = ClassUtil.d(list.get(0).toString());
            f fVarP = f.p();
            return fVarP.b(fVarP.F(clsD, list.subList(1, list.size())));
        } catch (Exception e) {
            throw new TemplateModelException(e.getMessage());
        }
    }
}
