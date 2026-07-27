package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public class se0 implements zq0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f26169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f26170c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f26168a = Executors.newFixedThreadPool(2, new r03(10, "FrescoIoBoundExecutor", true));
    private final Executor d = Executors.newFixedThreadPool(1, new r03(10, "FrescoLightWeightBackgroundExecutor", true));

    public se0(int i) {
        this.f26169b = Executors.newFixedThreadPool(i, new r03(10, "FrescoDecodeExecutor", true));
        this.f26170c = Executors.newFixedThreadPool(i, new r03(10, "FrescoBackgroundExecutor", true));
    }

    @Override // defpackage.zq0
    public Executor a() {
        return this.d;
    }

    @Override // defpackage.zq0
    public Executor b() {
        return this.f26168a;
    }

    @Override // defpackage.zq0
    public Executor c() {
        return this.f26169b;
    }

    @Override // defpackage.zq0
    public Executor d() {
        return this.f26170c;
    }

    @Override // defpackage.zq0
    public Executor e() {
        return this.f26168a;
    }
}
