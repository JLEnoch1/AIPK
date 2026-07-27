package com.netease.nimlib.i;

import android.os.Handler;
import com.netease.nimlib.plugin.interact.ISignallingInteract;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.auth.AuthServiceObserver;
import com.netease.nimlib.sdk.lifecycle.SdkLifecycleObserver;

/* JADX INFO: loaded from: classes4.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f15171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ISignallingInteract f15172b = (ISignallingInteract) com.netease.nimlib.plugin.interact.b.a().a(ISignallingInteract.class);

    d(Handler handler) {
        this.f15171a = handler;
    }

    void a(String str, Observer observer) {
        if (str.equals(AuthServiceObserver.class.getSimpleName() + "/observeOnlineStatus")) {
            com.netease.nimlib.log.c.b.a.c("set status", "SDKStateUI.getStatus():" + com.netease.nimlib.l.c());
            a(observer, com.netease.nimlib.l.c());
            return;
        }
        if (str.equals(AuthServiceObserver.class.getSimpleName() + "/observeOtherClients")) {
            a(observer, com.netease.nimlib.l.h());
            return;
        }
        if (str.equals(SdkLifecycleObserver.class.getSimpleName() + "/observeMainProcessInitCompleteResult")) {
            if (com.netease.nimlib.e.c()) {
                a(observer, Boolean.TRUE);
            }
        } else {
            ISignallingInteract iSignallingInteract = this.f15172b;
            Object objA = iSignallingInteract == null ? null : iSignallingInteract.a(str);
            if (objA != null) {
                a(observer, objA);
            }
        }
    }

    private void a(final Observer observer, final Object obj) {
        this.f15171a.post(new Runnable() { // from class: com.netease.nimlib.i.d.1
            @Override // java.lang.Runnable
            public void run() {
                observer.onEvent(obj);
            }
        });
    }
}
