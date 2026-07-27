package com.bytedance.sdk.component.cw.xt.j.xt;

import androidx.core.location.LocationRequestCompat;
import com.bytedance.sdk.component.cw.j.vl;
import com.bytedance.sdk.component.cw.xt.av;
import com.bytedance.sdk.component.cw.xt.g;
import com.bytedance.sdk.component.cw.xt.i;
import com.bytedance.sdk.component.cw.xt.j.up.ae;
import com.bytedance.sdk.component.cw.xt.kt;
import com.bytedance.sdk.component.cw.xt.la;
import com.bytedance.sdk.component.cw.xt.mi;
import com.bytedance.sdk.component.cw.xt.oq;
import com.bytedance.sdk.component.cw.xt.p;
import com.bytedance.sdk.component.cw.xt.qv;
import com.bytedance.sdk.component.cw.xt.s;
import com.bytedance.sdk.component.cw.xt.v;
import com.bytedance.sdk.component.cw.xt.x;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes2.dex */
public final class cw extends ae.xt implements g {
    private final oq ae;
    private com.bytedance.sdk.component.cw.j.r az;
    private Socket g;
    public boolean j;
    private com.bytedance.sdk.component.cw.xt.j.up.ae jy;
    private Socket oq;
    private i qv;
    private final la tl;
    private x vl;
    private com.bytedance.sdk.component.cw.j.up ws;
    public int xt;
    public int cw = 1;
    public final List<Reference<ae>> r = new ArrayList();
    public long up = LocationRequestCompat.PASSIVE_INTERVAL;

    public cw(oq oqVar, la laVar) {
        this.ae = oqVar;
        this.tl = laVar;
    }

    private s m() {
        return new s.j().j(this.tl.j().j()).j("Host", com.bytedance.sdk.component.cw.xt.j.cw.j(this.tl.j().j(), true)).j("Proxy-Connection", "Keep-Alive").j("User-Agent", com.bytedance.sdk.component.cw.xt.j.r.j()).j();
    }

    public Socket cw() {
        return this.oq;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ca A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(int i, int i2, int i3, boolean z, com.bytedance.sdk.component.cw.xt.up upVar, av avVar) {
        if (this.vl != null) {
            throw new IllegalStateException("already connected");
        }
        List<qv> listM = this.tl.j().m();
        xt xtVar = new xt(listM);
        if (this.tl.j().g() == null) {
            if (!listM.contains(qv.cw)) {
                throw new up(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String strAe = this.tl.j().j().ae();
            if (!com.bytedance.sdk.component.cw.xt.j.ae.up.xt().xt(strAe)) {
                throw new up(new UnknownServiceException("CLEARTEXT communication to " + strAe + " not permitted by network security policy"));
            }
        }
        up upVar2 = null;
        do {
            try {
                if (this.tl.r()) {
                    j(i, i2, i3, upVar, avVar);
                    if (this.g == null) {
                        if (!this.tl.r() && this.g == null) {
                            throw new up(new ProtocolException("Too many tunnel connections attempted: 21"));
                        }
                        if (this.jy == null) {
                            synchronized (this.ae) {
                                this.cw = this.jy.j();
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    try {
                        j(i, i2, upVar, avVar);
                    } catch (IOException e) {
                        e = e;
                        com.bytedance.sdk.component.cw.xt.j.cw.j(this.oq);
                        com.bytedance.sdk.component.cw.xt.j.cw.j(this.g);
                        this.oq = null;
                        this.g = null;
                        this.ws = null;
                        this.az = null;
                        this.qv = null;
                        this.vl = null;
                        this.jy = null;
                        avVar.j(upVar, this.tl.cw(), this.tl.xt(), null, e);
                        if (upVar2 == null) {
                            upVar2 = new up(e);
                        } else {
                            upVar2.j(e);
                        }
                        if (!z) {
                            throw upVar2;
                        }
                    }
                }
                j(xtVar, upVar, avVar);
                if (!this.tl.r()) {
                }
                if (this.jy == null) {
                }
            } catch (IOException e2) {
                e = e2;
            }
        } while (xtVar.j(e));
        throw upVar2;
    }

    public i r() {
        return this.qv;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        sb.append(this.tl.j().j().ae());
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(this.tl.j().j().tl());
        sb.append(", proxy=");
        sb.append(this.tl.xt());
        sb.append(" hostAddress=");
        sb.append(this.tl.cw());
        sb.append(" cipherSuite=");
        i iVar = this.qv;
        sb.append(iVar != null ? iVar.xt() : "none");
        sb.append(" protocol=");
        sb.append(this.vl);
        sb.append('}');
        return sb.toString();
    }

    public boolean up() {
        return this.jy != null;
    }

    public void xt() {
        com.bytedance.sdk.component.cw.xt.j.cw.j(this.g);
    }

    private void j(int i, int i2, int i3, com.bytedance.sdk.component.cw.xt.up upVar, av avVar) throws IOException {
        s sVarM = m();
        mi miVarJ = sVarM.j();
        for (int i4 = 0; i4 < 21; i4++) {
            j(i, i2, upVar, avVar);
            sVarM = j(i2, i3, sVarM, miVarJ);
            if (sVarM == null) {
                return;
            }
            com.bytedance.sdk.component.cw.xt.j.cw.j(this.g);
            this.g = null;
            this.az = null;
            this.ws = null;
        }
    }

    private void j(int i, int i2, com.bytedance.sdk.component.cw.xt.up upVar, av avVar) throws IOException {
        Proxy proxyXt = this.tl.xt();
        Socket socketCreateSocket = (proxyXt.type() == Proxy.Type.DIRECT || proxyXt.type() == Proxy.Type.HTTP) ? this.tl.j().cw().createSocket() : new Socket(proxyXt);
        this.g = socketCreateSocket;
        socketCreateSocket.setSoTimeout(i2);
        try {
            com.bytedance.sdk.component.cw.xt.j.ae.up.xt().j(this.g, this.tl.cw(), i);
            try {
                this.ws = vl.j(vl.xt(this.g));
                this.az = vl.j(vl.j(this.g));
            } catch (NullPointerException e) {
                if ("throw with null exception".equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.tl.cw());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    private void j(xt xtVar, com.bytedance.sdk.component.cw.xt.up upVar, av avVar) throws Throwable {
        if (this.tl.j().g() == null) {
            this.vl = x.HTTP_1_1;
            this.oq = this.g;
            return;
        }
        j(xtVar);
        try {
            if (this.vl == x.HTTP_2) {
                this.oq.setSoTimeout(0);
                com.bytedance.sdk.component.cw.xt.j.up.ae aeVarJ = new ae.j(true).j(this.oq, this.tl.j().j().ae(), this.ws, this.az).j(this).j();
                this.jy = aeVarJ;
                aeVarJ.cw();
            }
        } catch (Throwable unused) {
        }
    }

    private void j(xt xtVar) throws Throwable {
        SSLSocket sSLSocket;
        com.bytedance.sdk.component.cw.xt.j jVarJ = this.tl.j();
        SSLSocket sSLSocket2 = null;
        try {
            try {
                sSLSocket = (SSLSocket) jVarJ.g().createSocket(this.g, jVarJ.j().ae(), jVarJ.j().tl(), true);
            } catch (Throwable th) {
                th = th;
            }
        } catch (AssertionError e) {
            e = e;
        }
        try {
            qv qvVarJ = xtVar.j(sSLSocket);
            if (qvVarJ.r()) {
                com.bytedance.sdk.component.cw.xt.j.ae.up.xt().j(sSLSocket, jVarJ.j().ae(), jVarJ.up());
            }
            try {
                sSLSocket.startHandshake();
            } catch (Throwable unused) {
            }
            i iVarJ = i.j(sSLSocket.getSession());
            if (jVarJ.oq().verify(jVarJ.j().ae(), sSLSocket.getSession())) {
                jVarJ.qv().j(jVarJ.j().ae(), iVarJ.cw());
                String strJ = qvVarJ.r() ? com.bytedance.sdk.component.cw.xt.j.ae.up.xt().j(sSLSocket) : null;
                this.oq = sSLSocket;
                this.ws = vl.j(vl.xt(sSLSocket));
                this.az = vl.j(vl.j(this.oq));
                this.qv = iVarJ;
                this.vl = strJ != null ? x.j(strJ) : x.HTTP_1_1;
                com.bytedance.sdk.component.cw.xt.j.ae.up.xt().xt(sSLSocket);
                return;
            }
            X509Certificate x509Certificate = (X509Certificate) iVarJ.cw().get(0);
            throw new SSLPeerUnverifiedException("Hostname " + jVarJ.j().ae() + " not verified:\n    certificate: " + com.bytedance.sdk.component.cw.xt.ae.j((Certificate) x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + com.bytedance.sdk.component.cw.xt.j.g.up.j(x509Certificate));
        } catch (AssertionError e2) {
            e = e2;
            if (!com.bytedance.sdk.component.cw.xt.j.cw.j(e)) {
                throw e;
            }
            throw new IOException(e);
        } catch (Throwable th2) {
            th = th2;
            sSLSocket2 = sSLSocket;
            if (sSLSocket2 != null) {
                com.bytedance.sdk.component.cw.xt.j.ae.up.xt().xt(sSLSocket2);
            }
            com.bytedance.sdk.component.cw.xt.j.cw.j((Socket) sSLSocket2);
            throw th;
        }
    }

    private s j(int i, int i2, s sVar, mi miVar) throws IOException {
        String str = "CONNECT " + com.bytedance.sdk.component.cw.xt.j.cw.j(miVar, true) + " HTTP/1.1";
        while (true) {
            com.bytedance.sdk.component.cw.xt.j.r.j jVar = new com.bytedance.sdk.component.cw.xt.j.r.j(null, null, this.ws, this.az);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.ws.j().j(i, timeUnit);
            this.az.j().j(i2, timeUnit);
            jVar.j(sVar.cw(), str);
            jVar.xt();
            p pVarJ = jVar.j(false).j(sVar).j();
            long j = com.bytedance.sdk.component.cw.xt.j.cw.up.j(pVarJ);
            if (j == -1) {
                j = 0;
            }
            com.bytedance.sdk.component.cw.j.mi miVarXt = jVar.xt(j);
            com.bytedance.sdk.component.cw.xt.j.cw.xt(miVarXt, Integer.MAX_VALUE, timeUnit);
            miVarXt.close();
            int iCw = pVarJ.cw();
            if (iCw == 200) {
                if (this.ws.cw().up() && this.az.cw().up()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (iCw == 407) {
                s sVarJ = this.tl.j().r().j(this.tl, pVarJ);
                if (sVarJ != null) {
                    if ("close".equalsIgnoreCase(pVarJ.j("Connection"))) {
                        return sVarJ;
                    }
                    sVar = sVarJ;
                } else {
                    throw new IOException("Failed to authenticate with proxy");
                }
            } else {
                throw new IOException("Unexpected response code for CONNECT: " + pVarJ.cw());
            }
        }
    }

    public boolean j(com.bytedance.sdk.component.cw.xt.j jVar, la laVar) {
        if (this.r.size() >= this.cw || this.j || !com.bytedance.sdk.component.cw.xt.j.j.j.j(this.tl.j(), jVar)) {
            return false;
        }
        if (jVar.j().ae().equals(j().j().j().ae())) {
            return true;
        }
        if (this.jy == null || laVar == null || laVar.xt().type() != Proxy.Type.DIRECT || this.tl.xt().type() != Proxy.Type.DIRECT || !this.tl.cw().equals(laVar.cw()) || laVar.j().oq() != com.bytedance.sdk.component.cw.xt.j.g.up.j || !j(jVar.j())) {
            return false;
        }
        try {
            jVar.qv().j(jVar.j().ae(), r().cw());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public boolean j(mi miVar) {
        if (miVar.tl() != this.tl.j().j().tl()) {
            return false;
        }
        if (miVar.ae().equals(this.tl.j().j().ae())) {
            return true;
        }
        return this.qv != null && com.bytedance.sdk.component.cw.xt.j.g.up.j.j(miVar.ae(), (X509Certificate) this.qv.cw().get(0));
    }

    public com.bytedance.sdk.component.cw.xt.j.cw.cw j(v vVar, kt.j jVar, ae aeVar) throws SocketException {
        if (this.jy != null) {
            return new com.bytedance.sdk.component.cw.xt.j.up.m(vVar, jVar, aeVar, this.jy);
        }
        this.oq.setSoTimeout(jVar.cw());
        com.bytedance.sdk.component.cw.j.kt ktVarJ = this.ws.j();
        long jCw = jVar.cw();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ktVarJ.j(jCw, timeUnit);
        this.az.j().j(jVar.r(), timeUnit);
        return new com.bytedance.sdk.component.cw.xt.j.r.j(vVar, aeVar, this.ws, this.az);
    }

    @Override // com.bytedance.sdk.component.cw.xt.g
    public la j() {
        return this.tl;
    }

    public boolean j(boolean z) {
        if (this.oq.isClosed() || this.oq.isInputShutdown() || this.oq.isOutputShutdown()) {
            return false;
        }
        com.bytedance.sdk.component.cw.xt.j.up.ae aeVar = this.jy;
        if (aeVar != null) {
            return !aeVar.r();
        }
        if (z) {
            try {
                int soTimeout = this.oq.getSoTimeout();
                try {
                    this.oq.setSoTimeout(1);
                    return !this.ws.up();
                } finally {
                    this.oq.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.up.ae.xt
    public void j(com.bytedance.sdk.component.cw.xt.j.up.g gVar) throws IOException {
        gVar.j(com.bytedance.sdk.component.cw.xt.j.up.xt.REFUSED_STREAM);
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.up.ae.xt
    public void j(com.bytedance.sdk.component.cw.xt.j.up.ae aeVar) {
        synchronized (this.ae) {
            this.cw = aeVar.j();
        }
    }
}
