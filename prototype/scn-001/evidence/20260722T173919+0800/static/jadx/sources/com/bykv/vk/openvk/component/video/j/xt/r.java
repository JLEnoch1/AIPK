package com.bykv.vk.openvk.component.video.j.xt;

import android.os.Process;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bykv.vk.openvk.component.video.j.xt.g;
import com.bykv.vk.openvk.component.video.j.xt.xt;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    private static volatile r up;
    private volatile com.bykv.vk.openvk.component.video.j.xt.j.cw ae;
    private final xt<Runnable> cw;
    private final HashSet<j> g;
    private volatile int j = 163840;
    private volatile String jy;
    private volatile com.bykv.vk.openvk.component.video.j.xt.xt.cw m;
    private final xt.InterfaceC0191xt oq;
    private volatile cw qv;
    private final ExecutorService r;
    private volatile com.bykv.vk.openvk.component.video.j.xt.j.xt tl;
    private volatile cw vl;
    private volatile boolean ws;
    private final SparseArray<Map<String, com.bykv.vk.openvk.component.video.j.xt.xt>> xt;

    private static final class j {
        final int cw;
        final boolean j;
        final String[] m;
        final String r;
        final Map<String, String> up;
        final boolean xt;

        j(boolean z, boolean z2, int i, String str, Map<String, String> map, String[] strArr) {
            this.j = z;
            this.xt = z2;
            this.cw = i;
            this.r = str;
            this.up = map;
            this.m = strArr;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || j.class != obj.getClass()) {
                return false;
            }
            j jVar = (j) obj;
            if (this.j == jVar.j && this.xt == jVar.xt && this.cw == jVar.cw) {
                return this.r.equals(jVar.r);
            }
            return false;
        }

        public int hashCode() {
            return ((((((this.j ? 1 : 0) * 31) + (this.xt ? 1 : 0)) * 31) + this.cw) * 31) + this.r.hashCode();
        }
    }

    private static final class xt<T> extends LinkedBlockingDeque<T> {
        private ThreadPoolExecutor j;

        private xt() {
        }

        public void j(ThreadPoolExecutor threadPoolExecutor) {
            synchronized (this) {
                if (this.j != null) {
                    throw new IllegalStateException("You can only call setExecutor() once!");
                }
                if (threadPoolExecutor == null) {
                    throw new NullPointerException("executor argument can't be null!");
                }
                this.j = threadPoolExecutor;
            }
        }

        @Override // java.util.concurrent.LinkedBlockingDeque, java.util.Queue, java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue, java.util.Deque
        public boolean offer(T t) {
            synchronized (this) {
                int poolSize = this.j.getPoolSize();
                int activeCount = this.j.getActiveCount();
                int maximumPoolSize = this.j.getMaximumPoolSize();
                if (activeCount < poolSize || poolSize >= maximumPoolSize) {
                    return offerFirst(t);
                }
                if (up.cw) {
                    com.bytedance.sdk.component.utils.vl.j("TAG_PROXY_TT", "create new preloader thread");
                }
                return false;
            }
        }
    }

    private r() {
        SparseArray<Map<String, com.bykv.vk.openvk.component.video.j.xt.xt>> sparseArray = new SparseArray<>(2);
        this.xt = sparseArray;
        this.g = new HashSet<>();
        this.oq = new xt.InterfaceC0191xt() { // from class: com.bykv.vk.openvk.component.video.j.xt.r.1
            @Override // com.bykv.vk.openvk.component.video.j.xt.xt.InterfaceC0191xt
            public void j(com.bykv.vk.openvk.component.video.j.xt.xt xtVar) {
                int iM = xtVar.m();
                synchronized (r.this.xt) {
                    Map map = (Map) r.this.xt.get(iM);
                    if (map != null) {
                        map.remove(xtVar.tl);
                    }
                }
                boolean z = up.cw;
            }
        };
        xt<Runnable> xtVar = new xt<>();
        this.cw = xtVar;
        ExecutorService executorServiceJ = j(xtVar);
        this.r = executorServiceJ;
        xtVar.j((ThreadPoolExecutor) executorServiceJ);
        sparseArray.put(0, new HashMap());
        sparseArray.put(1, new HashMap());
    }

    public static r cw() {
        if (up == null) {
            synchronized (r.class) {
                if (up == null) {
                    up = new r();
                }
            }
        }
        return up;
    }

    public void r() {
        com.bykv.vk.openvk.component.video.j.cw.j.j(new com.bytedance.sdk.component.oq.g("cancelAll") { // from class: com.bykv.vk.openvk.component.video.j.xt.r.3
            @Override // java.lang.Runnable
            public void run() {
                ArrayList<com.bykv.vk.openvk.component.video.j.xt.xt> arrayList = new ArrayList();
                synchronized (r.this.xt) {
                    int size = r.this.xt.size();
                    for (int i = 0; i < size; i++) {
                        Map map = (Map) r.this.xt.get(r.this.xt.keyAt(i));
                        if (map != null) {
                            arrayList.addAll(map.values());
                            map.clear();
                        }
                    }
                    r.this.cw.clear();
                }
                for (com.bykv.vk.openvk.component.video.j.xt.xt xtVar : arrayList) {
                    xtVar.j();
                    if (up.cw) {
                        com.bytedance.sdk.component.utils.vl.xt("TAG_PROXY_Preloader", "PreloadTask: " + xtVar + ", canceled!!!");
                    }
                }
            }
        });
    }

    void j(com.bykv.vk.openvk.component.video.j.xt.j.cw cwVar) {
        this.ae = cwVar;
    }

    cw xt() {
        return this.vl;
    }

    void j(com.bykv.vk.openvk.component.video.j.xt.xt.cw cwVar) {
        this.m = cwVar;
    }

    public void j(int i) {
        if (i > 0) {
            this.j = i;
        }
        if (up.cw) {
            com.bytedance.sdk.component.utils.vl.j("TAG_PROXY_Preloader", "MaxPreloadSize: ".concat(String.valueOf(i)));
        }
    }

    cw j() {
        return this.qv;
    }

    void j(boolean z, String str) {
        com.bykv.vk.openvk.component.video.j.xt.xt xtVarRemove;
        this.jy = str;
        this.ws = z;
        if (up.cw) {
            com.bytedance.sdk.component.utils.vl.j("TAG_PROXY_Preloader", "setCurrentPlayKey, ".concat(String.valueOf(str)));
        }
        HashSet<com.bykv.vk.openvk.component.video.j.xt.xt> hashSet = null;
        HashSet<j> hashSet2 = null;
        if (str == null) {
            synchronized (this.g) {
                if (!this.g.isEmpty()) {
                    hashSet2 = new HashSet(this.g);
                    this.g.clear();
                }
            }
            if (hashSet2 != null) {
                for (j jVar : hashSet2) {
                    j(jVar.j, jVar.xt, jVar.cw, jVar.r, jVar.up, jVar.m);
                    if (up.cw) {
                        com.bytedance.sdk.component.utils.vl.j("TAG_PROXY_Preloader", "setCurrentPlayKey, resume preload: " + jVar.r);
                    }
                }
                return;
            }
            return;
        }
        int i = up.tl;
        if (i != 3 && i != 2) {
            if (i == 1) {
                synchronized (this.xt) {
                    Map<String, com.bykv.vk.openvk.component.video.j.xt.xt> map = this.xt.get(com.bykv.vk.openvk.component.video.j.xt.xt.xt.j(z));
                    xtVarRemove = map != null ? map.remove(str) : null;
                }
                if (xtVarRemove != null) {
                    xtVarRemove.j();
                    return;
                }
                return;
            }
            return;
        }
        synchronized (this.xt) {
            int size = this.xt.size();
            for (int i2 = 0; i2 < size; i2++) {
                SparseArray<Map<String, com.bykv.vk.openvk.component.video.j.xt.xt>> sparseArray = this.xt;
                Map<String, com.bykv.vk.openvk.component.video.j.xt.xt> map2 = sparseArray.get(sparseArray.keyAt(i2));
                if (map2 != null) {
                    Collection<com.bykv.vk.openvk.component.video.j.xt.xt> collectionValues = map2.values();
                    if (collectionValues != null && !collectionValues.isEmpty()) {
                        if (hashSet == null) {
                            hashSet = new HashSet();
                        }
                        hashSet.addAll(collectionValues);
                    }
                    map2.clear();
                }
            }
        }
        if (hashSet == null || hashSet.isEmpty()) {
            return;
        }
        for (com.bykv.vk.openvk.component.video.j.xt.xt xtVar : hashSet) {
            xtVar.j();
            if (up.cw) {
                com.bytedance.sdk.component.utils.vl.j("TAG_PROXY_Preloader", "setCurrentPlayKey, cancel preload: " + xtVar.ae);
            }
        }
        if (i == 3) {
            synchronized (this.g) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    j jVar2 = (j) ((com.bykv.vk.openvk.component.video.j.xt.xt) it.next()).ws;
                    if (jVar2 != null) {
                        this.g.add(jVar2);
                    }
                }
            }
        }
    }

    public void j(boolean z, boolean z2, int i, String str, String... strArr) {
        j(z, z2, i, str, null, strArr);
    }

    public void j(boolean z, boolean z2, int i, String str, Map<String, String> map, String... strArr) {
        ArrayList arrayList;
        boolean z3 = up.cw;
        com.bykv.vk.openvk.component.video.j.xt.j.j jVar = z ? this.tl : this.ae;
        com.bykv.vk.openvk.component.video.j.xt.xt.cw cwVar = this.m;
        if (jVar != null && cwVar != null) {
            if (TextUtils.isEmpty(str) || strArr == null || strArr.length <= 0) {
                return;
            }
            int i2 = i <= 0 ? this.j : i;
            String strJ = z2 ? str : com.bykv.vk.openvk.component.video.api.m.xt.j(str);
            File fileR = jVar.r(strJ);
            if (fileR != null && fileR.length() >= i2) {
                if (up.cw) {
                    com.bytedance.sdk.component.utils.vl.j("TAG_PROXY_Preloader", "no need preload, file size: " + fileR.length() + ", need preload size: " + i2);
                    return;
                }
                return;
            }
            if (m.j().j(com.bykv.vk.openvk.component.video.j.xt.xt.xt.j(z), strJ)) {
                if (up.cw) {
                    com.bytedance.sdk.component.utils.vl.xt("TAG_PROXY_Preloader", "has running proxy task, skip preload for key: ".concat(String.valueOf(str)));
                    return;
                }
                return;
            }
            synchronized (this.xt) {
                Map<String, com.bykv.vk.openvk.component.video.j.xt.xt> map2 = this.xt.get(z ? 1 : 0);
                if (map2.containsKey(strJ)) {
                    return;
                }
                int i3 = i2;
                j jVar2 = new j(z, z2, i2, str, map, strArr);
                String str2 = this.jy;
                if (str2 != null) {
                    int i4 = up.tl;
                    if (i4 == 3) {
                        synchronized (this.g) {
                            this.g.add(jVar2);
                        }
                        if (up.cw) {
                            com.bytedance.sdk.component.utils.vl.xt("TAG_PROXY_Preloader", "cancel preload: " + str + ", add to pending queue");
                        }
                        return;
                    }
                    if (i4 == 2) {
                        if (up.cw) {
                            com.bytedance.sdk.component.utils.vl.xt("TAG_PROXY_Preloader", "cancel preload: ".concat(String.valueOf(str)));
                        }
                        return;
                    } else if (i4 == 1 && this.ws == z && str2.equals(strJ)) {
                        if (up.cw) {
                            com.bytedance.sdk.component.utils.vl.xt("TAG_PROXY_Preloader", "cancel preload: " + str + ", it is playing");
                        }
                        return;
                    }
                }
                List<g.xt> listJ = com.bykv.vk.openvk.component.video.j.cw.j.j(com.bykv.vk.openvk.component.video.j.cw.j.j(map));
                if (listJ != null) {
                    arrayList = new ArrayList(listJ.size());
                    int size = listJ.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        g.xt xtVar = listJ.get(i5);
                        if (xtVar != null) {
                            arrayList.add(new g.xt(xtVar.j, xtVar.xt));
                        }
                    }
                } else {
                    arrayList = null;
                }
                com.bykv.vk.openvk.component.video.j.xt.xt xtVarJ = new xt.j().j(jVar).j(cwVar).j(str).xt(strJ).j(new vl(com.bykv.vk.openvk.component.video.j.cw.j.j(strArr))).j((List<g.xt>) arrayList).j(i3).j(this.oq).j(jVar2).j();
                map2.put(strJ, xtVarJ);
                this.r.execute(xtVarJ);
                return;
            }
        }
        if (up.cw) {
            com.bytedance.sdk.component.utils.vl.r("TAG_PROXY_Preloader", "cache or videoProxyDB null in Preloader!!!");
        }
    }

    public void j(String str) {
        j(false, false, str);
    }

    public void j(final boolean z, final boolean z2, final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bykv.vk.openvk.component.video.j.cw.j.j(new com.bytedance.sdk.component.oq.g("cancel b b S") { // from class: com.bykv.vk.openvk.component.video.j.xt.r.2
            @Override // java.lang.Runnable
            public void run() {
                com.bykv.vk.openvk.component.video.j.xt.xt xtVar;
                synchronized (r.this.xt) {
                    Map map = (Map) r.this.xt.get(com.bykv.vk.openvk.component.video.j.xt.xt.xt.j(z));
                    if (map != null) {
                        xtVar = (com.bykv.vk.openvk.component.video.j.xt.xt) map.remove(z2 ? str : com.bykv.vk.openvk.component.video.api.m.xt.j(str));
                    } else {
                        xtVar = null;
                    }
                }
                if (xtVar != null) {
                    xtVar.j();
                }
            }
        });
    }

    private static ExecutorService j(final xt<Runnable> xtVar) {
        int iJ = com.bykv.vk.openvk.component.video.j.cw.j.j();
        return new com.bytedance.sdk.component.oq.r.r(0, iJ <= 0 ? 1 : iJ > 4 ? 4 : iJ, 60L, TimeUnit.SECONDS, xtVar, new ThreadFactory() { // from class: com.bykv.vk.openvk.component.video.j.xt.r.4
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                com.bytedance.sdk.component.oq.r.cw cwVar = new com.bytedance.sdk.component.oq.r.cw(runnable) { // from class: com.bykv.vk.openvk.component.video.j.xt.r.4.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            Process.setThreadPriority(10);
                        } catch (Throwable th) {
                            com.bytedance.sdk.component.utils.vl.j(th);
                        }
                        super.run();
                    }
                };
                cwVar.setName("csj_video_preload_" + cwVar.getId());
                cwVar.setDaemon(true);
                if (up.cw) {
                    com.bytedance.sdk.component.utils.vl.j("TAG_PROXY_Preloader", "new preload thead: " + cwVar.getName());
                }
                return cwVar;
            }
        }, new RejectedExecutionHandler() { // from class: com.bykv.vk.openvk.component.video.j.xt.r.5
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                try {
                    xtVar.offerFirst(runnable);
                    if (up.cw) {
                        com.bytedance.sdk.component.utils.vl.j("TAG_PROXY_TT", "task rejected in preloader, put first!!!");
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.vl.j(th);
                }
            }
        });
    }
}
