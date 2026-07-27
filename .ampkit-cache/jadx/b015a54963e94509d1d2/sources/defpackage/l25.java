package defpackage;

import com.icinfo.asn1.ASN1ParsingException;
import java.io.IOException;
import java.util.Vector;

/* JADX INFO: loaded from: classes4.dex */
public class l25 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public yp4 f23791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Vector f23792b = new Vector();

    public l25(yp4 yp4Var) {
        this.f23791a = yp4Var;
    }

    public l25 a(me5 me5Var, String str) {
        l65 l65VarA;
        yp4 yp4Var = this.f23791a;
        yp4Var.getClass();
        if (str.length() == 0 || str.charAt(0) != '#') {
            if (str.length() != 0 && str.charAt(0) == '\\') {
                str = str.substring(1);
            }
            l65VarA = yp4Var.a(me5Var, str);
        } else {
            try {
                int length = (str.length() - 1) / 2;
                byte[] bArr = new byte[length];
                for (int i = 0; i != length; i++) {
                    int i2 = (i * 2) + 1;
                    char cCharAt = str.charAt(i2);
                    char cCharAt2 = str.charAt(i2 + 1);
                    bArr[i] = (byte) (m25.a(cCharAt2) | (m25.a(cCharAt) << 4));
                }
                l65VarA = bh5.f(bArr);
            } catch (IOException unused) {
                StringBuilder sbA = ko4.a("can't recode value for oid ");
                sbA.append(me5Var.f24209a);
                throw new ASN1ParsingException(sbA.toString());
            }
        }
        this.f23792b.addElement(new du4(me5Var, l65VarA));
        return this;
    }
}
