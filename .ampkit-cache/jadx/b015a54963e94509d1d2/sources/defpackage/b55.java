package defpackage;

import com.icinfo.bouncycastle.asn1.ASN1ParsingException;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class b55 implements ug5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ch5 f2004a;

    public b55(ch5 ch5Var) {
        this.f2004a = ch5Var;
    }

    @Override // defpackage.wx4
    public vd5 b() {
        try {
            return d();
        } catch (IOException e) {
            throw new ASN1ParsingException(e.getMessage(), e);
        }
    }

    @Override // defpackage.bc5
    public vd5 d() {
        return new m35(this.f2004a.c());
    }
}
