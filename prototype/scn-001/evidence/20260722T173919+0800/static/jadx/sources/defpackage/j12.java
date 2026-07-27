package defpackage;

import defpackage.zt3;
import freemarker.template.TemplateModelException;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes5.dex */
public abstract class j12<MO extends zt3> extends ap2 {
    protected j12() {
    }

    public abstract MO e(MO mo, MO mo2) throws TemplateModelException;

    public abstract String f(String str) throws TemplateModelException;

    public abstract MO g(String str) throws TemplateModelException;

    public abstract MO h(String str) throws TemplateModelException;

    public abstract String i(MO mo) throws TemplateModelException;

    public abstract String j(MO mo) throws TemplateModelException;

    public abstract boolean k();

    public abstract boolean l(MO mo) throws TemplateModelException;

    public abstract boolean m(String str) throws TemplateModelException;

    public abstract void n(MO mo, Writer writer) throws TemplateModelException, IOException;

    public abstract void o(String str, Writer writer) throws TemplateModelException, IOException;
}
