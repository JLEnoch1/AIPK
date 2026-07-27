package com.bytedance.adsdk.j.j.j;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.adsdk.j.j.xt.ae;
import com.bytedance.adsdk.j.j.xt.m;
import com.bytedance.component.sdk.annotation.WorkerThread;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g<R extends com.bytedance.adsdk.j.j.xt.m, W extends com.bytedance.adsdk.j.j.xt.ae> {
    private static final String ae = "g";
    private static final Rect ws = new Rect();
    private final Set<Bitmap> av;
    private final Runnable az;
    protected int cw;
    private final Handler g;
    private final Object i;
    private final AtomicBoolean jy;
    private boolean kt;
    protected volatile Rect m;
    private R mi;
    private int oq;
    protected Map<Bitmap, Canvas> r;
    private volatile xt tj;
    private final com.bytedance.adsdk.j.j.cw.xt tl;
    protected ByteBuffer up;
    private final Set<j> vl;
    private W w;
    protected List<tl<R, W>> j = new ArrayList();
    protected int xt = -1;
    private Integer qv = null;

    public interface j {
        void j();

        void xt();

        void xt(ByteBuffer byteBuffer);
    }

    private enum xt {
        IDLE,
        RUNNING,
        INITIALIZING,
        FINISHING
    }

    public g(com.bytedance.adsdk.j.j.cw.xt xtVar, j jVar) {
        HashSet hashSet = new HashSet();
        this.vl = hashSet;
        this.jy = new AtomicBoolean(true);
        this.az = new Runnable() { // from class: com.bytedance.adsdk.j.j.j.g.1
            @Override // java.lang.Runnable
            public void run() {
                if (g.this.jy.get()) {
                    return;
                }
                if (!g.this.i()) {
                    g.this.g();
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                g.this.g.postDelayed(this, Math.max(0L, g.this.w() - (System.currentTimeMillis() - jCurrentTimeMillis)));
                Iterator it = g.this.vl.iterator();
                while (it.hasNext()) {
                    ((j) it.next()).xt(g.this.up);
                }
            }
        };
        this.cw = 1;
        this.av = new HashSet();
        this.i = new Object();
        this.r = new WeakHashMap();
        this.w = (W) r();
        this.mi = null;
        this.kt = false;
        this.tj = xt.IDLE;
        this.tl = xtVar;
        if (jVar != null) {
            hashSet.add(jVar);
        }
        this.g = com.bytedance.sdk.component.oq.xt.j.j().xt();
    }

    private int av() {
        Integer num = this.qv;
        return num != null ? num.intValue() : xt();
    }

    private String az() {
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i() {
        if (!oq() || this.j.size() == 0) {
            return false;
        }
        if (av() <= 0 || this.oq < av() - 1) {
            return true;
        }
        if (this.oq == av() - 1 && this.xt < ae() - 1) {
            return true;
        }
        this.kt = true;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public long w() {
        int i = this.xt + 1;
        this.xt = i;
        if (i >= ae()) {
            this.xt = 0;
            this.oq++;
        }
        tl<R, W> tlVarJ = j(this.xt);
        if (tlVarJ == null) {
            return 0L;
        }
        j(tlVarJ);
        return tlVarJ.vl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public void ws() {
        this.g.removeCallbacks(this.az);
        this.j.clear();
        synchronized (this.i) {
            for (Bitmap bitmap : this.av) {
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
            this.av.clear();
        }
        if (this.up != null) {
            this.up = null;
        }
        this.r.clear();
        try {
            if (this.mi != null) {
                this.mi = null;
            }
        } catch (IOException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        cw();
        this.tj = xt.IDLE;
        Iterator<j> it = this.vl.iterator();
        while (it.hasNext()) {
            it.next().xt();
        }
    }

    protected abstract R cw(com.bytedance.adsdk.j.j.xt.m mVar);

    protected abstract void cw();

    protected abstract void j(tl<R, W> tlVar);

    public boolean oq() {
        return this.tj == xt.RUNNING || this.tj == xt.INITIALIZING;
    }

    public void qv() {
        this.g.post(new Runnable() { // from class: com.bytedance.adsdk.j.j.j.g.8
            @Override // java.lang.Runnable
            public void run() {
                g.this.oq = 0;
                g gVar = g.this;
                gVar.xt = -1;
                gVar.kt = false;
            }
        });
    }

    protected abstract W r();

    public int vl() {
        return this.cw;
    }

    protected abstract int xt();

    protected abstract Rect xt(R r) throws IOException;

    public int ae() {
        return this.j.size();
    }

    protected int cw(int i, int i2) {
        int i3 = 1;
        if (i != 0 && i2 != 0) {
            int iMin = Math.min(m().width() / i, m().height() / i2);
            while (true) {
                int i4 = i3 * 2;
                if (i4 > iMin) {
                    break;
                }
                i3 = i4;
            }
        }
        return i3;
    }

    public void g() {
        if (this.m == ws) {
            return;
        }
        xt xtVar = this.tj;
        xt xtVar2 = xt.FINISHING;
        if (xtVar == xtVar2 || this.tj == xt.IDLE) {
            com.bytedance.sdk.component.utils.vl.j(ae, az() + "No need to stop");
            return;
        }
        if (this.tj == xt.INITIALIZING) {
            com.bytedance.sdk.component.utils.vl.r(ae, az() + "Processing,wait for finish at " + this.tj);
        }
        this.tj = xtVar2;
        if (Looper.myLooper() == this.g.getLooper()) {
            ws();
        } else {
            this.g.post(new Runnable() { // from class: com.bytedance.adsdk.j.j.j.g.7
                @Override // java.lang.Runnable
                public void run() {
                    g.this.ws();
                }
            });
        }
    }

    public Rect m() {
        if (this.m == null) {
            if (this.tj == xt.FINISHING) {
                com.bytedance.sdk.component.utils.vl.r(ae, "In finishing,do not interrupt");
            }
            final Thread threadCurrentThread = Thread.currentThread();
            this.g.post(new Runnable() { // from class: com.bytedance.adsdk.j.j.j.g.5
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        try {
                            if (g.this.m == null) {
                                if (g.this.mi == null) {
                                    g gVar = g.this;
                                    gVar.mi = gVar.cw(gVar.tl.xt());
                                } else {
                                    g.this.mi.d_();
                                }
                                g gVar2 = g.this;
                                gVar2.j(gVar2.xt(gVar2.mi));
                            }
                        } catch (Exception e) {
                            com.bytedance.sdk.component.utils.vl.j(e);
                            g.this.m = g.ws;
                        }
                    } finally {
                        LockSupport.unpark(threadCurrentThread);
                    }
                }
            });
            LockSupport.park(threadCurrentThread);
        }
        return this.m == null ? ws : this.m;
    }

    public void tl() {
        if (this.m == ws) {
            return;
        }
        if (this.tj != xt.RUNNING) {
            xt xtVar = this.tj;
            xt xtVar2 = xt.INITIALIZING;
            if (xtVar != xtVar2) {
                if (this.tj == xt.FINISHING) {
                    com.bytedance.sdk.component.utils.vl.r(ae, az() + " Processing,wait for finish at " + this.tj);
                }
                this.tj = xtVar2;
                if (Looper.myLooper() == this.g.getLooper()) {
                    j();
                    return;
                } else {
                    this.g.post(new Runnable() { // from class: com.bytedance.adsdk.j.j.j.g.6
                        @Override // java.lang.Runnable
                        public void run() {
                            g.this.j();
                        }
                    });
                    return;
                }
            }
        }
        com.bytedance.sdk.component.utils.vl.j(ae, az() + " Already started");
    }

    public void up() {
        this.g.post(new Runnable() { // from class: com.bytedance.adsdk.j.j.j.g.4
            @Override // java.lang.Runnable
            public void run() {
                if (g.this.vl.size() == 0) {
                    g.this.g();
                }
            }
        });
    }

    public void xt(final j jVar) {
        this.g.post(new Runnable() { // from class: com.bytedance.adsdk.j.j.j.g.3
            @Override // java.lang.Runnable
            public void run() {
                g.this.vl.remove(jVar);
            }
        });
    }

    public boolean xt(int i, int i2) {
        final int iCw = cw(i, i2);
        if (iCw == this.cw) {
            return false;
        }
        final boolean zOq = oq();
        this.g.removeCallbacks(this.az);
        this.g.post(new Runnable() { // from class: com.bytedance.adsdk.j.j.j.g.9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                g.this.ws();
                try {
                    g gVar = g.this;
                    gVar.cw = iCw;
                    gVar.j(gVar.xt(gVar.cw(gVar.tl.xt())));
                    if (zOq) {
                        g.this.j();
                    }
                } catch (IOException e) {
                    com.bytedance.sdk.component.utils.vl.j(e);
                }
            }
        });
        return true;
    }

    protected Bitmap j(int i, int i2) {
        synchronized (this.i) {
            Iterator<Bitmap> it = this.av.iterator();
            Bitmap bitmapCreateBitmap = null;
            while (it.hasNext()) {
                int i3 = i * i2 * 4;
                Bitmap next = it.next();
                if (next != null && next.getAllocationByteCount() >= i3) {
                    it.remove();
                    if ((next.getWidth() != i || next.getHeight() != i2) && i > 0 && i2 > 0) {
                        next.reconfigure(i, i2, Bitmap.Config.ARGB_4444);
                    }
                    next.eraseColor(0);
                    return next;
                }
                bitmapCreateBitmap = next;
            }
            if (i <= 0 || i2 <= 0) {
                return null;
            }
            try {
                bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_4444);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            } catch (OutOfMemoryError e2) {
                com.bytedance.sdk.component.utils.vl.j(e2);
            }
            return bitmapCreateBitmap;
        }
    }

    protected void j(Bitmap bitmap) {
        synchronized (this.i) {
            if (bitmap != null) {
                this.av.add(bitmap);
            }
        }
    }

    public void j(final j jVar) {
        this.g.post(new Runnable() { // from class: com.bytedance.adsdk.j.j.j.g.2
            @Override // java.lang.Runnable
            public void run() {
                g.this.vl.add(jVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Rect rect) {
        this.m = rect;
        int iWidth = rect.width() * rect.height();
        int i = this.cw;
        this.up = ByteBuffer.allocate(((iWidth / (i * i)) + 1) * 4);
        if (this.w == null) {
            this.w = (W) r();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public void j() {
        this.jy.compareAndSet(true, false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (this.j.size() == 0) {
                try {
                    R r = this.mi;
                    if (r == null) {
                        this.mi = (R) cw(this.tl.xt());
                    } else {
                        r.d_();
                    }
                    j(xt(this.mi));
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.vl.j(th);
                }
            }
            String str = ae;
            com.bytedance.sdk.component.utils.vl.j(str, az() + " Set state to RUNNING,cost " + (System.currentTimeMillis() - jCurrentTimeMillis));
            this.tj = xt.RUNNING;
            if (av() != 0 && this.kt) {
                com.bytedance.sdk.component.utils.vl.j(str, az() + " No need to started");
                return;
            }
            this.xt = -1;
            this.az.run();
            Iterator<j> it = this.vl.iterator();
            while (it.hasNext()) {
                it.next().j();
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.vl.j(ae, az() + " Set state to RUNNING,cost " + (System.currentTimeMillis() - jCurrentTimeMillis));
            this.tj = xt.RUNNING;
            throw th2;
        }
    }

    public tl<R, W> j(int i) {
        if (i < 0 || i >= this.j.size()) {
            return null;
        }
        return this.j.get(i);
    }
}
