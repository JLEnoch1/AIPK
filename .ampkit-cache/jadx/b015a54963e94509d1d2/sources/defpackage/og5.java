package defpackage;

import com.icinfo.asn1.ASN1Exception;
import com.icinfo.asn1.ASN1ParsingException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class og5 implements l65, zg5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xl5 f24826a;

    public og5(xl5 xl5Var) {
        this.f24826a = xl5Var;
    }

    @Override // defpackage.l65
    public bh5 b() {
        try {
            return d();
        } catch (IOException e) {
            throw new ASN1ParsingException("unable to get DER object", e);
        } catch (IllegalArgumentException e2) {
            throw new ASN1ParsingException("unable to get DER object", e2);
        }
    }

    @Override // defpackage.zg5
    public bh5 d() throws ASN1Exception {
        try {
            return new lf5(this.f24826a.c());
        } catch (IllegalArgumentException e) {
            throw new ASN1Exception(e.getMessage(), e);
        }
    }
}
