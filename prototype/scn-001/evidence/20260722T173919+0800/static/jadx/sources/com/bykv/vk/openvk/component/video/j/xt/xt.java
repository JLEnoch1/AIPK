package com.bykv.vk.openvk.component.video.j.xt;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.j.xt.g;
import com.bykv.vk.openvk.component.video.j.xt.tl;
import com.bykv.vk.openvk.component.video.j.xt.vl;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class xt extends com.bykv.vk.openvk.component.video.j.xt.j {
    private final InterfaceC0191xt av;
    private final int az;
    private volatile tl.j i;
    final Object jy;
    private volatile com.bykv.vk.openvk.component.video.j.xt.cw.xt w;
    final Object ws;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.component.video.j.xt.xt$xt, reason: collision with other inner class name */
    public interface InterfaceC0191xt {
        void j(xt xtVar);
    }

    xt(j jVar) {
        super(jVar.r, jVar.up);
        this.az = jVar.ae;
        this.av = jVar.g;
        this.jy = this;
        this.ae = jVar.j;
        this.tl = jVar.xt;
        this.m = jVar.m;
        this.oq = jVar.cw;
        this.g = jVar.tl;
        this.ws = jVar.oq;
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x01b0, code lost:
    
        cw();
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01b5, code lost:
    
        if (com.bykv.vk.openvk.component.video.j.xt.up.cw == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01b7, code lost:
    
        com.bytedance.sdk.component.utils.vl.j("TAG_PROXY_DownloadTask", "download succeed, no need to cancel call");
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01be, code lost:
    
        com.bykv.vk.openvk.component.video.j.cw.j.j(r6.r());
        r4.j();
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01c8, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0203  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j(com.bykv.vk.openvk.component.video.j.xt.vl.j r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.component.video.j.xt.xt.j(com.bykv.vk.openvk.component.video.j.xt.vl$j):void");
    }

    private boolean oq() throws com.bykv.vk.openvk.component.video.j.xt.cw.j {
        while (this.oq.j()) {
            up();
            vl.j jVarXt = this.oq.xt();
            try {
                j(jVarXt);
                return true;
            } catch (com.bykv.vk.openvk.component.video.j.xt.cw.cw unused) {
                jVarXt.j();
                ae();
            } catch (com.bykv.vk.openvk.component.video.j.xt.cw.xt e) {
                this.w = e;
                return false;
            } catch (tl.j e2) {
                this.i = e2;
                ae();
                return false;
            } catch (IOException e3) {
                if (e3 instanceof SocketTimeoutException) {
                    jVarXt.xt();
                }
                if (!xt()) {
                    ae();
                }
            } catch (Throwable unused2) {
                return false;
            }
        }
        return false;
    }

    com.bykv.vk.openvk.component.video.j.xt.cw.xt g() {
        return this.w;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.j.j(this.tl);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            oq();
        } catch (Throwable unused) {
        }
        this.r.set(SystemClock.elapsedRealtime() - jElapsedRealtime);
        this.j.xt(this.tl);
        InterfaceC0191xt interfaceC0191xt = this.av;
        if (interfaceC0191xt != null) {
            interfaceC0191xt.j(this);
        }
    }

    tl.j tl() {
        return this.i;
    }

    static final class j {
        int ae;
        vl cw;
        InterfaceC0191xt g;
        String j;
        List<g.xt> m;
        Object oq;
        com.bykv.vk.openvk.component.video.j.xt.j.j r;
        g tl;
        com.bykv.vk.openvk.component.video.j.xt.xt.cw up;
        String xt;

        j() {
        }

        j j(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("rawKey == null");
            }
            this.j = str;
            return this;
        }

        j xt(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("key == null");
            }
            this.xt = str;
            return this;
        }

        j j(vl vlVar) {
            if (vlVar != null) {
                this.cw = vlVar;
                return this;
            }
            throw new IllegalArgumentException("urls is empty");
        }

        j j(com.bykv.vk.openvk.component.video.j.xt.j.j jVar) {
            if (jVar != null) {
                this.r = jVar;
                return this;
            }
            throw new IllegalArgumentException("cache == null");
        }

        j j(com.bykv.vk.openvk.component.video.j.xt.xt.cw cwVar) {
            if (cwVar != null) {
                this.up = cwVar;
                return this;
            }
            throw new IllegalArgumentException("db == null");
        }

        j j(List<g.xt> list) {
            this.m = list;
            return this;
        }

        j j(int i) {
            this.ae = i;
            return this;
        }

        j j(InterfaceC0191xt interfaceC0191xt) {
            this.g = interfaceC0191xt;
            return this;
        }

        j j(g gVar) {
            this.tl = gVar;
            return this;
        }

        j j(Object obj) {
            this.oq = obj;
            return this;
        }

        xt j() {
            if (this.r != null && this.up != null && !TextUtils.isEmpty(this.j) && !TextUtils.isEmpty(this.xt) && this.cw != null) {
                return new xt(this);
            }
            throw new IllegalArgumentException();
        }
    }
}
