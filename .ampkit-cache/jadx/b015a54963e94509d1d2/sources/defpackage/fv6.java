package defpackage;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.mlkit_vision_barcode.zzcs;

/* JADX INFO: loaded from: classes3.dex */
public final class fv6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzcs f21379a;

    /* synthetic */ fv6(dv6 dv6Var, ev6 ev6Var) {
        this.f21379a = dv6Var.f20284a;
    }

    @Nullable
    @y16(zza = 1)
    public final zzcs a() {
        return this.f21379a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fv6) {
            return rl2.a(this.f21379a, ((fv6) obj).f21379a);
        }
        return false;
    }

    public final int hashCode() {
        return rl2.b(this.f21379a);
    }
}
