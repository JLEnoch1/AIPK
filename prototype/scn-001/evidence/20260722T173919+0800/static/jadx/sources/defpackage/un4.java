package defpackage;

import com.icinfo.bouncycastle.asn1.ASN1ParsingException;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class un4 implements ug5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ch5 f26851a;

    public un4(ch5 ch5Var) {
        this.f26851a = ch5Var;
    }

    @Override // defpackage.wx4
    public vd5 b() {
        try {
            return new bm5(this.f26851a.c(), false);
        } catch (IOException e) {
            throw new ASN1ParsingException(e.getMessage(), e);
        }
    }

    @Override // defpackage.bc5
    public vd5 d() {
        return new bm5(this.f26851a.c(), false);
    }
}
