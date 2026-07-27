package com.bykv.vk.openvk.component.video.j.j.xt;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import com.bykv.vk.openvk.component.video.api.cw.r;
import com.bykv.vk.openvk.component.video.api.up.j;
import com.bytedance.sdk.component.xt.j.av;
import com.bytedance.sdk.component.xt.j.i;
import com.bytedance.sdk.component.xt.j.vl;
import com.bytedance.sdk.component.xt.j.ws;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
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
            */
            public void onResponse(com.bytedance.sdk.component.xt.j.xt xtVar, av avVar) throws IOException {
                String str;
                InputStream inputStream;
                int iCw;
                RandomAccessFile randomAccessFile;
                i iVarM;
                InputStream inputStreamCw;
                long j;
                String str2;
                xt xtVar2;
                long j2 = length;
                int i = 4;
                String str3 = "VideoPreload";
                i iVar = null;
                if (avVar != null) {
                    try {
                        boolean zR = avVar.r();
                        if (zR) {
                            i iVarM2 = avVar.m();
                            try {
                                iVarM = avVar.m();
                                if (!zR || iVarM == null) {
                                    inputStreamCw = null;
                                    j = 0;
                                } else {
                                    try {
                                        j = length + iVarM.j();
                                        inputStreamCw = iVarM.cw();
                                    } catch (Throwable th) {
                                        th = th;
                                        str = "VideoPreload";
                                        inputStream = null;
                                        randomAccessFile = null;
                                        iVar = iVarM;
                                        iCw = 601;
                                        com.bytedance.sdk.component.utils.vl.j(th);
                                        xt.this.r();
                                        xt xtVar3 = xt.this;
                                        r rVar = xtVar3.xt;
                                        if (avVar != null) {
                                        }
                                        xtVar3.j(rVar, iCw, th.getMessage());
                                        xt.this.j(randomAccessFile);
                                        xt.this.j(inputStream);
                                        xt.this.j(iVar);
                                        xt.this.j(avVar);
                                        com.bykv.vk.openvk.component.video.api.m.cw.j(str, "Pre finally ", xt.this.xt.av(), " Preload size=", Integer.valueOf(xt.this.xt.m()));
                                        cw.j(xt.this.xt);
                                    }
                                }
                                if (inputStreamCw == null) {
                                    try {
                                        xt xtVar4 = xt.this;
                                        xtVar4.j(xtVar4.xt, avVar.cw(), avVar.up());
                                        xt.this.j((Closeable) null);
                                        xt.this.j(inputStreamCw);
                                        xt.this.j(iVarM);
                                        xt.this.j(avVar);
                                        com.bykv.vk.openvk.component.video.api.m.cw.j("VideoPreload", "Pre finally ", xt.this.xt.av(), " Preload size=", Integer.valueOf(xt.this.xt.m()));
                                    } catch (Throwable th2) {
                                        th = th2;
                                        inputStream = inputStreamCw;
                                        str = "VideoPreload";
                                        randomAccessFile = null;
                                        iVar = iVarM;
                                        iCw = 601;
                                        com.bytedance.sdk.component.utils.vl.j(th);
                                        xt.this.r();
                                        xt xtVar32 = xt.this;
                                        r rVar2 = xtVar32.xt;
                                        if (avVar != null) {
                                        }
                                        xtVar32.j(rVar2, iCw, th.getMessage());
                                        xt.this.j(randomAccessFile);
                                        xt.this.j(inputStream);
                                        xt.this.j(iVar);
                                        xt.this.j(avVar);
                                        com.bykv.vk.openvk.component.video.api.m.cw.j(str, "Pre finally ", xt.this.xt.av(), " Preload size=", Integer.valueOf(xt.this.xt.m()));
                                    }
                                } else {
                                    try {
                                        randomAccessFile = new RandomAccessFile(xt.this.r, "rw");
                                        try {
                                            byte[] bArr = new byte[8192];
                                            long j3 = 0;
                                            int i2 = 0;
                                            while (true) {
                                                int i3 = inputStreamCw.read(bArr, i2, 8192 - i2);
                                                if (i3 == -1) {
                                                    break;
                                                }
                                                if (xt.this.cw) {
                                                    break;
                                                }
                                                i2 += i3;
                                                str2 = str3;
                                                j3 += (long) i3;
                                                try {
                                                    if (j3 % PlaybackStateCompat.ACTION_PLAY_FROM_URI == 0 || j3 == j - length) {
                                                        com.bykv.vk.openvk.component.video.j.up.cw.j(randomAccessFile, bArr, j2, i2);
                                                        j2 += (long) i2;
                                                        i2 = 0;
                                                    }
                                                    str3 = str2;
                                                    i = 4;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    inputStream = inputStreamCw;
                                                    iVar = iVarM;
                                                    str = str2;
                                                }
                                                th = th3;
                                                inputStream = inputStreamCw;
                                                iVar = iVarM;
                                                str = str2;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            inputStream = inputStreamCw;
                                            str = str3;
                                            iVar = iVarM;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        inputStream = inputStreamCw;
                                        str = "VideoPreload";
                                        iVar = iVarM;
                                        iCw = 601;
                                        randomAccessFile = null;
                                        com.bytedance.sdk.component.utils.vl.j(th);
                                        xt.this.r();
                                        xt xtVar322 = xt.this;
                                        r rVar22 = xtVar322.xt;
                                        if (avVar != null) {
                                        }
                                        xtVar322.j(rVar22, iCw, th.getMessage());
                                        xt.this.j(randomAccessFile);
                                        xt.this.j(inputStream);
                                        xt.this.j(iVar);
                                        xt.this.j(avVar);
                                        com.bykv.vk.openvk.component.video.api.m.cw.j(str, "Pre finally ", xt.this.xt.av(), " Preload size=", Integer.valueOf(xt.this.xt.m()));
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                str = "VideoPreload";
                                iVar = iVarM2;
                                inputStream = null;
                            }
                            iCw = 601;
                        } else {
                            try {
                                xt xtVar5 = xt.this;
                                xtVar5.j(xtVar5.xt, avVar.cw(), avVar.up());
                                xt.this.j((Closeable) null);
                                xt.this.j((Closeable) null);
                                xt.this.j((Closeable) null);
                                xt.this.j(avVar);
                                com.bykv.vk.openvk.component.video.api.m.cw.j("VideoPreload", "Pre finally ", xt.this.xt.av(), " Preload size=", Integer.valueOf(xt.this.xt.m()));
                            } catch (Throwable th7) {
                                th = th7;
                                str = "VideoPreload";
                                inputStream = null;
                                randomAccessFile = null;
                                iCw = 601;
                                com.bytedance.sdk.component.utils.vl.j(th);
                                xt.this.r();
                                xt xtVar3222 = xt.this;
                                r rVar222 = xtVar3222.xt;
                                if (avVar != null) {
                                }
                                xtVar3222.j(rVar222, iCw, th.getMessage());
                                xt.this.j(randomAccessFile);
                                xt.this.j(inputStream);
                                xt.this.j(iVar);
                                xt.this.j(avVar);
                                com.bykv.vk.openvk.component.video.api.m.cw.j(str, "Pre finally ", xt.this.xt.av(), " Preload size=", Integer.valueOf(xt.this.xt.m()));
                            }
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        str = "VideoPreload";
                        inputStream = null;
                        iCw = 601;
                        randomAccessFile = null;
                        iVar = null;
                    }
                    try {
                        com.bytedance.sdk.component.utils.vl.j(th);
                        xt.this.r();
                        xt xtVar32222 = xt.this;
                        r rVar2222 = xtVar32222.xt;
                        if (avVar != null) {
                            iCw = avVar.cw();
                        }
                        xtVar32222.j(rVar2222, iCw, th.getMessage());
                        xt.this.j(randomAccessFile);
                        xt.this.j(inputStream);
                        xt.this.j(iVar);
                        xt.this.j(avVar);
                        com.bykv.vk.openvk.component.video.api.m.cw.j(str, "Pre finally ", xt.this.xt.av(), " Preload size=", Integer.valueOf(xt.this.xt.m()));
                    } catch (Throwable th9) {
                        xt.this.j(randomAccessFile);
                        xt.this.j(inputStream);
                        xt.this.j(iVar);
                        xt.this.j(avVar);
                        com.bykv.vk.openvk.component.video.api.m.cw.j(str, "Pre finally ", xt.this.xt.av(), " Preload size=", Integer.valueOf(xt.this.xt.m()));
                        cw.j(xt.this.xt);
                        throw th9;
                    }
                } else {
                    str2 = "VideoPreload";
                    try {
                        xtVar2 = xt.this;
                        iCw = 601;
                    } catch (Throwable th10) {
                        th = th10;
                        str = str2;
                        iCw = 601;
                    }
                    try {
                        xtVar2.j(xtVar2.xt, 601, "Network link failed.");
                        inputStreamCw = null;
                        RandomAccessFile randomAccessFile2 = null;
                        iVarM = null;
                        xt.this.j(randomAccessFile2);
                        xt.this.j(inputStreamCw);
                        xt.this.j(iVarM);
                        xt.this.j(avVar);
                        com.bykv.vk.openvk.component.video.api.m.cw.j(str2, "Pre finally ", xt.this.xt.av(), " Preload size=", Integer.valueOf(xt.this.xt.m()));
                    } catch (Throwable th11) {
                        th = th11;
                        str = str2;
                        inputStream = null;
                        randomAccessFile = null;
                        iVar = null;
                        com.bytedance.sdk.component.utils.vl.j(th);
                        xt.this.r();
                        xt xtVar322222 = xt.this;
                        r rVar22222 = xtVar322222.xt;
                        if (avVar != null) {
                        }
                        xtVar322222.j(rVar22222, iCw, th.getMessage());
                        xt.this.j(randomAccessFile);
                        xt.this.j(inputStream);
                        xt.this.j(iVar);
                        xt.this.j(avVar);
                        com.bykv.vk.openvk.component.video.api.m.cw.j(str, "Pre finally ", xt.this.xt.av(), " Preload size=", Integer.valueOf(xt.this.xt.m()));
                    }
                }
                cw.j(xt.this.xt);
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
