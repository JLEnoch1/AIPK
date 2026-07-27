package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class n65 extends pd5 {
    public n65(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // defpackage.pd5
    public void f(wx4 wx4Var) {
        if (wx4Var == null) {
            throw new IOException("null object detected");
        }
        wx4Var.b().l().g(this);
    }
}
