package com.bytedance.sdk.component.cw.xt.j.cw;

import anet.channel.request.Request;
import anet.channel.util.HttpConstant;
import com.bytedance.sdk.component.cw.xt.a;
import com.bytedance.sdk.component.cw.xt.av;
import com.bytedance.sdk.component.cw.xt.h;
import com.bytedance.sdk.component.cw.xt.kt;
import com.bytedance.sdk.component.cw.xt.la;
import com.bytedance.sdk.component.cw.xt.mi;
import com.bytedance.sdk.component.cw.xt.p;
import com.bytedance.sdk.component.cw.xt.s;
import com.bytedance.sdk.component.cw.xt.v;
import com.bytedance.sdk.component.cw.xt.x;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.HttpRetryException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class oq implements kt {
    private com.bytedance.sdk.component.cw.xt.j.xt.ae cw;
    private final v j;
    private Object r;
    private volatile boolean up;
    private final boolean xt;

    public oq(v vVar, boolean z) {
        this.j = vVar;
        this.xt = z;
    }

    public void j() {
        this.up = true;
        com.bytedance.sdk.component.cw.xt.j.xt.ae aeVar = this.cw;
        if (aeVar != null) {
            aeVar.up();
        }
    }

    public boolean xt() {
        return this.up;
    }

    public void j(Object obj) {
        this.r = obj;
    }

    @Override // com.bytedance.sdk.component.cw.xt.kt
    public p j(kt.j jVar) throws Throwable {
        String strJ;
        String str;
        int i;
        IOException iOException;
        int i2;
        ArrayList arrayList;
        p pVarJ;
        int i3;
        int i4;
        s sVarJ = jVar.j();
        ae aeVar = (ae) jVar;
        com.bytedance.sdk.component.cw.xt.up upVarCall = aeVar.call();
        av avVarTl = aeVar.tl();
        this.cw = new com.bytedance.sdk.component.cw.xt.j.xt.ae(this.j.az(), j(sVarJ.j()), upVarCall, avVarTl, this.r);
        try {
            int i5 = Integer.parseInt(sVarJ.cw().j("csj_client_source_from"));
            strJ = sVarJ.cw().j("csj_extra_info");
            try {
                sVarJ = sVarJ.m().xt("csj_client_source_from").xt("csj_extra_info").j();
                i = i5;
                str = strJ;
            } catch (Exception unused) {
                str = strJ;
                i = 0;
            }
        } catch (Exception unused2) {
            strJ = "";
        }
        String string = sVarJ.j().toString();
        ArrayList arrayList2 = new ArrayList();
        p pVar = null;
        int i6 = 0;
        while (!this.up) {
            if (this.j.h != null && sVarJ.j() != null) {
                Iterator<String> it = this.j.h.iterator();
                while (it.hasNext()) {
                    Iterator<String> it2 = it;
                    String[] strArrSplit = it.next().split("@");
                    av avVar = avVarTl;
                    if (strArrSplit.length >= 2) {
                        String str2 = strArrSplit[0];
                        try {
                            i4 = Integer.parseInt(strArrSplit[1]);
                        } catch (Exception unused3) {
                            i4 = 0;
                        }
                        if ((i4 & i) != 0 && Pattern.compile(str2).matcher(sVarJ.j().toString()).find()) {
                            p.j jVar2 = new p.j();
                            jVar2.j(8848);
                            jVar2.j(sVarJ.j().toString());
                            jVar2.j(sVarJ);
                            jVar2.j(x.HTTP_1_1);
                            jVar2.j(com.bytedance.sdk.component.cw.xt.j.cw.cw);
                            if (arrayList2.size() > 0) {
                                arrayList2.add(0, string);
                                return jVar2.j("csj-location-record", arrayList2.toString()).j("csj-source-from", String.valueOf(i)).j("csj-extra-info", String.valueOf(str)).j();
                            }
                            return jVar2.j();
                        }
                    }
                    it = it2;
                    avVarTl = avVar;
                }
            }
            av avVar2 = avVarTl;
            try {
            } catch (com.bytedance.sdk.component.cw.xt.j.xt.up e) {
                e = e;
                i2 = i;
                arrayList = arrayList2;
            } catch (IOException e2) {
                e = e2;
                i2 = i;
                arrayList = arrayList2;
                iOException = null;
            } catch (Throwable th) {
                th = th;
                iOException = null;
            }
            try {
                pVarJ = aeVar.j(sVarJ, this.cw, null, null);
                if (pVar != null) {
                    pVarJ = pVarJ.g().cw(pVar.g().j((h) null).j()).j();
                }
                sVarJ = j(pVarJ);
            } catch (com.bytedance.sdk.component.cw.xt.j.xt.up e3) {
                e = e3;
                i2 = i;
                arrayList = arrayList2;
                if (!j(e.j(), false, sVarJ)) {
                    throw e.j();
                }
                i = i2;
            } catch (IOException e4) {
                e = e4;
                i2 = i;
                arrayList = arrayList2;
                iOException = null;
                try {
                    if (!j(e, !(e instanceof com.bytedance.sdk.component.cw.xt.j.up.j), sVarJ)) {
                        throw e;
                    }
                    i = i2;
                } catch (Throwable th2) {
                    th = th2;
                    this.cw.j(iOException);
                    this.cw.cw();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                iOException = null;
                this.cw.j(iOException);
                this.cw.cw();
                throw th;
            }
            if (sVarJ == null) {
                if (!this.xt) {
                    this.cw.cw();
                }
                if (arrayList2.size() <= 0) {
                    return pVarJ;
                }
                arrayList2.add(0, string);
                return pVarJ.g().j("csj-location-record", arrayList2.toString()).j("csj-source-from", String.valueOf(i)).j("csj-extra-info", String.valueOf(str)).j();
            }
            arrayList2.add(sVarJ.j().toString());
            com.bytedance.sdk.component.cw.xt.j.cw.j(pVarJ.tl());
            int i7 = i6 + 1;
            if (i7 <= 20) {
                if (!(sVarJ.r() instanceof vl)) {
                    if (!j(pVarJ, sVarJ.j())) {
                        this.cw.cw();
                        i3 = i;
                        arrayList = arrayList2;
                        this.cw = new com.bytedance.sdk.component.cw.xt.j.xt.ae(this.j.az(), j(sVarJ.j()), upVarCall, avVar2, this.r);
                    } else {
                        i3 = i;
                        arrayList = arrayList2;
                        if (this.cw.j() != null) {
                            throw new IllegalStateException("Closing the body of " + pVarJ + " didn't close its backing stream. Bad interceptor?");
                        }
                    }
                    i = i3;
                    pVar = pVarJ;
                    i6 = i7;
                    arrayList2 = arrayList;
                    avVarTl = avVar2;
                } else {
                    this.cw.cw();
                    throw new HttpRetryException("Cannot retry streamed HTTP body", pVarJ.cw());
                }
            } else {
                this.cw.cw();
                throw new ProtocolException("Too many follow-up requests: ".concat(String.valueOf(i7)));
            }
        }
        this.cw.cw();
        throw new IOException("Canceled");
    }

    private com.bytedance.sdk.component.cw.xt.j j(mi miVar) {
        SSLSocketFactory sSLSocketFactoryOq;
        HostnameVerifier hostnameVerifierQv;
        com.bytedance.sdk.component.cw.xt.ae aeVarVl;
        if (miVar.r()) {
            sSLSocketFactoryOq = this.j.oq();
            hostnameVerifierQv = this.j.qv();
            aeVarVl = this.j.vl();
        } else {
            sSLSocketFactoryOq = null;
            hostnameVerifierQv = null;
            aeVarVl = null;
        }
        return new com.bytedance.sdk.component.cw.xt.j(miVar.ae(), miVar.tl(), this.j.tl(), this.j.g(), sSLSocketFactoryOq, hostnameVerifierQv, aeVarVl, this.j.ws(), this.j.r(), this.j.kt(), this.j.tj(), this.j.up());
    }

    private boolean j(IOException iOException, boolean z, s sVar) {
        this.cw.j(iOException);
        if (this.j.w()) {
            return !(z && (sVar.r() instanceof vl)) && j(iOException, z) && this.cw.m();
        }
        return false;
    }

    private boolean j(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private s j(p pVar) throws IOException {
        String strJ;
        mi miVarCw;
        Proxy proxyR;
        if (pVar != null) {
            com.bytedance.sdk.component.cw.xt.j.xt.cw cwVarXt = this.cw.xt();
            la laVarJ = cwVarXt != null ? cwVarXt.j() : null;
            int iCw = pVar.cw();
            String strXt = pVar.j().xt();
            if (iCw == 307 || iCw == 308) {
                if (!strXt.equals("GET") && !strXt.equals(Request.Method.HEAD)) {
                    return null;
                }
            } else {
                if (iCw == 401) {
                    return this.j.jy().j(laVarJ, pVar);
                }
                if (iCw == 407) {
                    if (laVarJ != null) {
                        proxyR = laVarJ.xt();
                    } else {
                        proxyR = this.j.r();
                    }
                    if (proxyR.type() == Proxy.Type.HTTP) {
                        return this.j.ws().j(laVarJ, pVar);
                    }
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                if (iCw == 408) {
                    if (!this.j.w() || (pVar.j().r() instanceof vl)) {
                        return null;
                    }
                    if (pVar.qv() == null || pVar.qv().cw() != 408) {
                        return pVar.j();
                    }
                    return null;
                }
                switch (iCw) {
                    case 300:
                    case 301:
                    case 302:
                    case 303:
                        break;
                    default:
                        return null;
                }
            }
            if (!this.j.i() || (strJ = pVar.j("Location")) == null || (miVarCw = pVar.j().j().cw(strJ)) == null) {
                return null;
            }
            if (!miVarCw.cw().equals(pVar.j().j().cw()) && !this.j.av()) {
                return null;
            }
            s.j jVarM = pVar.j().m();
            if (m.cw(strXt)) {
                boolean zR = m.r(strXt);
                if (m.up(strXt)) {
                    jVarM.j("GET", (a) null);
                } else {
                    jVarM.j(strXt, zR ? pVar.j().r() : null);
                }
                if (!zR) {
                    jVarM.xt("Transfer-Encoding");
                    jVarM.xt("Content-Length");
                    jVarM.xt("Content-Type");
                }
            }
            if (!j(pVar, miVarCw)) {
                jVarM.xt(HttpConstant.AUTHORIZATION);
            }
            return jVarM.j(miVarCw).j();
        }
        throw new IllegalStateException();
    }

    private boolean j(p pVar, mi miVar) {
        mi miVarJ = pVar.j().j();
        return miVarJ.ae().equals(miVar.ae()) && miVarJ.tl() == miVar.tl() && miVarJ.cw().equals(miVar.cw());
    }
}
