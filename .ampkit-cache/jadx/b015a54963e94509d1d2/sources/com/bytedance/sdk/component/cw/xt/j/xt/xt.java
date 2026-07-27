package com.bytedance.sdk.component.cw.xt.j.xt;

import com.bytedance.sdk.component.cw.xt.qv;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes2.dex */
public final class xt {
    private boolean cw;
    private final List<qv> j;
    private boolean r;
    private int xt = 0;

    public xt(List<qv> list) {
        this.j = list;
    }

    private boolean xt(SSLSocket sSLSocket) {
        for (int i = this.xt; i < this.j.size(); i++) {
            if (this.j.get(i).j(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    public qv j(SSLSocket sSLSocket) throws IOException {
        qv qvVar;
        int i = this.xt;
        int size = this.j.size();
        while (true) {
            if (i >= size) {
                qvVar = null;
                break;
            }
            qvVar = this.j.get(i);
            if (qvVar.j(sSLSocket)) {
                this.xt = i + 1;
                break;
            }
            i++;
        }
        if (qvVar != null) {
            this.cw = xt(sSLSocket);
            com.bytedance.sdk.component.cw.xt.j.j.j.j(qvVar, sSLSocket, this.r);
            return qvVar;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.r + ", modes=" + this.j + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    public boolean j(IOException iOException) {
        this.r = true;
        if (!this.cw || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        boolean z = iOException instanceof SSLHandshakeException;
        if ((z && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        return z || (iOException instanceof SSLProtocolException);
    }
}
