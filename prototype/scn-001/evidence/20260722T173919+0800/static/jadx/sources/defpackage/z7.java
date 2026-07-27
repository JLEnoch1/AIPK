package defpackage;

import android.os.SystemClock;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class z7 implements af1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final af1 f28636a = new z7();

    private z7() {
    }

    public static af1 b() {
        return f28636a;
    }

    @Override // defpackage.af1
    public long a() {
        return SystemClock.uptimeMillis();
    }
}
