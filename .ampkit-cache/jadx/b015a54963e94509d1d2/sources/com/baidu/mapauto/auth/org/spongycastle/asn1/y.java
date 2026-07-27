package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class y extends a {
    public y(int i, e eVar) {
        super(true, i, a(eVar));
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.a, com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) throws IOException {
        pVar.a(this.f5210a ? 96 : 64, this.f5211b);
        pVar.a(128);
        pVar.f5264a.write(this.f5212c);
        pVar.a(0);
        pVar.a(0);
    }

    public static byte[] a(e eVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i = 0; i != eVar.f5228a.size(); i++) {
            try {
                byteArrayOutputStream.write(((l) eVar.a(i)).a("BER"));
            } catch (IOException e) {
                throw new q("malformed object: " + e, e);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }
}
