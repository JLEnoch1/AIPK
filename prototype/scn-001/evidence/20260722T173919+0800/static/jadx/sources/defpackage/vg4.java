package defpackage;

import freemarker.template.TemplateModelException;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes5.dex */
public class vg4 extends wg4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final vg4 f27099b = new vg4();

    protected vg4() {
    }

    @Override // defpackage.wg4, defpackage.ap2
    public String a() {
        return "application/xhtml+xml";
    }

    @Override // defpackage.wg4, defpackage.ap2
    public String b() {
        return "XHTML";
    }

    @Override // defpackage.wg4, defpackage.j12
    public String f(String str) {
        return iq3.j(str);
    }

    @Override // defpackage.wg4, defpackage.j12
    public boolean m(String str) {
        return str.equals("html") || str.equals("xml") || str.equals("xhtml");
    }

    @Override // defpackage.wg4, defpackage.vz, defpackage.j12
    public void o(String str, Writer writer) throws TemplateModelException, IOException {
        iq3.k(str, writer);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.wg4
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public tu3 v(String str, String str2) {
        return new tu3(str, str2);
    }
}
