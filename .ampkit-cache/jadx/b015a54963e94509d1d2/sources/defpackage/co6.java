package defpackage;

import androidx.core.location.LocationRequestCompat;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrb;

/* JADX INFO: loaded from: classes3.dex */
public final class co6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f3130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zzrb f3131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f3132c;
    private Boolean d;
    private Boolean e;

    public final co6 a(Boolean bool) {
        this.d = bool;
        return this;
    }

    public final co6 b(Boolean bool) {
        this.e = bool;
        return this;
    }

    public final co6 c(Long l) {
        this.f3130a = Long.valueOf(l.longValue() & LocationRequestCompat.PASSIVE_INTERVAL);
        return this;
    }

    public final co6 d(zzrb zzrbVar) {
        this.f3131b = zzrbVar;
        return this;
    }

    public final co6 e(Boolean bool) {
        this.f3132c = bool;
        return this;
    }

    public final eo6 f() {
        return new eo6(this, null);
    }
}
