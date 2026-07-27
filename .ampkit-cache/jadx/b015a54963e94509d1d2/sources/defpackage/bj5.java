package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class bj5 extends pd5 {
    public bj5(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // defpackage.pd5
    public pd5 a() {
        return this;
    }

    @Override // defpackage.pd5
    public void f(wx4 wx4Var) {
        if (wx4Var == null) {
            throw new IOException("null object detected");
        }
        wx4Var.b().k().g(this);
    }

    @Override // defpackage.pd5
    public pd5 h() {
        return this;
    }
}
