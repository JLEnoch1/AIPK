package defpackage;

import freemarker.cache.TemplateConfigurationFactoryException;
import freemarker.core.v7;
import freemarker.template.a;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class x72 extends mt3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final mt3[] f27669b;

    @Override // defpackage.mt3
    public v7 a(String str, Object obj) throws IOException, TemplateConfigurationFactoryException {
        v7 v7Var = null;
        v7 v7Var2 = null;
        for (mt3 mt3Var : this.f27669b) {
            v7 v7VarA = mt3Var.a(str, obj);
            if (v7VarA != null) {
                if (v7Var == null) {
                    v7Var = v7VarA;
                } else {
                    if (v7Var2 == null) {
                        a aVarB = b();
                        if (aVarB == null) {
                            throw new IllegalStateException("The TemplateConfigurationFactory wasn't associated to a Configuration yet.");
                        }
                        v7 v7Var3 = new v7();
                        v7Var3.i2(aVarB);
                        v7Var3.a2(v7Var);
                        v7Var = v7Var3;
                        v7Var2 = v7Var;
                    }
                    v7Var2.a2(v7VarA);
                }
            }
        }
        return v7Var;
    }
}
