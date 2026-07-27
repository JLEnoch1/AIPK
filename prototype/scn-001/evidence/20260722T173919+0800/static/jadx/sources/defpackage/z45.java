package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

/* JADX INFO: loaded from: classes5.dex */
public class z45 extends xe5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public xe5[] f28620b;

    public class a implements Enumeration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f28621a = 0;

        public a() {
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f28621a < z45.this.f28620b.length;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            xe5[] xe5VarArr = z45.this.f28620b;
            int i = this.f28621a;
            this.f28621a = i + 1;
            return xe5VarArr[i];
        }
    }

    public z45(byte[] bArr) {
        super(bArr);
    }

    public static byte[] p(xe5[] xe5VarArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i = 0; i != xe5VarArr.length; i++) {
            try {
                byteArrayOutputStream.write(((am5) xe5VarArr[i]).f27746a);
            } catch (IOException e) {
                StringBuilder sbA = ko4.a("exception converting octets ");
                sbA.append(e.toString());
                throw new IllegalArgumentException(sbA.toString());
            } catch (ClassCastException unused) {
                throw new IllegalArgumentException(xe5VarArr[i].getClass().getName() + " found in input should only contain DEROctetString");
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        tg5Var.b(36);
        tg5Var.b(128);
        Enumeration enumerationS = s();
        while (enumerationS.hasMoreElements()) {
            tg5Var.f((l65) enumerationS.nextElement());
        }
        tg5Var.b(0);
        tg5Var.b(0);
    }

    @Override // defpackage.bh5
    public int k() {
        Enumeration enumerationS = s();
        int iK = 0;
        while (enumerationS.hasMoreElements()) {
            iK += ((l65) enumerationS.nextElement()).b().k();
        }
        return iK + 2 + 2;
    }

    @Override // defpackage.bh5
    public boolean l() {
        return true;
    }

    @Override // defpackage.xe5
    public byte[] o() {
        return this.f27746a;
    }

    public Enumeration s() {
        if (this.f28620b != null) {
            return new a();
        }
        Vector vector = new Vector();
        int i = 0;
        while (true) {
            byte[] bArr = this.f27746a;
            if (i >= bArr.length) {
                return vector.elements();
            }
            int i2 = i + 1000;
            int length = (i2 > bArr.length ? bArr.length : i2) - i;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, i, bArr2, 0, length);
            vector.addElement(new am5(bArr2));
            i = i2;
        }
    }

    public z45(xe5[] xe5VarArr) {
        super(p(xe5VarArr));
        this.f28620b = xe5VarArr;
    }
}
