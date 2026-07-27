package defpackage;

import androidx.core.location.LocationRequestCompat;

/* JADX INFO: loaded from: classes3.dex */
public final class qn6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f25646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f25647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Long f25648c;
    private Long d;
    private Long e;
    private Long f;

    public final qn6 a(Long l) {
        this.f25648c = Long.valueOf(l.longValue() & LocationRequestCompat.PASSIVE_INTERVAL);
        return this;
    }

    public final qn6 b(Long l) {
        this.d = Long.valueOf(l.longValue() & LocationRequestCompat.PASSIVE_INTERVAL);
        return this;
    }

    public final qn6 c(Long l) {
        this.f25646a = Long.valueOf(l.longValue() & LocationRequestCompat.PASSIVE_INTERVAL);
        return this;
    }

    public final qn6 d(Long l) {
        this.e = Long.valueOf(l.longValue() & LocationRequestCompat.PASSIVE_INTERVAL);
        return this;
    }

    public final qn6 e(Long l) {
        this.f25647b = Long.valueOf(l.longValue() & LocationRequestCompat.PASSIVE_INTERVAL);
        return this;
    }

    public final qn6 f(Long l) {
        this.f = Long.valueOf(l.longValue() & LocationRequestCompat.PASSIVE_INTERVAL);
        return this;
    }

    public final sn6 g() {
        return new sn6(this, null);
    }
}
