package com.bytedance.embedapplog;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public class ch {
    private static j az;
    private static final AtomicLong m = new AtomicLong(1000);
    private long ae;
    private kc cw;
    private long g = -1;
    private final rn j;
    private String jy;
    private volatile boolean oq;
    private long qv;
    private kc r;
    private int tl;
    private String up;
    private int vl;
    private ry ws;
    private final wq xt;

    static class j extends aq {
        private j() {
        }
    }

    ch(wq wqVar, rn rnVar) {
        this.xt = wqVar;
        this.j = rnVar;
    }

    public static long r() {
        return m.incrementAndGet();
    }

    static j up() {
        if (az == null) {
            az = new j();
        }
        az.xt = System.currentTimeMillis();
        return az;
    }

    boolean cw() {
        return xt() && this.qv == 0;
    }

    public String j() {
        return this.up;
    }

    public boolean xt() {
        return this.oq;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    synchronized android.os.Bundle j(long r6, long r8) {
        /*
            r5 = this;
            monitor-enter(r5)
            com.bytedance.embedapplog.rn r0 = r5.j     // Catch: java.lang.Throwable -> L51
            boolean r0 = r0.up()     // Catch: java.lang.Throwable -> L51
            if (r0 == 0) goto L4e
            boolean r0 = r5.cw()     // Catch: java.lang.Throwable -> L51
            if (r0 == 0) goto L4e
            long r0 = r5.ae     // Catch: java.lang.Throwable -> L51
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L4e
            long r0 = r6 - r0
            int r2 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r2 <= 0) goto L4e
            android.os.Bundle r8 = new android.os.Bundle     // Catch: java.lang.Throwable -> L51
            r8.<init>()     // Catch: java.lang.Throwable -> L51
            java.lang.String r9 = "session_no"
            int r0 = r5.vl     // Catch: java.lang.Throwable -> L51
            r8.putInt(r9, r0)     // Catch: java.lang.Throwable -> L51
            java.lang.String r9 = "send_times"
            int r0 = r5.tl     // Catch: java.lang.Throwable -> L51
            int r0 = r0 + 1
            r5.tl = r0     // Catch: java.lang.Throwable -> L51
            r8.putInt(r9, r0)     // Catch: java.lang.Throwable -> L51
            java.lang.String r9 = "current_duration"
            long r0 = r5.ae     // Catch: java.lang.Throwable -> L51
            long r0 = r6 - r0
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 / r2
            r8.putLong(r9, r0)     // Catch: java.lang.Throwable -> L51
            java.lang.String r9 = "session_start_time"
            long r0 = r5.g     // Catch: java.lang.Throwable -> L51
            java.lang.String r0 = com.bytedance.embedapplog.ya.xt(r0)     // Catch: java.lang.Throwable -> L51
            r8.putString(r9, r0)     // Catch: java.lang.Throwable -> L51
            r5.ae = r6     // Catch: java.lang.Throwable -> L51
            goto L4f
        L4e:
            r8 = 0
        L4f:
            monitor-exit(r5)
            return r8
        L51:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embedapplog.ch.j(long, long):android.os.Bundle");
    }

    public void xt(ya yaVar) {
        if (yaVar != null) {
            if (this.j.tj()) {
                yaVar.tl = com.bytedance.embedapplog.j.up();
            }
            yaVar.m = com.bytedance.embedapplog.j.oq();
            yaVar.ae = com.bytedance.embedapplog.j.g();
            yaVar.r = this.up;
            yaVar.cw = r();
        }
    }

    private synchronized void j(ya yaVar, ArrayList<ya> arrayList, boolean z) {
        long j2 = yaVar instanceof j ? -1L : yaVar.xt;
        this.up = UUID.randomUUID().toString();
        m.set(1000L);
        this.g = j2;
        this.oq = z;
        this.qv = 0L;
        this.ae = 0L;
        if (uc.xt) {
            uc.j("startSession, " + this.up + ", hadUi:" + z + " data:" + yaVar, null);
        }
        if (z) {
            Calendar calendar = Calendar.getInstance();
            StringBuilder sb = new StringBuilder();
            sb.append(calendar.get(1));
            sb.append(calendar.get(2));
            sb.append(calendar.get(5));
            String string = sb.toString();
            if (TextUtils.isEmpty(this.jy)) {
                this.jy = this.j.xt();
                this.vl = this.j.cw();
            }
            if (!string.equals(this.jy)) {
                this.jy = string;
                this.vl = 1;
            } else {
                this.vl++;
            }
            this.j.j(string, this.vl);
            this.tl = 0;
            this.ae = yaVar.xt;
        }
        if (j2 != -1) {
            ry ryVar = new ry(false);
            ryVar.r = this.up;
            ryVar.cw = r();
            ryVar.xt = this.g;
            ryVar.ws = this.oq ? false : true;
            ryVar.jy = this.xt.cw();
            ryVar.vl = this.xt.xt();
            ryVar.m = com.bytedance.embedapplog.j.oq();
            ryVar.ae = com.bytedance.embedapplog.j.g();
            if (this.j.tj()) {
                ryVar.tl = com.bytedance.embedapplog.j.up();
            }
            arrayList.add(ryVar);
            this.ws = ryVar;
            if (uc.xt) {
                uc.j("gen launch, " + ryVar.r + ", hadUi:" + z, null);
            }
        }
    }

    public static boolean j(ya yaVar) {
        if (yaVar instanceof kc) {
            return ((kc) yaVar).oq();
        }
        return false;
    }

    boolean j(ya yaVar, ArrayList<ya> arrayList) {
        boolean z = yaVar instanceof kc;
        boolean zJ = j(yaVar);
        boolean z2 = true;
        if (this.g == -1) {
            j(yaVar, arrayList, j(yaVar));
        } else if (!this.oq && zJ) {
            j(yaVar, arrayList, true);
        } else {
            long j2 = this.qv;
            if (j2 == 0 || yaVar.xt <= j2 + this.j.v()) {
                if (this.g > yaVar.xt + 7200000) {
                    j(yaVar, arrayList, zJ);
                } else {
                    z2 = false;
                }
            } else if (!ri.xt() && ri.j()) {
                j(yaVar, arrayList, zJ);
            }
        }
        if (z) {
            kc kcVar = (kc) yaVar;
            if (kcVar.oq()) {
                this.qv = 0L;
                arrayList.add(yaVar);
                if (TextUtils.isEmpty(kcVar.jy)) {
                    kc kcVar2 = this.r;
                    if (kcVar2 != null && (kcVar.xt - kcVar2.xt) - kcVar2.vl < 500) {
                        kcVar.jy = kcVar2.ws;
                    } else {
                        kc kcVar3 = this.cw;
                        if (kcVar3 != null && (kcVar.xt - kcVar3.xt) - kcVar3.vl < 500) {
                            kcVar.jy = kcVar3.ws;
                        }
                    }
                }
            } else {
                Bundle bundleJ = j(yaVar.xt, 0L);
                if (bundleJ != null) {
                    com.bytedance.embedapplog.j.j("play_session", bundleJ);
                }
                this.qv = kcVar.xt;
                arrayList.add(yaVar);
                if (kcVar.qv()) {
                    this.cw = kcVar;
                } else {
                    this.r = kcVar;
                    this.cw = null;
                }
            }
        } else if (!(yaVar instanceof j)) {
            arrayList.add(yaVar);
        }
        xt(yaVar);
        return z2;
    }
}
