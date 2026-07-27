package com.bytedance.sdk.component.cw.xt;

import android.os.Bundle;
import com.bytedance.sdk.component.cw.xt.av;
import com.bytedance.sdk.component.cw.xt.p;
import com.bytedance.sdk.component.cw.xt.w;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes2.dex */
public class v implements Cloneable {
    static final List<x> j = com.bytedance.sdk.component.cw.xt.j.cw.j(x.HTTP_2, x.HTTP_1_1);
    static final List<qv> xt = com.bytedance.sdk.component.cw.xt.j.cw.j(qv.j, qv.cw);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f8092a;
    final List<kt> ae;
    final com.bytedance.sdk.component.cw.xt.j.g.cw av;
    final SSLSocketFactory az;
    final boolean ch;
    final ws cw;
    final az f;
    final av.j g;
    public Set<String> h;
    final HostnameVerifier i;
    final com.bytedance.sdk.component.cw.xt.j.j.m jy;
    final xt kt;
    final int l;
    final List<qv> m;
    final xt mi;
    final ProxySelector oq;
    final int p;
    final jy qv;
    final Proxy r;
    final int s;
    final oq tj;
    final List<kt> tl;
    final List<x> up;
    final boolean v;
    final cw vl;
    final ae w;
    final SocketFactory ws;
    final boolean x;

    public static final class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8093a;
        av.j ae;
        ae av;
        HostnameVerifier az;
        public int ch;
        public List<x> cw;
        boolean f;
        jy g;
        public TimeUnit gq;
        public TimeUnit h;
        xt i;
        ws j;
        SSLSocketFactory jy;
        az kt;
        public Bundle l;
        public TimeUnit la;
        final List<kt> m;
        oq mi;
        cw oq;
        public Set<String> p;
        com.bytedance.sdk.component.cw.xt.j.j.m qv;
        List<qv> r;
        public int s;
        boolean tj;
        ProxySelector tl;
        public final List<kt> up;
        boolean v;
        SocketFactory vl;
        xt w;
        com.bytedance.sdk.component.cw.xt.j.g.cw ws;
        public int x;
        Proxy xt;

        public j() {
            this("");
        }

        public j cw(long j, TimeUnit timeUnit) {
            this.s = com.bytedance.sdk.component.cw.xt.j.cw.j("timeout", j, timeUnit);
            return this;
        }

        public j j(long j, TimeUnit timeUnit) {
            this.x = com.bytedance.sdk.component.cw.xt.j.cw.j("timeout", j, timeUnit);
            return this;
        }

        public j xt(long j, TimeUnit timeUnit) {
            this.ch = com.bytedance.sdk.component.cw.xt.j.cw.j("timeout", j, timeUnit);
            return this;
        }

        public j(String str) {
            this.up = new ArrayList();
            this.m = new ArrayList();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.h = timeUnit;
            this.la = timeUnit;
            this.gq = timeUnit;
            this.j = new ws(str);
            this.cw = v.j;
            this.r = v.xt;
            this.ae = av.j(av.j);
            this.tl = ProxySelector.getDefault();
            this.g = jy.j;
            this.vl = SocketFactory.getDefault();
            this.az = com.bytedance.sdk.component.cw.xt.j.g.up.j;
            this.av = ae.j;
            xt xtVar = xt.j;
            this.i = xtVar;
            this.w = xtVar;
            this.mi = new oq();
            this.kt = az.j;
            this.tj = true;
            this.f = true;
            this.v = true;
            this.x = 10000;
            this.ch = 10000;
            this.s = 10000;
            this.f8093a = 0;
        }

        public j j(kt ktVar) {
            if (ktVar == null) {
                throw new IllegalArgumentException("interceptor == null");
            }
            this.up.add(ktVar);
            return this;
        }

        public j j(av avVar) {
            if (avVar != null) {
                this.ae = av.j(avVar);
                return this;
            }
            throw new NullPointerException("eventListener == null");
        }

        public j j(Set<String> set) {
            this.p = set;
            return this;
        }

        public v j() {
            return new v(this);
        }
    }

    static {
        com.bytedance.sdk.component.cw.xt.j.j.j = new com.bytedance.sdk.component.cw.xt.j.j() { // from class: com.bytedance.sdk.component.cw.xt.v.1
            @Override // com.bytedance.sdk.component.cw.xt.j.j
            public void j(w.j jVar, String str) {
                jVar.j(str);
            }

            @Override // com.bytedance.sdk.component.cw.xt.j.j
            public void xt(oq oqVar, com.bytedance.sdk.component.cw.xt.j.xt.cw cwVar) {
                oqVar.j(cwVar);
            }

            @Override // com.bytedance.sdk.component.cw.xt.j.j
            public void j(w.j jVar, String str, String str2) {
                jVar.xt(str, str2);
            }

            @Override // com.bytedance.sdk.component.cw.xt.j.j
            public boolean j(oq oqVar, com.bytedance.sdk.component.cw.xt.j.xt.cw cwVar) {
                return oqVar.xt(cwVar);
            }

            @Override // com.bytedance.sdk.component.cw.xt.j.j
            public com.bytedance.sdk.component.cw.xt.j.xt.cw j(oq oqVar, com.bytedance.sdk.component.cw.xt.j jVar, com.bytedance.sdk.component.cw.xt.j.xt.ae aeVar, la laVar) {
                return oqVar.j(jVar, aeVar, laVar);
            }

            @Override // com.bytedance.sdk.component.cw.xt.j.j
            public boolean j(com.bytedance.sdk.component.cw.xt.j jVar, com.bytedance.sdk.component.cw.xt.j jVar2) {
                return jVar.j(jVar2);
            }

            @Override // com.bytedance.sdk.component.cw.xt.j.j
            public Socket j(oq oqVar, com.bytedance.sdk.component.cw.xt.j jVar, com.bytedance.sdk.component.cw.xt.j.xt.ae aeVar) {
                return oqVar.j(jVar, aeVar);
            }

            @Override // com.bytedance.sdk.component.cw.xt.j.j
            public com.bytedance.sdk.component.cw.xt.j.xt.r j(oq oqVar) {
                return oqVar.j;
            }

            @Override // com.bytedance.sdk.component.cw.xt.j.j
            public int j(p.j jVar) {
                return jVar.cw;
            }

            @Override // com.bytedance.sdk.component.cw.xt.j.j
            public void j(qv qvVar, SSLSocket sSLSocket, boolean z) {
                qvVar.j(sSLSocket, z);
            }
        };
    }

    public v() {
        this(new j());
    }

    private X509TrustManager ch() {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    return (X509TrustManager) trustManager;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (GeneralSecurityException e) {
            throw com.bytedance.sdk.component.cw.xt.j.cw.j("No System TLS", (Exception) e);
        }
    }

    private SSLSocketFactory j(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContext.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw com.bytedance.sdk.component.cw.xt.j.cw.j("No System TLS", (Exception) e);
        }
    }

    com.bytedance.sdk.component.cw.xt.j.j.m ae() {
        cw cwVar = this.vl;
        return cwVar != null ? cwVar.j : this.jy;
    }

    public boolean av() {
        return this.v;
    }

    public oq az() {
        return this.tj;
    }

    public int cw() {
        return this.l;
    }

    public List<kt> f() {
        return this.ae;
    }

    public SocketFactory g() {
        return this.ws;
    }

    public boolean i() {
        return this.x;
    }

    public xt jy() {
        return this.kt;
    }

    public List<x> kt() {
        return this.up;
    }

    public jy m() {
        return this.qv;
    }

    public ws mi() {
        return this.cw;
    }

    public SSLSocketFactory oq() {
        return this.az;
    }

    public HostnameVerifier qv() {
        return this.i;
    }

    public Proxy r() {
        return this.r;
    }

    public List<qv> tj() {
        return this.m;
    }

    public az tl() {
        return this.f;
    }

    public ProxySelector up() {
        return this.oq;
    }

    public List<kt> v() {
        return this.tl;
    }

    public ae vl() {
        return this.w;
    }

    public boolean w() {
        return this.ch;
    }

    public xt ws() {
        return this.mi;
    }

    public av.j x() {
        return this.g;
    }

    public int xt() {
        return this.f8092a;
    }

    v(j jVar) {
        boolean z;
        this.cw = jVar.j;
        this.r = jVar.xt;
        this.up = jVar.cw;
        List<qv> list = jVar.r;
        this.m = list;
        this.ae = com.bytedance.sdk.component.cw.xt.j.cw.j(jVar.up);
        this.tl = com.bytedance.sdk.component.cw.xt.j.cw.j(jVar.m);
        this.g = jVar.ae;
        this.oq = jVar.tl;
        this.qv = jVar.g;
        this.vl = jVar.oq;
        this.jy = jVar.qv;
        this.ws = jVar.vl;
        this.h = jVar.p;
        Iterator<qv> it = list.iterator();
        loop0: while (true) {
            while (it.hasNext()) {
                z = z || it.next().j();
            }
        }
        SSLSocketFactory sSLSocketFactory = jVar.jy;
        if (sSLSocketFactory == null && z) {
            X509TrustManager x509TrustManagerCh = ch();
            this.az = j(x509TrustManagerCh);
            this.av = com.bytedance.sdk.component.cw.xt.j.g.cw.j(x509TrustManagerCh);
        } else {
            this.az = sSLSocketFactory;
            this.av = jVar.ws;
        }
        this.i = jVar.az;
        this.w = jVar.av.j(this.av);
        this.mi = jVar.i;
        this.kt = jVar.w;
        oq oqVar = jVar.mi;
        this.tj = oqVar;
        if (oqVar != null) {
            oqVar.j(jVar.l);
        }
        this.f = jVar.kt;
        this.v = jVar.tj;
        this.x = jVar.f;
        this.ch = jVar.v;
        this.s = jVar.x;
        this.f8092a = jVar.ch;
        this.l = jVar.s;
        this.p = jVar.f8093a;
        if (this.ae.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.ae);
        }
        if (this.tl.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.tl);
        }
    }

    public int j() {
        return this.s;
    }

    public up j(s sVar) {
        return ch.j(this, sVar, false);
    }
}
