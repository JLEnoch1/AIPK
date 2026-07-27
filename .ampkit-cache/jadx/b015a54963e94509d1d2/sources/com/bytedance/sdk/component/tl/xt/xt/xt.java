package com.bytedance.sdk.component.tl.xt.xt;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.tl.j.g;
import com.bytedance.sdk.component.tl.j.r;
import com.bytedance.sdk.component.tl.j.up;
import com.bytedance.sdk.component.tl.xt.xt.cw.cw;
import com.bytedance.sdk.component.utils.vl;
import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements g {
    private up ae;
    private volatile Handler m;
    private volatile cw up;
    public static final com.bytedance.sdk.component.tl.xt.xt.j.j j = new com.bytedance.sdk.component.tl.xt.xt.j.j();
    public static final long cw = System.currentTimeMillis();
    public static long r = 0;
    public volatile int xt = 0;
    private final Comparator<com.bytedance.sdk.component.tl.j.xt> tl = new Comparator<com.bytedance.sdk.component.tl.j.xt>() { // from class: com.bytedance.sdk.component.tl.xt.xt.xt.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int compare(com.bytedance.sdk.component.tl.j.xt xtVar, com.bytedance.sdk.component.tl.j.xt xtVar2) {
            return xt.this.j(xtVar, xtVar2);
        }
    };

    public xt(up upVar) {
        this.ae = upVar;
    }

    public boolean cw() {
        return this.xt == 1;
    }

    public boolean r() {
        return this.xt == 2;
    }

    public cw up() {
        return this.up;
    }

    @Override // com.bytedance.sdk.component.tl.j.g
    public void xt() {
        up upVar = this.ae;
        if (upVar == null || upVar.r() == null) {
            com.bytedance.sdk.component.tl.xt.cw.cw.xt("discard flush config is null", upVar);
            return;
        }
        com.bytedance.sdk.component.tl.xt.cw.cw.xt("flushMemoryAndDB", upVar);
        r rVarR = upVar.r();
        final cw cwVar = this.up;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            if (cwVar != null) {
                cwVar.j(72, "start_child2");
                return;
            }
            return;
        }
        Executor executorTl = rVarR.tl();
        if (executorTl == null) {
            executorTl = rVarR.g();
        }
        if (executorTl == null) {
            com.bytedance.sdk.component.tl.xt.cw.cw.xt("discard flush executor is null", upVar);
        } else {
            executorTl.execute(new com.bytedance.sdk.component.tl.xt.up.xt("flush") { // from class: com.bytedance.sdk.component.tl.xt.xt.xt.3
                @Override // java.lang.Runnable
                public void run() {
                    cw cwVar2 = cwVar;
                    if (cwVar2 != null) {
                        cwVar2.j(72, "start_child1");
                    }
                }
            });
        }
    }

    public void j(int i) {
        this.xt = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int j(com.bytedance.sdk.component.tl.j.xt xtVar, com.bytedance.sdk.component.tl.j.xt xtVar2) {
        long j2;
        long jXt;
        long jXt2;
        long j3;
        if (xtVar == null) {
            return xtVar2 == null ? 0 : -1;
        }
        if (xtVar2 == null) {
            return 1;
        }
        if (xtVar.up() == xtVar2.up()) {
            if (xtVar.j() != null) {
                j2 = xtVar.j().j();
                jXt = xtVar.j().xt();
            } else {
                j2 = 0;
                jXt = 0;
            }
            if (xtVar2.j() != null) {
                j3 = xtVar2.j().j();
                jXt2 = xtVar2.j().xt();
            } else {
                jXt2 = 0;
                j3 = 0;
            }
            if (j2 == 0 || j3 == 0) {
                return 0;
            }
            long j4 = j2 - j3;
            if (Math.abs(j4) > 2147483647L) {
                return 0;
            }
            if (j4 != 0) {
                return (int) j4;
            }
            if (jXt == 0 || jXt2 == 0) {
                return 0;
            }
            return (int) (jXt - jXt2);
        }
        return xtVar.up() - xtVar2.up();
    }

    @Override // com.bytedance.sdk.component.tl.j.g
    public void j() {
        up upVar = this.ae;
        if (upVar == null) {
            return;
        }
        j(upVar.up());
        xt();
    }

    public void j(Handler handler) {
        this.m = handler;
    }

    public boolean j(String str) {
        try {
            if (this.up != null || com.bytedance.sdk.component.tl.xt.j.j(str) || this.ae == null) {
                return false;
            }
            synchronized (this) {
                if (this.up != null) {
                    return false;
                }
                this.up = new cw(this.ae, this);
                this.up.m();
                return true;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.tl.xt.cw.cw.cw(th.getMessage(), this.ae);
            return false;
        }
    }

    @Override // com.bytedance.sdk.component.tl.j.g
    public void j(com.bytedance.sdk.component.tl.j.xt xtVar) {
        up upVar;
        if (xtVar != null && (upVar = this.ae) != null) {
            String strUp = upVar.up();
            xtVar.j(System.currentTimeMillis());
            j(strUp);
            r rVarR = this.ae.r();
            cw cwVar = this.up;
            if (cwVar != null) {
                j(rVarR, xtVar);
                cwVar.j(xtVar, xtVar.up() == 4);
                return;
            }
            return;
        }
        com.bytedance.sdk.component.tl.xt.cw.cw.r("error : log config is null", this.ae);
    }

    private void j(final r rVar, com.bytedance.sdk.component.tl.j.xt xtVar) {
        if (rVar != null) {
            try {
                if (rVar.cw()) {
                    final long jXt = (xtVar == null || xtVar.j() == null) ? 0L : xtVar.j().xt();
                    if (jXt == 1) {
                        r = System.currentTimeMillis();
                    }
                    AtomicLong atomicLongI = j.i();
                    com.bytedance.sdk.component.tl.xt.cw.xt.j(atomicLongI, 1, this.ae);
                    if (atomicLongI.get() == 200) {
                        if (Looper.getMainLooper() == Looper.myLooper()) {
                            Executor executorTl = rVar.tl();
                            if (executorTl == null) {
                                executorTl = rVar.g();
                            }
                            if (executorTl != null) {
                                executorTl.execute(new com.bytedance.sdk.component.tl.xt.up.xt(AgooConstants.MESSAGE_REPORT) { // from class: com.bytedance.sdk.component.tl.xt.xt.xt.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        xt.this.j(rVar, jXt);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        j(rVar, jXt);
                    }
                }
            } catch (Exception e) {
                vl.j(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(r rVar, long j2) {
        cw cwVar = this.up;
        if (rVar == null || cwVar == null) {
            return;
        }
        com.bytedance.sdk.component.tl.xt.xt.j.j jVar = j;
        cwVar.j(rVar.j(jVar.j(j2, this.ae)), true);
        jVar.m();
    }
}
