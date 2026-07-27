package defpackage;

import com.icinfo.asn1.ASN1ParsingException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class k65 implements ek5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xl5 f23256a;

    public k65(xl5 xl5Var) {
        this.f23256a = xl5Var;
    }

    @Override // defpackage.l65
    public bh5 b() {
        try {
            return new d55(this.f23256a.c(), false);
        } catch (IOException e) {
            throw new ASN1ParsingException(e.getMessage(), e);
        }
    }

    @Override // defpackage.zg5
    public bh5 d() {
        return new d55(this.f23256a.c(), false);
    }
}
