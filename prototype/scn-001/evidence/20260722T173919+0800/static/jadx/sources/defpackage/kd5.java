package defpackage;

import com.icinfo.bouncycastle.asn1.ASN1Exception;
import com.icinfo.bouncycastle.asn1.ASN1ParsingException;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class kd5 implements wx4, bc5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ch5 f23321a;

    public kd5(ch5 ch5Var) {
        this.f23321a = ch5Var;
    }

    @Override // defpackage.wx4
    public vd5 b() {
        try {
            return d();
        } catch (IOException e) {
            throw new ASN1ParsingException("unable to get DER object", e);
        } catch (IllegalArgumentException e2) {
            throw new ASN1ParsingException("unable to get DER object", e2);
        }
    }

    @Override // defpackage.bc5
    public vd5 d() throws ASN1Exception {
        try {
            return new oc5(this.f23321a.c());
        } catch (IllegalArgumentException e) {
            throw new ASN1Exception(e.getMessage(), e);
        }
    }
}
