package defpackage;

import freemarker.template.TemplateModelException;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes5.dex */
public final class qz extends vz<lt3> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j12 f25759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j12 f25760c;

    public qz(j12 j12Var, j12 j12Var2) {
        this(null, j12Var, j12Var2);
    }

    @Override // defpackage.ap2
    public String a() {
        return this.f25759b.a();
    }

    @Override // defpackage.ap2
    public String b() {
        return this.f25758a;
    }

    @Override // defpackage.vz, defpackage.ap2
    public boolean c() {
        return this.f25759b.c();
    }

    @Override // defpackage.j12
    public String f(String str) throws TemplateModelException {
        return this.f25759b.f(this.f25760c.f(str));
    }

    @Override // defpackage.vz, defpackage.j12
    public boolean k() {
        return this.f25759b.k();
    }

    @Override // defpackage.j12
    public boolean m(String str) throws TemplateModelException {
        return this.f25759b.m(str);
    }

    @Override // defpackage.vz, defpackage.j12
    public void o(String str, Writer writer) throws TemplateModelException, IOException {
        this.f25759b.o(this.f25760c.f(str), writer);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.vz
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public lt3 v(String str, String str2) {
        return new lt3(str, str2, this);
    }

    public qz(String str, j12 j12Var, j12 j12Var2) {
        String str2;
        if (str != null) {
            str2 = null;
        } else {
            str2 = j12Var.b() + "{" + j12Var2.b() + "}";
        }
        this.f25758a = str2;
        this.f25759b = j12Var;
        this.f25760c = j12Var2;
    }
}
