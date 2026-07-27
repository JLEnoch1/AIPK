package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class bh5 extends wd5 {
    public static bh5 f(byte[] bArr) throws IOException {
        dc5 dc5Var = new dc5(bArr);
        try {
            bh5 bh5VarH = dc5Var.h();
            if (dc5Var.available() == 0) {
                return bh5VarH;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException unused) {
            throw new IOException("cannot recognise object in stream");
        }
    }

    @Override // defpackage.wd5, defpackage.l65
    public bh5 b() {
        return this;
    }

    @Override // defpackage.wd5
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l65) && j(((l65) obj).b());
    }

    public abstract void i(tg5 tg5Var);

    public abstract boolean j(bh5 bh5Var);

    public abstract int k();

    public abstract boolean l();

    public bh5 m() {
        return this;
    }

    public bh5 n() {
        return this;
    }
}
