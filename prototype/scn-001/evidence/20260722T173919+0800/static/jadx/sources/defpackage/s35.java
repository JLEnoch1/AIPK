package defpackage;

import com.umeng.analytics.pro.ei;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class s35 extends vd5 implements yh5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f26085b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f26086a;

    public s35(byte[] bArr) {
        this.f26086a = bArr;
    }

    @Override // defpackage.yh5
    public String c() {
        StringBuffer stringBuffer = new StringBuffer("#");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new pd5(byteArrayOutputStream).f(this);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            for (int i = 0; i != byteArray.length; i++) {
                char[] cArr = f26085b;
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
        pd5Var.e(28, this.f26086a);
    }

    @Override // defpackage.vd5
    public boolean h(vd5 vd5Var) {
        if (vd5Var instanceof s35) {
            return ip4.b(this.f26086a, ((s35) vd5Var).f26086a);
        }
        return false;
    }

    @Override // defpackage.pa5
    public int hashCode() {
        return ip4.d(this.f26086a);
    }

    @Override // defpackage.vd5
    public int i() {
        return ue5.a(this.f26086a.length) + 1 + this.f26086a.length;
    }

    @Override // defpackage.vd5
    public boolean j() {
        return false;
    }

    public String toString() {
        return c();
    }
}
