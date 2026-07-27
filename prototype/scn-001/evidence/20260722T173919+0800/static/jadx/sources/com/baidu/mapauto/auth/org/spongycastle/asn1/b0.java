package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n[] f5218b;

    public class a implements Enumeration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5219a = 0;

        public a() {
        }

        @Override // java.util.Enumeration
        public final boolean hasMoreElements() {
            return this.f5219a < b0.this.f5218b.length;
        }

        @Override // java.util.Enumeration
        public final Object nextElement() {
            n[] nVarArr = b0.this.f5218b;
            int i = this.f5219a;
            this.f5219a = i + 1;
            return nVarArr[i];
        }
    }

    public b0(byte[] bArr) {
        super(bArr);
    }

    public b0(n[] nVarArr) {
        super(a(nVarArr));
        this.f5218b = nVarArr;
    }

    public static byte[] a(n[] nVarArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i = 0; i != nVarArr.length; i++) {
            try {
                byteArrayOutputStream.write(((v0) nVarArr[i]).f5258a);
            } catch (IOException e) {
                StringBuilder sbA = com.baidu.mapauto.auth.a.a("exception converting octets ");
                sbA.append(e.toString());
                throw new IllegalArgumentException(sbA.toString());
            } catch (ClassCastException unused) {
                throw new IllegalArgumentException(nVarArr[i].getClass().getName() + " found in input should only contain DEROctetString");
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) throws IOException {
        pVar.a(36);
        pVar.a(128);
        Enumeration enumerationJ = j();
        while (enumerationJ.hasMoreElements()) {
            pVar.a((d) enumerationJ.nextElement());
        }
        pVar.a(0);
        pVar.a(0);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() throws IOException {
        Enumeration enumerationJ = j();
        int iE = 0;
        while (enumerationJ.hasMoreElements()) {
            iE += ((d) enumerationJ.nextElement()).c().e();
        }
        return iE + 2 + 2;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return true;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.n
    public final byte[] i() {
        return this.f5258a;
    }

    public final Enumeration j() {
        if (this.f5218b != null) {
            return new a();
        }
        Vector vector = new Vector();
        int i = 0;
        while (true) {
            byte[] bArr = this.f5258a;
            if (i >= bArr.length) {
                return vector.elements();
            }
            int i2 = i + 1000;
            int length = (i2 > bArr.length ? bArr.length : i2) - i;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, i, bArr2, 0, length);
            vector.addElement(new v0(bArr2));
            i = i2;
        }
    }
}
