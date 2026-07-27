package defpackage;

import com.icinfo.bouncycastle.asn1.ASN1ParsingException;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class c75 implements wx4, bc5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ch5 f2425c;

    public c75(boolean z, int i, ch5 ch5Var) {
        this.f2423a = z;
        this.f2424b = i;
        this.f2425c = ch5Var;
    }

    @Override // defpackage.wx4
    public vd5 b() {
        try {
            return d();
        } catch (IOException e) {
            throw new ASN1ParsingException(e.getMessage());
        }
    }

    @Override // defpackage.bc5
    public vd5 d() {
        return this.f2425c.b(this.f2423a, this.f2424b);
    }
}
