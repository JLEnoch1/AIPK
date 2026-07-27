package com.bytedance.sdk.openadsdk.core.rn;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class gq {
    public static final int j = com.bytedance.sdk.component.utils.kt.m(com.bytedance.sdk.openadsdk.core.v.getContext(), "tt_shake_tag_key");
    private static final ConcurrentHashMap<ViewGroup, Object> xt = new ConcurrentHashMap<>();
    private static final Object cw = new Object();
    private static volatile boolean r = false;

    private gq() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void cw() {
        ConcurrentHashMap<ViewGroup, Object> concurrentHashMap = xt;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        int iUp = ed.up(com.bytedance.sdk.openadsdk.core.v.getContext());
        Iterator<ViewGroup> it = concurrentHashMap.keySet().iterator();
        ViewGroup viewGroup = null;
        ViewGroup viewGroup2 = null;
        int i = Integer.MAX_VALUE;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ViewGroup next = it.next();
            if (next != null) {
                Rect rect = new Rect();
                if (!next.getGlobalVisibleRect(rect)) {
                    xt.remove(next);
                } else if (com.bytedance.sdk.openadsdk.core.uf.j(next)) {
                    int i2 = iUp / 2;
                    int i3 = rect.bottom;
                    int i4 = i3 <= i2 ? i2 - i3 : Integer.MAX_VALUE;
                    int i5 = rect.top;
                    int i6 = i5 >= i2 ? i5 - i2 : Integer.MAX_VALUE;
                    if (i3 > i2 && i5 < i2) {
                        viewGroup = next;
                        break;
                    }
                    int iMin = Math.min(i6, i4);
                    if (iMin < i) {
                        viewGroup = next;
                        i = iMin;
                    } else if (iMin == i) {
                        viewGroup2 = next;
                    }
                } else {
                    xt.remove(next);
                }
            }
        }
        if (viewGroup == null) {
            return;
        }
        if (viewGroup2 != null) {
            Rect rect2 = new Rect();
            viewGroup.getGlobalVisibleRect(rect2);
            Rect rect3 = new Rect();
            viewGroup2.getGlobalVisibleRect(rect3);
            if (rect2.top >= rect3.top) {
                viewGroup2 = viewGroup;
            }
        }
        ConcurrentHashMap<ViewGroup, Object> concurrentHashMap2 = xt;
        com.bytedance.sdk.openadsdk.core.xt.cw cwVar = concurrentHashMap2.get(viewGroup2) instanceof com.bytedance.sdk.openadsdk.core.xt.cw ? (com.bytedance.sdk.openadsdk.core.xt.cw) concurrentHashMap2.get(viewGroup2) : null;
        j(viewGroup2, true);
        concurrentHashMap2.clear();
        r = false;
        if (cwVar != null) {
            cwVar.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void r() {
        ConcurrentHashMap<ViewGroup, Object> concurrentHashMap = xt;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        int iUp = ed.up(com.bytedance.sdk.openadsdk.core.v.getContext());
        Iterator<ViewGroup> it = concurrentHashMap.keySet().iterator();
        ViewGroup viewGroup = null;
        ViewGroup viewGroup2 = null;
        int i = Integer.MAX_VALUE;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ViewGroup next = it.next();
            if (next != null) {
                Rect rect = new Rect();
                if (!next.getGlobalVisibleRect(rect)) {
                    xt.remove(next);
                } else if (com.bytedance.sdk.openadsdk.core.uf.j(next)) {
                    int i2 = iUp / 2;
                    int i3 = rect.bottom;
                    int i4 = i3 <= i2 ? i2 - i3 : Integer.MAX_VALUE;
                    int i5 = rect.top;
                    int i6 = i5 >= i2 ? i5 - i2 : Integer.MAX_VALUE;
                    if (i3 > i2 && i5 < i2) {
                        viewGroup = next;
                        break;
                    }
                    int iMin = Math.min(i6, i4);
                    if (iMin < i) {
                        viewGroup = next;
                        i = iMin;
                    } else if (iMin == i) {
                        viewGroup2 = next;
                    }
                } else {
                    xt.remove(next);
                }
            }
        }
        if (viewGroup == null) {
            return;
        }
        if (viewGroup2 != null) {
            Rect rect2 = new Rect();
            viewGroup.getGlobalVisibleRect(rect2);
            Rect rect3 = new Rect();
            viewGroup2.getGlobalVisibleRect(rect3);
            if (rect2.top >= rect3.top) {
                viewGroup2 = viewGroup;
            }
        }
        int i7 = 0;
        while (true) {
            if (i7 >= viewGroup2.getChildCount()) {
                break;
            }
            Object tag = viewGroup2.getChildAt(i7).getTag(j);
            if (tag instanceof Map) {
                Object obj = ((Map) tag).get("click_listener");
                com.bytedance.sdk.openadsdk.core.xt.j jVar = obj instanceof com.bytedance.sdk.openadsdk.core.xt.j ? (com.bytedance.sdk.openadsdk.core.xt.j) obj : null;
                if (jVar != null) {
                    HashMap map = new HashMap();
                    map.put("click_type", 2);
                    com.bytedance.sdk.openadsdk.core.xt.j.cw.j jVar2 = (com.bytedance.sdk.openadsdk.core.xt.j.cw.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class);
                    jVar2.j(map);
                    jVar2.j();
                    jVar.onClick(viewGroup2);
                    break;
                }
                i7++;
            }
        }
        xt.clear();
        r = false;
    }

    public static void j(WeakReference<ViewGroup> weakReference, com.bytedance.sdk.openadsdk.core.xt.cw cwVar) {
        if (weakReference == null || cwVar == null) {
            return;
        }
        ViewGroup viewGroup = weakReference.get();
        if (!com.bytedance.sdk.openadsdk.core.uf.j(viewGroup)) {
            j(viewGroup, false);
            return;
        }
        xt.put(viewGroup, cwVar);
        if (r) {
            j(viewGroup, false);
            return;
        }
        synchronized (gq.class) {
            if (r) {
                j(viewGroup, false);
            } else {
                r = true;
                com.bytedance.sdk.openadsdk.core.tj.m().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.gq.1
                    @Override // java.lang.Runnable
                    public void run() {
                        gq.cw();
                    }
                }, 50L);
            }
        }
    }

    public static boolean j(View view) {
        if (view == null) {
            return false;
        }
        Object tag = view.getTag(j);
        if (tag instanceof Map) {
            Object obj = ((Map) tag).get("is_shake_efficient");
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
        }
        return false;
    }

    private static void j(ViewGroup viewGroup, boolean z) {
        if (viewGroup == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("is_shake_efficient", Boolean.valueOf(z));
        int i = j;
        Object tag = viewGroup.getTag(i);
        if (tag != null) {
            try {
                if (!(tag instanceof HashMap)) {
                    return;
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.vl.r("TTShakeChecker", th.getMessage());
                j(j, th.getMessage());
                return;
            }
        }
        viewGroup.setTag(i, map);
    }

    public static void j(final int i, final String str) {
        com.bytedance.sdk.openadsdk.core.kt.xt.cw().j(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.rn.gq.2
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("shake_tag", i);
                    jSONObject.put("error_msg", str);
                } catch (Throwable unused) {
                }
                return com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("stats_shake_tag_key").xt(jSONObject.toString());
            }
        }, "stats_shake_tag_key", false);
    }

    public static void j(WeakReference<ViewGroup> weakReference, float f, float f2, long j2) {
        if (weakReference == null) {
            return;
        }
        ViewGroup viewGroup = weakReference.get();
        if (com.bytedance.sdk.openadsdk.core.uf.j(viewGroup) && j(f, f2, j2)) {
            xt.put(viewGroup, cw);
            if (r) {
                return;
            }
            synchronized (gq.class) {
                if (r) {
                    return;
                }
                r = true;
                com.bytedance.sdk.openadsdk.core.tj.m().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.gq.3
                    @Override // java.lang.Runnable
                    public void run() {
                        gq.r();
                    }
                }, 50L);
            }
        }
    }

    private static boolean j(float f, float f2, long j2) {
        if (f == -1.0f) {
            return true;
        }
        if (f < 0.0f) {
            return false;
        }
        if (f == 0.0f && f2 == 2.1474836E9f) {
            return true;
        }
        if (f2 <= f) {
            return false;
        }
        float fCurrentTimeMillis = (System.currentTimeMillis() - j2) / 1000.0f;
        return fCurrentTimeMillis >= f && fCurrentTimeMillis <= f2;
    }
}
