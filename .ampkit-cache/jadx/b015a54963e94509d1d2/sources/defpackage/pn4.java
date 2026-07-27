package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

/* JADX INFO: loaded from: classes6.dex */
public class pn4 extends ec5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ec5[] f25287b;

    public class a implements Enumeration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25288a = 0;

        public a() {
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f25288a < pn4.this.f25287b.length;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            ec5[] ec5VarArr = pn4.this.f25287b;
            int i = this.f25288a;
            this.f25288a = i + 1;
            return ec5VarArr[i];
        }
    }

    public pn4(byte[] bArr) {
        super(bArr);
    }

    public pn4(ec5[] ec5VarArr) {
        super(n(ec5VarArr));
        this.f25287b = ec5VarArr;
    }

    public static byte[] n(ec5[] ec5VarArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i = 0; i != ec5VarArr.length; i++) {
            try {
                byteArrayOutputStream.write(((xg5) ec5VarArr[i]).f20454a);
            } catch (IOException e) {
                StringBuilder sbA = ko4.a("exception converting octets ");
                sbA.append(e.toString());
                throw new IllegalArgumentException(sbA.toString());
            } catch (ClassCastException unused) {
                throw new IllegalArgumentException(ec5VarArr[i].getClass().getName() + " found in input should only contain DEROctetString");
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        pd5Var.b(36);
        pd5Var.b(128);
        Enumeration enumerationO = o();
        while (enumerationO.hasMoreElements()) {
            pd5Var.f((wx4) enumerationO.nextElement());
        }
        pd5Var.b(0);
        pd5Var.b(0);
    }

    @Override // defpackage.vd5
    public int i() {
        Enumeration enumerationO = o();
        int i = 0;
        while (enumerationO.hasMoreElements()) {
            i += ((wx4) enumerationO.nextElement()).b().i();
        }
        return i + 2 + 2;
    }

    @Override // defpackage.vd5
    public boolean j() {
        return true;
    }

    @Override // defpackage.ec5
    public byte[] m() {
        return this.f20454a;
    }

    public Enumeration o() {
        if (this.f25287b != null) {
            return new a();
        }
        Vector vector = new Vector();
        int i = 0;
        while (true) {
            byte[] bArr = this.f20454a;
            if (i >= bArr.length) {
                return vector.elements();
            }
            int i2 = i + 1000;
            int length = (i2 > bArr.length ? bArr.length : i2) - i;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, i, bArr2, 0, length);
            vector.addElement(new xg5(bArr2));
            i = i2;
        }
    }
}
