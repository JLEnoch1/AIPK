package com.bytedance.sdk.component.tl.xt.xt.cw;

import android.os.Handler;
import android.os.Message;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class cw extends up implements Handler.Callback {
    private static int av = 200;
    private static int az = 10;
    private int ae;
    private com.bytedance.sdk.component.tl.xt.j.xt f;
    private final long g;
    private final String i;
    protected com.bytedance.sdk.component.tl.xt.j.up j;
    private final List<com.bytedance.sdk.component.tl.j.xt> jy;
    private volatile String kt;
    private final int m;
    private volatile int mi;
    private final long oq;
    private volatile Handler qv;
    private final Object r;
    private final HashMap<String, List<com.bytedance.sdk.component.tl.j.xt>> tj;
    private final AtomicInteger tl;
    private m up;
    private final List<com.bytedance.sdk.component.tl.j.xt> vl;
    private final String w;
    private volatile boolean ws;

    public cw(com.bytedance.sdk.component.tl.j.up upVar, com.bytedance.sdk.component.tl.xt.xt.xt xtVar) {
        super(upVar, xtVar);
        this.r = new Object();
        this.m = 50;
        this.ae = 30;
        this.tl = new AtomicInteger(0);
        this.g = PushUIConfig.dismissTime;
        this.oq = 5000000000L;
        this.vl = new ArrayList();
        this.jy = new CopyOnWriteArrayList();
        this.ws = false;
        this.i = "after_upload";
        this.w = "prepare_upload";
        this.mi = 0;
        this.kt = "DEFAULT";
        this.tj = new HashMap<>();
        this.j = new com.bytedance.sdk.component.tl.xt.j.cw(upVar, this);
        this.up = new m(this.xt, this.cw);
    }

    @Override // com.bytedance.sdk.component.tl.xt.xt.cw.up
    public void cw() {
        super.cw();
        this.qv = new Handler(ae(), this);
        this.cw.j(this.qv);
        this.qv.sendEmptyMessage(1);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        try {
            boolean zJ = this.xt.r().j(this.xt.getContext());
            if (i == 1) {
                synchronized (cw.class) {
                    if (!this.jy.isEmpty()) {
                        int size = this.jy.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            j(this.jy.get(i2), 1, zJ);
                        }
                    }
                    this.ws = true;
                    this.jy.clear();
                }
            } else if (i == 3) {
                xt(3, zJ);
            } else if (i == 5) {
                ArrayList arrayList = new ArrayList(this.vl);
                this.vl.clear();
                j(arrayList, false, "timeout_dispatch", 5);
            } else if (i == 74) {
                j((com.bytedance.sdk.component.tl.j.xt) message.obj, 74, zJ);
            } else if (i == 71) {
                j(71, zJ);
            } else if (i == 72) {
                j(72, zJ);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.tl.xt.cw.cw.cw("_ms", "error:" + th.getMessage(), this.xt);
        }
        return true;
    }

    public com.bytedance.sdk.component.tl.xt.j.up j() {
        return this.j;
    }

    public boolean r() {
        return com.bytedance.sdk.component.tl.xt.cw.j.j(this.xt) && this.cw.cw();
    }

    public Handler xt() {
        return this.qv;
    }

    private void j(int i, boolean z) {
        xt((com.bytedance.sdk.component.tl.j.xt) null, i, z);
    }

    private void xt(int i, boolean z) {
        xt((com.bytedance.sdk.component.tl.j.xt) null, i, z);
    }

    private boolean xt(com.bytedance.sdk.component.tl.j.xt xtVar, boolean z) {
        return com.bytedance.sdk.component.tl.xt.cw.j.j(this.xt) && this.xt.cw();
    }

    public boolean j(int i, String str, com.bytedance.sdk.component.tl.j.xt xtVar) {
        if (this.xt == null) {
            return false;
        }
        return this.j.j(i, str, xtVar);
    }

    private void xt(com.bytedance.sdk.component.tl.j.xt xtVar, int i, boolean z) {
        if (xt(xtVar, z)) {
            com.bytedance.sdk.component.tl.xt.cw.cw.j("_error", " upload cancel cause config " + com.bytedance.sdk.component.tl.xt.cw.j.cw(xtVar, this.xt), this.xt);
            return;
        }
        boolean zR = r();
        boolean z2 = false;
        boolean z3 = com.bytedance.sdk.component.tl.xt.cw.j.g(xtVar, this.xt) || i == 3;
        boolean zJ = com.bytedance.sdk.component.tl.xt.cw.j.j(i);
        com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "serbusy:" + zR + " isCsjBusy:" + z3 + " flush:" + zJ, this.xt);
        if (zR && !zJ && z3) {
            if (i == 3) {
                com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "start do flush", this.xt);
                j(72, z);
                return;
            } else {
                if (i != 74 && i != 1) {
                    com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "server busy", this.xt);
                    return;
                }
                boolean zHasMessages = this.qv.hasMessages(3);
                com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "server busy return : hasBusyMsg:".concat(String.valueOf(zHasMessages)), this.xt);
                if (zHasMessages) {
                    return;
                }
                this.up.j(3, 15000L, this.qv);
                return;
            }
        }
        if (!z) {
            com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "AdThread NET IS NOT AVAILABLE!!!", this.xt);
            return;
        }
        boolean zJ2 = j(i, "needUpload check", xtVar);
        if (zJ2) {
            List<com.bytedance.sdk.component.tl.j.xt> listJ = this.j.j(i, xtVar, zR, this.mi + HXBridgeUtil.UNDERLINE_STR + this.kt);
            if (listJ != null && listJ.size() != 0) {
                com.bytedance.sdk.component.tl.xt.cw.cw.xt("_ms", "prepare get size =" + listJ.size(), this.xt);
                j(listJ, i);
            } else {
                com.bytedance.sdk.component.tl.xt.cw.cw.xt("_ms", "prepare get no event need upload", this.xt);
                j("prepare_upload");
                com.bytedance.sdk.component.tl.xt.cw.cw.j("_ms", "prepare upload end needUpload:".concat(String.valueOf(z2)), this.xt);
            }
        } else {
            com.bytedance.sdk.component.tl.xt.cw.cw.xt("_ms", "prepare upload no need", this.xt);
            this.tj.clear();
            j("prepare_upload");
        }
        z2 = zJ2;
        com.bytedance.sdk.component.tl.xt.cw.cw.j("_ms", "prepare upload end needUpload:".concat(String.valueOf(z2)), this.xt);
    }

    public void j(com.bytedance.sdk.component.tl.j.xt xtVar, boolean z) {
        if (xtVar == null) {
            return;
        }
        if (z) {
            if (this.qv != null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(xtVar);
                j(arrayList, true, "ignore_result_dispatch", -1);
                return;
            }
            com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "other thread handler is null，ignore is true", this.xt);
            return;
        }
        if (this.ws) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = xtVar;
            messageObtain.what = 74;
            this.qv.sendMessage(messageObtain);
            return;
        }
        this.jy.add(xtVar);
    }

    public void j(int i, String str) {
        try {
            if (!this.xt.r().j(this.xt.getContext())) {
                com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "AdThread NET IS NOT AVAILABLE", this.xt);
                return;
            }
            boolean zJ = j(i, str + " check", (com.bytedance.sdk.component.tl.j.xt) null);
            com.bytedance.sdk.component.tl.xt.cw.cw.xt("_flush", "notify runOnce check: ".concat(String.valueOf(zJ)), this.xt);
            if (zJ) {
                Message messageObtain = Message.obtain();
                messageObtain.what = i;
                this.qv.sendMessage(messageObtain);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.tl.xt.cw.cw.cw(th.getMessage(), this.xt);
        }
    }

    private void j(com.bytedance.sdk.component.tl.j.xt xtVar, int i, boolean z) {
        try {
            j(xtVar);
            xt(xtVar, i, z);
        } catch (Throwable th) {
            com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "run exception:" + th.getMessage(), this.xt);
            com.bytedance.sdk.component.tl.xt.cw.xt.j(com.bytedance.sdk.component.tl.xt.xt.xt.j.cw(), 1, this.xt);
        }
    }

    private void j(com.bytedance.sdk.component.tl.j.xt xtVar) {
        this.tl.set(0);
        com.bytedance.sdk.component.tl.xt.cw.xt.j(com.bytedance.sdk.component.tl.xt.xt.xt.j.qv(), 1, this.xt);
        this.j.j(xtVar);
        com.bytedance.sdk.component.tl.xt.cw.j.j(xtVar, this.xt, "_ad");
        com.bytedance.sdk.component.tl.xt.cw.j.tl(xtVar, this.xt);
    }

    private void xt(List<com.bytedance.sdk.component.tl.j.xt> list, String str, int i) {
        this.vl.addAll(list);
        com.bytedance.sdk.component.tl.j.r rVarR = this.xt.r();
        if (rVarR != null && rVarR.vl() != null) {
            az = rVarR.vl().r();
        }
        if (this.vl.size() >= az) {
            if (this.qv.hasMessages(5)) {
                this.qv.removeMessages(5);
            }
            ArrayList arrayList = new ArrayList(this.vl);
            this.vl.clear();
            j(arrayList, false, "max_size_dispatch", i);
            return;
        }
        j(str);
    }

    private void j(String str) {
        if (this.vl.size() != 0) {
            com.bytedance.sdk.component.tl.j.r rVarR = this.xt.r();
            if (this.qv.hasMessages(5)) {
                this.qv.removeMessages(5);
            }
            long jCw = av;
            if (rVarR != null && rVarR.vl() != null) {
                jCw = rVarR.vl().cw();
            }
            this.qv.sendEmptyMessageDelayed(5, jCw);
            this.vl.size();
            return;
        }
        com.bytedance.sdk.component.tl.xt.cw.cw.j("_ms", "do nothing", this.xt);
    }

    private void j(List<com.bytedance.sdk.component.tl.j.xt> list, String str, int i) {
        j(list, false, str, i);
    }

    private void j(List<com.bytedance.sdk.component.tl.j.xt> list, int i) {
        com.bytedance.sdk.component.tl.xt.cw.j.j(list, this.xt);
        com.bytedance.sdk.component.tl.j.xt xtVar = list.get(0);
        if (xtVar == null) {
            com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "adLogEvent is null", this.xt);
            return;
        }
        if (list.size() <= 1 && !com.bytedance.sdk.component.tl.xt.cw.j.xt(this.xt) && !com.bytedance.sdk.component.tl.xt.cw.j.r(this.xt)) {
            if (xtVar.up() == 1) {
                j(list, "highPriority", i);
                return;
            }
            if (xtVar.r() == 0 && xtVar.up() == 2) {
                if (xtVar.xt() == 3) {
                    j(list, "version_v3_single_directly", i);
                    return;
                } else {
                    xt(list, "singleOptimize", i);
                    return;
                }
            }
            if (xtVar.r() == 1) {
                j(list, "stats_directly", i);
                return;
            }
            if (xtVar.r() == 3) {
                j(list, "adType_v3_directly", i);
                return;
            } else if (xtVar.r() == 2) {
                j(list, "other_directly", i);
                return;
            } else {
                com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "adLogEvent adType error", this.xt);
                return;
            }
        }
        if (xtVar.r() == 0 && xtVar.up() == 2 && i == 74) {
            if (xtVar.xt() == 3) {
                j(list, "version_v3_batch", i);
                return;
            } else {
                xt(list, "batchOptimize", i);
                return;
            }
        }
        j(list, "batchRead", i);
    }

    private void j(List<com.bytedance.sdk.component.tl.j.xt> list, boolean z, String str, int i) {
        this.up.j(list, z, str, i, this.r, this.f);
        if (z) {
            return;
        }
        j(i);
    }

    private void j(int i) {
        long jNanoTime;
        j("after_upload");
        com.bytedance.sdk.component.tl.xt.cw.j.xt(i);
        if (i == 72) {
            synchronized (this.r) {
                try {
                    try {
                        long jNanoTime2 = System.nanoTime();
                        this.r.wait(PushUIConfig.dismissTime);
                        jNanoTime = System.nanoTime() - jNanoTime2;
                    } catch (InterruptedException e) {
                        com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "wait exception:" + e.getMessage(), this.xt);
                    }
                    if (jNanoTime < 5000000000L && 5000000000L - jNanoTime >= 50000000) {
                        if (r()) {
                            com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "return wait serverBusy", this.xt);
                            return;
                        }
                        if (this.cw.r()) {
                            com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "return wait otherError", this.xt);
                            return;
                        }
                        com.bytedance.sdk.component.tl.xt.cw.xt.j(com.bytedance.sdk.component.tl.xt.xt.xt.j.xt(), 1, this.xt);
                        int i2 = this.ae + 1;
                        this.ae = i2;
                        if (i2 < 50) {
                            com.bytedance.sdk.component.tl.xt.cw.cw.xt("_flush", "afterUpload send flush again:" + this.ae, this.xt);
                            j(72, "continue");
                        } else {
                            this.ae = 0;
                            if (this.qv.hasMessages(72)) {
                                this.qv.removeMessages(72);
                            }
                            com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "afterUpload send flush end:" + this.ae, this.xt);
                        }
                        return;
                    }
                    com.bytedance.sdk.component.tl.xt.cw.cw.cw("_error", "return wait timeout", this.xt);
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.ae = 0;
        if (this.qv.hasMessages(72)) {
            this.qv.removeMessages(72);
        }
    }
}
