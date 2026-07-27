package com.ss.android.socialbase.downloader.g;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public class vl {
    private static final String j = "vl";
    private int ae;
    private volatile boolean cw;
    private final ArrayList<Object> m;
    private final AtomicReference<jy> r;
    private AtomicReference<jy> up;
    private final r xt;

    /* JADX INFO: renamed from: com.ss.android.socialbase.downloader.g.vl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] j;

        static {
            int[] iArr = new int[jy.values().length];
            j = iArr;
            try {
                iArr[jy.POOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                j[jy.MODERATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                j[jy.GOOD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                j[jy.EXCELLENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static class j {
        public static final vl j = new vl(null);
    }

    /* synthetic */ vl(AnonymousClass1 anonymousClass1) {
        this();
    }

    private boolean cw() {
        double d;
        if (this.xt == null) {
            return false;
        }
        try {
            int i = AnonymousClass1.j[this.r.get().ordinal()];
            double d2 = 150.0d;
            if (i == 1) {
                d = 0.0d;
            } else if (i == 2) {
                d2 = 550.0d;
                d = 150.0d;
            } else if (i == 3) {
                d = 550.0d;
                d2 = 2000.0d;
            } else {
                if (i != 4) {
                    return true;
                }
                d2 = 3.4028234663852886E38d;
                d = 2000.0d;
            }
            double dJ = this.xt.j();
            if (dJ > d2) {
                if (dJ > d2 * 1.25d) {
                    return true;
                }
            } else if (dJ < d * 0.8d) {
                return true;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
        return false;
    }

    public static vl j() {
        return j.j;
    }

    private void r() {
        try {
            int size = this.m.size();
            for (int i = 0; i < size; i++) {
                this.m.get(i);
                this.r.get();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    public synchronized jy xt() {
        r rVar = this.xt;
        if (rVar == null) {
            return jy.UNKNOWN;
        }
        try {
            return j(rVar.j());
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
            return jy.UNKNOWN;
        }
    }

    private vl() {
        this.xt = new r(0.05d);
        this.cw = false;
        this.r = new AtomicReference<>(jy.UNKNOWN);
        this.m = new ArrayList<>();
    }

    public synchronized void j(long j2, long j3) {
        double d = ((j2 * 1.0d) / j3) * 8.0d;
        if (j3 == 0 || d < 3.0d) {
            return;
        }
        try {
            this.xt.j(d);
            jy jyVarXt = xt();
            if (!this.cw) {
                if (this.r.get() != jyVarXt) {
                    this.cw = true;
                    this.up = new AtomicReference<>(jyVarXt);
                }
                return;
            }
            this.ae++;
            if (jyVarXt != this.up.get()) {
                this.cw = false;
                this.ae = 1;
            }
            if (this.ae >= 5.0d && cw()) {
                this.cw = false;
                this.ae = 1;
                this.r.set(this.up.get());
                r();
            }
        } catch (Throwable unused) {
        }
    }

    private jy j(double d) {
        if (d < 0.0d) {
            return jy.UNKNOWN;
        }
        if (d < 150.0d) {
            return jy.POOR;
        }
        if (d < 550.0d) {
            return jy.MODERATE;
        }
        if (d < 2000.0d) {
            return jy.GOOD;
        }
        return jy.EXCELLENT;
    }
}
