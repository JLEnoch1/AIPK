package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class wd5 implements l65 {
    public byte[] a(String str) {
        if (str.equals("DER")) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            new rt4(byteArrayOutputStream).f(this);
            return byteArrayOutputStream.toByteArray();
        }
        if (!str.equals("DL")) {
            return e();
        }
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        new ud5(byteArrayOutputStream2).f(this);
        return byteArrayOutputStream2.toByteArray();
    }

    @Override // defpackage.l65
    public abstract bh5 b();

    public byte[] e() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new tg5(byteArrayOutputStream).f(this);
        return byteArrayOutputStream.toByteArray();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l65) {
            return b().equals(((l65) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return b().hashCode();
    }
}
