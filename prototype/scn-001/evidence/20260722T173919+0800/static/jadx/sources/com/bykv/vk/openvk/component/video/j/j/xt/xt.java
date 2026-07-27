package com.bykv.vk.openvk.component.video.j.j.xt;

import android.content.Context;
import com.bykv.vk.openvk.component.video.api.cw.r;
import com.bykv.vk.openvk.component.video.api.up.j;
import com.bytedance.sdk.component.xt.j.vl;
import com.bytedance.sdk.component.xt.j.ws;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private Context j;
    private File r;
    private File up;
    private r xt;
    private volatile boolean cw = false;
    private final List<j.InterfaceC0185j> m = new ArrayList();
    private volatile boolean ae = false;

    public xt(Context context, r rVar) {
        this.r = null;
        this.up = null;
        this.j = context;
        this.xt = rVar;
        this.r = com.bykv.vk.openvk.component.video.j.up.cw.xt(rVar.up(), rVar.i());
        this.up = com.bykv.vk.openvk.component.video.j.up.cw.cw(rVar.up(), rVar.i());
    }

    private void cw() {
        vl.j jVarXt = com.bykv.vk.openvk.component.video.api.cw.cw() != null ? com.bykv.vk.openvk.component.video.api.cw.cw().xt() : new vl.j("v_preload");
        long jMi = this.xt.mi();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        jVarXt.j(jMi, timeUnit).xt(this.xt.kt(), timeUnit).cw(this.xt.tj(), timeUnit);
        vl vlVarJ = jVarXt.j();
        ws.j jVar = new ws.j();
        final long length = this.r.length();
        int iM = this.xt.m();
        boolean zJy = this.xt.jy();
        int iXt = this.xt.xt();
        if (iXt > 0) {
            if (iXt >= this.xt.vl()) {
                zJy = true;
            } else {
                iM = iXt;
            }
        }
        if (zJy) {
            jVar.j("RANGE", "bytes=" + length + Constants.ACCEPT_TIME_SEPARATOR_SERVER).j(this.xt.av()).j().xt();
        } else {
            jVar.j("RANGE", "bytes=" + length + Constants.ACCEPT_TIME_SEPARATOR_SERVER + iM).j(this.xt.av()).j().xt();
        }
        vlVarJ.j(jVar.xt()).j(new com.bytedance.sdk.component.xt.j.cw() { // from class: com.bykv.vk.openvk.component.video.j.j.xt.xt.1
            @Override // com.bytedance.sdk.component.xt.j.cw
            public void onFailure(com.bytedance.sdk.component.xt.j.xt xtVar, IOException iOException) {
                xt xtVar2 = xt.this;
                xtVar2.j(xtVar2.xt, 601, iOException.getMessage());
                cw.j(xt.this.xt);
            }

            /* JADX WARN: Code restructure failed: missing block: B:36:0x0116, code lost:
            
                r0 = r23.xt;
                r0.xt(r0.xt, r25.cw());
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x0123, code lost:
            
                r23.xt.j(r6);
                r23.xt.j(r5);
                r23.xt.j(r15);
                r23.xt.j(r25);
                r0 = new java.lang.Object[r10];
                r0[0] = "Pre finally ";
                r0[1] = r23.xt.xt.av();
                r0[2] = " Preload size=";
                r0[3] = java.lang.Integer.valueOf(r23.xt.xt.m());
                com.bykv.vk.openvk.component.video.api.m.cw.j(r11, r0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:49:0x018a, code lost:
            
                r22 = r11;
             */
            /* JADX WARN: Code restructure failed: missing block: B:50:0x0196, code lost:
            
                if (r23.xt.xt.jy() == false) goto L54;
             */
            /* JADX WARN: Code restructure failed: missing block: B:52:0x01a4, code lost:
            
                if (r18 != r23.xt.r.length()) goto L54;
             */
            /* JADX WARN: Code restructure failed: missing block: B:53:0x01a6, code lost:
            
                r23.xt.up();
             */
            /* JADX WARN: Code restructure failed: missing block: B:54:0x01ab, code lost:
            
                r0 = r23.xt;
                r0.j(r0.xt, r25.cw());
             */
            /* JADX WARN: Code restructure failed: missing block: B:55:0x01b8, code lost:
            
                r14 = r6;
             */
            /* JADX WARN: Removed duplicated region for block: B:81:0x0248 A[Catch: all -> 0x0292, TryCatch #2 {all -> 0x0292, blocks: (B:79:0x0238, B:81:0x0248, B:82:0x024c), top: B:91:0x0238 }] */
            @Override // com.bytedance.sdk.component.xt.j.cw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onResponse(com.bytedance.sdk.component.xt.j.xt r24, com.bytedance.sdk.component.xt.j.av r25) throws java.io.IOException {
                /*
                    Method dump skipped, instruction units count: 730
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.component.video.j.j.xt.xt.AnonymousClass1.onResponse(com.bytedance.sdk.component.xt.j.xt, com.bytedance.sdk.component.xt.j.av):void");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        try {
            this.up.delete();
            this.r.delete();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void up() {
        try {
            if (this.r.renameTo(this.up)) {
                return;
            }
            throw new IOException("Error renaming file " + this.r + " to " + this.up + " for completion!");
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
            com.bykv.vk.openvk.component.video.api.m.cw.j("VideoPreload", th.getMessage());
        }
    }

    private boolean xt() {
        if (this.up.exists()) {
            return true;
        }
        if (!this.xt.jy()) {
            if (this.r.length() >= this.xt.m()) {
                return true;
            }
            if (this.xt.xt() > 0 && this.r.length() >= this.xt.xt()) {
                return true;
            }
        }
        return false;
    }

    public void j(j.InterfaceC0185j interfaceC0185j) {
        if (this.ae) {
            synchronized (j.InterfaceC0185j.class) {
                this.m.add(interfaceC0185j);
            }
            return;
        }
        this.m.add(interfaceC0185j);
        if (xt()) {
            com.bykv.vk.openvk.component.video.api.m.cw.j("VideoPreload", "Cache file is exist");
            this.xt.g(1);
            j(this.xt, 200);
            cw.j(this.xt);
            return;
        }
        this.ae = true;
        this.xt.g(0);
        cw();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(r rVar, int i) {
        synchronized (j.InterfaceC0185j.class) {
            for (j.InterfaceC0185j interfaceC0185j : this.m) {
                if (interfaceC0185j != null) {
                    interfaceC0185j.xt(rVar, i);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public r j() {
        return this.xt;
    }

    public void j(boolean z) {
        this.cw = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(r rVar, int i) {
        synchronized (j.InterfaceC0185j.class) {
            for (j.InterfaceC0185j interfaceC0185j : this.m) {
                if (interfaceC0185j != null) {
                    interfaceC0185j.j(rVar, i);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(r rVar, int i, String str) {
        synchronized (j.InterfaceC0185j.class) {
            for (j.InterfaceC0185j interfaceC0185j : this.m) {
                if (interfaceC0185j != null) {
                    interfaceC0185j.j(rVar, i, str);
                }
            }
        }
    }
}
