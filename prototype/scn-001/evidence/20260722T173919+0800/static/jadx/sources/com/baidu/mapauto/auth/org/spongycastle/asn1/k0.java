package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends a {
    public k0(boolean z, int i, byte[] bArr) {
        super(z, i, bArr);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.a, com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) throws IOException {
        int i = this.f5210a ? 96 : 64;
        int i2 = this.f5211b;
        byte[] bArr = this.f5212c;
        pVar.a(i, i2);
        pVar.b(bArr.length);
        pVar.f5264a.write(bArr);
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        if (this.f5210a) {
            stringBuffer.append("CONSTRUCTED ");
        }
        stringBuffer.append("APPLICATION ");
        stringBuffer.append(Integer.toString(this.f5211b));
        stringBuffer.append("]");
        if (this.f5212c != null) {
            stringBuffer.append(" #");
            byte[] bArr = this.f5212c;
            com.baidu.mapauto.auth.org.spongycastle.util.encoders.e eVar = com.baidu.mapauto.auth.org.spongycastle.util.encoders.d.f5312a;
            int length = bArr.length;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                eVar.getClass();
                for (int i = 0; i < 0 + length; i++) {
                    int i2 = bArr[i] & 255;
                    byteArrayOutputStream.write(eVar.f5313a[i2 >>> 4]);
                    byteArrayOutputStream.write(eVar.f5313a[i2 & 15]);
                }
                stringBuffer.append(com.baidu.mapauto.auth.org.spongycastle.util.d.a(byteArrayOutputStream.toByteArray()));
            } catch (Exception e) {
                StringBuilder sbA = com.baidu.mapauto.auth.a.a("exception encoding Hex string: ");
                sbA.append(e.getMessage());
                throw new com.baidu.mapauto.auth.org.spongycastle.util.encoders.c(sbA.toString(), e);
            }
        } else {
            stringBuffer.append(" #null");
        }
        stringBuffer.append(" ");
        return stringBuffer.toString();
    }
}
