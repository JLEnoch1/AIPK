package com.bykv.vk.openvk.component.video.j.xt;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class oq extends ProxySelector {
    private static final List<Proxy> j = Collections.singletonList(Proxy.NO_PROXY);
    private final String cw;
    private final int r;
    private final ProxySelector xt = ProxySelector.getDefault();

    private oq(String str, int i) {
        this.cw = str;
        this.r = i;
    }

    static void j(String str, int i) {
        ProxySelector.setDefault(new oq(str, i));
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.xt.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        if (uri != null) {
            return (this.cw.equalsIgnoreCase(uri.getHost()) && this.r == uri.getPort()) ? j : this.xt.select(uri);
        }
        throw new IllegalArgumentException("URI can't be null");
    }
}
