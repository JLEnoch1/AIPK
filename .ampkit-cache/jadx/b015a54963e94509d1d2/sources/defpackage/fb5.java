package defpackage;

import com.icinfo.asn1.ASN1ParsingException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class fb5 implements ek5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xl5 f20761a;

    public fb5(xl5 xl5Var) {
        this.f20761a = xl5Var;
    }

    @Override // defpackage.l65
    public bh5 b() {
        try {
            return d();
        } catch (IOException e) {
            throw new ASN1ParsingException(e.getMessage(), e);
        }
    }

    @Override // defpackage.zg5
    public bh5 d() {
        return new l95(this.f20761a.c());
    }
}
