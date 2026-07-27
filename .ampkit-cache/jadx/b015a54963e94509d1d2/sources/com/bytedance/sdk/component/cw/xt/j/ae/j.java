package com.bytedance.sdk.component.cw.xt.j.ae;

import android.net.ssl.SSLSockets;
import android.os.Build;
import android.util.Log;
import com.bytedance.sdk.component.cw.xt.j.g.m;
import com.bytedance.sdk.component.cw.xt.x;
import com.bytedance.sdk.component.utils.vl;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.Security;
import java.security.cert.Certificate;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SNIHostName;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes2.dex */
class j extends up {
    private final r<Socket> cw;
    private final Class<?> j;
    private final cw m = cw.j();
    private final r<Socket> r;
    private final r<Socket> up;
    private final r<Socket> xt;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.cw.xt.j.ae.j$j, reason: collision with other inner class name */
    static final class C0283j extends com.bytedance.sdk.component.cw.xt.j.g.cw {
        private final Object j;
        private final Method xt;

        C0283j(Object obj, Method method) {
            this.j = obj;
            this.xt = method;
        }

        public boolean equals(Object obj) {
            return obj instanceof C0283j;
        }

        public int hashCode() {
            return 0;
        }

        @Override // com.bytedance.sdk.component.cw.xt.j.g.cw
        public List<Certificate> j(List<Certificate> list, String str) throws SSLPeerUnverifiedException {
            try {
                return (List) this.xt.invoke(this.j, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e2.getMessage());
                sSLPeerUnverifiedException.initCause(e2);
                throw sSLPeerUnverifiedException;
            }
        }
    }

    static final class xt implements m {
        private final X509TrustManager j;
        private final Method xt;

        xt(X509TrustManager x509TrustManager, Method method) {
            this.xt = method;
            this.j = x509TrustManager;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof xt)) {
                return false;
            }
            xt xtVar = (xt) obj;
            return this.j.equals(xtVar.j) && this.xt.equals(xtVar.xt);
        }

        public int hashCode() {
            return this.j.hashCode() + (this.xt.hashCode() * 31);
        }

        @Override // com.bytedance.sdk.component.cw.xt.j.g.m
        public X509Certificate j(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) this.xt.invoke(this.j, x509Certificate);
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
            } catch (IllegalAccessException e) {
                throw com.bytedance.sdk.component.cw.xt.j.cw.j("unable to get issues and signature", (Exception) e);
            } catch (InvocationTargetException unused) {
            }
            return null;
        }
    }

    j(Class<?> cls, r<Socket> rVar, r<Socket> rVar2, r<Socket> rVar3, r<Socket> rVar4) {
        this.j = cls;
        this.xt = rVar;
        this.cw = rVar2;
        this.r = rVar3;
        this.up = rVar4;
    }

    private static boolean r() {
        if (Security.getProvider("GMSCore_OpenSSL") != null) {
            return true;
        }
        try {
            Class.forName("android.net.Network");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.ae.up
    public void j(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        try {
            socket.connect(inetSocketAddress, i);
        } catch (AssertionError e) {
            if (!com.bytedance.sdk.component.cw.xt.j.cw.j(e)) {
                throw e;
            }
            throw new IOException(e);
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e2;
            }
            IOException iOException = new IOException("Exception in connect");
            iOException.initCause(e2);
            throw iOException;
        } catch (SecurityException e3) {
            IOException iOException2 = new IOException("Exception in connect");
            iOException2.initCause(e3);
            throw iOException2;
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.ae.up
    public boolean xt(String str) {
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return j(str, cls, cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return super.xt(str);
        } catch (IllegalAccessException e) {
            e = e;
            throw com.bytedance.sdk.component.cw.xt.j.cw.j("unable to determine cleartext support", e);
        } catch (IllegalArgumentException e2) {
            e = e2;
            throw com.bytedance.sdk.component.cw.xt.j.cw.j("unable to determine cleartext support", e);
        } catch (NoClassDefFoundError unused2) {
            if (Build.VERSION.SDK_INT < 23) {
                return super.xt(str);
            }
            return false;
        } catch (InvocationTargetException e3) {
            e = e3;
            throw com.bytedance.sdk.component.cw.xt.j.cw.j("unable to determine cleartext support", e);
        }
    }

    static final class cw {
        private final Method cw;
        private final Method j;
        private final Method xt;

        cw(Method method, Method method2, Method method3) {
            this.j = method;
            this.xt = method2;
            this.cw = method3;
        }

        Object j(String str) {
            Method method = this.j;
            if (method != null) {
                try {
                    Object objInvoke = method.invoke(null, new Object[0]);
                    this.xt.invoke(objInvoke, str);
                    return objInvoke;
                } catch (Exception unused) {
                }
            }
            return null;
        }

        boolean j(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                this.cw.invoke(obj, new Object[0]);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        static cw j() {
            Method method;
            Method method2;
            Method method3;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                method = cls.getMethod("get", new Class[0]);
                method3 = cls.getMethod("open", String.class);
                method2 = cls.getMethod("warnIfOpen", new Class[0]);
            } catch (Exception unused) {
                method = null;
                method2 = null;
                method3 = null;
            }
            return new cw(method, method3, method2);
        }
    }

    private boolean xt(String str, Class<?> cls, Object obj) throws IllegalAccessException, InvocationTargetException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", new Class[0]).invoke(obj, new Object[0])).booleanValue();
        } catch (NoSuchMethodException unused) {
            return super.xt(str);
        }
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.ae.up
    public void j(SSLSocket sSLSocket, String str, List<x> list) {
        if (str != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                try {
                    SSLSockets.setUseSessionTickets(sSLSocket, true);
                    SNIHostName sNIHostName = new SNIHostName(str);
                    SSLParameters sSLParameters = sSLSocket.getSSLParameters();
                    sSLParameters.setServerNames(Collections.singletonList(sNIHostName));
                    sSLSocket.setSSLParameters(sSLParameters);
                } catch (Throwable unused) {
                }
            } else {
                this.xt.xt(sSLSocket, Boolean.TRUE);
                this.cw.xt(sSLSocket, str);
            }
        }
        r<Socket> rVar = this.up;
        if (rVar == null || !rVar.j(sSLSocket)) {
            return;
        }
        this.up.r(sSLSocket, up.xt(list));
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.ae.up
    public m xt(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new xt(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.xt(x509TrustManager);
        }
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.ae.up
    public String j(SSLSocket sSLSocket) {
        byte[] bArr;
        r<Socket> rVar = this.r;
        if (rVar == null || !rVar.j(sSLSocket) || (bArr = (byte[]) this.r.r(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, com.bytedance.sdk.component.cw.xt.j.cw.up);
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.ae.up
    public void j(int i, String str, Throwable th) {
        int iMin;
        int i2 = i != 5 ? 3 : 5;
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            int iIndexOf = str.indexOf(10, i3);
            if (iIndexOf == -1) {
                iIndexOf = length;
            }
            while (true) {
                iMin = Math.min(iIndexOf, i3 + 4000);
                vl.j(i2, "OkHttp", str.substring(i3, iMin));
                if (iMin >= iIndexOf) {
                    break;
                } else {
                    i3 = iMin;
                }
            }
            i3 = iMin + 1;
        }
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.ae.up
    public Object j(String str) {
        return this.m.j(str);
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.ae.up
    public void j(String str, Object obj) {
        if (this.m.j(obj)) {
            return;
        }
        j(5, str, (Throwable) null);
    }

    private boolean j(String str, Class<?> cls, Object obj) throws IllegalAccessException, InvocationTargetException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str)).booleanValue();
        } catch (NoSuchMethodException unused) {
            return xt(str, cls, obj);
        }
    }

    @Override // com.bytedance.sdk.component.cw.xt.j.ae.up
    public com.bytedance.sdk.component.cw.xt.j.g.cw j(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new C0283j(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.j(x509TrustManager);
        }
    }

    public static up j() {
        Class<?> cls;
        r rVar;
        r rVar2;
        try {
            try {
                cls = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            } catch (ClassNotFoundException unused) {
                cls = Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
            }
            Class<?> cls2 = cls;
            r rVar3 = new r(null, "setUseSessionTickets", Boolean.TYPE);
            r rVar4 = new r(null, "setHostname", String.class);
            if (r()) {
                r rVar5 = new r(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
                rVar2 = new r(null, "setAlpnProtocols", byte[].class);
                rVar = rVar5;
            } else {
                rVar = null;
                rVar2 = null;
            }
            return new j(cls2, rVar3, rVar4, rVar, rVar2);
        } catch (ClassNotFoundException unused2) {
            return null;
        }
    }
}
