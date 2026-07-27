package defpackage;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcs;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrb;

/* JADX INFO: loaded from: classes3.dex */
public final class h36 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzrb f21736a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Boolean f21738c;
    private final fv6 e;
    private final zzcs f;
    private final zzcs g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Boolean f21737b = null;
    private final yn6 d = null;

    /* synthetic */ h36(d36 d36Var, f36 f36Var) {
        this.f21736a = d36Var.f20010a;
        this.f21738c = d36Var.f20011b;
        this.e = d36Var.f20012c;
        this.f = d36Var.d;
        this.g = d36Var.e;
    }

    @Nullable
    @y16(zza = 6)
    public final zzcs a() {
        return this.f;
    }

    @Nullable
    @y16(zza = 7)
    public final zzcs b() {
        return this.g;
    }

    @Nullable
    @y16(zza = 1)
    public final zzrb c() {
        return this.f21736a;
    }

    @Nullable
    @y16(zza = 5)
    public final fv6 d() {
        return this.e;
    }

    @Nullable
    @y16(zza = 3)
    public final Boolean e() {
        return this.f21738c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h36)) {
            return false;
        }
        h36 h36Var = (h36) obj;
        return rl2.a(this.f21736a, h36Var.f21736a) && rl2.a(null, null) && rl2.a(this.f21738c, h36Var.f21738c) && rl2.a(null, null) && rl2.a(this.e, h36Var.e) && rl2.a(this.f, h36Var.f) && rl2.a(this.g, h36Var.g);
    }

    public final int hashCode() {
        return rl2.b(this.f21736a, null, this.f21738c, null, this.e, this.f, this.g);
    }
}
