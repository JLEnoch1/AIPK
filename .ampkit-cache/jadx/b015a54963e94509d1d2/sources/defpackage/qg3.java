package defpackage;

import java.time.Instant;

/* JADX INFO: loaded from: classes5.dex */
public final class qg3 extends gf3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Instant f25567a;

    public qg3() {
        this(Instant.now());
    }

    @Override // defpackage.gf3
    public long g() {
        return b90.m(this.f25567a.getEpochSecond()) + ((long) this.f25567a.getNano());
    }

    public qg3(Instant instant) {
        this.f25567a = instant;
    }
}
