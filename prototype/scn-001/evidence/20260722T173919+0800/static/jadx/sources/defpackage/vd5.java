package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class vd5 extends pa5 {
    public static vd5 f(byte[] bArr) throws IOException {
        try {
            return new o65(bArr).h();
        } catch (ClassCastException unused) {
            throw new IOException("cannot recognise object in stream");
        }
    }

    @Override // defpackage.pa5, defpackage.wx4
    public vd5 b() {
        return this;
    }

    @Override // defpackage.pa5
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wx4) && h(((wx4) obj).b());
    }

    public abstract void g(pd5 pd5Var);

    public abstract boolean h(vd5 vd5Var);

    abstract int i();

    abstract boolean j();

    public vd5 k() {
        return this;
    }

    public vd5 l() {
        return this;
    }
}
