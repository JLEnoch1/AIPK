package defpackage;

import com.icinfo.bouncycastle.asn1.ASN1ParsingException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class uh5 implements bd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public jb5 f26797a;

    public uh5(jb5 jb5Var) {
        this.f26797a = jb5Var;
    }

    @Override // defpackage.bd5
    public InputStream a() {
        return this.f26797a;
    }

    @Override // defpackage.wx4
    public vd5 b() {
        try {
            return new xg5(this.f26797a.q());
        } catch (IOException e) {
            throw new ASN1ParsingException(bp4.a(e, ko4.a("IOException converting stream to byte array: ")), e);
        }
    }

    @Override // defpackage.bc5
    public vd5 d() {
        return new xg5(this.f26797a.q());
    }
}
