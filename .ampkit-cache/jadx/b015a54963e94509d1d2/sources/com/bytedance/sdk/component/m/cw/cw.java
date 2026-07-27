package com.bytedance.sdk.component.m.cw;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.m.av;
import com.bytedance.sdk.component.m.g;
import com.bytedance.sdk.component.m.kt;
import com.bytedance.sdk.component.m.oq;
import com.bytedance.sdk.component.m.qv;
import com.bytedance.sdk.component.m.ws;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8094a;
    private Bitmap.Config ae;
    private kt av;
    private boolean az;
    private com.bytedance.sdk.component.m.xt ch;
    private String cw;
    private int f;
    private int g;
    private boolean h;
    private int i;
    Future<?> j;
    private volatile boolean jy;
    private boolean kt;
    private boolean l;
    private ws la;
    private ImageView.ScaleType m;
    private final Handler mi;
    private com.bytedance.sdk.component.m.tl oq;
    private ExecutorService p;
    private int qv;
    private String r;
    private int s;
    private com.bytedance.sdk.component.m.ae tj;
    private int tl;
    private av up;
    private m v;
    private WeakReference<ImageView> vl;
    private Queue<com.bytedance.sdk.component.m.r.g> w;
    private boolean ws;
    private com.bytedance.sdk.component.m.cw.j x;
    private String xt;

    private class j implements av {
        private av xt;

        public j(av avVar) {
            this.xt = avVar;
        }

        @Override // com.bytedance.sdk.component.m.av
        @ATSMethod(1)
        public void j(final qv qvVar) {
            Bitmap bitmapJ;
            final ImageView imageView = (ImageView) cw.this.vl.get();
            if (imageView != null && cw.this.qv != 3 && j(imageView) && (qvVar.cw() instanceof Bitmap)) {
                final Bitmap bitmap = (Bitmap) qvVar.cw();
                cw.this.mi.post(new Runnable() { // from class: com.bytedance.sdk.component.m.cw.cw.j.1
                    @Override // java.lang.Runnable
                    public void run() {
                        imageView.setImageBitmap(bitmap);
                    }
                });
            }
            try {
                if (cw.this.oq != null && (qvVar.cw() instanceof Bitmap) && (bitmapJ = cw.this.oq.j((Bitmap) qvVar.cw())) != null) {
                    qvVar.setResult(bitmapJ);
                }
            } catch (Throwable unused) {
            }
            if (cw.this.i == 5) {
                cw.this.mi.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.component.m.cw.cw.j.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (j.this.xt != null) {
                            j.this.xt.j(qvVar);
                        }
                    }
                });
                return;
            }
            av avVar = this.xt;
            if (avVar != null) {
                avVar.j(qvVar);
            }
        }

        private boolean j(ImageView imageView) {
            Object tag;
            return (imageView == null || (tag = imageView.getTag(1094453505)) == null || !tag.equals(cw.this.cw)) ? false : true;
        }

        @Override // com.bytedance.sdk.component.m.av
        @ATSMethod(2)
        public void j(final int i, final String str, final Throwable th) {
            if (cw.this.i == 5) {
                cw.this.mi.post(new Runnable() { // from class: com.bytedance.sdk.component.m.cw.cw.j.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (j.this.xt != null) {
                            j.this.xt.j(i, str, th);
                        }
                    }
                });
                return;
            }
            av avVar = this.xt;
            if (avVar != null) {
                avVar.j(i, str, th);
            }
        }
    }

    public static class xt implements oq {
        private int ae;
        private m av;
        private com.bytedance.sdk.component.m.xt az;
        private String cw;
        private boolean f;
        private com.bytedance.sdk.component.m.tl i;
        private av j;
        private boolean jy;
        private boolean kt;
        private Bitmap.Config m;
        private int mi;
        private kt qv;
        private String r;
        private ExecutorService tj;
        private int tl;
        private ImageView.ScaleType up;
        private ws v;
        private boolean vl;
        private int w;
        private String ws;
        private ImageView xt;
        private int g = 1;
        private int oq = 5;

        public xt(m mVar) {
            this.av = mVar;
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(12)
        public oq cw(int i) {
            this.g = i;
            return this;
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(4)
        public oq j(String str) {
            this.r = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(18)
        public oq r(int i) {
            this.w = i;
            return this;
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(19)
        public oq up(int i) {
            this.mi = i;
            return this;
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(5)
        public oq xt(String str) {
            this.cw = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(7)
        public oq cw(String str) {
            this.ws = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(6)
        public oq j(com.bytedance.sdk.component.m.xt xtVar) {
            this.az = xtVar;
            return this;
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(11)
        public oq xt(int i) {
            this.tl = i;
            return this;
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(20)
        public oq cw(boolean z) {
            this.f = z;
            return this;
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(8)
        public oq j(ImageView.ScaleType scaleType) {
            this.up = scaleType;
            return this;
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(15)
        public oq xt(boolean z) {
            this.jy = z;
            return this;
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(9)
        public oq j(Bitmap.Config config) {
            this.m = config;
            return this;
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(10)
        public oq j(int i) {
            this.ae = i;
            return this;
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(13)
        public oq j(kt ktVar) {
            this.qv = ktVar;
            return this;
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(14)
        public oq j(boolean z) {
            this.vl = z;
            return this;
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(16)
        public oq j(ExecutorService executorService) {
            this.tj = executorService;
            return this;
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(1)
        public g j(av avVar, int i) {
            this.oq = i;
            return j(avVar);
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(2)
        public g j(av avVar) {
            this.j = avVar;
            return new cw(this).ch();
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(3)
        public g j(ImageView imageView) {
            this.xt = imageView;
            return new cw(this).ch();
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(17)
        public oq j(com.bytedance.sdk.component.m.tl tlVar) {
            this.i = tlVar;
            return this;
        }

        @Override // com.bytedance.sdk.component.m.oq
        @ATSMethod(21)
        public oq j(ws wsVar) {
            this.v = wsVar;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public g ch() {
        m mVar;
        try {
            mVar = this.v;
        } catch (Exception e) {
            vl.r("ImageRequest", e.getMessage());
        }
        if (mVar == null) {
            av avVar = this.up;
            if (avVar != null) {
                avVar.j(1005, "not init !", null);
            }
            return this;
        }
        ExecutorService executorServiceM = this.p == null ? mVar.m() : null;
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.m.cw.cw.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.m.r.g gVar;
                while (!cw.this.jy && (gVar = (com.bytedance.sdk.component.m.r.g) cw.this.w.poll()) != null) {
                    try {
                        if (cw.this.av != null) {
                            cw.this.av.j(gVar.j(), cw.this);
                        }
                        gVar.j(cw.this);
                        if (cw.this.av != null) {
                            cw.this.av.xt(gVar.j(), cw.this);
                        }
                    } catch (Throwable th) {
                        cw.this.j(2000, th.getMessage(), th);
                        if (cw.this.av != null) {
                            cw.this.av.xt("exception", cw.this);
                            return;
                        }
                        return;
                    }
                }
                if (cw.this.jy) {
                    cw.this.j(1003, "canceled", null);
                }
            }
        };
        if (this.h) {
            runnable.run();
        } else {
            ExecutorService executorService = this.p;
            if (executorService != null) {
                this.j = executorService.submit(runnable);
            } else if (executorServiceM != null) {
                this.j = executorServiceM.submit(runnable);
            }
        }
        return this;
    }

    public boolean av() {
        return this.kt;
    }

    public boolean az() {
        return this.az;
    }

    public boolean f() {
        return this.l;
    }

    public com.bytedance.sdk.component.m.ae i() {
        return this.tj;
    }

    public int jy() {
        return this.qv;
    }

    public m kt() {
        return this.v;
    }

    public com.bytedance.sdk.component.m.cw.j mi() {
        return this.x;
    }

    public av qv() {
        return this.up;
    }

    public com.bytedance.sdk.component.m.xt tj() {
        return this.ch;
    }

    public ws v() {
        return this.la;
    }

    public Bitmap.Config vl() {
        return this.ae;
    }

    public int w() {
        return this.f;
    }

    public boolean ws() {
        return this.ws;
    }

    public String x() {
        return m();
    }

    private cw(xt xtVar) {
        this.w = new LinkedBlockingQueue();
        this.mi = new Handler(Looper.getMainLooper());
        this.kt = true;
        this.xt = xtVar.r;
        this.up = new j(xtVar.j);
        this.vl = new WeakReference<>(xtVar.xt);
        this.m = xtVar.up;
        this.ae = xtVar.m;
        this.tl = xtVar.ae;
        this.g = xtVar.tl;
        this.qv = xtVar.g;
        this.i = xtVar.oq;
        this.av = xtVar.qv;
        this.ch = j(xtVar);
        if (!TextUtils.isEmpty(xtVar.cw)) {
            xt(xtVar.cw);
            j(xtVar.cw);
        }
        this.ws = xtVar.vl;
        this.az = xtVar.jy;
        this.v = xtVar.av;
        this.oq = xtVar.i;
        this.f8094a = xtVar.mi;
        this.s = xtVar.w;
        this.p = xtVar.tj;
        this.l = xtVar.kt;
        this.h = xtVar.f;
        this.la = xtVar.v;
        this.w.add(new com.bytedance.sdk.component.m.r.cw());
    }

    @Override // com.bytedance.sdk.component.m.g
    @ATSMethod(7)
    public String ae() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.component.m.g
    @ATSMethod(3)
    public int cw() {
        return this.tl;
    }

    public int g() {
        return this.s;
    }

    @Override // com.bytedance.sdk.component.m.g
    @ATSMethod(6)
    public String m() {
        return this.r;
    }

    public int oq() {
        return this.f8094a;
    }

    @Override // com.bytedance.sdk.component.m.g
    @ATSMethod(4)
    public int r() {
        return this.g;
    }

    @Override // com.bytedance.sdk.component.m.g
    @ATSMethod(8)
    public Bitmap.Config tl() {
        return this.ae;
    }

    @Override // com.bytedance.sdk.component.m.g
    @ATSMethod(5)
    public ImageView.ScaleType up() {
        return this.m;
    }

    @Override // com.bytedance.sdk.component.m.g
    @ATSMethod(2)
    public String xt() {
        return this.xt;
    }

    private com.bytedance.sdk.component.m.xt j(xt xtVar) {
        if (xtVar.az != null) {
            return xtVar.az;
        }
        if (!TextUtils.isEmpty(xtVar.ws)) {
            return com.bytedance.sdk.component.m.cw.j.j.j(new File(xtVar.ws));
        }
        return com.bytedance.sdk.component.m.cw.j.j.g();
    }

    public void xt(String str) {
        WeakReference<ImageView> weakReference = this.vl;
        if (weakReference != null && weakReference.get() != null) {
            this.vl.get().setTag(1094453505, str);
        }
        this.cw = str;
    }

    public void j(String str) {
        this.r = str;
    }

    public void j(boolean z) {
        this.kt = z;
    }

    public void j(com.bytedance.sdk.component.m.ae aeVar) {
        this.tj = aeVar;
    }

    public void j(int i) {
        this.f = i;
    }

    public void j(com.bytedance.sdk.component.m.cw.j jVar) {
        this.x = jVar;
    }

    public boolean j(com.bytedance.sdk.component.m.r.g gVar) {
        if (this.jy) {
            return false;
        }
        return this.w.add(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i, String str, Throwable th) {
        new com.bytedance.sdk.component.m.r.tl(i, str, th).j(this);
        this.w.clear();
    }

    @Override // com.bytedance.sdk.component.m.g
    @ATSMethod(1)
    public boolean j() {
        this.jy = true;
        Future<?> future = this.j;
        if (future != null) {
            return future.cancel(true);
        }
        return true;
    }
}
