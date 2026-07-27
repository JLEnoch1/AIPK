package com.beizi.ad.internal;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import com.beizi.ad.internal.view.BannerAdViewImpl;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private final com.beizi.ad.internal.a e;
    private m f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6450a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f6452c = -1;
    private long d = -1;
    private b g = b.STOPPED;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f6451b = new a(this);

    /* JADX INFO: renamed from: com.beizi.ad.internal.d$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f6454b;

        static {
            int[] iArr = new int[k.values().length];
            f6454b = iArr;
            try {
                iArr[k.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6454b[k.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6454b[k.SPLASH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6454b[k.NEW_SPLASH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6454b[k.NATIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6454b[k.PREFETCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6454b[k.SPLASHUNIFIED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6454b[k.REWARDEDVIDEO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr2 = new int[b.values().length];
            f6453a = iArr2;
            try {
                iArr2[b.STOPPED.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6453a[b.SINGLE_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6453a[b.AUTO_REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    private static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f6455a;

        a(d dVar) {
            this.f6455a = dVar;
        }

        @Override // android.os.Handler
        @SuppressLint({"NewApi"})
        public synchronized void handleMessage(Message message) {
            d dVar = this.f6455a;
            if (dVar != null && dVar.e.isReadyToStart()) {
                dVar.f6452c = System.currentTimeMillis();
                switch (AnonymousClass1.f6454b[dVar.e.getMediaType().ordinal()]) {
                    case 1:
                        dVar.f = new g((BannerAdViewImpl) dVar.e);
                        break;
                    case 2:
                        dVar.f = new com.beizi.ad.internal.c.b((com.beizi.ad.internal.c.a) dVar.e);
                        break;
                    case 3:
                        dVar.f = new g((BannerAdViewImpl) dVar.e);
                        break;
                    case 4:
                        dVar.f = new com.beizi.ad.internal.splash.b((com.beizi.ad.internal.splash.a) dVar.e);
                        break;
                    case 5:
                        dVar.f = new com.beizi.ad.internal.e.d((com.beizi.ad.internal.e.c) dVar.e);
                        break;
                    case 6:
                        dVar.f = new l();
                        break;
                    case 7:
                        dVar.f = new com.beizi.ad.internal.splash.d((com.beizi.ad.internal.splash.c) dVar.e);
                        break;
                    case 8:
                        dVar.f = new com.beizi.ad.internal.g.b((com.beizi.ad.internal.g.a) dVar.e);
                        break;
                }
                dVar.f.a();
            }
        }
    }

    enum b {
        STOPPED,
        SINGLE_REQUEST,
        AUTO_REFRESH
    }

    public d(com.beizi.ad.internal.a aVar) {
        this.e = aVar;
    }

    public void c() {
        this.f6452c = -1L;
        this.d = -1L;
    }

    public void b() {
        a aVar;
        int i = AnonymousClass1.f6453a[this.g.ordinal()];
        if (i != 1) {
            if (i == 2 && (aVar = this.f6451b) != null) {
                aVar.sendEmptyMessage(0);
                return;
            }
            return;
        }
        int i2 = this.f6450a;
        if (i2 <= 0) {
            this.g = b.SINGLE_REQUEST;
            a aVar2 = this.f6451b;
            if (aVar2 != null) {
                aVar2.sendEmptyMessage(0);
                return;
            }
            return;
        }
        long j = this.d;
        if (j != -1) {
            long j2 = this.f6452c;
            if (j2 != -1) {
                long j3 = i2;
                Math.min(j3, Math.max(0L, j3 - (j - j2)));
            }
        }
        this.g = b.AUTO_REFRESH;
    }

    public void a(int i) {
        boolean z = this.f6450a != i;
        this.f6450a = i;
        if (!z || this.g.equals(b.STOPPED)) {
            return;
        }
        a();
        b();
    }

    public void a() {
        m mVar = this.f;
        if (mVar != null) {
            mVar.e();
            this.f = null;
        }
        this.d = System.currentTimeMillis();
        this.g = b.STOPPED;
    }
}
