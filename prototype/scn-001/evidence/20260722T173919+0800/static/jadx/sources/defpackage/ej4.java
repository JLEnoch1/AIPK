package defpackage;

import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
public class ej4 extends aj4 {
    public ej4(TemplateException templateException) {
        super(templateException);
    }

    @Override // defpackage.aj4
    protected String a(Object obj) {
        return ((TemplateException) obj).getMessageWithoutStackTop();
    }
}
