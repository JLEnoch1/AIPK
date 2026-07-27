package freemarker.ext.beans;

import freemarker.template.TemplateModelException;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class y0 extends l {
    public y0(f fVar) {
        super(fVar);
    }

    @Override // freemarker.ext.beans.l
    protected freemarker.template.l d(Class cls) {
        Object[] enumConstants = cls.getEnumConstants();
        if (enumConstants == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : enumConstants) {
            Enum r2 = (Enum) obj;
            linkedHashMap.put(r2.name(), r2);
        }
        return new p0(linkedHashMap, g());
    }

    @Override // freemarker.ext.beans.l, defpackage.ut3
    public /* bridge */ /* synthetic */ freemarker.template.l get(String str) throws TemplateModelException {
        return super.get(str);
    }

    @Override // freemarker.ext.beans.l, defpackage.ut3
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }
}
