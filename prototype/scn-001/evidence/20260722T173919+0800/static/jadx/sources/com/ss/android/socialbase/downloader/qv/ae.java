package com.ss.android.socialbase.downloader.qv;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class ae {
    private final cw ae;
    private final boolean av;
    private final long az;
    private final com.ss.android.socialbase.downloader.ae.cw cw;
    private long i;
    private final boolean jy;
    private final com.ss.android.socialbase.downloader.ws.m m;
    private com.ss.android.socialbase.downloader.up.j tl;
    private final com.ss.android.socialbase.downloader.jy.j up;
    private final long ws;
    private final List<vl> j = new LinkedList();
    private final List<vl> xt = new ArrayList();
    private volatile boolean g = false;
    private volatile boolean oq = false;
    private volatile boolean qv = false;
    private volatile long w = 0;
    private volatile long mi = 0;
    private final com.ss.android.socialbase.downloader.downloader.vl r = com.ss.android.socialbase.downloader.downloader.cw.x();
    private final com.ss.android.socialbase.downloader.j.j vl = com.ss.android.socialbase.downloader.j.j.j();

    ae(com.ss.android.socialbase.downloader.ae.cw cwVar, com.ss.android.socialbase.downloader.ws.m mVar, cw cwVar2) {
        this.cw = cwVar;
        this.m = mVar;
        this.ae = cwVar2;
        com.ss.android.socialbase.downloader.jy.j jVarJ = com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae());
        this.up = jVarJ;
        boolean z = jVarJ.j("sync_strategy", 0) == 1;
        this.jy = z;
        if (z) {
            long j = jVarJ.j("sync_interval_ms_fg", 5000);
            long j2 = jVarJ.j("sync_interval_ms_bg", 1000);
            this.ws = Math.max(j, 500L);
            this.az = Math.max(j2, 500L);
        } else {
            this.ws = 0L;
            this.az = 0L;
        }
        this.av = jVarJ.xt("monitor_rw") == 1;
    }

    private void cw() throws IOException {
        boolean z;
        boolean z2 = this.av;
        long jNanoTime = z2 ? System.nanoTime() : 0L;
        com.ss.android.socialbase.downloader.ae.cw cwVar = this.cw;
        com.ss.android.socialbase.downloader.downloader.vl vlVar = this.r;
        List<vl> list = this.j;
        List<vl> list2 = this.xt;
        Map<Long, g> mapVl = vlVar.vl(cwVar.ae());
        if (mapVl == null) {
            mapVl = new HashMap<>(4);
        }
        synchronized (this) {
            j(list);
            try {
                xt(list);
                z = true;
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.j(th);
                z = false;
            }
            j(list, mapVl);
            if (list2.size() > 0) {
                cw(list2);
                list.removeAll(list2);
                list2.clear();
            }
        }
        if (z) {
            cwVar.ae(true);
            vlVar.j(cwVar.ae(), mapVl);
            vlVar.j(cwVar);
            this.w = cwVar.uq();
        }
        if (z2) {
            this.i += System.nanoTime() - jNanoTime;
        }
    }

    private boolean j(long j, long j2) {
        return j > 65536 && j2 > 500;
    }

    private void xt(List<vl> list) throws IOException {
        Iterator<vl> it = list.iterator();
        while (it.hasNext()) {
            it.next().cw();
        }
    }

    void j(vl vlVar) {
        synchronized (this) {
            this.j.add(vlVar);
        }
    }

    public void xt() {
        this.oq = true;
        this.g = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00b8, code lost:
    
        if (r13 <= 0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00bb, code lost:
    
        r3.xt(r13);
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01ec A[Catch: all -> 0x03ad, TryCatch #8 {all -> 0x03ad, blocks: (B:158:0x01e8, B:160:0x01ec, B:163:0x01f2, B:165:0x01f8, B:166:0x01fb, B:167:0x020a, B:204:0x0287, B:205:0x0289, B:244:0x0309, B:246:0x0313, B:248:0x0317, B:285:0x0392, B:287:0x0398, B:288:0x039b, B:289:0x03ac), top: B:343:0x0027, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f8 A[Catch: all -> 0x03ad, TryCatch #8 {all -> 0x03ad, blocks: (B:158:0x01e8, B:160:0x01ec, B:163:0x01f2, B:165:0x01f8, B:166:0x01fb, B:167:0x020a, B:204:0x0287, B:205:0x0289, B:244:0x0309, B:246:0x0313, B:248:0x0317, B:285:0x0392, B:287:0x0398, B:288:0x039b, B:289:0x03ac), top: B:343:0x0027, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0313 A[Catch: all -> 0x03ad, TryCatch #8 {all -> 0x03ad, blocks: (B:158:0x01e8, B:160:0x01ec, B:163:0x01f2, B:165:0x01f8, B:166:0x01fb, B:167:0x020a, B:204:0x0287, B:205:0x0289, B:244:0x0309, B:246:0x0313, B:248:0x0317, B:285:0x0392, B:287:0x0398, B:288:0x039b, B:289:0x03ac), top: B:343:0x0027, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0398 A[Catch: all -> 0x03ad, TryCatch #8 {all -> 0x03ad, blocks: (B:158:0x01e8, B:160:0x01ec, B:163:0x01f2, B:165:0x01f8, B:166:0x01fb, B:167:0x020a, B:204:0x0287, B:205:0x0289, B:244:0x0309, B:246:0x0313, B:248:0x0317, B:285:0x0392, B:287:0x0398, B:288:0x039b, B:289:0x03ac), top: B:343:0x0027, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x00dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x03e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:360:0x03cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:364:0x02ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0233 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:368:0x033f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0296 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x021b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void j(com.ss.android.socialbase.downloader.qv.r r31) throws com.ss.android.socialbase.downloader.up.j {
        /*
            Method dump skipped, instruction units count: 1082
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.qv.ae.j(com.ss.android.socialbase.downloader.qv.r):void");
    }

    private void cw(List<vl> list) {
        Iterator<vl> it = list.iterator();
        while (it.hasNext()) {
            it.next().r();
        }
    }

    private void j(long j, boolean z) throws IOException {
        long j2 = j - this.mi;
        if (this.jy) {
            if (j2 <= (this.vl.xt() ? this.ws : this.az)) {
                return;
            }
        } else {
            long jUq = this.cw.uq() - this.w;
            if (!z && !j(jUq, j2)) {
                return;
            }
        }
        cw();
        this.mi = j;
    }

    private void j(up upVar) {
        synchronized (this) {
            this.xt.add((vl) upVar);
        }
    }

    private void j(List<vl> list) throws IOException {
        Iterator<vl> it = list.iterator();
        while (it.hasNext()) {
            it.next().xt();
        }
    }

    private void j(List<vl> list, Map<Long, g> map) {
        Iterator<vl> it = list.iterator();
        while (it.hasNext()) {
            g gVarUp = it.next().up();
            g gVar = map.get(Long.valueOf(gVarUp.cw()));
            if (gVar == null) {
                map.put(Long.valueOf(gVarUp.cw()), new g(gVarUp));
            } else {
                gVar.j(gVarUp.r());
                gVar.cw(gVarUp.m());
            }
        }
    }

    public void j() {
        this.qv = true;
        this.g = true;
    }
}
