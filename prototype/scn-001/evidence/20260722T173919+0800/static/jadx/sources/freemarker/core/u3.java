package freemarker.core;

import defpackage.au3;
import defpackage.nu3;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.io.UnsupportedEncodingException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
abstract class u3 implements nu3, au3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final o f21167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final String f21168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Environment f21169c;
    private String d;

    protected u3(o oVar, String str, Environment environment) {
        this.f21167a = oVar;
        this.f21168b = str;
        this.f21169c = environment;
    }

    protected abstract String b(String str) throws UnsupportedEncodingException;

    @Override // defpackage.au3
    public Object exec(List list) throws TemplateModelException {
        this.f21167a.d0(list.size(), 1);
        try {
            return new SimpleScalar(b((String) list.get(0)));
        } catch (UnsupportedEncodingException e) {
            throw new _TemplateModelException(e, "Failed to execute URL encoding.");
        }
    }

    @Override // defpackage.nu3
    public String getAsString() throws TemplateModelException {
        if (this.d == null) {
            String strO2 = this.f21169c.o2();
            if (strO2 == null) {
                throw new _TemplateModelException("To do URL encoding, the framework that encloses FreeMarker must specify the \"", "output_encoding", "\" setting or the \"", "url_escaping_charset", "\" setting, so ask the programmers to set them. Or, as a last chance, you can set the url_encoding_charset setting in the template, e.g. <#setting ", "url_escaping_charset", "='ISO-8859-1'>, or give the charset explicitly to the built-in, e.g. foo?url('ISO-8859-1').");
            }
            try {
                this.d = b(strO2);
            } catch (UnsupportedEncodingException e) {
                throw new _TemplateModelException(e, "Failed to execute URL encoding.");
            }
        }
        return this.d;
    }
}
