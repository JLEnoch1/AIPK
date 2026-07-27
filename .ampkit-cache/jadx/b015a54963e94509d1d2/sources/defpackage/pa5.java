package defpackage;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes6.dex */
public abstract class pa5 implements wx4 {
    public byte[] a(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        if (str.equals("DER")) {
            byteArrayOutputStream = new ByteArrayOutputStream();
            new bj5(byteArrayOutputStream).f(this);
        } else {
            if (!str.equals("DL")) {
                return e();
            }
            byteArrayOutputStream = new ByteArrayOutputStream();
            new n65(byteArrayOutputStream).f(this);
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // defpackage.wx4
    public abstract vd5 b();

    public byte[] e() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new pd5(byteArrayOutputStream).f(this);
        return byteArrayOutputStream.toByteArray();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wx4) {
            return b().equals(((wx4) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return b().hashCode();
    }
}
