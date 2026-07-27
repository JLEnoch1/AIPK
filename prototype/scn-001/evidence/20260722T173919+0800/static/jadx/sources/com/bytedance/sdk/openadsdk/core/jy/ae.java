package com.bytedance.sdk.openadsdk.core.jy;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import com.bytedance.sdk.openadsdk.core.oq;
import com.umeng.analytics.pro.cj;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class ae {

    public interface j {
        void j();

        void j(String str);

        void j(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        com.bytedance.sdk.openadsdk.core.rn.j jVarR = oq.i().r();
        if (jVarR == null) {
            return;
        }
        jVarR.j((Application.ActivityLifecycleCallbacks) null);
    }

    public void j(final j jVar) {
        com.bytedance.sdk.openadsdk.core.rn.j jVarR;
        if (jVar == null || (jVarR = oq.i().r()) == null) {
            return;
        }
        jVarR.j(new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.sdk.openadsdk.core.jy.ae.1
            private WeakReference<Object> cw;

            private boolean j(@ForbidWrapParam Activity activity) {
                WeakReference<Object> weakReference;
                return (activity == null || (weakReference = this.cw) == null || activity != weakReference.get()) ? false : true;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(@ForbidWrapParam Activity activity, Bundle bundle) {
                ae.this.j();
                jVar.j("create");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(@ForbidWrapParam Activity activity) {
                ae.this.j();
                jVar.j("destroy");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(@ForbidWrapParam Activity activity) {
                this.cw = new WeakReference<>(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(@ForbidWrapParam Activity activity) {
                ae.this.j();
                jVar.j();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(@ForbidWrapParam Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(@ForbidWrapParam Activity activity) {
                ae.this.j();
                jVar.j(cj.r);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(@ForbidWrapParam Activity activity) {
                ae.this.j();
                jVar.j(j(activity));
            }
        });
    }
}
