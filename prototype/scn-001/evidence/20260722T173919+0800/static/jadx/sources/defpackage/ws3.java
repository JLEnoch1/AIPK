package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class ws3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f27543a = ds3.e("kotlinx.coroutines.scheduler.resolution.ns", 100000, 0, 0, 12, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f27544b = ds3.d("kotlinx.coroutines.scheduler.core.pool.size", z33.b(bs3.a(), 2), 1, 0, 8, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f27545c = ds3.d("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);
    public static final long d = TimeUnit.SECONDS.toNanos(ds3.e("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 0, 0, 12, null));
    public static mc3 e = kd2.f23320a;
    public static final ps3 f = new qs3(0);
    public static final ps3 g = new qs3(1);
}
