package com.bytedance.sdk.component.cw.xt.j.r;

import android.support.v4.media.session.PlaybackStateCompat;
import com.baidu.mapapi.http.HttpClient;
import com.bytedance.sdk.component.cw.j.g;
import com.bytedance.sdk.component.cw.j.kt;
import com.bytedance.sdk.component.cw.j.vl;
import com.bytedance.sdk.component.cw.j.w;
import com.bytedance.sdk.component.cw.xt.h;
import com.bytedance.sdk.component.cw.xt.j.cw.qv;
import com.bytedance.sdk.component.cw.xt.j.cw.tl;
import com.bytedance.sdk.component.cw.xt.j.xt.ae;
import com.bytedance.sdk.component.cw.xt.mi;
import com.bytedance.sdk.component.cw.xt.p;
import com.bytedance.sdk.component.cw.xt.s;
import com.bytedance.sdk.component.cw.xt.v;
import com.bytedance.sdk.component.cw.xt.w;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements com.bytedance.sdk.component.cw.xt.j.cw.cw {
    final com.bytedance.sdk.component.cw.j.up cw;
    final v j;
    final com.bytedance.sdk.component.cw.j.r r;
    final ae xt;
    int up = 0;
    private long m = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;

    private class cw extends AbstractC0284j {
        private long ae;
        private final mi m;
        private boolean tl;

        cw(mi miVar) {
            super();
            this.ae = -1L;
            this.tl = true;
            this.m = miVar;
        }

        private void xt() throws IOException {
            if (this.ae != -1) {
                j.this.cw.av();
            }
            try {
                this.ae = j.this.cw.jy();
                String strTrim = j.this.cw.av().trim();
                if (this.ae < 0 || !(strTrim.isEmpty() || strTrim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.ae + strTrim + "\"");
                }
                if (this.ae == 0) {
                    this.tl = false;
                    com.bytedance.sdk.component.cw.xt.j.cw.up.j(j.this.j.m(), this.m, j.this.r());
                    j(true, (IOException) null);
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // com.bytedance.sdk.component.cw.j.mi, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.xt) {
                return;
            }
            if (this.tl && !com.bytedance.sdk.component.cw.xt.j.cw.j(this, 100, TimeUnit.MILLISECONDS)) {
                j(false, (IOException) null);
            }
            this.xt = true;
        }

        @Override // com.bytedance.sdk.component.cw.xt.j.r.j.AbstractC0284j, com.bytedance.sdk.component.cw.j.mi
        public long j(com.bytedance.sdk.component.cw.j.cw cwVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            if (this.xt) {
                throw new IllegalStateException("closed");
            }
            if (!this.tl) {
                return -1L;
            }
            long j2 = this.ae;
            if (j2 == 0 || j2 == -1) {
                xt();
                if (!this.tl) {
                    return -1L;
                }
            }
            long j3 = super.j(cwVar, Math.min(j, this.ae));
            if (j3 != -1) {
                this.ae -= j3;
                return j3;
            }
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            j(false, (IOException) protocolException);
            throw protocolException;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.cw.xt.j.r.j$j, reason: collision with other inner class name */
    private abstract class AbstractC0284j implements com.bytedance.sdk.component.cw.j.mi {
        protected long cw;
        protected final g j;
        protected boolean xt;

        private AbstractC0284j() {
            this.j = new g(j.this.cw.j());
            this.cw = 0L;
        }

        @Override // com.bytedance.sdk.component.cw.j.mi
        public kt j() {
            return this.j;
        }

        @Override // com.bytedance.sdk.component.cw.j.mi
        public long j(com.bytedance.sdk.component.cw.j.cw cwVar, long j) throws IOException {
            try {
                long j2 = j.this.cw.j(cwVar, j);
                if (j2 > 0) {
                    this.cw += j2;
                }
                return j2;
            } catch (IOException e) {
                j(false, e);
                throw e;
            }
        }

        protected final void j(boolean z, IOException iOException) throws IOException {
            j jVar = j.this;
            int i = jVar.up;
            if (i == 6) {
                return;
            }
            if (i == 5) {
                jVar.j(this.j);
                j jVar2 = j.this;
                jVar2.up = 6;
                ae aeVar = jVar2.xt;
                if (aeVar != null) {
                    aeVar.j(!z, jVar2, this.cw, iOException);
                    return;
                }
                return;
            }
            throw new IllegalStateException("state: " + j.this.up);
        }
    }

    private class m extends AbstractC0284j {
        private boolean m;

        m() {
            super();
        }

        @Override // com.bytedance.sdk.component.cw.j.mi, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.xt) {
                return;
            }
            if (!this.m) {
                j(false, (IOException) null);
            }
            this.xt = true;
        }

        @Override // com.bytedance.sdk.component.cw.xt.j.r.j.AbstractC0284j, com.bytedance.sdk.component.cw.j.mi
        public long j(com.bytedance.sdk.component.cw.j.cw cwVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            if (this.xt) {
                throw new IllegalStateException("closed");
            }
            if (this.m) {
                return -1L;
            }
            long j2 = super.j(cwVar, j);
            if (j2 != -1) {
                return j2;
            }
            this.m = true;
            j(true, (IOException) null);
            return -1L;
        }
    }

    private final class r implements w {
        private boolean cw;
        private long r;
        private final g xt;

        r(long j) {
            this.xt = new g(j.this.r.j());
            this.r = j;
        }

        @Override // com.bytedance.sdk.component.cw.j.w
        public void a_(com.bytedance.sdk.component.cw.j.cw cwVar, long j) throws IOException {
            if (this.cw) {
                throw new IllegalStateException("closed");
            }
            com.bytedance.sdk.component.cw.xt.j.cw.j(cwVar.xt(), 0L, j);
            if (j <= this.r) {
                j.this.r.a_(cwVar, j);
                this.r -= j;
            } else {
                throw new ProtocolException("expected " + this.r + " bytes but received " + j);
            }
        }

        @Override // com.bytedance.sdk.component.cw.j.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.cw) {
                return;
            }
            this.cw = true;
            if (this.r > 0) {
                throw new ProtocolException("unexpected end of stream");
            }
            j.this.j(this.xt);
            j.this.up = 3;
        }

        @Override // com.bytedance.sdk.component.cw.j.w, java.io.Flushable
        public void flush() throws IOException {
            if (this.cw) {
                return;
            }
            j.this.r.flush();
        }

        @Override // com.bytedance.sdk.component.cw.j.w
        public kt j() {
            return this.xt;
        }
    }

    private class up extends AbstractC0284j {
        private long m;

        up(long j) throws IOException {
            super();
            this.m = j;
            if (j == 0) {
                j(true, (IOException) null);
            }
        }

        @Override // com.bytedance.sdk.component.cw.j.mi, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.xt) {
                return;
            }
            if (this.m != 0 && !com.bytedance.sdk.component.cw.xt.j.cw.j(this, 100, TimeUnit.MILLISECONDS)) {
                j(false, (IOException) null);
            }
            this.xt = true;
        }

        @Override // com.bytedance.sdk.component.cw.xt.j.r.j.AbstractC0284j, com.bytedance.sdk.component.cw.j.mi
        public long j(com.bytedance.sdk.component.cw.j.cw cwVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            if (this.xt) {
                throw new IllegalStateException("closed");
            }
            long j2 = this.m;
            if (j2 == 0) {
                return -1L;
            }
            long j3 = super.j(cwVar, Math.min(j2, j));
            if (j3 == -1) {
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                j(false, (IOException) protocolException);
                throw protocolException;
            }
            long j4 = this.m - j3;
            this.m = j4;
            if (j4 == 0) {
                j(true, (IOException) null);
            }
            return j3;
        }
    }

    private final class xt implements w {
        private boolean cw;
        private final g xt;

        xt() {
            this.xt = new g(j.this.r.j());
        }

        @Override // com.bytedance.sdk.component.cw.j.w
        public void a_(com.bytedance.sdk.component.cw.j.cw cwVar, long j) throws IOException {
            if (this.cw) {
                throw new IllegalStateException("closed");
            }
            if (j == 0) {
                return;
            }
            j.this.r.qv(j);
            j.this.r.xt(HttpClient.NEWLINE);
            j.this.r.a_(cwVar, j);
            j.this.r.xt(HttpClient.NEWLINE);
        }

        @Override // com.bytedance.sdk.component.cw.j.w, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (this.cw) {
                return;
            }
            this.cw = true;
            j.this.r.xt("0\r\n\r\n");
            j.this.j(this.xt);
            j.this.up = 3;
        }

        @Override // com.bytedance.sdk.component.cw.j.w, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (this.cw) {
                return;
            }
            j.this.r.flush();
        }

        @Override // com.bytedance.sdk.component.cw.j.w
        public kt j() {
            return this.xt;
        }
    }

    public j(v vVar, ae aeVar, com.bytedance.sdk.component.cw.j.up upVar, com.bytedance.sdk.component.cw.j.r rVar) {
        this.j = vVar;
        this.xt = aeVar;
        this.cw = upVar;
        this.r = rVar;
    }

    private String ae() throws IOException {
        String strUp = this.cw.up(this.m);
        this.m -= (long) strUp.length();
        return strUp;
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.cw.cw
    public void cw() {
        com.bytedance.sdk.component.cw.xt.j.xt.cw cwVarXt = this.xt.xt();
        if (cwVarXt != null) {
            cwVarXt.xt();
        }
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.cw.cw
    public w j(s sVar, long j) {
        if ("chunked".equalsIgnoreCase(sVar.j("Transfer-Encoding"))) {
            return up();
        }
        if (j != -1) {
            return j(j);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    public com.bytedance.sdk.component.cw.j.mi m() throws IOException {
        if (this.up != 4) {
            throw new IllegalStateException("state: " + this.up);
        }
        ae aeVar = this.xt;
        if (aeVar == null) {
            throw new IllegalStateException("streamAllocation == null");
        }
        this.up = 5;
        aeVar.r();
        return new m();
    }

    public com.bytedance.sdk.component.cw.xt.w r() throws IOException {
        w.j jVar = new w.j();
        while (true) {
            String strAe = ae();
            if (strAe.length() == 0) {
                return jVar.j();
            }
            com.bytedance.sdk.component.cw.xt.j.j.j.j(jVar, strAe);
        }
    }

    public com.bytedance.sdk.component.cw.j.w up() {
        if (this.up == 1) {
            this.up = 2;
            return new xt();
        }
        throw new IllegalStateException("state: " + this.up);
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.cw.cw
    public void xt() throws IOException {
        this.r.flush();
    }

    public com.bytedance.sdk.component.cw.j.mi xt(long j) throws IOException {
        if (this.up == 4) {
            this.up = 5;
            return new up(j);
        }
        throw new IllegalStateException("state: " + this.up);
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.cw.cw
    public void j(s sVar) throws IOException {
        j(sVar.cw(), com.bytedance.sdk.component.cw.xt.j.cw.g.j(sVar, this.xt.xt().j().xt().type()));
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.cw.cw
    public h j(p pVar) throws IOException {
        String strJ = pVar.j("Content-Type");
        if (!com.bytedance.sdk.component.cw.xt.j.cw.up.cw(pVar)) {
            return new tl(strJ, 0L, vl.j(xt(0L)));
        }
        if ("chunked".equalsIgnoreCase(pVar.j("Transfer-Encoding"))) {
            return new tl(strJ, -1L, vl.j(j(pVar.j().j())));
        }
        long j = com.bytedance.sdk.component.cw.xt.j.cw.up.j(pVar);
        if (j != -1) {
            return new tl(strJ, j, vl.j(xt(j)));
        }
        return new tl(strJ, -1L, vl.j(m()));
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.cw.cw
    public void j() throws IOException {
        this.r.flush();
    }

    public void j(com.bytedance.sdk.component.cw.xt.w wVar, String str) throws IOException {
        if (this.up == 0) {
            this.r.xt(str).xt(HttpClient.NEWLINE);
            int iJ = wVar.j();
            for (int i = 0; i < iJ; i++) {
                this.r.xt(wVar.j(i)).xt(": ").xt(wVar.xt(i)).xt(HttpClient.NEWLINE);
            }
            this.r.xt(HttpClient.NEWLINE);
            this.up = 1;
            return;
        }
        throw new IllegalStateException("state: " + this.up);
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.cw.cw
    public p.j j(boolean z) throws IOException {
        int i = this.up;
        if (i != 1 && i != 3) {
            throw new IllegalStateException("state: " + this.up);
        }
        try {
            qv qvVarJ = qv.j(ae());
            p.j jVarJ = new p.j().j(qvVarJ.j).j(qvVarJ.xt).j(qvVarJ.cw).j(r());
            if (z && qvVarJ.xt == 100) {
                return null;
            }
            this.up = 4;
            return jVarJ;
        } catch (EOFException e) {
            IOException iOException = new IOException("unexpected end of stream on " + this.xt);
            iOException.initCause(e);
            throw iOException;
        }
    }

    public com.bytedance.sdk.component.cw.j.w j(long j) {
        if (this.up == 1) {
            this.up = 2;
            return new r(j);
        }
        throw new IllegalStateException("state: " + this.up);
    }

    public com.bytedance.sdk.component.cw.j.mi j(mi miVar) throws IOException {
        if (this.up == 4) {
            this.up = 5;
            return new cw(miVar);
        }
        throw new IllegalStateException("state: " + this.up);
    }

    void j(g gVar) {
        kt ktVarJ = gVar.j();
        gVar.j(kt.cw);
        ktVarJ.m();
        ktVarJ.up();
    }
}
