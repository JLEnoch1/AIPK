package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: loaded from: classes5.dex */
public final class mh3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f24242a = AtomicLongFieldUpdater.newUpdater(mh3.class, "number");
    private volatile /* synthetic */ long number = 1;

    public final long a() {
        return f24242a.incrementAndGet(this);
    }
}
