package defpackage;

import com.icinfo.asn1.ASN1ParsingException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class nc5 implements l65, zg5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f24544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public xl5 f24546c;

    public nc5(boolean z, int i, xl5 xl5Var) {
        this.f24544a = z;
        this.f24545b = i;
        this.f24546c = xl5Var;
    }

    @Override // defpackage.l65
    public bh5 b() {
        try {
            return d();
        } catch (IOException e) {
            throw new ASN1ParsingException(e.getMessage());
        }
    }

    @Override // defpackage.zg5
    public bh5 d() {
        return this.f24546c.b(this.f24544a, this.f24545b);
    }
}
