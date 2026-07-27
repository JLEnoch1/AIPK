package com.bytedance.sdk.component.cw.xt;

import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes2.dex */
public final class i {
    private final List<Certificate> cw;
    private final gq j;
    private final List<Certificate> r;
    private final tl xt;

    private i(gq gqVar, tl tlVar, List<Certificate> list, List<Certificate> list2) {
        this.j = gqVar;
        this.xt = tlVar;
        this.cw = list;
        this.r = list2;
    }

    public static i j(SSLSession sSLSession) {
        String cipherSuite;
        Certificate[] peerCertificates = null;
        try {
            cipherSuite = sSLSession.getCipherSuite();
        } catch (Exception unused) {
            cipherSuite = null;
        }
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        tl tlVarJ = tl.j(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        gq gqVarJ = gq.j(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused2) {
        }
        List listJ = peerCertificates != null ? com.bytedance.sdk.component.cw.xt.j.cw.j(peerCertificates) : Collections.emptyList();
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        return new i(gqVarJ, tlVarJ, listJ, localCertificates != null ? com.bytedance.sdk.component.cw.xt.j.cw.j(localCertificates) : Collections.emptyList());
    }

    public List<Certificate> cw() {
        return this.cw;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.j.equals(iVar.j) && this.xt.equals(iVar.xt) && this.cw.equals(iVar.cw) && this.r.equals(iVar.r);
    }

    public int hashCode() {
        return ((((((this.j.hashCode() + 527) * 31) + this.xt.hashCode()) * 31) + this.cw.hashCode()) * 31) + this.r.hashCode();
    }

    public List<Certificate> r() {
        return this.r;
    }

    public tl xt() {
        return this.xt;
    }

    public gq j() {
        return this.j;
    }
}
