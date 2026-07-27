package defpackage;

import com.icinfo.asn1.ASN1ParsingException;
import com.umeng.analytics.pro.ei;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class g25 extends bh5 implements em5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final char[] f21428c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f21429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21430b;

    public g25(byte[] bArr, int i) {
        if (bArr == null) {
            throw new NullPointerException("data cannot be null");
        }
        if (bArr.length == 0 && i != 0) {
            throw new IllegalArgumentException("zero length data with non-zero pad bits");
        }
        if (i > 7 || i < 0) {
            throw new IllegalArgumentException("pad bits cannot be greater than 7 or less than 0");
        }
        this.f21429a = fo4.c(bArr);
        this.f21430b = i;
    }

    public static byte[] o(byte[] bArr, int i) {
        byte[] bArrC = fo4.c(bArr);
        if (i > 0) {
            int length = bArr.length - 1;
            bArrC[length] = (byte) ((255 << i) & bArrC[length]);
        }
        return bArrC;
    }

    @Override // defpackage.em5
    public String c() {
        StringBuffer stringBuffer = new StringBuffer("#");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new tg5(byteArrayOutputStream).f(this);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            for (int i = 0; i != byteArray.length; i++) {
                char[] cArr = f21428c;
                stringBuffer.append(cArr[(byteArray[i] >>> 4) & 15]);
                stringBuffer.append(cArr[byteArray[i] & ei.m]);
            }
            return stringBuffer.toString();
        } catch (IOException e) {
            throw new ASN1ParsingException(bp4.a(e, ko4.a("Internal error encoding BitString: ")), e);
        }
    }

    @Override // defpackage.wd5
    public int hashCode() {
        return this.f21430b ^ fo4.f(p());
    }

    @Override // defpackage.bh5
    public boolean j(bh5 bh5Var) {
        if (!(bh5Var instanceof g25)) {
            return false;
        }
        g25 g25Var = (g25) bh5Var;
        return this.f21430b == g25Var.f21430b && fo4.b(p(), g25Var.p());
    }

    @Override // defpackage.bh5
    public bh5 m() {
        return new re5(this.f21429a, this.f21430b);
    }

    @Override // defpackage.bh5
    public bh5 n() {
        return new nd5(this.f21429a, this.f21430b);
    }

    public byte[] p() {
        return o(this.f21429a, this.f21430b);
    }

    public String toString() {
        return c();
    }
}
