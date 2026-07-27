package com.bytedance.sdk.component.cw.xt;

import com.bytedance.sdk.component.cw.xt.mi;
import com.xiaomi.mipush.sdk.Constants;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class j {
    final ProxySelector ae;
    final SocketFactory cw;
    final SSLSocketFactory g;
    final mi j;
    final List<qv> m;
    final HostnameVerifier oq;
    final ae qv;
    final xt r;
    final Proxy tl;
    final List<x> up;
    final az xt;

    public j(String str, int i, az azVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, ae aeVar, xt xtVar, Proxy proxy, List<x> list, List<qv> list2, ProxySelector proxySelector) {
        this.j = new mi.j().j(sSLSocketFactory != null ? "https" : "http").r(str).j(i).cw();
        if (azVar == null) {
            throw new NullPointerException("dns == null");
        }
        this.xt = azVar;
        if (socketFactory == null) {
            throw new NullPointerException("socketFactory == null");
        }
        this.cw = socketFactory;
        if (xtVar == null) {
            throw new NullPointerException("proxyAuthenticator == null");
        }
        this.r = xtVar;
        if (list == null) {
            throw new NullPointerException("protocols == null");
        }
        this.up = com.bytedance.sdk.component.cw.xt.j.cw.j(list);
        if (list2 == null) {
            throw new NullPointerException("connectionSpecs == null");
        }
        this.m = com.bytedance.sdk.component.cw.xt.j.cw.j(list2);
        if (proxySelector == null) {
            throw new NullPointerException("proxySelector == null");
        }
        this.ae = proxySelector;
        this.tl = proxy;
        this.g = sSLSocketFactory;
        this.oq = hostnameVerifier;
        this.qv = aeVar;
    }

    public ProxySelector ae() {
        return this.ae;
    }

    public SocketFactory cw() {
        return this.cw;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.j.equals(jVar.j) && j(jVar);
    }

    public SSLSocketFactory g() {
        return this.g;
    }

    public int hashCode() {
        int iHashCode = (((((((((((this.j.hashCode() + 527) * 31) + this.xt.hashCode()) * 31) + this.r.hashCode()) * 31) + this.up.hashCode()) * 31) + this.m.hashCode()) * 31) + this.ae.hashCode()) * 31;
        Proxy proxy = this.tl;
        int iHashCode2 = (iHashCode + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.g;
        int iHashCode3 = (iHashCode2 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.oq;
        int iHashCode4 = (iHashCode3 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        ae aeVar = this.qv;
        return iHashCode4 + (aeVar != null ? aeVar.hashCode() : 0);
    }

    public mi j() {
        return this.j;
    }

    public List<qv> m() {
        return this.m;
    }

    public HostnameVerifier oq() {
        return this.oq;
    }

    public ae qv() {
        return this.qv;
    }

    public xt r() {
        return this.r;
    }

    public Proxy tl() {
        return this.tl;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        sb.append(this.j.ae());
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(this.j.tl());
        if (this.tl != null) {
            sb.append(", proxy=");
            sb.append(this.tl);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.ae);
        }
        sb.append("}");
        return sb.toString();
    }

    public List<x> up() {
        return this.up;
    }

    public az xt() {
        return this.xt;
    }

    boolean j(j jVar) {
        return this.xt.equals(jVar.xt) && this.r.equals(jVar.r) && this.up.equals(jVar.up) && this.m.equals(jVar.m) && this.ae.equals(jVar.ae) && com.bytedance.sdk.component.cw.xt.j.cw.j(this.tl, jVar.tl) && com.bytedance.sdk.component.cw.xt.j.cw.j(this.g, jVar.g) && com.bytedance.sdk.component.cw.xt.j.cw.j(this.oq, jVar.oq) && com.bytedance.sdk.component.cw.xt.j.cw.j(this.qv, jVar.qv) && j().tl() == jVar.j().tl();
    }
}
