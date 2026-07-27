package com.bykv.vk.openvk.component.video.j.xt;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import com.bykv.vk.openvk.component.video.j.xt.ae;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private static volatile m r;
    private volatile com.bykv.vk.openvk.component.video.j.xt.j.xt ae;
    private final AtomicInteger cw = new AtomicInteger(0);
    private final ae.cw g;
    private volatile ServerSocket j;
    private final AtomicBoolean jy;
    private volatile com.bykv.vk.openvk.component.video.j.xt.j.cw m;
    private volatile cw oq;
    private volatile cw qv;
    private final SparseArray<Set<ae>> tl;
    private volatile com.bykv.vk.openvk.component.video.j.xt.xt.cw up;
    private final Runnable vl;
    private volatile int xt;

    private static final class j implements Callable<Boolean> {
        private final String j;
        private final int xt;

        j(String str, int i) {
            this.j = str;
            this.xt = i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() {
            Socket socket;
            Throwable th;
            try {
                socket = new Socket(this.j, this.xt);
                try {
                    socket.setSoTimeout(2000);
                    OutputStream outputStream = socket.getOutputStream();
                    outputStream.write("Ping\n".getBytes(com.bykv.vk.openvk.component.video.j.cw.j.j));
                    outputStream.flush();
                    if ("OK".equals(new BufferedReader(new InputStreamReader(socket.getInputStream())).readLine())) {
                        return Boolean.TRUE;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        com.bykv.vk.openvk.component.video.api.m.cw.j("ProxyServer", "call: ", th);
                        m.j("ping error", Log.getStackTraceString(th));
                    } finally {
                        com.bykv.vk.openvk.component.video.j.cw.j.j(socket);
                    }
                }
            } catch (Throwable th3) {
                socket = null;
                th = th3;
            }
            com.bykv.vk.openvk.component.video.j.cw.j.j(socket);
            return Boolean.FALSE;
        }
    }

    private m() {
        SparseArray<Set<ae>> sparseArray = new SparseArray<>(2);
        this.tl = sparseArray;
        this.g = new ae.cw() { // from class: com.bykv.vk.openvk.component.video.j.xt.m.1
            @Override // com.bykv.vk.openvk.component.video.j.xt.ae.cw
            public void j(ae aeVar) {
                synchronized (m.this.tl) {
                    Set set = (Set) m.this.tl.get(aeVar.m());
                    if (set != null) {
                        set.add(aeVar);
                    }
                }
            }

            @Override // com.bykv.vk.openvk.component.video.j.xt.ae.cw
            public void xt(ae aeVar) {
                boolean z = up.cw;
                int iM = aeVar.m();
                synchronized (m.this.tl) {
                    Set set = (Set) m.this.tl.get(iM);
                    if (set != null) {
                        set.remove(aeVar);
                    }
                }
            }
        };
        this.vl = new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.xt.m.2
            /* JADX WARN: Removed duplicated region for block: B:33:0x0108  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                try {
                    int i = 0;
                    m.this.j = new ServerSocket(0, 50, InetAddress.getByName(m.this.g()));
                    m mVar = m.this;
                    mVar.xt = mVar.j.getLocalPort();
                    if (m.this.xt == -1) {
                        m.j("socket not bound", "");
                        m.this.up();
                        return;
                    }
                    oq.j(m.this.g(), m.this.xt);
                    if (m.this.ae()) {
                        com.bykv.vk.openvk.component.video.api.m.cw.j("ProxyServer", "run:  state = ", m.this.cw);
                        if (m.this.cw.compareAndSet(0, 1)) {
                            com.bykv.vk.openvk.component.video.api.m.cw.j("ProxyServer", "run:  state = ", m.this.cw);
                            if (up.cw) {
                                com.bykv.vk.openvk.component.video.api.m.cw.j("ProxyServer", "proxy server start!");
                            }
                            while (m.this.cw.get() == 1) {
                                try {
                                    try {
                                        Socket socketAccept = m.this.j.accept();
                                        com.bykv.vk.openvk.component.video.j.xt.xt.cw cwVar = m.this.up;
                                        if (cwVar != null) {
                                            final ae aeVarJ = new ae.j().j(cwVar).j(socketAccept).j(m.this.g).j();
                                            com.bytedance.sdk.component.oq.ae.j().execute(new com.bytedance.sdk.component.oq.g("ProxyTask", 10) { // from class: com.bykv.vk.openvk.component.video.j.xt.m.2.1
                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    aeVarJ.run();
                                                }
                                            });
                                        } else {
                                            com.bykv.vk.openvk.component.video.j.cw.j.j(socketAccept);
                                        }
                                    } catch (IOException e) {
                                        com.bytedance.sdk.component.utils.vl.j(e);
                                        m.j("accept error", Log.getStackTraceString(e));
                                        i++;
                                        if (i > 3) {
                                            if (up.cw) {
                                            }
                                            m.this.up();
                                        }
                                    }
                                } catch (Throwable th) {
                                    String stackTraceString = Log.getStackTraceString(th);
                                    com.bytedance.sdk.component.utils.vl.r("ProxyServer", "proxy server crashed!  ".concat(String.valueOf(stackTraceString)));
                                    m.j("error", stackTraceString);
                                }
                            }
                            if (up.cw) {
                                com.bykv.vk.openvk.component.video.api.m.cw.j("ProxyServer", "proxy server closed!");
                            }
                            m.this.up();
                        }
                    }
                } catch (IOException e2) {
                    if (up.cw) {
                        com.bytedance.sdk.component.utils.vl.r("ProxyServer", "create ServerSocket error!  " + Log.getStackTraceString(e2));
                    }
                    m.j("create ServerSocket error", Log.getStackTraceString(e2));
                    m.this.up();
                }
            }
        };
        this.jy = new AtomicBoolean();
        sparseArray.put(0, new HashSet());
        sparseArray.put(1, new HashSet());
    }

    static /* synthetic */ void j(String str, String str2) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean ae() {
        com.bytedance.sdk.component.oq.tl tlVar = new com.bytedance.sdk.component.oq.tl(new j(g(), this.xt), 5, 1);
        com.bytedance.sdk.component.oq.ae.j().submit(tlVar);
        tl();
        try {
            if (!((Boolean) tlVar.get()).booleanValue()) {
                com.bytedance.sdk.component.utils.vl.r("ProxyServer", "Ping error");
                up();
                return false;
            }
            com.bykv.vk.openvk.component.video.api.m.cw.j("ProxyServer", "pingTest: ");
            if (up.cw) {
                com.bykv.vk.openvk.component.video.api.m.cw.j("ProxyServer", "Ping OK!");
            }
            return true;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
            Log.getStackTraceString(th);
            up();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String g() {
        return new String(Base64.decode("MTI3LjAuMC4x".getBytes(), 0));
    }

    private void m() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.tl) {
            int size = this.tl.size();
            for (int i = 0; i < size; i++) {
                SparseArray<Set<ae>> sparseArray = this.tl;
                Set<ae> set = sparseArray.get(sparseArray.keyAt(i));
                if (set != null) {
                    arrayList.addAll(set);
                    set.clear();
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ae) it.next()).j();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    private void tl() {
        ?? r0;
        ?? Accept = 0;
        Accept = 0;
        try {
            try {
                Accept = this.j.accept();
                Accept.setSoTimeout(2000);
                boolean zEquals = "Ping".equals(new BufferedReader(new InputStreamReader(Accept.getInputStream())).readLine());
                r0 = Accept;
                if (zEquals) {
                    OutputStream outputStream = Accept.getOutputStream();
                    outputStream.write("OK\n".getBytes(com.bykv.vk.openvk.component.video.j.cw.j.j));
                    outputStream.flush();
                    r0 = Accept;
                }
            } catch (IOException e) {
                com.bytedance.sdk.component.utils.vl.j(e);
                Log.getStackTraceString(e);
                r0 = Accept;
            }
            com.bykv.vk.openvk.component.video.j.cw.j.j((Socket) r0);
            Accept = "ProxyServer";
            com.bykv.vk.openvk.component.video.api.m.cw.j("ProxyServer", "answerPing: ");
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.j.cw.j.j((Socket) Accept);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void up() {
        if (this.cw.compareAndSet(1, 2) || this.cw.compareAndSet(0, 2)) {
            com.bykv.vk.openvk.component.video.j.cw.j.j(this.j);
            m();
        }
    }

    cw cw() {
        return this.qv;
    }

    public void r() {
        if (this.jy.compareAndSet(false, true)) {
            com.bytedance.sdk.component.oq.r.cw cwVar = new com.bytedance.sdk.component.oq.r.cw(this.vl, "r/ProxyServer");
            cwVar.setName("csj_proxy_server");
            cwVar.start();
        }
    }

    cw xt() {
        return this.oq;
    }

    boolean j(int i, String str) {
        if (str == null) {
            return false;
        }
        synchronized (this.tl) {
            Set<ae> set = this.tl.get(i);
            if (set != null) {
                for (ae aeVar : set) {
                    if (aeVar != null && str.equals(aeVar.tl)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static m j() {
        if (r == null) {
            synchronized (m.class) {
                if (r == null) {
                    r = new m();
                }
            }
        }
        return r;
    }

    void j(com.bykv.vk.openvk.component.video.j.xt.xt.cw cwVar) {
        this.up = cwVar;
    }

    void j(com.bykv.vk.openvk.component.video.j.xt.j.cw cwVar) {
        this.m = cwVar;
    }

    public String j(boolean z, boolean z2, String str, String... strArr) {
        String str2;
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return strArr[0];
        }
        if (this.up == null) {
            return strArr[0];
        }
        if ((z ? this.ae : this.m) == null) {
            return strArr[0];
        }
        if (this.cw.get() != 1) {
            return strArr[0];
        }
        List<String> listJ = com.bykv.vk.openvk.component.video.j.cw.j.j(strArr);
        if (listJ == null) {
            return strArr[0];
        }
        String strJ = g.j(str, z2 ? str : com.bykv.vk.openvk.component.video.api.m.xt.j(str), listJ);
        if (strJ == null) {
            return strArr[0];
        }
        if (z) {
            str2 = "https://" + g() + Constants.COLON_SEPARATOR + this.xt + "?f=1&" + strJ;
        } else {
            str2 = "https://" + g() + Constants.COLON_SEPARATOR + this.xt + "?" + strJ;
        }
        return str2.replaceFirst("s", "");
    }
}
