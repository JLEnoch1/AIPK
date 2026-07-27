package defpackage;

import freemarker.template.TemplateModelException;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes5.dex */
public class s33 extends vz<mu3> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s33 f26078a = new s33();

    protected s33() {
    }

    @Override // defpackage.ap2
    public String a() {
        return "application/rtf";
    }

    @Override // defpackage.ap2
    public String b() {
        return "RTF";
    }

    @Override // defpackage.j12
    public String f(String str) {
        return iq3.e(str);
    }

    @Override // defpackage.j12
    public boolean m(String str) {
        return str.equals("rtf");
    }

    @Override // defpackage.vz, defpackage.j12
    public void o(String str, Writer writer) throws TemplateModelException, IOException {
        iq3.f(str, writer);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.vz
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public mu3 v(String str, String str2) {
        return new mu3(str, str2);
    }
}
