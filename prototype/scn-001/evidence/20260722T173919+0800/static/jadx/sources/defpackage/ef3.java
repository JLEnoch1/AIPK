package defpackage;

import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class ef3 implements hf3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final hf3 f20471a;

    public ef3() {
        if (a()) {
            this.f20471a = new rg3();
        } else {
            this.f20471a = new vg3();
        }
    }

    private static boolean a() {
        return qw2.c() && qw2.b();
    }

    @Override // defpackage.hf3
    public gf3 now() {
        return this.f20471a.now();
    }
}
