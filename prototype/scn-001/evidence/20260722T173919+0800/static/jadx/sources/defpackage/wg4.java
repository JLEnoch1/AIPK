package defpackage;

import freemarker.template.TemplateModelException;
import java.io.IOException;
import java.io.Writer;
import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes5.dex */
public class wg4 extends vz<uu3> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final wg4 f27412a = new wg4();

    protected wg4() {
    }

    @Override // defpackage.ap2
    public String a() {
        return Headers.VALUE_APPLICATION_XML;
    }

    @Override // defpackage.ap2
    public String b() {
        return "XML";
    }

    @Override // defpackage.j12
    public String f(String str) {
        return iq3.l(str);
    }

    @Override // defpackage.j12
    public boolean m(String str) {
        return str.equals("xml");
    }

    @Override // defpackage.vz, defpackage.j12
    public void o(String str, Writer writer) throws TemplateModelException, IOException {
        iq3.m(str, writer);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.vz
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public uu3 v(String str, String str2) {
        return new uu3(str, str2);
    }
}
