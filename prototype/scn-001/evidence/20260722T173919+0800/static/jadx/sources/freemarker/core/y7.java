package freemarker.core;

import defpackage.lu3;
import defpackage.pt3;
import freemarker.template.TemplateModelException;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public final class y7 {
    public static Date a(pt3 pt3Var) throws TemplateModelException {
        Date dateK = pt3Var.k();
        if (dateK != null) {
            return dateK;
        }
        throw d5.r(Date.class, pt3Var, null);
    }

    public static Number b(lu3 lu3Var) throws TemplateModelException, UnformattableValueException {
        Number asNumber = lu3Var.getAsNumber();
        if (asNumber != null) {
            return asNumber;
        }
        throw d5.r(Number.class, lu3Var, null);
    }
}
