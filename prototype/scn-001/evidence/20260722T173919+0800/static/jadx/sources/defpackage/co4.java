package defpackage;

import java.io.IOException;
import java.security.Principal;

/* JADX INFO: loaded from: classes4.dex */
public class co4 extends o25 implements Principal {
    @Override // defpackage.wd5
    public byte[] e() {
        try {
            return a("DER");
        } catch (IOException e) {
            throw new RuntimeException(e.toString());
        }
    }

    @Override // java.security.Principal
    public String getName() {
        return toString();
    }
}
