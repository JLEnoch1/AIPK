package defpackage;

import com.icinfo.asn1.ASN1ParsingException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class d25 implements l65, zg5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xl5 f20003b;

    public d25(int i, xl5 xl5Var) {
        this.f20002a = i;
        this.f20003b = xl5Var;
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
        return new xw4(this.f20002a, this.f20003b.c());
    }
}
