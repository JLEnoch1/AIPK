package defpackage;

import freemarker.cache.TemplateConfigurationFactoryException;
import freemarker.core.v7;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class e20 extends mt3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final pu3 f20361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v7 f20362c;
    private final mt3 d;

    @Override // defpackage.mt3
    public v7 a(String str, Object obj) throws IOException, TemplateConfigurationFactoryException {
        if (!this.f20361b.a(str, obj)) {
            return null;
        }
        mt3 mt3Var = this.d;
        return mt3Var != null ? mt3Var.a(str, obj) : this.f20362c;
    }
}
