package com.bytedance.sdk.component.cw.xt.j.xt;

import com.bytedance.sdk.component.cw.xt.av;
import com.bytedance.sdk.component.cw.xt.la;
import com.bytedance.sdk.component.cw.xt.mi;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class m {
    private final com.bytedance.sdk.component.cw.xt.up cw;
    private final com.bytedance.sdk.component.cw.xt.j j;
    private int m;
    private final av r;
    private final r xt;
    private List<Proxy> up = Collections.emptyList();
    private List<InetSocketAddress> ae = Collections.emptyList();
    private final List<la> tl = new ArrayList();

    public static final class j {
        private final List<la> j;
        private int xt = 0;

        j(List<la> list) {
            this.j = list;
        }

        public List<la> cw() {
            return new ArrayList(this.j);
        }

        public boolean j() {
            return this.xt < this.j.size();
        }

        public la xt() {
            if (!j()) {
                throw new NoSuchElementException();
            }
            List<la> list = this.j;
            int i = this.xt;
            this.xt = i + 1;
            return list.get(i);
        }
    }

    public m(com.bytedance.sdk.component.cw.xt.j jVar, r rVar, com.bytedance.sdk.component.cw.xt.up upVar, av avVar) throws IOException {
        this.j = jVar;
        this.xt = rVar;
        this.cw = upVar;
        this.r = avVar;
        j(jVar.j(), jVar.tl());
    }

    private boolean cw() {
        return this.m < this.up.size();
    }

    private Proxy r() throws IOException {
        if (!cw()) {
            throw new SocketException("No route to " + this.j.j().ae() + "; exhausted proxy configurations: " + this.up);
        }
        List<Proxy> list = this.up;
        int i = this.m;
        this.m = i + 1;
        Proxy proxy = list.get(i);
        j(proxy);
        return proxy;
    }

    public boolean j() {
        return cw() || !this.tl.isEmpty();
    }

    public j xt() throws IOException {
        if (!j()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (cw()) {
            Proxy proxyR = r();
            int size = this.ae.size();
            for (int i = 0; i < size; i++) {
                la laVar = new la(this.j, proxyR, this.ae.get(i));
                if (this.xt.cw(laVar)) {
                    this.tl.add(laVar);
                } else {
                    arrayList.add(laVar);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(this.tl);
            this.tl.clear();
        }
        return new j(arrayList);
    }

    public void j(la laVar, IOException iOException) {
        if (laVar.xt().type() != Proxy.Type.DIRECT && this.j.ae() != null) {
            this.j.ae().connectFailed(this.j.j().xt(), laVar.xt().address(), iOException);
        }
        this.xt.j(laVar);
    }

    private void j(mi miVar, Proxy proxy) throws IOException {
        List<Proxy> listJ;
        if (proxy != null) {
            this.up = Collections.singletonList(proxy);
        } else {
            try {
                List<Proxy> listSelect = this.j.ae().select(miVar.xt());
                if (listSelect != null && !listSelect.isEmpty()) {
                    listJ = com.bytedance.sdk.component.cw.xt.j.cw.j(listSelect);
                } else {
                    listJ = com.bytedance.sdk.component.cw.xt.j.cw.j(Proxy.NO_PROXY);
                }
                this.up = listJ;
            } catch (IllegalArgumentException unused) {
                throw new IOException();
            }
        }
        this.m = 0;
    }

    private void j(Proxy proxy) throws IOException {
        String strAe;
        int iTl;
        this.ae = new ArrayList();
        if (proxy.type() != Proxy.Type.DIRECT && proxy.type() != Proxy.Type.SOCKS) {
            SocketAddress socketAddressAddress = proxy.address();
            if (socketAddressAddress instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                strAe = j(inetSocketAddress);
                iTl = inetSocketAddress.getPort();
            } else {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass());
            }
        } else {
            strAe = this.j.j().ae();
            iTl = this.j.j().tl();
        }
        if (iTl > 0 && iTl <= 65535) {
            if (proxy.type() == Proxy.Type.SOCKS) {
                this.ae.add(InetSocketAddress.createUnresolved(strAe, iTl));
                return;
            }
            List<InetAddress> listJ = this.j.xt().j(strAe);
            if (listJ.isEmpty()) {
                return;
            }
            int size = listJ.size();
            for (int i = 0; i < size; i++) {
                this.ae.add(new InetSocketAddress(listJ.get(i), iTl));
            }
            return;
        }
        throw new SocketException("No route to " + strAe + Constants.COLON_SEPARATOR + iTl + "; port is out of range");
    }

    static String j(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return inetSocketAddress.getHostName();
        }
        return address.getHostAddress();
    }
}
