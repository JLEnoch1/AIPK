package defpackage;

import io.flutter.plugins.webviewflutter.InstanceManager;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class vl1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InstanceManager f27148a;

    public /* synthetic */ vl1(InstanceManager instanceManager) {
        this.f27148a = instanceManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f27148a.releaseAllFinalizedInstances();
    }
}
