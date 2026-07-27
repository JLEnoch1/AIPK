package defpackage;

import java.io.IOException;
import java.security.Principal;

/* JADX INFO: loaded from: classes4.dex */
public class wn4 extends u35 implements Principal {
    @Override // defpackage.pa5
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
