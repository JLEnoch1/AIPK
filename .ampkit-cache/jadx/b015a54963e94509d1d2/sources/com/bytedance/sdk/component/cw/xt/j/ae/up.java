package com.bytedance.sdk.component.cw.xt.j.ae;

import com.bytedance.sdk.component.cw.xt.j.g.m;
import com.bytedance.sdk.component.cw.xt.v;
import com.bytedance.sdk.component.cw.xt.x;
import com.bytedance.sdk.component.utils.vl;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    private static final up j = j();
    private static final Logger xt = Logger.getLogger(v.class.getName());

    public static up xt() {
        return j;
    }

    public String cw() {
        return "OkHttp";
    }

    public String j(SSLSocket sSLSocket) {
        return null;
    }

    public void j(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    public void j(SSLSocket sSLSocket, String str, List<x> list) {
    }

    public void xt(SSLSocket sSLSocket) {
    }

    public boolean xt(String str) {
        return true;
    }

    static byte[] xt(List<x> list) {
        com.bytedance.sdk.component.cw.j.cw cwVar = new com.bytedance.sdk.component.cw.j.cw();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            x xVar = list.get(i);
            if (xVar != x.HTTP_1_0) {
                cwVar.g(xVar.toString().length());
                cwVar.xt(xVar.toString());
            }
        }
        try {
            return cwVar.i();
        } catch (IOException e) {
            vl.j(e);
            return null;
        }
    }

    public void j(int i, String str, Throwable th) {
        xt.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public Object j(String str) {
        if (xt.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public void j(String str, Object obj) {
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        j(5, str, (Throwable) obj);
    }

    public static List<String> j(List<x> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            x xVar = list.get(i);
            if (xVar != x.HTTP_1_0) {
                arrayList.add(xVar.toString());
            }
        }
        return arrayList;
    }

    public m xt(X509TrustManager x509TrustManager) {
        return new com.bytedance.sdk.component.cw.xt.j.g.xt(x509TrustManager.getAcceptedIssuers());
    }

    public com.bytedance.sdk.component.cw.xt.j.g.cw j(X509TrustManager x509TrustManager) {
        return new com.bytedance.sdk.component.cw.xt.j.g.j(xt(x509TrustManager));
    }

    private static up j() {
        up upVarJ = j.j();
        if (upVarJ != null) {
            return upVarJ;
        }
        xt xtVarJ = xt.j();
        if (xtVarJ != null) {
            return xtVarJ;
        }
        up upVarJ2 = cw.j();
        return upVarJ2 != null ? upVarJ2 : new up();
    }
}
