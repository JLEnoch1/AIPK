package com.bytedance.sdk.component.cw.xt;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h implements Closeable {
    private Charset ae() {
        tj tjVarJ = j();
        return tjVarJ != null ? tjVarJ.j(com.bytedance.sdk.component.cw.xt.j.cw.up) : com.bytedance.sdk.component.cw.xt.j.cw.up;
    }

    public static h j(tj tjVar, byte[] bArr) {
        return j(tjVar, bArr.length, new com.bytedance.sdk.component.cw.j.cw().cw(bArr));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        com.bytedance.sdk.component.cw.xt.j.cw.j(cw());
    }

    public abstract com.bytedance.sdk.component.cw.j.up cw();

    public abstract tj j();

    public final String m() throws IOException {
        com.bytedance.sdk.component.cw.j.up upVarCw = cw();
        try {
            String strJ = upVarCw.j(com.bytedance.sdk.component.cw.xt.j.cw.j(upVarCw, ae()));
            com.bytedance.sdk.component.cw.xt.j.cw.j(upVarCw);
            return strJ;
        } catch (OutOfMemoryError unused) {
            com.bytedance.sdk.component.cw.xt.j.cw.j(upVarCw);
            return null;
        } catch (Throwable th) {
            com.bytedance.sdk.component.cw.xt.j.cw.j(upVarCw);
            throw th;
        }
    }

    public final InputStream r() {
        return cw().m();
    }

    public final byte[] up() throws IOException {
        long jXt = xt();
        if (jXt > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: ".concat(String.valueOf(jXt)));
        }
        com.bytedance.sdk.component.cw.j.up upVarCw = cw();
        try {
            byte[] bArrI = upVarCw.i();
            com.bytedance.sdk.component.cw.xt.j.cw.j(upVarCw);
            if (jXt == -1 || jXt == bArrI.length) {
                return bArrI;
            }
            throw new IOException("Content-Length (" + jXt + ") and stream length (" + bArrI.length + ") disagree");
        } catch (Throwable th) {
            com.bytedance.sdk.component.cw.xt.j.cw.j(upVarCw);
            throw th;
        }
    }

    public abstract long xt();

    public static h j(final tj tjVar, final long j, final com.bytedance.sdk.component.cw.j.up upVar) {
        if (upVar != null) {
            return new h() { // from class: com.bytedance.sdk.component.cw.xt.h.1
                @Override // com.bytedance.sdk.component.cw.xt.h
                public com.bytedance.sdk.component.cw.j.up cw() {
                    return upVar;
                }

                @Override // com.bytedance.sdk.component.cw.xt.h
                public tj j() {
                    return tjVar;
                }

                @Override // com.bytedance.sdk.component.cw.xt.h
                public long xt() {
                    return j;
                }
            };
        }
        throw new NullPointerException("source == null");
    }
}
