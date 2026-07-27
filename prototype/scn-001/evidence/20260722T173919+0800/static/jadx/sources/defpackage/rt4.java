package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class rt4 extends tg5 {
    public rt4(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // defpackage.tg5
    public tg5 a() {
        return this;
    }

    @Override // defpackage.tg5
    public void f(l65 l65Var) {
        if (l65Var == null) {
            throw new IOException("null object detected");
        }
        l65Var.b().m().i(this);
    }

    @Override // defpackage.tg5
    public tg5 h() {
        return this;
    }
}
