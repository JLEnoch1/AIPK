package defpackage;

import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class ff3 {
    private static final ff3 d = new ff3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f20790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f20791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f20792c = new Object();

    private ff3() {
    }

    public static ff3 a() {
        return d;
    }

    public void b(boolean z) {
        synchronized (this.f20792c) {
            if (!this.f20790a) {
                this.f20791b = Boolean.valueOf(z);
                this.f20790a = true;
            }
        }
    }
}
