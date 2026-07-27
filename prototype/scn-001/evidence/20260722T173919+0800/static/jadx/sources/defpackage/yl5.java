package defpackage;

import com.icinfo.bouncycastle.asn1.ASN1ParsingException;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class yl5 implements wx4, bc5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ch5 f28456b;

    public yl5(int i, ch5 ch5Var) {
        this.f28455a = i;
        this.f28456b = ch5Var;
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
        return new fk5(this.f28455a, this.f28456b.c());
    }
}
