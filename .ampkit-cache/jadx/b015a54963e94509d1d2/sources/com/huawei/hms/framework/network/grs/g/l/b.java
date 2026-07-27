package com.huawei.hms.framework.network.grs.g.l;

import android.os.SystemClock;
import com.huawei.hms.framework.network.grs.g.e;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Future<e> f12286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f12287b = SystemClock.elapsedRealtime();

    public b(Future<e> future) {
        this.f12286a = future;
    }

    public Future<e> a() {
        return this.f12286a;
    }

    public boolean b() {
        return SystemClock.elapsedRealtime() - this.f12287b <= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }
}
