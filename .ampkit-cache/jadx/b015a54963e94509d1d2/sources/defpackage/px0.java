package defpackage;

import freemarker.cache.TemplateConfigurationFactoryException;
import freemarker.core.v7;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class px0 extends mt3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final mt3[] f25365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25366c;
    private String d;

    @Override // defpackage.mt3
    public v7 a(String str, Object obj) throws IOException, TemplateConfigurationFactoryException {
        for (mt3 mt3Var : this.f25365b) {
            v7 v7VarA = mt3Var.a(str, obj);
            if (v7VarA != null) {
                return v7VarA;
            }
        }
        if (this.f25366c) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(px0.class.getSimpleName());
        sb.append(" has found no matching choice for source name ");
        sb.append(iq3.G(str));
        sb.append(". ");
        sb.append(this.d != null ? "Error details: " + this.d : "(Set the noMatchErrorDetails property of the factory bean to give a more specific error message. Set allowNoMatch to true if this shouldn't be an error.)");
        throw new TemplateConfigurationFactoryException(sb.toString());
    }
}
