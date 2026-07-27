package com.bytedance.sdk.openadsdk.core.rn;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Window;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import com.bytedance.sdk.openadsdk.ats.AutoService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class j implements Application.ActivityLifecycleCallbacks {
    public static long cw = 0;
    public static boolean j = false;
    public static long xt;
    private volatile WeakReference<Activity> az;
    private volatile WeakReference<Activity> jy;
    private volatile xt m;
    private volatile InterfaceC0349j r;
    private volatile Application.ActivityLifecycleCallbacks up;
    private Handler ws;
    private final AtomicBoolean ae = new AtomicBoolean(false);
    private final HashSet<Integer> tl = new HashSet<>();
    private volatile CopyOnWriteArrayList<WeakReference<com.bytedance.sdk.component.adexpress.j>> g = new CopyOnWriteArrayList<>();
    private volatile CopyOnWriteArrayList<xt> oq = new CopyOnWriteArrayList<>();
    private final ArrayList<String> qv = new ArrayList<>();
    private SparseArray<Set<Runnable>> vl = new SparseArray<>();

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.rn.j$j, reason: collision with other inner class name */
    public interface InterfaceC0349j {
        void j();
    }

    public interface xt {
        void j();

        void xt();
    }

    private void ae() {
        if (!com.bytedance.sdk.openadsdk.core.oq.i().la() && xt()) {
            com.bytedance.sdk.component.oq.ae.cw(new com.bytedance.sdk.component.oq.g("reportSdkUseTime") { // from class: com.bytedance.sdk.openadsdk.core.rn.j.6
                @Override // java.lang.Runnable
                public void run() {
                    j.j = false;
                    j.cw = System.currentTimeMillis();
                    com.bytedance.sdk.openadsdk.core.kt.ws.j().j(j.xt / 1000, j.cw / 1000, !com.bytedance.sdk.openadsdk.core.tj.xt.get() ? 1 : 0);
                    com.bytedance.sdk.openadsdk.core.tj.xt.set(false);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(@ForbidWrapParam Activity activity) {
        if (activity != null) {
            this.tl.remove(Integer.valueOf(activity.hashCode()));
        }
        if (this.up != null) {
            this.up.onActivityDestroyed(activity);
        }
        if (this.g != null && this.g.size() > 0) {
            for (WeakReference<com.bytedance.sdk.component.adexpress.j> weakReference : this.g) {
                if (weakReference != null && weakReference.get() != null) {
                    try {
                        weakReference.get().j(activity);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.vl.j(th);
                    }
                }
            }
        }
        if (this.jy != null && this.jy.get() == activity) {
            this.jy = null;
        }
        if (activity != null) {
            int iHashCode = activity.hashCode();
            synchronized (this.vl) {
                Set<Runnable> set = this.vl.get(iHashCode);
                if (set != null) {
                    for (Runnable runnable : set) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                    this.vl.remove(iHashCode);
                }
            }
        }
    }

    private void tl() {
        if (com.bytedance.sdk.openadsdk.core.oq.i().la()) {
            return;
        }
        com.bytedance.sdk.openadsdk.l.ae.xt(new com.bytedance.sdk.component.oq.g("upload_dpl") { // from class: com.bytedance.sdk.openadsdk.core.rn.j.7
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.r.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.xt.j();
                long jXt = xtVarJ.xt("save_jump_success_time", 0L);
                if (jXt <= 0) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - jXt;
                if (jCurrentTimeMillis >= 86400000 || jCurrentTimeMillis <= 0) {
                    return;
                }
                String strXt = xtVarJ.xt("save_jump_success_ad_tag", "");
                String strXt2 = xtVarJ.xt("save_dpl_success_materialmeta", "");
                if (TextUtils.isEmpty(strXt) || TextUtils.isEmpty(strXt2)) {
                    return;
                }
                xtVarJ.j("save_dpl_success_materialmeta");
                com.bytedance.sdk.openadsdk.core.jy.cw.j(jCurrentTimeMillis, strXt, strXt2);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@ForbidWrapParam Activity activity, Bundle bundle) {
        if (this.up != null) {
            this.up.onActivityCreated(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@ForbidWrapParam final Activity activity) {
        up().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.j.5
            @Override // java.lang.Runnable
            public void run() {
                j.this.m(activity);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@ForbidWrapParam final Activity activity) {
        up().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.j.3
            @Override // java.lang.Runnable
            public void run() {
                j.this.r(activity);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@ForbidWrapParam final Activity activity) {
        up().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.j.2
            @Override // java.lang.Runnable
            public void run() {
                j.this.cw(activity);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@ForbidWrapParam Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@ForbidWrapParam final Activity activity) {
        up().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.j.1
            @Override // java.lang.Runnable
            public void run() {
                j.this.xt(activity);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@ForbidWrapParam final Activity activity) {
        up().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rn.j.4
            @Override // java.lang.Runnable
            public void run() {
                j.this.up(activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw(@ForbidWrapParam Activity activity) {
        if (activity != null) {
            this.tl.add(Integer.valueOf(activity.hashCode()));
        }
        if (this.r != null) {
            this.r.j();
        }
        if (this.up != null) {
            this.up.onActivityResumed(activity);
        }
        com.bytedance.sdk.component.g.cw.j.j(com.bytedance.sdk.openadsdk.core.v.getContext(), Integer.parseInt("1371"));
        if (!j) {
            xt = System.currentTimeMillis();
            j = true;
        }
        com.bytedance.sdk.openadsdk.core.p.j();
        this.jy = new WeakReference<>(activity);
        if (com.bytedance.sdk.openadsdk.core.oq.i().la()) {
            return;
        }
        if (activity != null && activity.getComponentName() != null) {
            com.bytedance.sdk.openadsdk.core.rn.xt.j().j(activity.getComponentName().getClassName());
        }
        if (activity == null || activity.getIntent() == null) {
            return;
        }
        ws.j().j(activity.getIntent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(@ForbidWrapParam Activity activity) {
        if (this.up != null) {
            this.up.onActivityPaused(activity);
        }
        if (com.bytedance.sdk.openadsdk.core.oq.i().la() || activity == null || activity.getComponentName() == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.rn.xt.j().cw(activity.getComponentName().getClassName());
    }

    private Handler up() {
        if (this.ws == null) {
            if (com.bytedance.sdk.openadsdk.core.v.xt().ot()) {
                this.ws = com.bytedance.sdk.component.utils.tl.cw();
            } else {
                this.ws = com.bytedance.sdk.component.utils.tl.xt();
            }
        }
        return this.ws;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(@ForbidWrapParam Activity activity) {
        if (this.ae.get()) {
            xt(true);
        }
        if (!this.qv.contains(activity.toString())) {
            this.qv.add(activity.toString());
            this.ae.set(false);
            com.bytedance.sdk.openadsdk.j.xt.xt.up();
        }
        if (this.az != null && this.az.get() != null && this.az.get() == activity) {
            tl();
        }
        if (this.up != null) {
            this.up.onActivityStarted(activity);
        }
        ed.up(activity);
    }

    public WeakReference<Activity> j() {
        return this.jy;
    }

    public boolean j(boolean z) {
        Activity activity;
        Window window;
        WeakReference<Activity> weakReference = this.jy;
        return (weakReference == null || (activity = weakReference.get()) == null || (window = activity.getWindow()) == null) ? z : window.getDecorView().hasWindowFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void up(@ForbidWrapParam Activity activity) {
        if (this.qv.contains(activity.toString())) {
            this.qv.remove(activity.toString());
            if (this.qv.size() == 0) {
                this.ae.set(true);
                com.bytedance.sdk.openadsdk.j.xt.xt.r();
                xt(false);
            }
        }
        this.az = new WeakReference<>(activity);
        if (this.up != null) {
            this.up.onActivityStopped(activity);
        }
        ae();
        ((com.bytedance.sdk.component.r.r) AutoService.j(com.bytedance.sdk.component.r.r.class)).j();
    }

    public boolean j(@ForbidWrapParam Activity activity) {
        return activity != null && this.tl.contains(Integer.valueOf(activity.hashCode()));
    }

    public void r() {
        com.bytedance.sdk.openadsdk.core.rn.xt.j().xt();
    }

    public void j(InterfaceC0349j interfaceC0349j) {
        this.r = interfaceC0349j;
    }

    public void j(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        this.up = activityLifecycleCallbacks;
    }

    public void j(com.bytedance.sdk.component.adexpress.j jVar) {
        this.g.add(new WeakReference<>(jVar));
    }

    public void j(xt xtVar) {
        if (this.oq.contains(xtVar)) {
            return;
        }
        this.oq.add(xtVar);
    }

    private void xt(boolean z) {
        try {
            if (z) {
                if (this.m != null) {
                    this.m.j();
                }
                for (xt xtVar : this.oq) {
                    if (xtVar != null) {
                        xtVar.j();
                    }
                }
                return;
            }
            if (this.m != null) {
                this.m.xt();
            }
            for (xt xtVar2 : this.oq) {
                if (xtVar2 != null) {
                    xtVar2.xt();
                }
            }
        } catch (Exception unused) {
        }
    }

    public boolean j(Activity activity, Runnable runnable) {
        boolean zAdd;
        if (activity == null) {
            return false;
        }
        int iHashCode = activity.hashCode();
        synchronized (this.vl) {
            Set<Runnable> hashSet = this.vl.get(iHashCode);
            if (hashSet == null) {
                hashSet = new HashSet<>();
                this.vl.put(iHashCode, hashSet);
            }
            zAdd = hashSet.add(runnable);
        }
        return zAdd;
    }

    private boolean m() {
        Function<SparseArray<Object>, Object> functionQb = com.bytedance.sdk.openadsdk.core.oq.i().qb();
        if (functionQb != null) {
            try {
                Object objApply = functionQb.apply(com.bytedance.sdk.openadsdk.i.r.j().j(2).j(Boolean.class).xt());
                if (objApply != null) {
                    return ((Boolean) objApply).booleanValue();
                }
                return false;
            } catch (Exception unused) {
            }
        }
        return this.ae.get();
    }

    public void cw() {
        if (this.r != null) {
            this.r = null;
        }
    }

    public boolean xt() {
        return m();
    }

    public boolean xt(com.bytedance.sdk.component.adexpress.j jVar) {
        return this.g.remove(new WeakReference(jVar));
    }

    public void xt(xt xtVar) {
        this.m = xtVar;
    }
}
