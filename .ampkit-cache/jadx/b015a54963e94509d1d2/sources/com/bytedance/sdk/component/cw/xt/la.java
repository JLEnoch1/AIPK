package com.bytedance.sdk.component.cw.xt;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: classes2.dex */
public final class la {
    final InetSocketAddress cw;
    final j j;
    final Proxy xt;

    public la(j jVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (jVar == null) {
            throw new NullPointerException("address == null");
        }
        if (proxy == null) {
            throw new NullPointerException("proxy == null");
        }
        if (inetSocketAddress == null) {
            throw new NullPointerException("inetSocketAddress == null");
        }
        this.j = jVar;
        this.xt = proxy;
        this.cw = inetSocketAddress;
    }

    public InetSocketAddress cw() {
        return this.cw;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof la)) {
            return false;
        }
        la laVar = (la) obj;
        return laVar.j.equals(this.j) && laVar.xt.equals(this.xt) && laVar.cw.equals(this.cw);
    }

    public int hashCode() {
        return ((((this.j.hashCode() + 527) * 31) + this.xt.hashCode()) * 31) + this.cw.hashCode();
    }

    public j j() {
        return this.j;
    }

    public boolean r() {
        return this.j.g != null && this.xt.type() == Proxy.Type.HTTP;
    }

    public String toString() {
        return "Route{" + this.cw + "}";
    }

    public Proxy xt() {
        return this.xt;
    }
}
