package com.bytedance.msdk.cw.r;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bytedance.msdk.api.activity.TTTransparentActivity;
import com.bytedance.msdk.core.xt;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.umeng.analytics.pro.by;
import java.lang.ref.SoftReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r extends oq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.bytedance.msdk.xt.cw f8081a;
    protected boolean av;
    private int ch;
    private Handler f;
    private final Application.ActivityLifecycleCallbacks h;
    private boolean j;
    private SoftReference<Activity> kt;
    private Object l;
    private String p;
    private int s;
    private SoftReference<Activity> tj;
    private int v;
    private int x;
    private volatile boolean xt;

    private static class j implements Runnable {
        private final Handler cw;
        private Toast j;
        private final int xt;

        @Override // java.lang.Runnable
        public void run() {
            if (this.xt <= 0) {
                this.j.cancel();
                return;
            }
            this.j.cancel();
            Toast toastMakeText = Toast.makeText(com.bytedance.msdk.core.xt.getContext(), this.xt + "秒后播放下一个广告", 0);
            this.j = toastMakeText;
            toastMakeText.show();
            Handler handler = this.cw;
            handler.postDelayed(new j(this.j, this.xt - 1, handler), 1000L);
        }

        private j(Toast toast, int i, Handler handler) {
            this.j = toast;
            this.xt = i;
            this.cw = handler;
        }
    }

    public r(Context context) {
        super(context);
        this.j = false;
        this.av = true;
        this.xt = false;
        this.kt = new SoftReference<>(null);
        this.tj = new SoftReference<>(null);
        this.v = 0;
        this.x = 2;
        this.ch = 0;
        this.s = by.f18323b;
        this.h = new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.msdk.cw.r.r.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(@NonNull @ForbidWrapParam Activity activity, @Nullable Bundle bundle) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- onActivityCreated: activity: ".concat(String.valueOf(activity)));
                Activity activity2 = (Activity) r.this.tj.get();
                if (activity2 == null) {
                    com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- onActivityCreated: start transparent activity");
                    if (activity instanceof TTTransparentActivity) {
                        r.this.tj = new SoftReference(activity);
                        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- onActivityCreated: start transparent activity, callSuperShowAd");
                        r rVar = r.this;
                        rVar.xt(rVar.f8081a, activity, r.this.l, r.this.p);
                        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- onActivityCreated: end");
                        return;
                    }
                    return;
                }
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- onActivityCreated again, showingActivity: ".concat(String.valueOf(activity2)));
                String name = activity.getClass().getName();
                if ((activity2 instanceof TTTransparentActivity) && com.bytedance.msdk.core.admanager.j.xt(name)) {
                    com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- onActivityCreated again, is adn ad activity: ".concat(String.valueOf(activity)));
                    activity2.finish();
                    r.this.tj = new SoftReference(activity);
                } else {
                    com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- onActivityCreated again, is not adn ad activity");
                }
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- onActivityCreated: end 2");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(@NonNull @ForbidWrapParam Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(@NonNull @ForbidWrapParam Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(@NonNull @ForbidWrapParam Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(@NonNull @ForbidWrapParam Activity activity, @NonNull Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(@NonNull @ForbidWrapParam Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(@NonNull @ForbidWrapParam Activity activity) {
            }
        };
    }

    private int m() {
        CopyOnWriteArrayList<com.bytedance.msdk.xt.cw> copyOnWriteArrayListAe;
        CopyOnWriteArrayList<com.bytedance.msdk.xt.cw> copyOnWriteArrayListOq;
        CopyOnWriteArrayList<com.bytedance.msdk.xt.cw> copyOnWriteArrayListTl;
        boolean z;
        com.bytedance.msdk.cw.m.j.xt xtVar = this.cw;
        List<com.bytedance.msdk.core.oq.oq> listXt = null;
        if (xtVar != null) {
            copyOnWriteArrayListAe = xtVar.ae();
            copyOnWriteArrayListOq = this.cw.oq();
            copyOnWriteArrayListTl = this.cw.tl();
        } else {
            copyOnWriteArrayListAe = null;
            copyOnWriteArrayListOq = null;
            copyOnWriteArrayListTl = null;
        }
        if (copyOnWriteArrayListAe == null || copyOnWriteArrayListAe.size() <= 0) {
            z = false;
        } else {
            z = false;
            for (com.bytedance.msdk.xt.cw cwVar : copyOnWriteArrayListAe) {
                if (cwVar != null && cwVar.wq(this.up) && !cwVar.qb()) {
                    if (!r(cwVar) && !com.bytedance.msdk.core.admanager.j.j(cwVar.ff(), cwVar.om(), cwVar.rh())) {
                        return 0;
                    }
                    z = true;
                }
            }
        }
        if (copyOnWriteArrayListTl != null && copyOnWriteArrayListTl.size() > 0) {
            for (com.bytedance.msdk.xt.cw cwVar2 : copyOnWriteArrayListTl) {
                if (cwVar2 != null && cwVar2.wq(this.up) && !cwVar2.qb()) {
                    if (!r(cwVar2) && !com.bytedance.msdk.core.admanager.j.j(cwVar2.ff(), cwVar2.om(), cwVar2.rh())) {
                        return 0;
                    }
                    z = true;
                }
            }
        }
        if (copyOnWriteArrayListOq != null && copyOnWriteArrayListOq.size() > 0) {
            for (com.bytedance.msdk.xt.cw cwVar3 : copyOnWriteArrayListOq) {
                if (cwVar3 != null && cwVar3.wq(this.up) && !cwVar3.qb()) {
                    if (!r(cwVar3) && !com.bytedance.msdk.core.admanager.j.j(cwVar3.ff(), cwVar3.om(), cwVar3.rh())) {
                        return 0;
                    }
                    z = true;
                }
            }
        }
        try {
            listXt = xt();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
        if (listXt != null && listXt.size() > 0) {
            for (com.bytedance.msdk.core.oq.oq oqVar : listXt) {
                String strW = oqVar.w();
                if (oqVar.kt() && com.bytedance.msdk.core.up.j.j.j().r(this.up, strW, mi()) && com.bytedance.msdk.core.up.j.j.j().j(strW, this.m, false) == 3) {
                    if (!j(oqVar) && !com.bytedance.msdk.core.admanager.j.j(oqVar.az(), oqVar.jy(), oqVar.m())) {
                        return 0;
                    }
                    z = true;
                }
            }
        }
        return z ? 1 : 2;
    }

    protected final void f() {
        if (cw()) {
            this.av = true;
            this.v++;
            final Activity activity = this.kt.get();
            final Activity activity2 = this.tj.get();
            final com.bytedance.msdk.xt.cw cwVar = this.f8081a;
            if (!j(activity2, activity, cwVar)) {
                up();
                return;
            }
            Handler handler = this.f;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                j(this.f, activity2);
                this.f.postDelayed(new Runnable() { // from class: com.bytedance.msdk.cw.r.r.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!r.this.j(activity2)) {
                            r.this.up();
                            return;
                        }
                        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- 插全屏轮播 开始，先showingActivity finish");
                        r.this.av = false;
                        activity2.finish();
                        cwVar.w();
                        r.this.tj = new SoftReference(null);
                        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- 插全屏轮播开始 showingActivity finish end");
                        r.this.j = true;
                        r rVar = r.this;
                        rVar.j(activity, rVar.l, r.this.p);
                    }
                }, this.s);
            }
        }
    }

    protected void j(Activity activity, Object obj, String str) {
    }

    @Override // com.bytedance.msdk.cw.r.oq
    protected boolean tj() {
        return this.j;
    }

    protected final void v() {
        if (cw()) {
            if (!this.av) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- 调用finish触发了close回调");
                return;
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- 用户关闭了广告，停止轮播");
            Activity activity = this.tj.get();
            if (activity instanceof TTTransparentActivity) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- 用户关闭了广告，finish showingActivity");
                activity.finish();
                this.tj = new SoftReference<>(null);
            }
            up();
        }
    }

    protected final void x() {
        if (cw()) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- 用户点击了广告，停止轮播");
            up();
        }
    }

    private boolean cw() {
        return this.ch != 0;
    }

    private void r() {
        if (this.xt) {
            return;
        }
        Application applicationJ = xt.j.j();
        if (applicationJ == null) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- app is null, 插全屏轮播直接return");
            return;
        }
        applicationJ.unregisterActivityLifecycleCallbacks(this.h);
        applicationJ.registerActivityLifecycleCallbacks(this.h);
        this.xt = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void up() {
        Handler handler = this.f;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        Application applicationJ = xt.j.j();
        if (applicationJ != null) {
            applicationJ.unregisterActivityLifecycleCallbacks(this.h);
        }
    }

    public void xt(com.bytedance.msdk.api.j.xt xtVar) {
        j(xtVar);
        com.bytedance.msdk.core.oq.xt xtVar2 = this.ae;
        if (xtVar2 != null) {
            this.ch = xtVar2.jy();
            if (!cw()) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- inter full refresh is not enabled");
                return;
            }
            this.x = this.ae.ws();
            com.bytedance.msdk.core.oq.xt xtVar3 = this.ae;
            int iG = xtVar3.g(xtVar3.wq());
            this.s = iG;
            if (iG <= 0) {
                this.s = by.f18323b;
            }
            this.f = new Handler(Looper.getMainLooper());
        }
    }

    @Override // com.bytedance.msdk.cw.r.oq
    public void j(com.bytedance.msdk.xt.cw cwVar, Activity activity, Object obj, String str) {
        if (cw()) {
            r();
            this.kt = new SoftReference<>(activity);
            this.f8081a = cwVar;
            this.r = cwVar;
            this.l = obj;
            this.p = str;
            Intent intent = new Intent(com.bytedance.msdk.core.xt.getContext(), (Class<?>) TTTransparentActivity.class);
            intent.addFlags(268435456);
            com.bytedance.msdk.core.xt.getContext().startActivity(intent);
            return;
        }
        super.j(cwVar, activity, obj, str);
    }

    private boolean r(com.bytedance.msdk.xt.cw cwVar) {
        return cwVar.dj() && cwVar.x() != 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(com.bytedance.msdk.xt.cw cwVar, Activity activity, Object obj, String str) {
        super.j(cwVar, activity, obj, str);
    }

    private void j(final Handler handler, final Activity activity) {
        int i = this.s + AVMDLDataLoader.AVMDLErrorIsInvalidContentLenth;
        if (i <= 0) {
            return;
        }
        handler.postDelayed(new Runnable() { // from class: com.bytedance.msdk.cw.r.r.2
            @Override // java.lang.Runnable
            public void run() {
                if (!r.this.j(activity)) {
                    r.this.up();
                    return;
                }
                Toast toastMakeText = Toast.makeText(com.bytedance.msdk.core.xt.getContext(), "2秒后播放下一个广告", 0);
                toastMakeText.show();
                Handler handler2 = handler;
                handler2.postDelayed(new j(toastMakeText, 1, handler2), 1000L);
            }
        }, i);
    }

    private boolean j(com.bytedance.msdk.core.oq.oq oqVar) {
        return oqVar.c() && oqVar.j() != 1;
    }

    private boolean j(Activity activity, Activity activity2, com.bytedance.msdk.xt.cw cwVar) {
        if (this.v >= this.x) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- 插全屏轮播，轮播次数已达上限: " + this.x);
            return false;
        }
        if (activity2 == null) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- 插全屏轮播 停止轮播 developerActivity为null");
            return false;
        }
        if (cwVar == null) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- 插全屏轮播，ttBaseAd为null，不轮播");
            return false;
        }
        if (r(cwVar)) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- 插全屏轮播，展示的是自定义adn，则不轮播");
            return false;
        }
        if (!com.bytedance.msdk.core.admanager.j.j(cwVar.ff(), cwVar.om(), cwVar.rh())) {
            if (activity != null) {
                return true;
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- 插全屏轮播，showingActivity是null，停止轮播");
            com.bytedance.msdk.up.m.j(this.m, 81010);
            return false;
        }
        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- 插全屏轮播，当前展示的广告不支持轮播: " + cwVar.ff() + ", adtype: " + cwVar.om() + ", subType: " + cwVar.rh());
        com.bytedance.msdk.up.m.j(this.m, 81011);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(Activity activity) {
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            int iM = m();
            if (iM == 2) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- 插全屏轮播，无任何广告可用，停止轮播");
                com.bytedance.msdk.up.m.j(this.m, 81008);
                return false;
            }
            if (iM == 1) {
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- 插全屏轮播，仅有自定义adn广告可用，停止轮播");
                com.bytedance.msdk.up.m.j(this.m, 81009);
                return false;
            }
            int iXt = xt.xt(this.up);
            if (iXt == 0) {
                return true;
            }
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- 插全屏轮播，命中了展示频控，停止轮播");
            com.bytedance.msdk.up.m.j(this.m, iXt);
            return false;
        }
        com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "--==--- 插全屏轮播，showingActivity正在finish或已经destroy，停止轮播");
        return false;
    }
}
