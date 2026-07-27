package defpackage;

import freemarker.core.Environment;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class uz1 implements xg {
    private static final rz1 d = rz1.j("freemarker.runtime");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f26947c;

    public uz1(boolean z) {
        this.f26947c = z;
    }

    @Override // defpackage.xg
    public void a(TemplateException templateException, Environment environment) {
        if (this.f26947c) {
            d.z("Error executing FreeMarker template part in the #attempt block", templateException);
        } else {
            d.g("Error executing FreeMarker template part in the #attempt block", templateException);
        }
    }
}
