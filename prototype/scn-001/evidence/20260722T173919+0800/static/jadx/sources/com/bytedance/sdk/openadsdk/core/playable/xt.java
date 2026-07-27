package com.bytedance.sdk.openadsdk.core.playable;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private static volatile xt j;
    private final long cw;
    private int r;
    private LruCache<String, com.bytedance.sdk.openadsdk.core.playable.j.j> xt;
    private CopyOnWriteArrayList<String> up = new CopyOnWriteArrayList<>();
    private CopyOnWriteArrayList<String> m = new CopyOnWriteArrayList<>();
    private ConcurrentHashMap<String, WeakReference<com.bytedance.sdk.openadsdk.core.w.cw>> ae = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Long> tl = new ConcurrentHashMap<>();
    private final Object g = new Object();

    private xt() {
        int iHw = v.xt().hw();
        this.r = iHw;
        if (iHw > 30) {
            this.r = 30;
        } else if (iHw < 0) {
            this.r = 5;
        }
        this.cw = v.xt().ja() * 1000;
        this.xt = new LruCache<String, com.bytedance.sdk.openadsdk.core.playable.j.j>(this.r) { // from class: com.bytedance.sdk.openadsdk.core.playable.xt.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.util.LruCache
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public int sizeOf(String str, com.bytedance.sdk.openadsdk.core.playable.j.j jVar) {
                return 1;
            }
        };
    }

    static /* synthetic */ void j(xt xtVar, String str) {
    }

    private void r(final n nVar) {
        if (TextUtils.isEmpty(nVar.of())) {
            return;
        }
        final String strOf = nVar.of();
        if (this.up.contains(strOf) || this.m.contains(strOf) || this.xt.get(strOf) != null) {
            return;
        }
        this.up.add(strOf);
        this.tl.put(strOf, Long.valueOf(System.currentTimeMillis()));
        ae.xt(new g("playable_prefetch") { // from class: com.bytedance.sdk.openadsdk.core.playable.xt.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    xt.this.j(nVar, strOf);
                } catch (Throwable unused) {
                }
            }
        });
    }

    public long cw(n nVar) {
        try {
            if (this.tl == null || nVar == null || TextUtils.isEmpty(nVar.of())) {
                return 0L;
            }
            return this.tl.get(nVar.of()).longValue();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public void xt(n nVar) {
        if (nVar != null) {
            try {
                if (TextUtils.isEmpty(nVar.of())) {
                    return;
                }
                String strOf = nVar.of();
                this.m.add(strOf);
                this.xt.remove(strOf);
                this.up.remove(strOf);
                this.ae.remove(strOf);
                this.tl.remove(strOf);
                this.xt.size();
                this.up.size();
                this.m.size();
            } catch (Exception unused) {
            }
        }
    }

    public static xt j() {
        if (j == null) {
            synchronized (xt.class) {
                if (j == null) {
                    j = new xt();
                }
            }
        }
        return j;
    }

    public void j(n nVar) {
        if (nVar != null) {
            try {
                if (nVar.oz() == 3) {
                    r(nVar);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(n nVar, final String str) {
        com.bytedance.sdk.openadsdk.core.v.xt.j(nVar, nVar == null ? null : nVar.ag(), new com.bytedance.sdk.openadsdk.core.w.cw() { // from class: com.bytedance.sdk.openadsdk.core.playable.xt.3
            @Override // com.bytedance.sdk.openadsdk.core.w.cw
            public void j(boolean z, List<n> list, boolean z2) {
                try {
                    if (xt.this.m != null && xt.this.m.contains(str)) {
                        xt.j(xt.this, "prefetchCache-onAdLoaded.. discardTask. key: " + str);
                        return;
                    }
                    xt.j(xt.this, "prefetchCache-onAdLoaded.. success: ".concat(String.valueOf(z)));
                    synchronized (xt.this.g) {
                        if (!z || list == null) {
                            xt.this.up.remove(str);
                        } else {
                            if (list.size() > 0) {
                                com.bytedance.sdk.openadsdk.core.playable.j.j jVar = new com.bytedance.sdk.openadsdk.core.playable.j.j();
                                jVar.j = list;
                                jVar.xt = z;
                                jVar.cw = SystemClock.elapsedRealtime();
                                xt.this.xt.put(str, jVar);
                                xt.j(xt.this, "prefetchCache-onAdLoaded.. 缓存save  key: " + str);
                            }
                            xt.this.up.remove(str);
                        }
                    }
                    WeakReference weakReference = (WeakReference) xt.this.ae.get(str);
                    com.bytedance.sdk.openadsdk.core.w.cw cwVar = weakReference == null ? null : (com.bytedance.sdk.openadsdk.core.w.cw) weakReference.get();
                    if (cwVar != null) {
                        cwVar.j(z, list, true);
                        xt.this.ae.remove(str);
                        xt.j(xt.this, "prefetchCache-onAdLoaded..callback invoke key: " + str);
                    }
                } catch (Exception unused) {
                }
            }
        }, (com.bytedance.sdk.openadsdk.i.cw.cw.xt) null);
    }

    public boolean j(n nVar, com.bytedance.sdk.openadsdk.core.w.cw cwVar) {
        if (nVar != null && !TextUtils.isEmpty(nVar.of())) {
            String strOf = nVar.of();
            try {
                synchronized (this.g) {
                    if (this.up.contains(strOf)) {
                        this.ae.put(strOf, new WeakReference<>(cwVar));
                        return true;
                    }
                    com.bytedance.sdk.openadsdk.core.playable.j.j jVar = this.xt.get(strOf);
                    if (jVar == null) {
                        return false;
                    }
                    if (j(jVar)) {
                        xt(nVar);
                        return false;
                    }
                    if (cwVar != null) {
                        cwVar.j(jVar.xt, jVar.j, true);
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private boolean j(com.bytedance.sdk.openadsdk.core.playable.j.j jVar) {
        return this.cw > 0 && jVar != null && SystemClock.elapsedRealtime() - jVar.cw > this.cw;
    }
}
