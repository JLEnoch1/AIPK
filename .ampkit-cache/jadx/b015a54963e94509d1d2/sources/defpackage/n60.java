package defpackage;

import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class n60 implements af1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final af1 f24502a = new n60();

    private n60() {
    }

    public static af1 b() {
        return f24502a;
    }

    @Override // defpackage.af1
    public final long a() {
        return System.currentTimeMillis();
    }
}
