package defpackage;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.mlkit_vision_barcode.zzqi;

/* JADX INFO: loaded from: classes3.dex */
public final class yn6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzqi f28466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f28467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f28468c = null;
    private final Boolean d = null;

    /* synthetic */ yn6(wn6 wn6Var, xn6 xn6Var) {
        this.f28466a = wn6Var.f27512a;
        this.f28467b = wn6Var.f27513b;
    }

    @Nullable
    @y16(zza = 1)
    public final zzqi a() {
        return this.f28466a;
    }

    @Nullable
    @y16(zza = 2)
    public final Integer b() {
        return this.f28467b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yn6)) {
            return false;
        }
        yn6 yn6Var = (yn6) obj;
        return rl2.a(this.f28466a, yn6Var.f28466a) && rl2.a(this.f28467b, yn6Var.f28467b) && rl2.a(null, null) && rl2.a(null, null);
    }

    public final int hashCode() {
        return rl2.b(this.f28466a, this.f28467b, null, null);
    }
}
