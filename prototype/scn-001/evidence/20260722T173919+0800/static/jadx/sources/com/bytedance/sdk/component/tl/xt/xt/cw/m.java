package com.bytedance.sdk.component.tl.xt.xt.cw;

import android.os.Handler;
import com.bytedance.sdk.component.tl.j.oq;
import com.bytedance.sdk.component.utils.vl;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private cw cw;
    private final com.bytedance.sdk.component.tl.xt.xt.xt m;
    private final com.bytedance.sdk.component.tl.j.up up;
    private volatile long r = 0;
    public final AtomicInteger j = new AtomicInteger(0);
    public final AtomicInteger xt = new AtomicInteger(0);

    public m(com.bytedance.sdk.component.tl.j.up upVar, com.bytedance.sdk.component.tl.xt.xt.xt xtVar) {
        this.up = upVar;
        this.m = xtVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(List<com.bytedance.sdk.component.tl.j.xt> list, boolean z, long j, int i, Object obj) {
        xt xtVarJ;
        try {
            com.bytedance.sdk.component.tl.j.xt xtVar = list.get(0);
            com.bytedance.sdk.component.tl.xt.cw.xt.j(com.bytedance.sdk.component.tl.xt.xt.xt.j.kt(), 1, this.up);
            if (xtVar.r() == 0) {
                xtVarJ = com.bytedance.sdk.component.tl.xt.xt.m().j(list);
                j(xtVarJ, list);
                if (xtVarJ != null) {
                    com.bytedance.sdk.component.tl.xt.cw.j.j(list, xtVarJ.r, this.up);
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<com.bytedance.sdk.component.tl.j.xt> it = list.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next().ae());
                    }
                    jSONObject.put("stats_list", jSONArray);
                } catch (Exception e) {
                    com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "json exception:" + e.getMessage(), this.up);
                }
                xtVarJ = com.bytedance.sdk.component.tl.xt.xt.m().j(jSONObject);
            }
            xt xtVar2 = xtVarJ;
            this.xt.decrementAndGet();
            j(z, xtVar2, list, j, obj, i);
        } catch (Throwable th) {
            com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "inner exception:" + th.getMessage(), this.up);
            com.bytedance.sdk.component.tl.xt.cw.xt.j(com.bytedance.sdk.component.tl.xt.xt.xt.j.cw(), 1, this.up);
            this.xt.decrementAndGet();
        }
    }

    public void j(List<com.bytedance.sdk.component.tl.j.xt> list, boolean z, String str, int i, Object obj, com.bytedance.sdk.component.tl.xt.j.xt xtVar) {
        this.cw = this.m.up();
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.component.tl.xt.cw.j.j(list, i, str, this.up);
        if (this.up.oq() != null) {
            j(list, z, jCurrentTimeMillis, obj, i);
        } else {
            com.bytedance.sdk.component.tl.xt.cw.j.j(list, str, xtVar);
            j(list, z, jCurrentTimeMillis, i, obj);
        }
    }

    private void j(final List<com.bytedance.sdk.component.tl.j.xt> list, final boolean z, final long j, final int i, final Object obj) {
        com.bytedance.sdk.component.tl.j.r rVarR = this.up.r();
        if (rVarR != null) {
            Executor executorG = rVarR.g();
            if (list.get(0).up() == 1) {
                executorG = rVarR.tl();
            }
            Executor executor = executorG;
            if (executor == null) {
                return;
            }
            this.xt.incrementAndGet();
            executor.execute(new com.bytedance.sdk.component.tl.xt.up.xt("csj_log_upload") { // from class: com.bytedance.sdk.component.tl.xt.xt.cw.m.1
                @Override // java.lang.Runnable
                public void run() {
                    m.this.xt(list, z, j, i, obj);
                }
            });
        }
    }

    private void j(xt xtVar, List<com.bytedance.sdk.component.tl.j.xt> list) {
        if (xtVar == null || !xtVar.j) {
            return;
        }
        List<com.bytedance.sdk.component.tl.j.cw> listJ = com.bytedance.sdk.component.tl.xt.j.j();
        if (list == null || listJ == null || listJ.size() == 0) {
            return;
        }
        for (com.bytedance.sdk.component.tl.j.xt xtVar2 : list) {
            if (xtVar2.up() == 1) {
                String strJ = com.bytedance.sdk.component.tl.xt.cw.j.j(xtVar2, this.up);
                String strM = com.bytedance.sdk.component.tl.xt.cw.j.m(xtVar2, this.up);
                for (com.bytedance.sdk.component.tl.j.cw cwVar : listJ) {
                    if (cwVar != null) {
                        cwVar.j(strJ, strM);
                    }
                }
            }
        }
    }

    private void j(List<com.bytedance.sdk.component.tl.j.xt> list, final boolean z, final long j, final Object obj, final int i) {
        this.xt.incrementAndGet();
        com.bytedance.sdk.component.tl.xt.cw.xt.j(com.bytedance.sdk.component.tl.xt.xt.xt.j.kt(), 1, this.up);
        try {
            this.up.oq().j(list, new oq() { // from class: com.bytedance.sdk.component.tl.xt.xt.cw.m.2
                @Override // com.bytedance.sdk.component.tl.j.oq
                public void j(List<j> list2) {
                    try {
                        m.this.xt.decrementAndGet();
                        if (list2 == null || list2.size() == 0) {
                            return;
                        }
                        int size = list2.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            j jVar = list2.get(i2);
                            if (jVar != null) {
                                m.this.j(z, jVar.j(), jVar.xt(), j, obj, i);
                            }
                        }
                    } catch (Exception e) {
                        vl.j(e);
                    }
                }
            });
        } catch (Exception e) {
            com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "outer exception：" + e.getMessage(), this.up);
            com.bytedance.sdk.component.tl.xt.cw.xt.j(com.bytedance.sdk.component.tl.xt.xt.xt.j.cw(), 1, this.up);
            this.xt.decrementAndGet();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(boolean z, xt xtVar, List<com.bytedance.sdk.component.tl.j.xt> list, long j, Object obj, int i) {
        if (z) {
            return;
        }
        if (xtVar != null) {
            int i2 = xtVar.xt;
            if (xtVar.up) {
                i2 = -1;
            } else if (i2 < 0) {
                i2 = -2;
            }
            if (i2 == 510 || i2 == 511) {
                i2 = -2;
            }
            int i3 = (xtVar.j || ((i2 < 500 || i2 >= 509) && i2 <= 513)) ? i2 : -2;
            if (list != null) {
                list.size();
                this.xt.get();
            }
            j(i3, list, j, obj, i, xtVar);
            return;
        }
        j(-1, list, j, obj, i, (xt) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0068 A[Catch: all -> 0x00c4, TryCatch #0 {, blocks: (B:7:0x0009, B:9:0x0025, B:35:0x00bd, B:36:0x00c0, B:20:0x003c, B:22:0x0044, B:24:0x0051, B:26:0x005e, B:27:0x0068, B:29:0x0070, B:30:0x007f, B:32:0x008b, B:33:0x00b2, B:38:0x00c2), top: B:43:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j(int r9, java.util.List<com.bytedance.sdk.component.tl.j.xt> r10, long r11, java.lang.Object r13, int r14, com.bytedance.sdk.component.tl.xt.xt.cw.xt r15) {
        /*
            r8 = this;
            com.bytedance.sdk.component.tl.xt.xt.cw.cw r0 = r8.cw
            monitor-enter(r13)
            if (r10 == 0) goto Lc2
            if (r0 != 0) goto L9
            goto Lc2
        L9:
            android.os.Handler r1 = r0.xt()     // Catch: java.lang.Throwable -> Lc4
            com.bytedance.sdk.component.tl.j.up r6 = r8.up     // Catch: java.lang.Throwable -> Lc4
            r2 = r9
            r3 = r10
            r4 = r11
            r7 = r15
            com.bytedance.sdk.component.tl.xt.cw.j.j(r2, r3, r4, r6, r7)     // Catch: java.lang.Throwable -> Lc4
            com.bytedance.sdk.component.tl.xt.j.up r11 = r0.j()     // Catch: java.lang.Throwable -> Lc4
            r11.j(r9, r10, r14)     // Catch: java.lang.Throwable -> Lc4
            com.bytedance.sdk.component.tl.j.up r11 = r8.up     // Catch: java.lang.Throwable -> Lc4
            com.bytedance.sdk.component.tl.j.r r11 = r11.r()     // Catch: java.lang.Throwable -> Lc4
            if (r11 == 0) goto L28
            r11.vl()     // Catch: java.lang.Throwable -> Lc4
        L28:
            r12 = -2
            r15 = 72
            if (r9 == r12) goto L89
            r12 = -1
            if (r9 == r12) goto L68
            if (r9 == 0) goto L89
            r11 = 200(0xc8, float:2.8E-43)
            if (r9 == r11) goto L68
            r11 = 509(0x1fd, float:7.13E-43)
            if (r9 == r11) goto L3c
            goto Lbb
        L3c:
            com.bytedance.sdk.component.tl.j.up r9 = r8.up     // Catch: java.lang.Throwable -> Lc4
            boolean r9 = com.bytedance.sdk.component.tl.xt.cw.j.xt(r10, r9)     // Catch: java.lang.Throwable -> Lc4
            if (r9 == 0) goto Lbb
            com.bytedance.sdk.component.tl.xt.xt.xt r9 = r8.m     // Catch: java.lang.Throwable -> Lc4
            r10 = 1
            r9.j(r10)     // Catch: java.lang.Throwable -> Lc4
            r9 = 3
            boolean r10 = r1.hasMessages(r9)     // Catch: java.lang.Throwable -> Lc4
            if (r10 != 0) goto Lbb
            long r10 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lc4
            long r2 = r8.r     // Catch: java.lang.Throwable -> Lc4
            long r10 = r10 - r2
            r2 = 15000(0x3a98, double:7.411E-320)
            int r12 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r12 < 0) goto Lbb
            long r10 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lc4
            r8.r = r10     // Catch: java.lang.Throwable -> Lc4
            r8.j(r9, r2, r1)     // Catch: java.lang.Throwable -> Lc4
            goto Lbb
        L68:
            com.bytedance.sdk.component.tl.xt.xt.xt r9 = r8.m     // Catch: java.lang.Throwable -> Lc4
            boolean r9 = r9.r()     // Catch: java.lang.Throwable -> Lc4
            if (r9 == 0) goto L7f
            java.lang.String r9 = "_flush"
            java.lang.String r10 = "send reset error"
            com.bytedance.sdk.component.tl.j.up r11 = r8.up     // Catch: java.lang.Throwable -> Lc4
            com.bytedance.sdk.component.tl.xt.cw.cw.cw(r9, r10, r11)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r9 = "handle_result"
            r0.j(r15, r9)     // Catch: java.lang.Throwable -> Lc4
            goto Lbb
        L7f:
            com.bytedance.sdk.component.tl.xt.xt.xt r9 = r8.m     // Catch: java.lang.Throwable -> Lc4
            r11 = 0
            r9.j(r11)     // Catch: java.lang.Throwable -> Lc4
            r8.j(r1, r10, r0)     // Catch: java.lang.Throwable -> Lc4
            goto Lbb
        L89:
            if (r11 == 0) goto Lb2
            java.lang.String r12 = "_error"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r3 = "net is available:"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> Lc4
            com.bytedance.sdk.component.tl.j.up r3 = r8.up     // Catch: java.lang.Throwable -> Lc4
            android.content.Context r3 = r3.getContext()     // Catch: java.lang.Throwable -> Lc4
            boolean r11 = r11.j(r3)     // Catch: java.lang.Throwable -> Lc4
            r2.append(r11)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r11 = " code:"
            r2.append(r11)     // Catch: java.lang.Throwable -> Lc4
            r2.append(r9)     // Catch: java.lang.Throwable -> Lc4
            java.lang.String r9 = r2.toString()     // Catch: java.lang.Throwable -> Lc4
            com.bytedance.sdk.component.tl.j.up r11 = r8.up     // Catch: java.lang.Throwable -> Lc4
            com.bytedance.sdk.component.tl.xt.cw.cw.cw(r12, r9, r11)     // Catch: java.lang.Throwable -> Lc4
        Lb2:
            com.bytedance.sdk.component.tl.xt.xt.xt r9 = r8.m     // Catch: java.lang.Throwable -> Lc4
            r11 = 2
            r9.j(r11)     // Catch: java.lang.Throwable -> Lc4
            r8.j(r1, r10, r0)     // Catch: java.lang.Throwable -> Lc4
        Lbb:
            if (r14 != r15) goto Lc0
            r13.notify()     // Catch: java.lang.Throwable -> Lc4
        Lc0:
            monitor-exit(r13)     // Catch: java.lang.Throwable -> Lc4
            return
        Lc2:
            monitor-exit(r13)     // Catch: java.lang.Throwable -> Lc4
            return
        Lc4:
            r9 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> Lc4
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.tl.xt.xt.cw.m.j(int, java.util.List, long, java.lang.Object, int, com.bytedance.sdk.component.tl.xt.xt.cw.xt):void");
    }

    private void j(Handler handler, List<com.bytedance.sdk.component.tl.j.xt> list, cw cwVar) {
        boolean zR = cwVar.r();
        boolean zXt = com.bytedance.sdk.component.tl.xt.cw.j.xt(list, this.up);
        if (zR && zXt) {
            if (handler.hasMessages(3)) {
                handler.removeMessages(3);
            }
            this.j.set(0);
            this.r = 0L;
            com.bytedance.sdk.component.tl.xt.cw.cw.cw("_flush", "send reset busy", this.up);
            com.bytedance.sdk.component.tl.xt.cw.xt.j(com.bytedance.sdk.component.tl.xt.xt.xt.j.r(), 1, this.up);
            cwVar.j(72, "handle_result");
        }
    }

    public void j(int i, long j, Handler handler) {
        if (handler == null) {
            com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "mHandler == null", this.up);
            return;
        }
        if (i == 3) {
            if (handler.hasMessages(i)) {
                handler.removeMessages(i);
            }
            int iIncrementAndGet = this.j.incrementAndGet();
            long j2 = ((long) (((iIncrementAndGet - 1) % 4) + 1)) * j;
            com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "sendBusyMsg:" + i + "  retryCount:" + iIncrementAndGet + " delayTime:" + (j2 / 1000), this.up);
            handler.sendEmptyMessageDelayed(i, j2);
            return;
        }
        com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "sendBusyMsg error state", this.up);
    }
}
