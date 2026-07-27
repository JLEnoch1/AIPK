package com.bytedance.sdk.component.cw.xt;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static a j(tj tjVar, String str) {
        Charset charset = com.bytedance.sdk.component.cw.xt.j.cw.up;
        if (tjVar != null) {
            Charset charsetCw = tjVar.cw();
            if (charsetCw == null) {
                tjVar = tj.j(tjVar + "; charset=utf-8");
            } else {
                charset = charsetCw;
            }
        }
        return j(tjVar, str.getBytes(charset));
    }

    public abstract tj j();

    public abstract void j(com.bytedance.sdk.component.cw.j.r rVar) throws IOException;

    public long xt() throws IOException {
        return -1L;
    }

    public static a j(tj tjVar, byte[] bArr) {
        return j(tjVar, bArr, 0, bArr.length);
    }

    public static a j(final tj tjVar, final byte[] bArr, final int i, final int i2) {
        if (bArr != null) {
            com.bytedance.sdk.component.cw.xt.j.cw.j(bArr.length, i, i2);
            return new a() { // from class: com.bytedance.sdk.component.cw.xt.a.1
                @Override // com.bytedance.sdk.component.cw.xt.a
                public tj j() {
                    return tjVar;
                }

                @Override // com.bytedance.sdk.component.cw.xt.a
                public long xt() {
                    return i2;
                }

                @Override // com.bytedance.sdk.component.cw.xt.a
                public void j(com.bytedance.sdk.component.cw.j.r rVar) throws IOException {
                    rVar.cw(bArr, i, i2);
                }
            };
        }
        throw new NullPointerException("content == null");
    }
}
