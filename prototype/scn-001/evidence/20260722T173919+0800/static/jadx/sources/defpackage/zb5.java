package defpackage;

import com.umeng.analytics.pro.ei;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class zb5 extends vd5 implements yh5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final char[] f28664c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f28665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28666b;

    public zb5(wx4 wx4Var) {
        this.f28665a = wx4Var.b().a("DER");
        this.f28666b = 0;
    }

    public zb5(byte[] bArr, int i) {
        this.f28665a = bArr;
        this.f28666b = i;
    }

    @Override // defpackage.yh5
    public String c() {
        StringBuffer stringBuffer = new StringBuffer("#");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new pd5(byteArrayOutputStream).f(this);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            for (int i = 0; i != byteArray.length; i++) {
                char[] cArr = f28664c;
                stringBuffer.append(cArr[(byteArray[i] >>> 4) & 15]);
                stringBuffer.append(cArr[byteArray[i] & ei.m]);
            }
            return stringBuffer.toString();
        } catch (IOException unused) {
            throw new RuntimeException("internal error encoding BitString");
        }
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        byte[] bArr = this.f28665a;
        int length = bArr.length + 1;
        byte[] bArr2 = new byte[length];
        bArr2[0] = (byte) this.f28666b;
        System.arraycopy(bArr, 0, bArr2, 1, length - 1);
        pd5Var.e(3, bArr2);
    }

    @Override // defpackage.vd5
    public boolean h(vd5 vd5Var) {
        if (!(vd5Var instanceof zb5)) {
            return false;
        }
        zb5 zb5Var = (zb5) vd5Var;
        return this.f28666b == zb5Var.f28666b && ip4.b(this.f28665a, zb5Var.f28665a);
    }

    @Override // defpackage.pa5
    public int hashCode() {
        return this.f28666b ^ ip4.d(this.f28665a);
    }

    @Override // defpackage.vd5
    public int i() {
        return ue5.a(this.f28665a.length + 1) + 1 + this.f28665a.length + 1;
    }

    @Override // defpackage.vd5
    public boolean j() {
        return false;
    }

    public String toString() {
        return c();
    }
}
