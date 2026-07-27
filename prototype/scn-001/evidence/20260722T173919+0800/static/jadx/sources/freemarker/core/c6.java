package freemarker.core;

import defpackage.lu3;
import freemarker.template.TemplateModelException;
import java.text.NumberFormat;

/* JADX INFO: loaded from: classes5.dex */
final class c6 extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f21035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NumberFormat f21036b;

    public c6(NumberFormat numberFormat, String str) {
        this.f21035a = str;
        this.f21036b = numberFormat;
    }

    @Override // defpackage.ru3
    public String a() {
        return this.f21035a;
    }

    @Override // defpackage.ju3
    public String c(lu3 lu3Var) throws UnformattableValueException, TemplateModelException {
        return e(y7.b(lu3Var));
    }

    @Override // defpackage.ju3
    public boolean d() {
        return true;
    }

    @Override // freemarker.core.i
    String e(Number number) throws UnformattableValueException {
        try {
            return this.f21036b.format(number);
        } catch (ArithmeticException e) {
            throw new UnformattableValueException("This format can't format the " + number + " number. Reason: " + e.getMessage(), e);
        }
    }
}
