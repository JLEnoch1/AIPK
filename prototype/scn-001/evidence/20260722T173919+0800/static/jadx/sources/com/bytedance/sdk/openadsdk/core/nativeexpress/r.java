package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.api.up.j;
import com.bytedance.sdk.component.adexpress.j.xt.ae;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.s;
import com.bytedance.sdk.openadsdk.core.tj.h;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.nd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class r {
    private List<n> ae;
    private Context cw;
    private com.bytedance.sdk.openadsdk.i.cw.cw.xt j;
    private List<n> m;
    private com.bytedance.sdk.openadsdk.tj.j.xt.j.m r;
    private j tl;
    private final AtomicBoolean up = new AtomicBoolean(false);
    private int g = 5;
    private ScheduledFuture<?> oq = null;
    private ScheduledFuture<?> qv = null;
    private AtomicBoolean vl = new AtomicBoolean(false);
    private final com.bytedance.sdk.openadsdk.core.s xt = com.bytedance.sdk.openadsdk.core.v.j();

    public interface j {
        void j();

        void j(List<n> list);
    }

    public static class xt implements j {
        private final j j;

        public xt(j jVar) {
            this.j = jVar;
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.r.j
        public void j(final List<n> list) {
            com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.r.xt.1
                @Override // java.lang.Runnable
                public void run() {
                    xt.this.j.j(list);
                }
            });
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.r.j
        public void j() {
            com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.r.xt.2
                @Override // java.lang.Runnable
                public void run() {
                    xt.this.j.j();
                }
            });
        }
    }

    private r(Context context) {
        if (context != null) {
            this.cw = context.getApplicationContext();
        } else {
            this.cw = com.bytedance.sdk.openadsdk.core.v.getContext();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(long j2) {
        List<com.bytedance.sdk.openadsdk.i.cw.xt.ws> listJ = j();
        if (!listJ.isEmpty()) {
            com.bytedance.sdk.openadsdk.core.jy.cw.xt(this.ae.get(0), uf.xt(this.j.kt()), j2);
            this.r.j(listJ);
        } else {
            this.r.j(104, com.bytedance.sdk.openadsdk.core.g.j(104));
            j(104);
        }
        xt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void up(final long j2) {
        com.bytedance.sdk.openadsdk.core.ugeno.oq.j(this.ae, new av() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.r.5
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.av
            public void j() {
                r.this.cw(j2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.av
            public void xt() {
                r.this.cw(j2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw(final long j2) {
        if (this.vl.get()) {
            return;
        }
        this.vl.set(true);
        com.bytedance.sdk.openadsdk.l.ae.xt(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.r.4
            @Override // java.lang.Runnable
            public void run() {
                r.this.r(j2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(final long j2) {
        com.bytedance.sdk.openadsdk.core.vl.j.j(this.ae, new ae.j() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.r.3
            @Override // com.bytedance.sdk.component.adexpress.j.xt.ae.j
            public void j() {
                r.this.cw(j2);
            }

            @Override // com.bytedance.sdk.component.adexpress.j.xt.ae.j
            public void xt() {
                r.this.cw(j2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt() {
        List<n> list = this.m;
        if (list != null) {
            list.clear();
        }
        List<n> list2 = this.ae;
        if (list2 != null) {
            list2.clear();
        }
        j(true);
        xt(true);
    }

    public static r j(Context context) {
        return new r(context);
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, int i, com.bytedance.sdk.openadsdk.tj.j.xt.j.m mVar, int i2) {
        j(xtVar, i, mVar, null, i2);
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, int i, com.bytedance.sdk.openadsdk.tj.j.xt.j.m mVar, j jVar, int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.up.get()) {
            com.bytedance.sdk.component.utils.vl.r("ExpressAdLoadManager", "express ad is loading...");
            return;
        }
        this.g = i;
        this.up.set(true);
        this.j = xtVar;
        this.r = mVar;
        this.tl = jVar;
        j(xtVar, jCurrentTimeMillis);
    }

    private void xt(boolean z) {
        try {
            ScheduledFuture<?> scheduledFuture = this.qv;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.qv.cancel(z);
        } catch (Throwable unused) {
        }
    }

    private void j(final com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, final long j2) {
        if (xtVar == null) {
            return;
        }
        nd ndVar = new nd();
        ndVar.m = 2;
        Object obj = this.r;
        if (obj != null && (obj instanceof com.bytedance.sdk.openadsdk.core.j.xt)) {
            ndVar.tl = ((com.bytedance.sdk.openadsdk.core.j.xt) obj).xt();
        }
        this.xt.j(xtVar, ndVar, this.g, new s.xt() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.r.1
            @Override // com.bytedance.sdk.openadsdk.core.s.xt
            public void j(int i, String str, com.bytedance.sdk.openadsdk.core.tj.xt xtVar2) {
                r.this.j(i, str);
                xtVar2.j(i);
                com.bytedance.sdk.openadsdk.core.tj.xt.j(xtVar2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.s.xt
            public void j(com.bytedance.sdk.openadsdk.core.tj.j jVar, com.bytedance.sdk.openadsdk.core.tj.xt xtVar2) {
                if (jVar.xt() == null || jVar.xt().isEmpty()) {
                    r.this.j(-3, com.bytedance.sdk.openadsdk.core.g.j(-3));
                    xtVar2.j(-3);
                    com.bytedance.sdk.openadsdk.core.tj.xt.j(xtVar2);
                } else {
                    r.this.m = new CopyOnWriteArrayList(jVar.xt());
                    r.this.ae = new CopyOnWriteArrayList(jVar.xt());
                    r.this.j(xtVar);
                    r.this.j(j2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        if (this.m == null) {
            return;
        }
        String strUp = (xtVar == null || !(xtVar.kt() == 3 || xtVar.kt() == 4)) ? null : com.bytedance.sdk.openadsdk.l.g.up();
        for (n nVar : this.m) {
            com.bytedance.sdk.openadsdk.core.video.cw.j.xt(nVar);
            if (nVar.sj() && nVar.fp() != null && !nVar.fp().isEmpty()) {
                for (h hVar : nVar.fp()) {
                    if (!TextUtils.isEmpty(hVar.j())) {
                        com.bytedance.sdk.openadsdk.core.v.up.j().cw().j(new com.bytedance.sdk.openadsdk.ws.xt(hVar.j(), hVar.ae()), com.bytedance.sdk.openadsdk.core.v.j.j.xt(), hVar.xt(), hVar.cw(), strUp);
                    }
                }
            }
            if (!TextUtils.isEmpty(ln.j(nVar))) {
                if (com.bytedance.sdk.openadsdk.core.v.xt().r(String.valueOf(uf.g(nVar))) && com.bytedance.sdk.openadsdk.core.v.xt().yu()) {
                    com.bykv.vk.openvk.component.video.api.cw.r rVarJ = ln.j(4, nVar);
                    rVarJ.j("material_meta", nVar);
                    rVarJ.j("ad_slot", Integer.valueOf(xtVar != null ? xtVar.kt() : 0));
                    com.bytedance.sdk.openadsdk.core.video.r.xt.j(rVarJ, (j.InterfaceC0185j) null);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final long j2) {
        this.vl.set(false);
        if (this.up.getAndSet(false)) {
            com.bytedance.sdk.openadsdk.l.ae.xt(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.r.2
                @Override // java.lang.Runnable
                public void run() {
                    if (r.this.ae == null || r.this.ae.size() <= 0) {
                        if (r.this.r != null) {
                            r.this.r.j(108, com.bytedance.sdk.openadsdk.core.g.j(108));
                            r.this.j(108);
                        }
                        if (r.this.tl != null) {
                            r.this.tl.j();
                        }
                        r.this.xt();
                        return;
                    }
                    if (r.this.r != null) {
                        r rVar = r.this;
                        if (rVar.j((List<n>) rVar.ae)) {
                            r.this.up(j2);
                        } else {
                            r.this.xt(j2);
                        }
                    }
                    if (r.this.tl != null) {
                        r.this.tl.j(r.this.ae);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(List<n> list) {
        if (list != null && list.size() != 0) {
            Iterator<n> it = list.iterator();
            while (it.hasNext()) {
                if (com.bytedance.sdk.openadsdk.core.ugeno.oq.g(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    private List<com.bytedance.sdk.openadsdk.i.cw.xt.ws> j() {
        if (this.g != 5) {
            ArrayList arrayList = new ArrayList(this.ae.size());
            Iterator<n> it = this.ae.iterator();
            while (it.hasNext()) {
                com.bytedance.sdk.openadsdk.i.cw.xt.ws wsVarJ = j(it.next());
                if (wsVarJ != null) {
                    arrayList.add(wsVarJ);
                }
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (n nVar : this.ae) {
            if (nVar != null) {
                arrayList2.add(nVar);
            }
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        if (arrayList2.size() > 0) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                com.bytedance.sdk.openadsdk.i.cw.xt.ws wsVarJ2 = j((n) it2.next());
                if (wsVarJ2 != null) {
                    arrayList3.add(wsVarJ2);
                }
            }
            arrayList2.clear();
        }
        return arrayList3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final int i) {
        com.bytedance.sdk.openadsdk.core.kt.ws.j().up(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.r.6
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() throws Exception {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarM = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j(r.this.g).cw(r.this.j.r()).m((r.this.m == null || r.this.m.size() <= 0) ? "" : uf.jy((n) r.this.m.get(0)));
                xtVarM.xt(i).ae(com.bytedance.sdk.openadsdk.core.g.j(i));
                return xtVarM;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i, String str) {
        if (this.up.getAndSet(false)) {
            com.bytedance.sdk.openadsdk.tj.j.xt.j.m mVar = this.r;
            if (mVar != null) {
                mVar.j(i, str);
            }
            j jVar = this.tl;
            if (jVar != null) {
                jVar.j();
            }
            xt();
        }
    }

    private com.bytedance.sdk.openadsdk.i.cw.xt.ws j(n nVar) {
        if (this.cw == null) {
            return null;
        }
        boolean z = ln.ws(nVar) != null;
        int i = this.g;
        if (i == 1) {
            if (z) {
                return new com.bytedance.sdk.openadsdk.core.bannerexpress.cw(this.cw, nVar, this.j);
            }
            return new com.bytedance.sdk.openadsdk.core.bannerexpress.xt(this.cw, nVar, this.j);
        }
        if (i == 5) {
            if (z) {
                return new ch(this.cw, nVar, this.j);
            }
            return new v(this.cw, nVar, this.j);
        }
        if (i != 9) {
            com.bytedance.sdk.component.utils.vl.xt("ExpressAdLoadManager", "not support adslog:" + this.g);
            return null;
        }
        return new x(this.cw, nVar, this.j);
    }

    private void j(boolean z) {
        try {
            ScheduledFuture<?> scheduledFuture = this.oq;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            com.bytedance.sdk.component.utils.vl.r("ExpressAdLoadManager", "CheckValidFutureTask-->cancel......success=".concat(String.valueOf(this.oq.cancel(z))));
        } catch (Throwable unused) {
        }
    }
}
