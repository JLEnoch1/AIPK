package com.bytedance.sdk.component.cw.xt.j.up;

import com.bytedance.sdk.component.cw.j.mi;
import com.bytedance.sdk.component.cw.j.w;
import com.bytedance.sdk.component.cw.xt.h;
import com.bytedance.sdk.component.cw.xt.kt;
import com.bytedance.sdk.component.cw.xt.p;
import com.bytedance.sdk.component.cw.xt.s;
import com.bytedance.sdk.component.cw.xt.v;
import com.bytedance.sdk.component.cw.xt.w;
import com.bytedance.sdk.component.cw.xt.x;
import com.taobao.accs.common.Constants;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements com.bytedance.sdk.component.cw.xt.j.cw.cw {
    private static final com.bytedance.sdk.component.cw.j.m ae;
    private static final com.bytedance.sdk.component.cw.j.m cw;
    private static final com.bytedance.sdk.component.cw.j.m g;
    private static final com.bytedance.sdk.component.cw.j.m m;
    private static final List<com.bytedance.sdk.component.cw.j.m> oq;
    private static final List<com.bytedance.sdk.component.cw.j.m> qv;
    private static final com.bytedance.sdk.component.cw.j.m r;
    private static final com.bytedance.sdk.component.cw.j.m tl;
    private static final com.bytedance.sdk.component.cw.j.m up;
    private static final com.bytedance.sdk.component.cw.j.m xt;
    private g az;
    final com.bytedance.sdk.component.cw.xt.j.xt.ae j;
    private final kt.j jy;
    private final v vl;
    private final ae ws;

    static {
        com.bytedance.sdk.component.cw.j.m mVarJ = com.bytedance.sdk.component.cw.j.m.j("connection");
        xt = mVarJ;
        com.bytedance.sdk.component.cw.j.m mVarJ2 = com.bytedance.sdk.component.cw.j.m.j(Constants.KEY_HOST);
        cw = mVarJ2;
        com.bytedance.sdk.component.cw.j.m mVarJ3 = com.bytedance.sdk.component.cw.j.m.j("keep-alive");
        r = mVarJ3;
        com.bytedance.sdk.component.cw.j.m mVarJ4 = com.bytedance.sdk.component.cw.j.m.j("proxy-connection");
        up = mVarJ4;
        com.bytedance.sdk.component.cw.j.m mVarJ5 = com.bytedance.sdk.component.cw.j.m.j("transfer-encoding");
        m = mVarJ5;
        com.bytedance.sdk.component.cw.j.m mVarJ6 = com.bytedance.sdk.component.cw.j.m.j("te");
        ae = mVarJ6;
        com.bytedance.sdk.component.cw.j.m mVarJ7 = com.bytedance.sdk.component.cw.j.m.j("encoding");
        tl = mVarJ7;
        com.bytedance.sdk.component.cw.j.m mVarJ8 = com.bytedance.sdk.component.cw.j.m.j("upgrade");
        g = mVarJ8;
        oq = com.bytedance.sdk.component.cw.xt.j.cw.j(mVarJ, mVarJ2, mVarJ3, mVarJ4, mVarJ6, mVarJ5, mVarJ7, mVarJ8, cw.cw, cw.r, cw.up, cw.m);
        qv = com.bytedance.sdk.component.cw.xt.j.cw.j(mVarJ, mVarJ2, mVarJ3, mVarJ4, mVarJ6, mVarJ5, mVarJ7, mVarJ8);
    }

    public m(v vVar, kt.j jVar, com.bytedance.sdk.component.cw.xt.j.xt.ae aeVar, ae aeVar2) {
        this.vl = vVar;
        this.jy = jVar;
        this.j = aeVar;
        this.ws = aeVar2;
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.cw.cw
    public void cw() {
        g gVar = this.az;
        if (gVar != null) {
            gVar.xt(xt.CANCEL);
        }
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.cw.cw
    public w j(s sVar, long j2) {
        return this.az.tl();
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.cw.cw
    public void xt() throws IOException {
        this.az.tl().close();
    }

    public static List<cw> xt(s sVar) {
        com.bytedance.sdk.component.cw.xt.w wVarCw = sVar.cw();
        ArrayList arrayList = new ArrayList(wVarCw.j() + 4);
        arrayList.add(new cw(cw.cw, sVar.xt()));
        arrayList.add(new cw(cw.r, com.bytedance.sdk.component.cw.xt.j.cw.g.j(sVar.j())));
        String strJ = sVar.j("Host");
        if (strJ != null) {
            arrayList.add(new cw(cw.m, strJ));
        }
        arrayList.add(new cw(cw.up, sVar.j().cw()));
        int iJ = wVarCw.j();
        for (int i = 0; i < iJ; i++) {
            com.bytedance.sdk.component.cw.j.m mVarJ = com.bytedance.sdk.component.cw.j.m.j(wVarCw.j(i).toLowerCase(Locale.US));
            if (!oq.contains(mVarJ)) {
                arrayList.add(new cw(mVarJ, wVarCw.xt(i)));
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.cw.cw
    public void j(s sVar) throws IOException {
        if (this.az != null) {
            return;
        }
        g gVarJ = this.ws.j(xt(sVar), sVar.r() != null);
        this.az = gVarJ;
        com.bytedance.sdk.component.cw.j.kt ktVarUp = gVarJ.up();
        long jCw = this.jy.cw();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ktVarUp.j(jCw, timeUnit);
        this.az.m().j(this.jy.r(), timeUnit);
    }

    class j extends com.bytedance.sdk.component.cw.j.tl {
        boolean j;
        long xt;

        j(mi miVar) {
            super(miVar);
            this.j = false;
            this.xt = 0L;
        }

        @Override // com.bytedance.sdk.component.cw.j.tl, com.bytedance.sdk.component.cw.j.mi, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            j(null);
        }

        @Override // com.bytedance.sdk.component.cw.j.tl, com.bytedance.sdk.component.cw.j.mi
        public long j(com.bytedance.sdk.component.cw.j.cw cwVar, long j) throws IOException {
            try {
                long j2 = xt().j(cwVar, j);
                if (j2 > 0) {
                    this.xt += j2;
                }
                return j2;
            } catch (IOException e) {
                j(e);
                throw e;
            }
        }

        private void j(IOException iOException) {
            if (this.j) {
                return;
            }
            this.j = true;
            m mVar = m.this;
            mVar.j.j(false, (com.bytedance.sdk.component.cw.xt.j.cw.cw) mVar, this.xt, iOException);
        }
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.cw.cw
    public void j() throws IOException {
        this.ws.xt();
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.cw.cw
    public p.j j(boolean z) throws IOException {
        p.j jVarJ = j(this.az.r());
        if (z && com.bytedance.sdk.component.cw.xt.j.j.j.j(jVarJ) == 100) {
            return null;
        }
        return jVarJ;
    }

    public static p.j j(List<cw> list) throws IOException {
        w.j jVar = new w.j();
        int size = list.size();
        com.bytedance.sdk.component.cw.xt.j.cw.qv qvVarJ = null;
        for (int i = 0; i < size; i++) {
            cw cwVar = list.get(i);
            if (cwVar == null) {
                if (qvVarJ != null && qvVarJ.xt == 100) {
                    jVar = new w.j();
                    qvVarJ = null;
                }
            } else {
                com.bytedance.sdk.component.cw.j.m mVar = cwVar.ae;
                String strJ = cwVar.tl.j();
                if (mVar.equals(cw.xt)) {
                    qvVarJ = com.bytedance.sdk.component.cw.xt.j.cw.qv.j("HTTP/1.1 ".concat(String.valueOf(strJ)));
                } else if (!qv.contains(mVar)) {
                    com.bytedance.sdk.component.cw.xt.j.j.j.j(jVar, mVar.j(), strJ);
                }
            }
        }
        if (qvVarJ != null) {
            return new p.j().j(x.HTTP_2).j(qvVarJ.xt).j(qvVarJ.cw).j(jVar.j());
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.cw.cw
    public h j(p pVar) throws IOException {
        return new com.bytedance.sdk.component.cw.xt.j.cw.tl(pVar.j("Content-Type"), com.bytedance.sdk.component.cw.xt.j.cw.up.j(pVar), com.bytedance.sdk.component.cw.j.vl.j(new j(this.az.ae())));
    }
}
