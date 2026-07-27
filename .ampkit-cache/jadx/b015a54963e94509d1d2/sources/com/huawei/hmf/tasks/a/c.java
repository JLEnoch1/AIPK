package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.CancellationToken;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends CancellationToken {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<Runnable> f12037a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f12038b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12039c = false;

    @Override // com.huawei.hmf.tasks.CancellationToken
    public final boolean isCancellationRequested() {
        return this.f12039c;
    }

    @Override // com.huawei.hmf.tasks.CancellationToken
    public final CancellationToken register(Runnable runnable) {
        synchronized (this.f12038b) {
            if (this.f12039c) {
                runnable.run();
            } else {
                this.f12037a.add(runnable);
            }
        }
        return this;
    }
}
