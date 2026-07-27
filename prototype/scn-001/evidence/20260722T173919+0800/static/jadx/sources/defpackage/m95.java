package defpackage;

import com.icinfo.bouncycastle.asn1.ASN1ParsingException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class m95 extends vd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f24137c;

    public m95(int i, q25 q25Var) {
        this.f24136b = i;
        this.f24135a = true;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i2 = 0; i2 != q25Var.a(); i2++) {
            try {
                byteArrayOutputStream.write(((pa5) q25Var.b(i2)).a("DER"));
            } catch (IOException e) {
                throw new ASN1ParsingException("malformed object: " + e, e);
            }
        }
        this.f24137c = byteArrayOutputStream.toByteArray();
    }

    public m95(boolean z, int i, byte[] bArr) {
        this.f24135a = z;
        this.f24136b = i;
        this.f24137c = bArr;
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        pd5Var.d(this.f24135a ? 96 : 64, this.f24136b, this.f24137c);
    }

    @Override // defpackage.vd5
    public boolean h(vd5 vd5Var) {
        if (!(vd5Var instanceof m95)) {
            return false;
        }
        m95 m95Var = (m95) vd5Var;
        return this.f24135a == m95Var.f24135a && this.f24136b == m95Var.f24136b && ip4.b(this.f24137c, m95Var.f24137c);
    }

    @Override // defpackage.pa5
    public int hashCode() {
        boolean z = this.f24135a;
        return ((z ? 1 : 0) ^ this.f24136b) ^ ip4.d(this.f24137c);
    }

    @Override // defpackage.vd5
    public int i() {
        return ue5.a(this.f24137c.length) + ue5.c(this.f24136b) + this.f24137c.length;
    }

    @Override // defpackage.vd5
    public boolean j() {
        return this.f24135a;
    }
}
