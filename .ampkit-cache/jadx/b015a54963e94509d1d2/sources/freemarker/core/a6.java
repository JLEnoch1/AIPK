package freemarker.core;

import defpackage.nt3;
import defpackage.pt3;
import freemarker.template.TemplateModelException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
class a6 extends nt3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DateFormat f21022a;

    public a6(DateFormat dateFormat) {
        this.f21022a = dateFormat;
    }

    @Override // defpackage.ru3
    public String a() {
        DateFormat dateFormat = this.f21022a;
        return dateFormat instanceof SimpleDateFormat ? ((SimpleDateFormat) dateFormat).toPattern() : dateFormat.toString();
    }

    @Override // defpackage.nt3
    public String c(pt3 pt3Var) throws TemplateModelException {
        return this.f21022a.format(y7.a(pt3Var));
    }

    @Override // defpackage.nt3
    public boolean d() {
        return true;
    }

    @Override // defpackage.nt3
    public boolean e() {
        return true;
    }

    @Override // defpackage.nt3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Date f(String str, int i) throws UnparsableValueException {
        try {
            return this.f21022a.parse(str);
        } catch (java.text.ParseException e) {
            throw new UnparsableValueException(e.getMessage(), e);
        }
    }
}
