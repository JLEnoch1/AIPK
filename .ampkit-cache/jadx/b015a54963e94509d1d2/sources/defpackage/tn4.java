package defpackage;

import com.icinfo.asn1.ASN1ParsingException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class tn4 implements vf5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public sg5 f26544a;

    public tn4(sg5 sg5Var) {
        this.f26544a = sg5Var;
    }

    @Override // defpackage.vf5
    public InputStream a() {
        return this.f26544a;
    }

    @Override // defpackage.l65
    public bh5 b() {
        try {
            return new am5(this.f26544a.q());
        } catch (IOException e) {
            throw new ASN1ParsingException(bp4.a(e, ko4.a("IOException converting stream to byte array: ")), e);
        }
    }

    @Override // defpackage.zg5
    public bh5 d() {
        return new am5(this.f26544a.q());
    }
}
