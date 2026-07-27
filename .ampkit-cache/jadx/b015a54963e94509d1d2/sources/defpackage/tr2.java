package defpackage;

import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class tr2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private x62 f26567a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l50 f26568b = null;

    public void a(l50 l50Var) {
        if (l50Var != null) {
            this.f26568b = l50Var;
        }
    }

    public void b(x62 x62Var) {
        if (x62Var != null) {
            this.f26567a = x62Var;
        }
    }

    public l50 c() {
        return this.f26568b;
    }

    public x62 d() {
        return this.f26567a;
    }
}
