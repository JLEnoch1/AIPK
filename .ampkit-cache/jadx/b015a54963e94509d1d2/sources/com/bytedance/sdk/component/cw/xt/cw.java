package com.bytedance.sdk.component.cw.xt;

import com.bytedance.sdk.component.cw.xt.j.j.r;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class cw implements Closeable, Flushable {
    final com.bytedance.sdk.component.cw.xt.j.j.m j;
    final com.bytedance.sdk.component.cw.xt.j.j.r xt;

    private static class j extends h {
        private final String cw;
        final r.cw j;
        private final String r;
        private final com.bytedance.sdk.component.cw.j.up xt;

        @Override // com.bytedance.sdk.component.cw.xt.h
        public com.bytedance.sdk.component.cw.j.up cw() {
            return this.xt;
        }

        @Override // com.bytedance.sdk.component.cw.xt.h
        public tj j() {
            String str = this.cw;
            if (str != null) {
                return tj.j(str);
            }
            return null;
        }

        @Override // com.bytedance.sdk.component.cw.xt.h
        public long xt() {
            try {
                String str = this.r;
                if (str != null) {
                    return Long.parseLong(str);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }
    }

    private void j(r.j jVar) {
        if (jVar != null) {
            try {
                jVar.cw();
            } catch (IOException unused) {
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.xt.close();
    }

    public void delete() throws IOException {
        this.xt.delete();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.xt.flush();
    }

    void update(p pVar, p pVar2) {
        r.j jVarJ;
        xt xtVar = new xt(pVar2);
        try {
            jVarJ = ((j) pVar.tl()).j.j();
            if (jVarJ != null) {
                try {
                    xtVar.j(jVarJ);
                    jVarJ.xt();
                } catch (IOException unused) {
                    j(jVarJ);
                }
            }
        } catch (IOException unused2) {
            jVarJ = null;
        }
    }

    private static final class xt {
        private static final String j = com.bytedance.sdk.component.cw.xt.j.ae.up.xt().cw() + "-Sent-Millis";
        private static final String xt = com.bytedance.sdk.component.cw.xt.j.ae.up.xt().cw() + "-Received-Millis";
        private final int ae;
        private final String cw;
        private final w g;
        private final x m;
        private final i oq;
        private final long qv;
        private final w r;
        private final String tl;
        private final String up;
        private final long vl;

        xt(p pVar) {
            this.cw = pVar.j().j().toString();
            this.r = com.bytedance.sdk.component.cw.xt.j.cw.up.xt(pVar);
            this.up = pVar.j().xt();
            this.m = pVar.xt();
            this.ae = pVar.cw();
            this.tl = pVar.up();
            this.g = pVar.ae();
            this.oq = pVar.m();
            this.qv = pVar.jy();
            this.vl = pVar.ws();
        }

        public void j(r.j jVar) throws IOException {
            com.bytedance.sdk.component.cw.j.r rVarJ = com.bytedance.sdk.component.cw.j.vl.j(jVar.j(0));
            rVarJ.xt(this.cw).g(10);
            rVarJ.xt(this.up).g(10);
            rVarJ.vl(this.r.j()).g(10);
            int iJ = this.r.j();
            for (int i = 0; i < iJ; i++) {
                rVarJ.xt(this.r.j(i)).xt(": ").xt(this.r.xt(i)).g(10);
            }
            rVarJ.xt(new com.bytedance.sdk.component.cw.xt.j.cw.qv(this.m, this.ae, this.tl).toString()).g(10);
            rVarJ.vl(this.g.j() + 2).g(10);
            int iJ2 = this.g.j();
            for (int i2 = 0; i2 < iJ2; i2++) {
                rVarJ.xt(this.g.j(i2)).xt(": ").xt(this.g.xt(i2)).g(10);
            }
            rVarJ.xt(j).xt(": ").vl(this.qv).g(10);
            rVarJ.xt(xt).xt(": ").vl(this.vl).g(10);
            if (j()) {
                rVarJ.g(10);
                rVarJ.xt(this.oq.xt().j()).g(10);
                j(rVarJ, this.oq.cw());
                j(rVarJ, this.oq.r());
                rVarJ.xt(this.oq.j().j()).g(10);
            }
            rVarJ.close();
        }

        private boolean j() {
            return this.cw.startsWith("https://");
        }

        private void j(com.bytedance.sdk.component.cw.j.r rVar, List<Certificate> list) throws IOException {
            try {
                rVar.vl(list.size()).g(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    rVar.xt(com.bytedance.sdk.component.cw.j.m.j(list.get(i).getEncoded()).xt()).g(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }
    }
}
