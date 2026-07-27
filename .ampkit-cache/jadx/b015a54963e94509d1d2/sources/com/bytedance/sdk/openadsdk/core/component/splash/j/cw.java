package com.bytedance.sdk.openadsdk.core.component.splash.j;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.a;
import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae;
import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.g;
import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m;
import com.bytedance.sdk.openadsdk.core.component.splash.j.j;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.sm;
import com.bytedance.sdk.openadsdk.core.tj.tl;
import com.bytedance.sdk.openadsdk.core.up.r.up;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends j {
    private volatile up oq;
    static ConcurrentHashMap<String, xt> m = new ConcurrentHashMap<>();
    static ConcurrentHashMap<String, List<String>> ae = new ConcurrentHashMap<>();
    static ReferenceQueue<Object> tl = new ReferenceQueue<>();
    static Map<Object, xt> g = new ConcurrentHashMap();

    private static int m() {
        if (tl.cw() == null) {
            return 1;
        }
        return tl.cw().r();
    }

    private void r() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.oq = new up(3);
        com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "NewCache 初始化耗时: " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    private void up() {
        if (m() != 3) {
            return;
        }
        try {
            for (Reference<? extends Object> referencePoll = tl.poll(); referencePoll != null; referencePoll = tl.poll()) {
                xt xtVar = g.get(referencePoll);
                if (xtVar != null) {
                    j(xtVar.cw, xtVar.j);
                }
                g.remove(referencePoll);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.j.j
    public void cw() {
        if (this.oq == null) {
            xt();
        }
        if (this.oq != null) {
            this.oq.j();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.j.j
    public void xt() {
        if (this.oq == null) {
            synchronized (this) {
                if (this.oq == null) {
                    r();
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.j.j
    public void j(final sm smVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, boolean z) {
        if (xtVar == null || smVar == null || smVar.j() == null) {
            return;
        }
        if (this.oq == null) {
            xt();
        }
        try {
            final String strR = xtVar.r();
            com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "saveCache start >>  rit: " + strR + "  isUsing: " + z);
            final n nVarJ = smVar.j();
            String strEj = nVarJ.ej();
            String strXt = xt(strR, strEj);
            if (m.contains(strXt)) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "save-updateMemoryRecord start >>  rit: " + strR + "  reqId: " + strEj);
            j(strXt, strR, strEj, z ? 2 : 1);
            j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.j.cw.1
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    cw.this.oq.j(strR, new up.xt(com.bytedance.sdk.component.utils.j.xt(smVar.xt().cw().toString()), nVarJ.id(), 1000 * nVarJ.xj(), nVarJ.ej()), false, uf.az(nVarJ));
                    com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "saveMeta >>  rit: " + strR + " saveDb cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
            });
        } catch (Throwable unused) {
        }
    }

    private String xt(String str, String str2) {
        return str + str2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.j.j
    public void j(ae aeVar, final String str, j.InterfaceC0327j interfaceC0327j) {
        final up.xt xtVarJ;
        if (str == null || interfaceC0327j == null) {
            return;
        }
        if (this.oq == null) {
            xt();
        }
        up.xt xtVar = null;
        m mVar = null;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            up();
            List<String> listJ = j(str);
            StringBuilder sb = new StringBuilder("readcache start >>  rit: ");
            sb.append(str);
            sb.append("  usedReqIdList: ");
            sb.append(listJ == null ? 0 : listJ.size());
            com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", sb.toString());
            xtVarJ = this.oq.j(str, listJ);
            try {
                com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "readcache-getCacheMeta cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable unused) {
                xtVar = xtVarJ;
                xtVarJ = xtVar;
            }
        } catch (Throwable unused2) {
        }
        if (xtVarJ == null) {
            com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "readcache-cacheMeta: null ");
            if (aeVar != null) {
                aeVar.r(0);
                aeVar.xt(1);
                aeVar.j("no cache");
            }
            interfaceC0327j.j();
            return;
        }
        String str2 = xtVarJ.up;
        String strXt = xt(str, str2);
        com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "readcache-mapkey: " + strXt);
        xt xtVar2 = m.get(strXt);
        if (xtVar2 != null && xtVar2.xt > 1) {
            com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "readcache-cacheRecord != null && cacheRecord.status > CACHE_STATUS_NOUSE");
            if (aeVar != null) {
                aeVar.r(0);
                aeVar.xt(1);
                aeVar.j("no cache");
            }
            interfaceC0327j.j();
            return;
        }
        j(strXt, str, str2, 2);
        com.bytedance.sdk.openadsdk.core.tj.j jVar = a.j.j(new JSONObject(com.bytedance.sdk.component.utils.j.cw(xtVarJ.cw))).tl;
        m mVar2 = new m(jVar, true);
        n nVar = (jVar == null || jVar.xt() == null || jVar.xt().isEmpty()) ? null : jVar.xt().get(0);
        if (nVar != null) {
            mVar2.j(nVar);
        }
        com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "readcache-updateMemoryRecord start >>  rit: " + str + "  reqId: " + str2);
        if (com.bytedance.sdk.openadsdk.core.live.xt.j().cw(nVar) != 3) {
            mVar = mVar2;
        } else {
            mVar2.j((n) null);
        }
        interfaceC0327j.j(mVar);
        boolean zOq = com.bytedance.sdk.openadsdk.core.cw.up.j().oq();
        com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "isSplashCacheRemoveChange: " + zOq);
        if (zOq) {
            return;
        }
        j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.j.cw.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    cw.this.oq.j(str, xtVarJ.up);
                    com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "readcache-deleteCacheMeta start >>  rit: " + str + "  reqId: " + xtVarJ.up + "  cost: " + (System.currentTimeMillis() - jCurrentTimeMillis2));
                } catch (Exception unused3) {
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.j.j
    public void j(com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.r<g, ae> rVar, final n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, boolean z) {
        final String strR;
        String strEj;
        String strXt;
        if (nVar == null || xtVar == null) {
            return;
        }
        if (this.oq == null) {
            xt();
        }
        try {
            com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "removeCache>> start ");
            strR = xtVar.r();
            strEj = nVar.ej();
            strXt = xt(strR, strEj);
        } catch (Throwable unused) {
        }
        if (this.up.get()) {
            com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "removeCache-mIsRemoveCacheAd: true");
            return;
        }
        this.up.set(true);
        j(strXt, strR, strEj, 3);
        com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "removeCache-updateMemoryRecord: 完成");
        j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.j.cw.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    cw.this.oq.j(strR, nVar.ej());
                    com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "removeCache-deleteCacheMeta  rit: " + strR + "  cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                } catch (Throwable unused2) {
                }
            }
        });
        if (rVar != null) {
            rVar.j();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.j.j
    public void j(String str, String str2, boolean z, boolean z2, Object obj) {
        if (m() != 3 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        if (!z2 && z) {
            j(obj, str, str2);
        } else {
            j(str, str2);
        }
    }

    private void j(final Runnable runnable) {
        if (com.bytedance.sdk.openadsdk.l.ae.j()) {
            com.bytedance.sdk.component.oq.ae.xt(new com.bytedance.sdk.component.oq.g("") { // from class: com.bytedance.sdk.openadsdk.core.component.splash.j.cw.4
                @Override // java.lang.Runnable
                public void run() {
                    runnable.run();
                }
            });
        } else {
            runnable.run();
        }
    }

    private List<String> j(String str) {
        List<String> list = ae.get(str);
        StringBuilder sb = new StringBuilder("getUsedReqIdList: list : ");
        sb.append(list == null ? 0 : list.size());
        com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", sb.toString());
        return list;
    }

    private void j(String str, String str2, String str3, int i) {
        int iM = m();
        com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "updateMemoryRecord>> start rit: " + str2 + ", status: " + i + ", cacheStrategyType: " + iM);
        if (iM != 3) {
            return;
        }
        m.put(str, new xt(str3, i, str2));
        if (i <= 1) {
            com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "updateMemoryRecord>> :status <= CACHE_STATUS_NOUSE");
            return;
        }
        List<String> copyOnWriteArrayList = ae.get(str2);
        StringBuilder sb = new StringBuilder("updateMemoryRecord>>: list1 : ");
        sb.append(copyOnWriteArrayList == null ? 0 : copyOnWriteArrayList.size());
        com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", sb.toString());
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList.add(str3);
        } else if (copyOnWriteArrayList.contains(str3)) {
            return;
        } else {
            copyOnWriteArrayList.add(str3);
        }
        com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "updateMemoryRecord>>: list2 : " + copyOnWriteArrayList.size());
        ae.put(str2, copyOnWriteArrayList);
    }

    private void j(Object obj, String str, String str2) {
        try {
            xt xtVar = m.get(xt(str, str2));
            if (xtVar != null && obj != null) {
                PhantomReference phantomReference = new PhantomReference(obj, tl);
                com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", xtVar.cw + "，uuid：" + xtVar.j + " watching");
                g.put(phantomReference, xtVar);
            }
        } catch (Exception unused) {
        }
    }

    private void j(String str, String str2) {
        m.remove(xt(str, str2));
        List<String> list = ae.get(str);
        StringBuilder sb = new StringBuilder("checkCaches>>: list1 : ");
        sb.append(list == null ? 0 : list.size());
        com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", sb.toString());
        if (list == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "checkCaches>>: rmCache : " + str2);
        list.remove(str2);
        ae.put(str, list);
    }
}
