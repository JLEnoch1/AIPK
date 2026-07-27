package com.bykv.vk.openvk.component.video.j.r;

import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bykv.vk.openvk.component.video.api.j;
import com.bykv.vk.openvk.component.video.j.r.cw;
import com.bytedance.sdk.component.utils.l;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class r implements com.bykv.vk.openvk.component.video.api.j, cw.ae, cw.InterfaceC0186cw, cw.j, cw.m, cw.r, cw.up, cw.xt, l.j {
    private static final AtomicInteger j = new AtomicInteger(0);
    private static final SparseIntArray s = new SparseIntArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f8054a;
    private SurfaceHolder cw;
    private boolean f;
    private volatile boolean gx;
    private boolean oq;
    private boolean qv;
    private int up;
    private ArrayList<Runnable> v;
    private volatile l ws;
    private SurfaceTexture xt;
    private int r = 0;
    private boolean m = false;
    private volatile cw ae = null;
    private final boolean tl = false;
    private boolean g = false;
    private volatile int vl = 201;
    private long jy = -1;
    private volatile boolean az = false;
    private boolean av = false;
    private long i = 0;
    private long w = Long.MIN_VALUE;
    private long mi = 0;
    private long kt = 0;
    private long tj = 0;
    private int x = 0;
    private String ch = "0";
    private final List<WeakReference<j.InterfaceC0183j>> l = new CopyOnWriteArrayList();
    private com.bykv.vk.openvk.component.video.api.cw.r p = null;
    private boolean h = false;
    private volatile int la = 200;
    private AtomicBoolean gq = new AtomicBoolean(false);
    private AtomicBoolean rn = new AtomicBoolean(false);
    private AtomicBoolean wq = new AtomicBoolean(false);
    private Surface uf = null;
    private final Runnable ed = new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.r.r.1
        @Override // java.lang.Runnable
        public void run() {
            if (r.this.ae == null) {
                return;
            }
            long jMi = r.this.mi();
            if (jMi > 0 && Build.VERSION.SDK_INT >= 23 && r.this.jy() && r.this.w != Long.MIN_VALUE) {
                try {
                    if (r.this.w == jMi) {
                        if (!r.this.av && r.this.mi >= 400) {
                            r.this.xt(701, 800);
                            r.this.av = true;
                        }
                        r.this.mi += (long) r.this.la;
                    } else {
                        if (r.this.av) {
                            r.this.i += r.this.mi;
                            r.this.xt(702, 800);
                            com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_MEDIA", "handleMsg:  bufferingDuration =", Long.valueOf(r.this.i), "  bufferCount =", Integer.valueOf(r.this.r));
                        }
                        r.this.mi = 0L;
                        r.this.av = false;
                    }
                } catch (Throwable th) {
                    com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_MEDIA", "error:" + th.getMessage());
                }
            }
            if (r.this.w() > 0) {
                if (r.this.w != jMi) {
                    if (com.bykv.vk.openvk.component.video.api.cw.r()) {
                        com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_MEDIA", "run: lastCur = ", Long.valueOf(r.this.w), "  curPosition = ", Long.valueOf(jMi));
                    }
                    r rVar = r.this;
                    rVar.j(jMi, rVar.w());
                }
                r.this.w = jMi;
            }
            if (r.this.g()) {
                r rVar2 = r.this;
                rVar2.j(rVar2.w(), r.this.w());
            } else if (r.this.ws != null) {
                r.this.ws.postDelayed(this, r.this.la);
            }
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f8055c = new j();
    private long n = 0;
    private long nd = 0;
    private boolean rh = false;

    class j implements Runnable {
        private boolean cw;
        private long xt;

        j() {
        }

        public void j(boolean z) {
            this.cw = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (r.this.ae != null) {
                try {
                    if (!this.cw) {
                        long jG = r.this.ae.g();
                        r.this.jy = Math.max(this.xt, jG);
                    }
                    long unused = r.this.jy;
                } catch (Throwable unused2) {
                }
            }
            if (r.this.ws != null) {
                r.this.ws.sendEmptyMessageDelayed(100, 0L);
            }
        }

        public void j(long j) {
            this.xt = j;
        }
    }

    public r(String str) {
        j("mda_" + str + HXBridgeUtil.UNDERLINE_STR + j.addAndGet(1), (Looper) null);
    }

    private void a() {
        SparseIntArray sparseIntArray = s;
        Integer numValueOf = Integer.valueOf(sparseIntArray.get(this.x));
        if (numValueOf == null) {
            sparseIntArray.put(this.x, 1);
        } else {
            sparseIntArray.put(this.x, numValueOf.intValue() + 1);
        }
    }

    private void ch() {
        com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_MEDIA", "releaseMediaPlayer: ");
        if (this.ae == null) {
            return;
        }
        try {
            this.ae.vl();
        } catch (Throwable unused) {
        }
        this.ae.j((cw.xt) null);
        this.ae.j((cw.ae) null);
        this.ae.j((cw.j) null);
        this.ae.j((cw.r) null);
        this.ae.j((cw.InterfaceC0186cw) null);
        this.ae.j((cw.up) null);
        this.ae.j((cw.m) null);
        try {
            this.ae.qv();
        } catch (Throwable unused2) {
        }
    }

    private void f() {
        this.i = 0L;
        this.r = 0;
        this.mi = 0L;
        this.av = false;
        this.w = Long.MIN_VALUE;
    }

    private void gq() {
        ArrayList<Runnable> arrayList = this.v;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        this.v.clear();
    }

    private void h() {
        if (this.oq) {
            return;
        }
        this.oq = true;
        Iterator it = new ArrayList(this.v).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.v.clear();
        this.oq = false;
    }

    private boolean j(int i, int i2) {
        boolean z = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            return true;
        }
        return z;
    }

    private void l() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.tj;
        for (WeakReference<j.InterfaceC0183j> weakReference : this.l) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().j(this, jElapsedRealtime);
            }
        }
        this.m = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void la() {
        ArrayList<Runnable> arrayList = this.v;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        h();
    }

    private void p() {
        if (this.ws != null) {
            this.ws.post(new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.r.r.9
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        r.this.ae.ae();
                        r.this.vl = 207;
                        r.this.gx = false;
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    private void s() {
        l lVar = this.ws;
        if (lVar == null || lVar.getLooper() == null) {
            return;
        }
        lVar.post(new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.r.r.8
            @Override // java.lang.Runnable
            public void run() {
                if (r.this.ws == null || r.this.ws.getLooper() == null) {
                    return;
                }
                try {
                    if (r.this.az) {
                        r.this.ws.removeCallbacksAndMessages(null);
                    } else {
                        com.bytedance.sdk.component.oq.xt.j.j().j(r.this.ws);
                    }
                    r.this.ws = null;
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        if (this.ws != null) {
            this.ws.post(new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.r.r.12
                @Override // java.lang.Runnable
                public void run() {
                    if (r.this.ae == null) {
                        try {
                            r.this.ae = new xt();
                        } catch (Throwable th) {
                            com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO_MEDIA", th.getMessage());
                        }
                        if (r.this.ae == null) {
                            return;
                        }
                        cw unused = r.this.ae;
                        r.this.ch = "0";
                        r.this.ae.j((cw.up) r.this);
                        r.this.ae.j((cw.xt) r.this);
                        r.this.ae.j((cw.InterfaceC0186cw) r.this);
                        r.this.ae.j((cw.j) r.this);
                        r.this.ae.j((cw.m) r.this);
                        r.this.ae.j((cw.r) r.this);
                        r.this.ae.j((cw.ae) r.this);
                        try {
                            r.this.ae.cw(false);
                        } catch (Throwable unused2) {
                        }
                        r.this.g = false;
                    }
                }
            });
        }
    }

    private void x() {
        xt(new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.r.r.2
            @Override // java.lang.Runnable
            public void run() {
                if (r.this.ws != null) {
                    r.this.ws.sendEmptyMessage(104);
                }
            }
        });
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public long av() {
        if (Build.VERSION.SDK_INT < 23) {
            return this.nd;
        }
        if (this.av) {
            long j2 = this.mi;
            if (j2 > 0) {
                return this.i + j2;
            }
        }
        return this.i;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean az() {
        return this.qv;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public int i() {
        return this.r;
    }

    public int kt() {
        if (az()) {
            return 203;
        }
        return this.vl;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public long mi() {
        if (az()) {
            return 0L;
        }
        if (this.vl == 206 || this.vl == 207) {
            try {
                return this.ae.g();
            } catch (Throwable unused) {
            }
        }
        return 0L;
    }

    public boolean tj() {
        return this.vl == 205;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public long w() {
        long j2 = this.kt;
        if (j2 != 0) {
            return j2;
        }
        if (this.vl == 206 || this.vl == 207) {
            try {
                this.kt = this.ae.oq();
            } catch (Throwable unused) {
            }
        }
        return this.kt;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean ws() {
        return ((this.vl != 207 && !this.gx) || this.ws == null || this.ws.hasMessages(100)) ? false : true;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public SurfaceHolder ae() {
        return this.cw;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean g() {
        return this.vl == 209;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean jy() {
        return (this.vl == 206 || (this.ws != null && this.ws.hasMessages(100))) && !this.gx;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean m() {
        return this.m;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public boolean oq() {
        return tj() || jy() || ws();
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public int qv() {
        if (this.ae == null || az()) {
            return 0;
        }
        return this.ae.jy();
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public SurfaceTexture tl() {
        return this.xt;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void up() {
        if (az()) {
            return;
        }
        this.qv = true;
        gq();
        if (this.ws != null) {
            try {
                this.ws.removeCallbacksAndMessages(null);
                if (this.ae != null) {
                    this.ws.sendEmptyMessage(103);
                }
                s();
            } catch (Throwable unused) {
                s();
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public int vl() {
        if (this.ae == null || az()) {
            return 0;
        }
        return this.ae.ws();
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void cw() {
        com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_MEDIA", "pause: from outer");
        if (az() || this.ws == null) {
            return;
        }
        this.ws.removeMessages(100);
        this.gx = true;
        if (!this.rh) {
            if (!this.f && !xt(this.p)) {
                j(new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.r.r.16
                    @Override // java.lang.Runnable
                    public void run() {
                        if (r.this.ws != null) {
                            r.this.ws.sendEmptyMessage(101);
                        }
                    }
                });
                return;
            } else {
                if (this.ws != null) {
                    this.ws.sendEmptyMessage(101);
                    return;
                }
                return;
            }
        }
        if (!this.m && !xt(this.p)) {
            j(new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.r.r.17
                @Override // java.lang.Runnable
                public void run() {
                    if (r.this.ws != null) {
                        r.this.ws.sendEmptyMessage(101);
                    }
                }
            });
        } else if (this.ws != null) {
            this.ws.sendEmptyMessage(101);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void r() {
        if (az()) {
            return;
        }
        xt(new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.r.r.3
            @Override // java.lang.Runnable
            public void run() {
                if (r.this.ws != null) {
                    r.this.ws.sendEmptyMessage(105);
                }
            }
        });
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void xt(final boolean z) {
        if (az()) {
            return;
        }
        this.f8054a = z;
        if (this.ae != null) {
            this.ae.j(z);
        } else if (this.ws != null) {
            this.ws.post(new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.r.r.11
                @Override // java.lang.Runnable
                public void run() {
                    if (r.this.ae != null) {
                        r.this.ae.j(z);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(long j2, long j3) {
        for (WeakReference<j.InterfaceC0183j> weakReference : this.l) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().j(this, j2, j3);
            }
        }
    }

    private void xt(long j2) {
        this.f8055c.j(j2);
        if (this.f8054a) {
            xt(this.f8055c);
        } else if (xt(this.p)) {
            xt(this.f8055c);
        } else {
            j(this.f8055c);
        }
    }

    private void j(String str, Looper looper) {
        this.x = 0;
        if (looper != null) {
            this.az = true;
            this.ws = new l(looper, this);
        } else if (this.ws == null) {
            this.ws = com.bytedance.sdk.component.oq.xt.j.j().j(this, "csj_" + str);
        }
        this.rh = true;
        v();
    }

    private boolean xt(com.bykv.vk.openvk.component.video.api.cw.r rVar) {
        return rVar != null && rVar.ae();
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void xt() {
        if (az() || this.ws == null) {
            return;
        }
        this.gq.set(true);
        this.ws.post(new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.r.r.15
            @Override // java.lang.Runnable
            public void run() {
                if (!r.this.ws() || r.this.ae == null) {
                    return;
                }
                try {
                    r.this.ae.up();
                    com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_MEDIA", "resume play exec start ");
                    for (WeakReference weakReference : r.this.l) {
                        if (weakReference != null && weakReference.get() != null) {
                            weakReference.get();
                        }
                    }
                    r.this.vl = 206;
                } catch (Throwable th) {
                    com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_MEDIA", "play: catch exception ", th.getMessage());
                }
            }
        });
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw.m
    public void cw(cw cwVar) {
        for (WeakReference<j.InterfaceC0183j> weakReference : this.l) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().j((com.bykv.vk.openvk.component.video.api.j) this, true);
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j() {
        if (az() || this.ae == null) {
            return;
        }
        if (this.vl != 206) {
            f();
            this.gx = false;
            this.f8055c.j(true);
            xt(0L);
            if (this.ws != null) {
                this.ws.removeCallbacks(this.ed);
                this.ws.postDelayed(this.ed, this.la);
            }
        }
        this.gq.set(true);
        if ((this.rn.get() || this.wq.get()) && this.ws != null) {
            this.ws.post(new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.r.r.13
                @Override // java.lang.Runnable
                public void run() {
                    r.this.la();
                }
            });
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void cw(boolean z) {
        if (az()) {
            return;
        }
        this.ae.up(z);
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw.r
    public boolean xt(cw cwVar, int i, int i2) {
        com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO_MEDIA", "what,extra:" + i + Constants.ACCEPT_TIME_SEPARATOR_SP + i2);
        if (this.ae != cwVar) {
            return false;
        }
        if (i2 == -1004) {
            com.bykv.vk.openvk.component.video.api.cw.xt xtVar = new com.bykv.vk.openvk.component.video.api.cw.xt(i, i2);
            for (WeakReference<j.InterfaceC0183j> weakReference : this.l) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().j(this, xtVar);
                }
            }
        }
        xt(i, i2);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(int i, int i2) {
        if (i == 701) {
            this.n = SystemClock.elapsedRealtime();
            this.r++;
            for (WeakReference<j.InterfaceC0183j> weakReference : this.l) {
                if (weakReference != null && weakReference.get() != null) {
                    weakReference.get().j(this, Integer.MAX_VALUE, 0, 0);
                }
            }
            com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_MEDIA", "bufferCount = ", Integer.valueOf(this.r));
            return;
        }
        if (i == 702) {
            if (this.n > 0) {
                this.nd += SystemClock.elapsedRealtime() - this.n;
                this.n = 0L;
            }
            for (WeakReference<j.InterfaceC0183j> weakReference2 : this.l) {
                if (weakReference2 != null && weakReference2.get() != null) {
                    weakReference2.get().j((com.bykv.vk.openvk.component.video.api.j) this, Integer.MAX_VALUE);
                }
            }
            com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_MEDIA", "bufferCount = ", Integer.valueOf(this.r), " mBufferTotalTime = ", Long.valueOf(this.nd));
            return;
        }
        if (this.rh && i == 3) {
            com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_MEDIA", "hasPendingPauseCommand:" + this.gx);
            la();
            l();
            j(this.h);
            com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_MEDIA", "onRenderStart");
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(boolean z, long j2, boolean z2) {
        if (az()) {
            return;
        }
        v();
        this.h = z2;
        this.gx = false;
        j(z2);
        if (z) {
            this.jy = j2;
            x();
        } else {
            xt(j2);
        }
        if (this.ws != null) {
            this.ws.removeCallbacks(this.ed);
            this.ws.postDelayed(this.ed, this.la);
        }
        this.gq.set(true);
        if ((this.rn.get() || this.wq.get()) && this.ws != null) {
            this.ws.post(new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.r.r.14
                @Override // java.lang.Runnable
                public void run() {
                    r.this.la();
                }
            });
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(final long j2) {
        if (az()) {
            return;
        }
        if (this.vl == 207 || this.vl == 206 || this.vl == 209) {
            xt(new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.r.r.4
                @Override // java.lang.Runnable
                public void run() {
                    if (r.this.ws != null) {
                        r.this.ws.obtainMessage(106, Long.valueOf(j2)).sendToTarget();
                    }
                }
            });
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw.up
    public void xt(cw cwVar) {
        if (az()) {
            return;
        }
        this.vl = 205;
        try {
            com.bykv.vk.openvk.component.video.api.cw.r rVar = this.p;
            if (rVar != null) {
                float fAz = rVar.az();
                if (fAz > 0.0f) {
                    com.bykv.vk.openvk.component.video.api.xt xtVar = new com.bykv.vk.openvk.component.video.api.xt();
                    xtVar.j(fAz);
                    this.ae.j(xtVar);
                }
            }
        } catch (Throwable unused) {
        }
        if (this.ws != null) {
            if (this.gx) {
                p();
            } else {
                com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO_MEDIA", "onPrepared op_Start");
                this.ws.sendMessage(this.ws.obtainMessage(100, -1, -1));
            }
        }
        s.delete(this.x);
        com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO_MEDIA", "onPrepared:" + this.rh + " " + this.f);
        if (!this.rh && !this.f) {
            l();
            this.f = true;
        }
        for (WeakReference<j.InterfaceC0183j> weakReference : this.l) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().xt(this);
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(final SurfaceTexture surfaceTexture) {
        if (az()) {
            return;
        }
        this.xt = surfaceTexture;
        xt(true);
        xt(new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.r.r.5
            @Override // java.lang.Runnable
            public void run() {
                r.this.v();
                if (r.this.ws != null) {
                    r.this.ws.obtainMessage(111, surfaceTexture).sendToTarget();
                }
            }
        });
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(final SurfaceHolder surfaceHolder) {
        if (az()) {
            return;
        }
        this.cw = surfaceHolder;
        xt(true);
        xt(new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.r.r.6
            @Override // java.lang.Runnable
            public void run() {
                r.this.v();
                if (r.this.ws != null) {
                    r.this.ws.obtainMessage(110, surfaceHolder).sendToTarget();
                }
            }
        });
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(final com.bykv.vk.openvk.component.video.api.cw.r rVar) {
        if (az()) {
            return;
        }
        this.p = rVar;
        if (rVar != null) {
            this.rh = this.rh && !rVar.ae();
        }
        xt(new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.r.r.7
            @Override // java.lang.Runnable
            public void run() {
                r.this.v();
                if (r.this.ws != null) {
                    r.this.ws.obtainMessage(107, rVar).sendToTarget();
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0158  */
    @Override // com.bytedance.sdk.component.utils.l.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(Message message) {
        int i = this.vl;
        int i2 = message.what;
        boolean z = false;
        if (this.ae != null) {
            try {
                switch (message.what) {
                    case 100:
                        if (this.vl == 205 || this.vl == 207 || this.vl == 209) {
                            this.ae.up();
                            this.tj = SystemClock.elapsedRealtime();
                            this.vl = 206;
                            if (this.jy > 0) {
                                this.ae.j(this.jy, this.up);
                                this.jy = -1L;
                            }
                            if (this.p != null) {
                                j(this.h);
                            }
                        } else {
                            z = true;
                        }
                        break;
                    case 101:
                        if (this.av) {
                            this.i += this.mi;
                        }
                        this.av = false;
                        this.mi = 0L;
                        this.w = Long.MIN_VALUE;
                        if (this.vl == 206 || this.vl == 207 || this.vl == 209) {
                            this.ae.ae();
                            this.vl = 207;
                            this.gx = false;
                            for (WeakReference<j.InterfaceC0183j> weakReference : this.l) {
                                if (weakReference != null && weakReference.get() != null) {
                                    weakReference.get();
                                }
                            }
                            break;
                        }
                        break;
                    case 102:
                        this.ae.vl();
                        this.vl = 201;
                        break;
                    case 103:
                        try {
                            ch();
                        } catch (Throwable th) {
                            com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO_MEDIA", "OP_RELEASE error: ", th);
                        }
                        for (WeakReference<j.InterfaceC0183j> weakReference2 : this.l) {
                            if (weakReference2 != null && weakReference2.get() != null) {
                                weakReference2.get().cw(this);
                            }
                        }
                        this.vl = 203;
                        break;
                    case 104:
                        if (this.vl == 202 || this.vl == 208) {
                            try {
                                this.ae.tl();
                            } catch (Throwable th2) {
                                com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO_MEDIA", "OP_PREPARE_ASYNC error: ", th2);
                            }
                            break;
                        }
                        break;
                    case 105:
                        if (this.vl == 205 || this.vl == 206 || this.vl == 208 || this.vl == 207 || this.vl == 209) {
                            this.ae.m();
                            this.vl = 208;
                            break;
                        }
                        break;
                    case 106:
                        if (this.vl == 206 || this.vl == 207 || this.vl == 209) {
                            this.ae.j(((Long) message.obj).longValue(), this.up);
                            break;
                        }
                        break;
                    case 107:
                        f();
                        if (this.vl == 201 || this.vl == 203) {
                            com.bykv.vk.openvk.component.video.api.cw.r rVar = (com.bykv.vk.openvk.component.video.api.cw.r) message.obj;
                            if (TextUtils.isEmpty(rVar.up())) {
                                rVar.j(com.bykv.vk.openvk.component.video.api.cw.j());
                            }
                            File file = new File(rVar.up(), rVar.i());
                            if (file.exists()) {
                                file.getAbsolutePath();
                                if (com.bykv.vk.openvk.component.video.api.cw.xt()) {
                                    j(file.getAbsolutePath());
                                } else {
                                    this.ae.j(file.getAbsolutePath());
                                }
                            } else {
                                rVar.av();
                                if (rVar.xt == 1 && Build.VERSION.SDK_INT < 23) {
                                    this.ae.j(rVar.av());
                                    rVar.av();
                                } else if (Build.VERSION.SDK_INT >= 23) {
                                    this.ae.j(rVar);
                                    rVar.av();
                                } else {
                                    String strXt = com.bykv.vk.openvk.component.video.j.xt.m.j.j().xt(rVar);
                                    if (strXt != null && com.bykv.vk.openvk.component.video.api.cw.xt() && strXt.startsWith("file")) {
                                        j(Uri.parse(strXt).getPath());
                                    } else {
                                        this.ae.j(strXt);
                                    }
                                }
                            }
                            this.vl = 202;
                            break;
                        }
                        break;
                    case 110:
                        this.ae.j((SurfaceHolder) message.obj);
                        this.ae.xt(true);
                        this.rn.set(true);
                        if (this.gq.get()) {
                            la();
                        }
                        break;
                    case 111:
                        this.uf = new Surface((SurfaceTexture) message.obj);
                        this.ae.j(this.uf);
                        this.ae.xt(true);
                        this.wq.set(true);
                        if (this.gq.get()) {
                            la();
                        }
                        break;
                }
            } catch (Throwable unused) {
            }
        }
        if (z) {
            this.vl = 200;
            if (this.g) {
                return;
            }
            com.bykv.vk.openvk.component.video.api.cw.xt xtVar = new com.bykv.vk.openvk.component.video.api.cw.xt(308, i2);
            xtVar.j(i + Constants.ACCEPT_TIME_SEPARATOR_SP + i2);
            for (WeakReference<j.InterfaceC0183j> weakReference3 : this.l) {
                if (weakReference3 != null && weakReference3.get() != null) {
                    weakReference3.get().j(this, xtVar);
                }
            }
            this.g = true;
        }
    }

    private void xt(Runnable runnable) {
        if (runnable == null || az()) {
            return;
        }
        if (!this.qv) {
            runnable.run();
        } else {
            j(runnable);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void xt(int i) {
        if (az()) {
            return;
        }
        this.la = i;
    }

    private void j(String str) throws Throwable {
        FileInputStream fileInputStream = new FileInputStream(str);
        this.ae.j(fileInputStream.getFD());
        fileInputStream.close();
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw.j
    public void j(cw cwVar, int i) {
        if (this.ae != cwVar) {
            return;
        }
        for (WeakReference<j.InterfaceC0183j> weakReference : this.l) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().xt(this, i);
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw.xt
    public void j(cw cwVar) {
        this.vl = 209;
        s.delete(this.x);
        if (this.ws != null) {
            this.ws.removeCallbacks(this.ed);
        }
        for (WeakReference<j.InterfaceC0183j> weakReference : this.l) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().j(this);
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw.InterfaceC0186cw
    public boolean j(cw cwVar, int i, int i2) {
        com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO_MEDIA", "what=" + i + "extra=" + i2);
        a();
        this.vl = 200;
        if (this.ws != null) {
            this.ws.removeCallbacks(this.ed);
        }
        if (j(i, i2)) {
            s();
        }
        if (!this.gq.get()) {
            return true;
        }
        this.gq.set(false);
        com.bykv.vk.openvk.component.video.api.cw.xt xtVar = new com.bykv.vk.openvk.component.video.api.cw.xt(i, i2);
        for (WeakReference<j.InterfaceC0183j> weakReference : this.l) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().j(this, xtVar);
            }
        }
        return true;
    }

    private void j(Runnable runnable) {
        try {
            if (this.v == null) {
                this.v = new ArrayList<>();
            }
            this.v.add(runnable);
        } catch (Throwable th) {
            com.bykv.vk.openvk.component.video.api.m.cw.cw("CSJ_VIDEO_MEDIA", th.getMessage());
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(final boolean z) {
        if (az()) {
            return;
        }
        if (this.ws == null) {
            com.bykv.vk.openvk.component.video.api.m.cw.j("CSJ_VIDEO_MEDIA", "quietPlay set opHandler is null");
        } else {
            this.ws.post(new Runnable() { // from class: com.bykv.vk.openvk.component.video.j.r.r.10
                @Override // java.lang.Runnable
                public void run() {
                    if (r.this.az() || r.this.ae == null) {
                        return;
                    }
                    try {
                        r.this.h = z;
                        r.this.ae.r(z);
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }

    @Override // com.bykv.vk.openvk.component.video.j.r.cw.ae
    public void j(cw cwVar, int i, int i2, int i3, int i4) {
        for (WeakReference<j.InterfaceC0183j> weakReference : this.l) {
            if (weakReference != null && weakReference.get() != null) {
                weakReference.get().j((com.bykv.vk.openvk.component.video.api.j) this, i, i2);
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(j.InterfaceC0183j interfaceC0183j) {
        if (interfaceC0183j == null) {
            return;
        }
        for (WeakReference<j.InterfaceC0183j> weakReference : this.l) {
            if (weakReference != null && weakReference.get() == interfaceC0183j) {
                return;
            }
        }
        this.l.add(new WeakReference<>(interfaceC0183j));
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(int i) {
        this.up = i;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j
    public void j(float f) {
        try {
            com.bykv.vk.openvk.component.video.api.xt xtVar = new com.bykv.vk.openvk.component.video.api.xt();
            xtVar.j(f);
            this.ae.j(xtVar);
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }
}
