package defpackage;

import androidx.core.location.LocationRequestCompat;
import com.google.android.gms.internal.mlkit_vision_common.zzii;
import com.google.android.gms.internal.mlkit_vision_common.zzio;

/* JADX INFO: loaded from: classes3.dex */
public final class t96 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f26428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zzio f26429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zzii f26430c;
    private Integer d;
    private Integer e;
    private Integer f;
    private Integer g;

    public final t96 b(Long l) {
        this.f26428a = Long.valueOf(l.longValue() & LocationRequestCompat.PASSIVE_INTERVAL);
        return this;
    }

    public final t96 c(Integer num) {
        this.d = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final t96 d(zzii zziiVar) {
        this.f26430c = zziiVar;
        return this;
    }

    public final t96 e(Integer num) {
        this.f = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final t96 f(zzio zzioVar) {
        this.f26429b = zzioVar;
        return this;
    }

    public final t96 g(Integer num) {
        this.e = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final t96 h(Integer num) {
        this.g = Integer.valueOf(num.intValue() & Integer.MAX_VALUE);
        return this;
    }

    public final y96 j() {
        return new y96(this, null);
    }
}
