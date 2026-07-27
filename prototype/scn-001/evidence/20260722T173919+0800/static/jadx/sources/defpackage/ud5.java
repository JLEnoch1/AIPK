package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class ud5 extends tg5 {
    public ud5(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // defpackage.tg5
    public void f(l65 l65Var) {
        if (l65Var == null) {
            throw new IOException("null object detected");
        }
        l65Var.b().n().i(this);
    }
}
