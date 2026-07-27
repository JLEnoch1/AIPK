package com.ss.android.socialbase.downloader.qv;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.location.LocationRequestCompat;
import com.ss.android.socialbase.downloader.g.cw;
import com.ss.android.socialbase.downloader.ws.up;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class qv implements cw.j, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17861a;
    private int av;
    private long ch;
    private final xt cw;
    private com.ss.android.socialbase.downloader.up.j i;
    private final com.ss.android.socialbase.downloader.ae.cw j;
    private long jy;
    private final com.ss.android.socialbase.downloader.az.up kt;
    private final boolean l;
    private com.ss.android.socialbase.downloader.ae.m oq;
    private com.ss.android.socialbase.downloader.ae.m qv;
    private final com.ss.android.socialbase.downloader.ws.m r;
    private float s;
    private final com.ss.android.socialbase.downloader.ws.up tj;
    private final ae up;
    private long v;
    private volatile boolean w;
    private long x;
    private final ws xt;
    private volatile boolean m = false;
    private volatile boolean ae = false;
    private final List<jy> tl = new ArrayList();
    private final List<i> g = new ArrayList();
    private volatile boolean vl = true;
    private final LinkedList<g> ws = new LinkedList<>();
    private final List<g> az = new ArrayList();
    private final Object mi = new Object();
    private volatile boolean f = false;
    private final up.xt p = new up.xt() { // from class: com.ss.android.socialbase.downloader.qv.qv.1
        private int xt;

        @Override // com.ss.android.socialbase.downloader.ws.up.xt
        public long j() {
            if (qv.this.m || qv.this.ae) {
                return -1L;
            }
            synchronized (qv.this) {
                if (qv.this.oq == null && qv.this.qv == null) {
                    long j = qv.this.v;
                    if (j <= 0) {
                        return -1L;
                    }
                    this.xt++;
                    jy jyVarJ = qv.this.j(false, System.currentTimeMillis(), j);
                    if (jyVarJ == null) {
                        return j;
                    }
                    com.bytedance.sdk.component.utils.vl.j("SegmentDispatcher", "connectWatcher: switchUrl and reconnect");
                    qv.this.cw(jyVarJ);
                    jyVarJ.m();
                    return ((long) ((this.xt / qv.this.g.size()) + 1)) * j;
                }
                return -1L;
            }
        }
    };
    private final up.xt h = new up.xt() { // from class: com.ss.android.socialbase.downloader.qv.qv.2
        @Override // com.ss.android.socialbase.downloader.ws.up.xt
        public long j() {
            return qv.this.w();
        }
    };

    public qv(@NonNull com.ss.android.socialbase.downloader.ae.cw cwVar, @NonNull ws wsVar, com.ss.android.socialbase.downloader.ws.m mVar) {
        this.j = cwVar;
        this.xt = wsVar;
        xt xtVar = new xt(wsVar.r(), wsVar.up());
        this.cw = xtVar;
        this.r = mVar;
        this.up = new ae(cwVar, mVar, xtVar);
        this.tj = new com.ss.android.socialbase.downloader.ws.up();
        this.kt = new com.ss.android.socialbase.downloader.az.up();
        this.l = com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae()).xt("debug") == 1;
    }

    private g av() {
        int i = 0;
        while (true) {
            g gVarI = i();
            if (gVarI == null) {
                return null;
            }
            jy jyVar = gVarI.j;
            if (jyVar == null) {
                return gVarI;
            }
            if (gVarI.oq() >= 2) {
                return null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            xt(jCurrentTimeMillis);
            if (jCurrentTimeMillis - jyVar.m > 2000 && j(jyVar, jCurrentTimeMillis - 2000, jCurrentTimeMillis, 500L, 1.0d)) {
                if (this.l) {
                    com.bytedance.sdk.component.utils.vl.j("SegmentDispatcher", "obtainSegmentWhenNoNewSegment: isDownloadSpeedPoor segment = " + gVarI + ", owner.threadIndex = " + jyVar.cw);
                }
                return gVarI;
            }
            int i2 = i + 1;
            if (i > 2) {
                if (this.l) {
                    com.bytedance.sdk.component.utils.vl.j("SegmentDispatcher", "obtainSegmentWhenNoNewSegment: waitCount > 2, return segment = ".concat(String.valueOf(gVarI)));
                }
                return gVarI;
            }
            try {
                synchronized (this) {
                    wait(500L);
                }
                i = i2;
            } catch (InterruptedException unused) {
                return null;
            }
        }
    }

    private long az() {
        Iterator<jy> it = this.tl.iterator();
        long jXt = 0;
        while (it.hasNext()) {
            jXt += it.next().xt();
        }
        return jXt;
    }

    private void g() {
        List<String> listJa;
        int iVl = this.xt.vl();
        if (iVl <= 0) {
            this.vl = false;
            up();
            return;
        }
        com.ss.android.socialbase.downloader.g.cw cwVarJ = com.ss.android.socialbase.downloader.g.cw.j();
        cwVarJ.j(this.j.oq(), this, 2000L);
        if (iVl <= 2 || (listJa = this.j.ja()) == null) {
            return;
        }
        for (String str : listJa) {
            if (!TextUtils.isEmpty(str)) {
                cwVarJ.j(str, this, 2000L);
            }
        }
    }

    private g i() {
        int iOq;
        g gVar = null;
        int i = Integer.MAX_VALUE;
        for (g gVar2 : this.az) {
            if (j(gVar2) > 0 && (iOq = gVar2.oq()) < i) {
                gVar = gVar2;
                i = iOq;
            }
        }
        return gVar;
    }

    private void jy() {
        int size;
        if (this.jy > 0 && (size = this.az.size()) > 1) {
            ArrayList<g> arrayList = null;
            int i = 0;
            for (int i2 = 1; i2 < size; i2++) {
                g gVar = this.az.get(i);
                g gVar2 = this.az.get(i2);
                if (gVar.up() > gVar2.cw() && gVar2.j() <= 0 && gVar2.j == null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    arrayList.add(gVar2);
                    if (this.l) {
                        com.bytedance.sdk.component.utils.vl.xt("SegmentDispatcher", "clearCovered, covered = " + gVar2 + ", prev = " + gVar);
                    }
                } else if (gVar2.up() > gVar.up()) {
                    i++;
                }
            }
            if (arrayList != null) {
                for (g gVar3 : arrayList) {
                    this.az.remove(gVar3);
                    for (jy jyVar : this.tl) {
                        if (jyVar.j == gVar3) {
                            if (this.l) {
                                com.bytedance.sdk.component.utils.vl.xt("SegmentDispatcher", "clearCoveredSegmentLocked: reconnect, segment = " + gVar3 + ", threadIndex = " + jyVar.cw);
                            }
                            jyVar.j(true);
                        }
                    }
                }
            }
        }
    }

    private i oq() {
        i iVar;
        synchronized (this) {
            int size = this.av % this.g.size();
            if (this.xt.xt()) {
                this.av++;
            }
            iVar = this.g.get(size);
        }
        return iVar;
    }

    private void qv() {
        com.ss.android.socialbase.downloader.m.j.cw("SegmentDispatcher", "onComplete");
        this.cw.cw();
        synchronized (this.mi) {
            this.mi.notify();
        }
    }

    private void tl() {
        if (this.x > 0) {
            this.ch = System.currentTimeMillis();
            this.tj.j(this.h, 0L);
        }
    }

    private boolean vl() {
        Iterator<jy> it = this.tl.iterator();
        while (it.hasNext()) {
            if (!it.next().ae()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long w() {
        if (this.m || this.ae) {
            return -1L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this) {
            xt(jCurrentTimeMillis);
            long jQv = this.xt.qv();
            if (jQv > 0) {
                long j = this.ch;
                if (j > 0 && jCurrentTimeMillis - j > jQv && j(jCurrentTimeMillis, jQv)) {
                    this.ch = jCurrentTimeMillis;
                    this.f17861a++;
                }
            }
        }
        return 2000L;
    }

    private boolean ws() {
        long j = this.jy;
        if (j <= 0) {
            this.w = false;
            return false;
        }
        synchronized (this) {
            long j2 = az.j(this.az);
            com.ss.android.socialbase.downloader.m.j.cw("SegmentDispatcher", "isAllContentDownloaded: firstOffset = ".concat(String.valueOf(j2)));
            if (j2 >= j) {
                this.w = true;
                return true;
            }
            this.w = false;
            return false;
        }
    }

    private void ae() {
        ws wsVar = this.xt;
        this.v = wsVar.oq();
        this.x = wsVar.qv();
        this.s = wsVar.az();
        int i = this.f17861a;
        if (i > 0) {
            this.tj.j(this.p, i);
        }
    }

    private void cw() throws com.ss.android.socialbase.downloader.up.j, InterruptedException {
        com.ss.android.socialbase.downloader.up.j jVar;
        synchronized (this.mi) {
            if (this.oq == null && this.qv == null) {
                this.mi.wait();
            }
        }
        if (this.oq == null && this.qv == null && (jVar = this.i) != null) {
            throw jVar;
        }
    }

    private void m() {
        this.g.add(new i(this.j.oq(), true));
        List<String> listJa = this.j.ja();
        if (listJa != null) {
            for (String str : listJa) {
                if (!TextUtils.isEmpty(str)) {
                    this.g.add(new i(str, false));
                }
            }
        }
        this.xt.j(this.g.size());
    }

    private void r() throws com.ss.android.socialbase.downloader.up.j {
        try {
            this.up.j((r) this.cw);
        } catch (av unused) {
        } catch (com.ss.android.socialbase.downloader.up.j e) {
            com.ss.android.socialbase.downloader.m.j.up("SegmentDispatcher", "dispatchSegments: loopAndWrite e = ".concat(String.valueOf(e)));
            j(e);
            throw e;
        }
        if (this.ae || this.m) {
            return;
        }
        try {
            synchronized (this) {
                while (!this.ws.isEmpty()) {
                    g gVarPoll = this.ws.poll();
                    if (gVarPoll != null) {
                        j(this.az, gVarPoll, true);
                    }
                }
                cw(this.az);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
        if (!this.f || this.i == null) {
            if (this.j.uq() != this.j.ka()) {
                com.ss.android.socialbase.downloader.tl.j.j(this.j, this.az);
            }
            com.ss.android.socialbase.downloader.m.j.cw("SegmentDispatcher", "dispatchSegments::download finished");
        } else {
            com.ss.android.socialbase.downloader.m.j.up("SegmentDispatcher", "dispatchSegments: loopAndWrite  failedException = " + this.i);
            throw this.i;
        }
    }

    private void up() {
        int iJ;
        if (this.jy <= 0 || this.vl) {
            iJ = 1;
        } else {
            iJ = this.xt.j();
            int iTl = (int) (this.jy / this.xt.tl());
            if (iJ > iTl) {
                iJ = iTl;
            }
        }
        com.ss.android.socialbase.downloader.m.j.cw("SegmentDispatcher", "dispatchReadThread: totalLength = " + this.jy + ", threadCount = " + iJ);
        int i = iJ > 0 ? iJ : 1;
        synchronized (this) {
            while (this.tl.size() < i) {
                if (!this.ae && !this.m) {
                    j(oq());
                    if (this.xt.m()) {
                        break;
                    }
                }
                return;
            }
        }
    }

    private void xt(List<g> list) {
        long jKa = this.j.ka();
        this.jy = jKa;
        if (jKa <= 0) {
            this.jy = this.j.wq();
            com.ss.android.socialbase.downloader.m.j.cw("SegmentDispatcher", "initSegments: getExpectFileLength = " + this.jy);
        }
        synchronized (this) {
            this.ws.clear();
            if (list == null || list.isEmpty()) {
                j((List<g>) this.ws, new g(0L, -1L), false);
            } else {
                Iterator<g> it = list.iterator();
                while (it.hasNext()) {
                    j((List<g>) this.ws, new g(it.next()), false);
                }
                r(this.ws);
                cw(this.ws);
            }
            com.ss.android.socialbase.downloader.m.j.cw("SegmentDispatcher", "initSegments: totalLength = " + this.jy);
        }
    }

    public boolean j(List<g> list) throws com.ss.android.socialbase.downloader.up.j, InterruptedException {
        try {
            m();
            xt(list);
            up();
            ae();
            g();
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                cw();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                this.j.xt(jCurrentTimeMillis2);
                this.j.j(jCurrentTimeMillis2);
                if (!this.ae && !this.m) {
                    this.r.j(this.jy);
                    tl();
                    r();
                    return true;
                }
                if (!this.ae && !this.m) {
                    com.ss.android.socialbase.downloader.m.j.cw("SegmentDispatcher", "finally pause");
                    xt();
                }
                this.tj.xt();
                return true;
            } catch (Throwable th) {
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                this.j.xt(jCurrentTimeMillis3);
                this.j.j(jCurrentTimeMillis3);
                throw th;
            }
        } finally {
            if (!this.ae && !this.m) {
                com.ss.android.socialbase.downloader.m.j.cw("SegmentDispatcher", "finally pause");
                xt();
            }
            this.tj.xt();
        }
    }

    private void cw(List<g> list) {
        long jXt = az.xt(list);
        com.ss.android.socialbase.downloader.m.j.cw("SegmentDispatcher", "checkDownloadBytes: getCurBytes = " + this.j.uq() + ", totalBytes = " + this.j.ka() + ", downloadedBytes = " + jXt);
        if (jXt > this.j.ka() && this.j.ka() > 0) {
            jXt = this.j.ka();
        }
        if (this.j.uq() == this.j.ka() || this.j.uq() == jXt) {
            return;
        }
        this.j.up(jXt);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0097, code lost:
    
        if ((r10.up() - r25.up()) < (r13 / 2)) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void up(com.ss.android.socialbase.downloader.qv.jy r24, com.ss.android.socialbase.downloader.qv.g r25) throws com.ss.android.socialbase.downloader.qv.oq {
        /*
            Method dump skipped, instruction units count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.qv.qv.up(com.ss.android.socialbase.downloader.qv.jy, com.ss.android.socialbase.downloader.qv.g):void");
    }

    private void xt(String str, List<i> list) {
        int iJ;
        if (this.l) {
            Iterator<i> it = list.iterator();
            while (it.hasNext()) {
                com.bytedance.sdk.component.utils.vl.j("SegmentDispatcher", "addIpListLocked: urlRecord = ".concat(String.valueOf(it.next())));
            }
        }
        int iVl = this.xt.vl();
        if ((iVl == 1 || iVl == 3) && (iJ = j(str)) >= 0 && iJ < this.g.size()) {
            this.g.addAll(iJ + 1, list);
        } else {
            this.g.addAll(list);
        }
    }

    private List<i> cw(String str, List<InetAddress> list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i = 0;
            for (InetAddress inetAddress : list) {
                if (inetAddress != null) {
                    String hostAddress = inetAddress.getHostAddress();
                    if (!TextUtils.isEmpty(hostAddress)) {
                        if (this.l) {
                            com.bytedance.sdk.component.utils.vl.j("SegmentDispatcher", "onDnsResolved: ip = ".concat(String.valueOf(hostAddress)));
                        }
                        i iVar = new i(str, hostAddress);
                        LinkedList linkedList = (LinkedList) linkedHashMap.get(iVar.cw);
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            linkedHashMap.put(iVar.cw, linkedList);
                        }
                        linkedList.add(iVar);
                        i++;
                    }
                }
            }
            if (i > 0) {
                ArrayList arrayList = new ArrayList();
                do {
                    Iterator it = linkedHashMap.entrySet().iterator();
                    z = false;
                    while (it.hasNext()) {
                        LinkedList linkedList2 = (LinkedList) ((Map.Entry) it.next()).getValue();
                        if (linkedList2 != null && !linkedList2.isEmpty()) {
                            arrayList.add((i) linkedList2.pollFirst());
                            i--;
                            z = true;
                        }
                    }
                    if (i <= 0) {
                        break;
                    }
                } while (z);
                return arrayList;
            }
        }
        return null;
    }

    private void r(List<g> list) {
        g gVar = list.get(0);
        long jCw = gVar.cw();
        if (jCw > 0) {
            g gVar2 = new g(0L, jCw - 1);
            com.bytedance.sdk.component.utils.vl.xt("SegmentDispatcher", "fixSegmentsLocked: first = " + gVar + ", add new first = " + gVar2);
            j(list, gVar2, true);
        }
        Iterator<g> it = list.iterator();
        if (it.hasNext()) {
            g next = it.next();
            while (it.hasNext()) {
                g next2 = it.next();
                if (next.m() < next2.cw() - 1) {
                    com.ss.android.socialbase.downloader.m.j.r("SegmentDispatcher", "fixSegment: segment = " + next + ", new end = " + (next2.cw() - 1));
                    next.cw(next2.cw() - 1);
                }
                next = next2;
            }
        }
        g gVar3 = list.get(list.size() - 1);
        long jKa = this.j.ka();
        if (jKa <= 0 || (gVar3.m() != -1 && gVar3.m() < jKa - 1)) {
            com.ss.android.socialbase.downloader.m.j.r("SegmentDispatcher", "fixSegment: last segment = " + gVar3 + ", new end=-1");
            gVar3.cw(-1L);
        }
    }

    private g xt(jy jyVar, i iVar) {
        while (!this.ws.isEmpty()) {
            g gVarPoll = this.ws.poll();
            if (gVarPoll != null) {
                j(this.az, gVarPoll, true);
                if (j(gVarPoll) > 0 || this.jy <= 0) {
                    return gVarPoll;
                }
            }
        }
        jy();
        g gVarCw = cw(jyVar, iVar);
        if (gVarCw != null && j(gVarCw) > 0) {
            j(this.az, gVarCw, true);
            return gVarCw;
        }
        g gVarAv = av();
        if (gVarAv != null) {
            return gVarAv;
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.qv.m
    public void xt(jy jyVar, g gVar) throws com.ss.android.socialbase.downloader.up.j {
        synchronized (this) {
            up(jyVar, gVar);
        }
    }

    @Override // com.ss.android.socialbase.downloader.g.cw.j
    public void j(String str, List<InetAddress> list) {
        List<i> listCw;
        if (this.ae || this.m) {
            return;
        }
        try {
            listCw = cw(str, list);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
            listCw = null;
        }
        synchronized (this) {
            if (listCw != null) {
                xt(str, listCw);
                this.vl = false;
                this.xt.j(this.g.size());
                com.bytedance.sdk.component.utils.vl.j("SegmentDispatcher", "onDnsResolved: dispatchReadThread");
                up();
            } else {
                this.vl = false;
                this.xt.j(this.g.size());
                com.bytedance.sdk.component.utils.vl.j("SegmentDispatcher", "onDnsResolved: dispatchReadThread");
                up();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.qv.m
    public void xt(jy jyVar) {
        com.ss.android.socialbase.downloader.m.j.cw("SegmentDispatcher", "onReaderExit: threadIndex = " + jyVar.cw);
        synchronized (this) {
            jyVar.cw(true);
            this.tl.remove(jyVar);
            jy();
            if (!this.tl.isEmpty()) {
                if (ws()) {
                    com.bytedance.sdk.component.utils.vl.j("SegmentDispatcher", "onReaderExit: allContentDownloaded");
                    Iterator<jy> it = this.tl.iterator();
                    while (it.hasNext()) {
                        it.next().up();
                    }
                    qv();
                }
            } else {
                qv();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.qv.m
    public void cw(jy jyVar, g gVar) {
        synchronized (this) {
            if (gVar.j == jyVar) {
                com.ss.android.socialbase.downloader.m.j.cw("SegmentDispatcher", "unApplySegment ".concat(String.valueOf(gVar)));
                gVar.r(jyVar.r());
                gVar.j = null;
                jyVar.j();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.qv.m
    public up r(jy jyVar, g gVar) throws com.ss.android.socialbase.downloader.up.j {
        up upVarJ;
        synchronized (this) {
            vl vlVar = new vl(this.j, this.cw, gVar);
            this.up.j(vlVar);
            upVarJ = vlVar.j();
        }
        return upVarJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean cw(jy jyVar) {
        synchronized (this) {
            i iVarR = r(jyVar);
            if (iVarR == null) {
                return false;
            }
            return jyVar.j(iVarR);
        }
    }

    private int j(String str) {
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            if (TextUtils.equals(this.g.get(i).j, str)) {
                return i;
            }
        }
        return -1;
    }

    private i r(jy jyVar) {
        i next;
        Iterator<i> it = this.g.iterator();
        i iVar = null;
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next != jyVar.xt && !next.r()) {
                if (iVar == null) {
                    iVar = next;
                }
                if (next.j() <= 0) {
                    break;
                }
            }
        }
        if (this.xt.xt()) {
            if (next != null) {
                return next;
            }
            if (this.xt.cw()) {
                return null;
            }
        }
        return iVar;
    }

    private void j(List<g> list, g gVar, boolean z) {
        long jCw = gVar.cw();
        int size = list.size();
        int i = 0;
        while (i < size && jCw >= list.get(i).cw()) {
            i++;
        }
        list.add(i, gVar);
        if (z) {
            gVar.j(size);
        }
    }

    private void xt(jy jyVar, g gVar, i iVar, com.ss.android.socialbase.downloader.ae.m mVar) throws com.ss.android.socialbase.downloader.up.j, com.ss.android.socialbase.downloader.up.oq {
        jy jyVar2 = gVar.j;
        if (jyVar2 != null && jyVar2 != jyVar) {
            throw new oq(1, "segment already has an owner");
        }
        if (jyVar.tl() == gVar.up()) {
            if (!mVar.xt()) {
                if (gVar.up() <= 0) {
                    com.ss.android.socialbase.downloader.m.j.up("SegmentDispatcher", "parseHttpResponse: segment.getCurrentOffsetRead = " + gVar.up());
                    if (!mVar.j()) {
                        throw new com.ss.android.socialbase.downloader.up.cw(1004, mVar.cw, "2: response code error : " + mVar.cw + " segment=" + gVar);
                    }
                } else {
                    throw new com.ss.android.socialbase.downloader.up.cw(1004, mVar.cw, "1: response code error : " + mVar.cw + " segment=" + gVar);
                }
            }
            if (iVar.r) {
                if (this.oq == null) {
                    this.oq = mVar;
                    synchronized (this.mi) {
                        this.mi.notify();
                    }
                    com.ss.android.socialbase.downloader.ws.m mVar2 = this.r;
                    if (mVar2 != null) {
                        mVar2.j(iVar.j, mVar.xt, gVar.up());
                    }
                    long jOq = mVar.oq();
                    if (jOq > 0) {
                        for (g gVar2 : this.az) {
                            if (gVar2.m() <= 0 || gVar2.m() > jOq - 1) {
                                gVar2.cw(jOq - 1);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            j(mVar);
            if (this.qv == null) {
                this.qv = mVar;
                if (this.j.ka() <= 0) {
                    long jOq2 = mVar.oq();
                    com.ss.android.socialbase.downloader.m.j.cw("SegmentDispatcher", "checkSegmentHttpResponse:len=" + jOq2 + ",url=" + iVar.j);
                    this.j.ae(jOq2);
                }
                synchronized (this.mi) {
                    this.mi.notify();
                }
                return;
            }
            return;
        }
        throw new oq(5, "applySegment");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ss.android.socialbase.downloader.qv.g cw(com.ss.android.socialbase.downloader.qv.jy r28, com.ss.android.socialbase.downloader.qv.i r29) {
        /*
            Method dump skipped, instruction units count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.qv.qv.cw(com.ss.android.socialbase.downloader.qv.jy, com.ss.android.socialbase.downloader.qv.i):com.ss.android.socialbase.downloader.qv.g");
    }

    private float r(jy jyVar, i iVar) {
        long jXt = jyVar.xt();
        int size = this.tl.size();
        if (size <= 1) {
            size = this.xt.j();
        }
        float f = 1.0f;
        if (jXt <= 0) {
            float fJy = this.xt.jy();
            if (fJy <= 0.0f || fJy >= 1.0f) {
                fJy = 1.0f / size;
            }
            if (jyVar.cw == 0) {
                return fJy;
            }
            if (size > 1) {
                f = 1.0f - fJy;
                size--;
            }
        } else {
            long jAz = az();
            if (jAz > jXt) {
                return jXt / jAz;
            }
        }
        return f / size;
    }

    private void j(i iVar) {
        jy jyVar = new jy(this.j, this, this.cw, iVar, this.tl.size());
        this.tl.add(jyVar);
        jyVar.j(com.ss.android.socialbase.downloader.downloader.cw.av().submit(jyVar));
    }

    @Override // com.ss.android.socialbase.downloader.qv.m
    public void j(jy jyVar) {
        if (this.l) {
            com.ss.android.socialbase.downloader.m.j.cw("SegmentDispatcher", "onReaderRun, threadIndex = " + jyVar.cw);
        }
    }

    @Override // com.ss.android.socialbase.downloader.qv.m
    public g j(jy jyVar, i iVar) {
        if (this.m || this.ae) {
            return null;
        }
        synchronized (this) {
            g gVarXt = xt(jyVar, iVar);
            if (gVarXt != null) {
                gVarXt.tl();
                if (gVarXt.oq() > 1) {
                    return new g(gVarXt);
                }
            }
            return gVarXt;
        }
    }

    @Override // com.ss.android.socialbase.downloader.qv.m
    public void j(jy jyVar, g gVar) {
        synchronized (this) {
            gVar.g();
        }
    }

    @Override // com.ss.android.socialbase.downloader.qv.m
    public void j(jy jyVar, g gVar, i iVar, com.ss.android.socialbase.downloader.ae.m mVar) throws com.ss.android.socialbase.downloader.up.j, com.ss.android.socialbase.downloader.up.oq {
        synchronized (this) {
            if (!this.m && !this.ae) {
                xt(jyVar, gVar, iVar, mVar);
                jyVar.xt(false);
                if (this.jy <= 0) {
                    long jKa = this.j.ka();
                    this.jy = jKa;
                    if (jKa <= 0) {
                        this.jy = mVar.oq();
                    }
                    up();
                } else if (this.xt.m()) {
                    up();
                }
            } else {
                throw new av("connected");
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.qv.m
    public void j(jy jyVar, i iVar, g gVar, com.ss.android.socialbase.downloader.up.j jVar, int i, int i2) {
        boolean zXt = com.ss.android.socialbase.downloader.az.m.xt(jVar);
        int iJ = jVar.j();
        if (iJ == 1047 || iJ == 1074 || iJ == 1055) {
            zXt = true;
        }
        if (zXt || i >= i2) {
            cw(jyVar);
        }
    }

    public void xt() {
        com.ss.android.socialbase.downloader.m.j.cw("SegmentDispatcher", "pause1");
        this.ae = true;
        synchronized (this) {
            Iterator<jy> it = this.tl.iterator();
            while (it.hasNext()) {
                it.next().up();
            }
        }
        this.up.xt();
        this.cw.cw();
    }

    @Override // com.ss.android.socialbase.downloader.qv.m
    public void j(jy jyVar, i iVar, g gVar, com.ss.android.socialbase.downloader.up.j jVar) {
        synchronized (this) {
            com.ss.android.socialbase.downloader.m.j.up("SegmentDispatcher", "onSegmentFailed: segment = " + gVar + ", e = " + jVar);
            jyVar.xt(true);
            if (jyVar.cw == 0) {
                this.i = jVar;
            }
            if (vl()) {
                if (this.i == null) {
                    this.i = jVar;
                }
                this.f = true;
                j(this.i);
            }
        }
    }

    private void xt(long j) {
        this.kt.j(this.j.uq(), j);
        Iterator<jy> it = this.tl.iterator();
        while (it.hasNext()) {
            it.next().xt(j);
        }
    }

    private void j(com.ss.android.socialbase.downloader.up.j jVar) {
        com.ss.android.socialbase.downloader.m.j.up("SegmentDispatcher", "onError, e = ".concat(String.valueOf(jVar)));
        this.i = jVar;
        this.cw.cw();
        synchronized (this) {
            Iterator<jy> it = this.tl.iterator();
            while (it.hasNext()) {
                it.next().up();
            }
        }
    }

    private void j(com.ss.android.socialbase.downloader.ae.m mVar) throws com.ss.android.socialbase.downloader.up.j {
        com.ss.android.socialbase.downloader.ae.m mVar2 = this.oq;
        if (mVar2 == null && (mVar2 = this.qv) == null) {
            return;
        }
        long jOq = mVar.oq();
        long jOq2 = mVar2.oq();
        if (jOq != jOq2) {
            String str = "total len not equals,len=" + jOq + ",sLen=" + jOq2 + ",code=" + mVar.cw + ",sCode=" + mVar2.cw + ",range=" + mVar.up() + ",sRange = " + mVar2.up() + ",url = " + mVar.j + ",sUrl=" + mVar2.j;
            com.ss.android.socialbase.downloader.m.j.up("SegmentDispatcher", str);
            if (jOq > 0 && jOq2 > 0) {
                throw new com.ss.android.socialbase.downloader.up.j(1074, str);
            }
        }
        String strCw = mVar.cw();
        String strCw2 = mVar2.cw();
        if (TextUtils.equals(strCw, strCw2)) {
            return;
        }
        String str2 = "etag not equals with main url, etag = " + strCw + ", mainEtag = " + strCw2;
        com.ss.android.socialbase.downloader.m.j.up("SegmentDispatcher", str2);
        if (!TextUtils.isEmpty(strCw) && !TextUtils.isEmpty(strCw2) && !strCw.equalsIgnoreCase(strCw2)) {
            throw new com.ss.android.socialbase.downloader.up.j(1074, str2);
        }
    }

    public void j() {
        com.ss.android.socialbase.downloader.m.j.cw("SegmentDispatcher", "cancel");
        this.m = true;
        synchronized (this) {
            Iterator<jy> it = this.tl.iterator();
            while (it.hasNext()) {
                it.next().up();
            }
        }
        this.up.j();
        this.cw.cw();
    }

    private int j(long j) {
        int size = this.az.size();
        for (int i = 0; i < size; i++) {
            g gVar = this.az.get(i);
            if (gVar.cw() == j) {
                return i;
            }
            if (gVar.cw() > j) {
                return -1;
            }
        }
        return -1;
    }

    private long j(int i, int i2) {
        g gVar = this.az.get(i);
        long j = j(gVar);
        int i3 = i + 1;
        g gVar2 = i3 < i2 ? this.az.get(i3) : null;
        if (gVar2 == null) {
            return j;
        }
        long jCw = gVar2.cw() - gVar.up();
        return j == -1 ? jCw : Math.min(j, jCw);
    }

    private long j(g gVar) {
        long jXt = gVar.xt();
        if (jXt != -1) {
            return jXt;
        }
        long j = this.jy;
        return j > 0 ? j - gVar.up() : jXt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public jy j(boolean z, long j, long j2) {
        jy jyVar = null;
        for (jy jyVar2 : this.tl) {
            if (jyVar2.cw != 0 || z) {
                if (jyVar2.r > 0 && jyVar2.up <= 0 && j - jyVar2.r > j2 && (jyVar == null || jyVar2.r < jyVar.r)) {
                    jyVar = jyVar2;
                }
            }
        }
        return jyVar;
    }

    private boolean j(jy jyVar, long j, long j2, long j3, double d) {
        if (jyVar.m <= 0) {
            return false;
        }
        long jXt = this.kt.xt(j, j2);
        int size = this.tl.size();
        long j4 = size > 0 ? jXt / ((long) size) : jXt;
        long j5 = jyVar.j(j, j2);
        if (j5 >= j3 && j5 >= j4 * d) {
            return false;
        }
        com.bytedance.sdk.component.utils.vl.j("SegmentDispatcher", "isDownloadSpeedPoor: totalSpeed = " + jXt + ", threadAvgSpeed = " + j4 + ", poorSpeed = " + j3 + ", speed = " + j5 + ",threadIndex = " + jyVar.cw);
        return true;
    }

    private boolean j(long j, long j2) {
        long j3 = j - j2;
        long jXt = this.kt.xt(j3, j);
        int size = this.tl.size();
        if (size > 0) {
            jXt /= (long) size;
        }
        jy jyVarJ = j(j3, j, (long) Math.max(10.0f, jXt * this.s), size / 2);
        if (jyVarJ != null) {
            cw(jyVarJ);
            com.ss.android.socialbase.downloader.m.j.r("SegmentDispatcher", "handlePoorReadThread: reconnect for poor speed, threadIndex = " + jyVarJ.cw);
            jyVarJ.m();
            return true;
        }
        jy jyVarJ2 = j(true, j, j2);
        if (jyVarJ2 == null) {
            return false;
        }
        cw(jyVarJ2);
        com.ss.android.socialbase.downloader.m.j.r("SegmentDispatcher", "handlePoorReadThread: reconnect for connect timeout, threadIndex = " + jyVarJ2.cw);
        jyVarJ2.m();
        return true;
    }

    private jy j(long j, long j2, long j3, int i) {
        long j4 = LocationRequestCompat.PASSIVE_INTERVAL;
        int i2 = 0;
        jy jyVar = null;
        for (jy jyVar2 : this.tl) {
            if (jyVar2.m > 0) {
                int i3 = i2 + 1;
                if (jyVar2.m < j) {
                    long j5 = jyVar2.j(j, j2);
                    if (this.l) {
                        com.bytedance.sdk.component.utils.vl.j("SegmentDispatcher", "findPoorReadThread: speed = " + j5 + ", threadIndex = " + jyVar2.cw);
                    }
                    if (j5 >= 0 && j5 < j4) {
                        j4 = j5;
                        jyVar = jyVar2;
                    }
                }
                i2 = i3;
            }
        }
        if (jyVar == null || i2 < i || j4 >= j3) {
            return null;
        }
        com.ss.android.socialbase.downloader.m.j.cw("SegmentDispatcher", "findPoorReadThread: ----------- minSpeed = " + j4 + ", threadIndex = " + jyVar.cw);
        return jyVar;
    }
}
