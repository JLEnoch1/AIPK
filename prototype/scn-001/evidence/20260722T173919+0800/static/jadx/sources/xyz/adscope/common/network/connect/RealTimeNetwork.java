package xyz.adscope.common.network.connect;

import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public class RealTimeNetwork implements Network {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f28098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NetworkChecker f28099b;

    public RealTimeNetwork(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f28098a = applicationContext;
        this.f28099b = new NetworkChecker(applicationContext);
    }

    @Override // xyz.adscope.common.network.connect.Network
    public boolean isAvailable() {
        return this.f28099b.isAvailable();
    }
}
